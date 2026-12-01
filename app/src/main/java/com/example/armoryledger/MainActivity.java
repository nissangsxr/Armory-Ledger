package com.example.armoryledger;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.media.AudioManager;
import android.media.ToneGenerator;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import org.json.JSONArray;
import org.json.JSONObject;

/** Offline administrative records; no operational guidance or external data transfer. */
public class MainActivity extends Activity implements SensorEventListener {
    private static final String[] SECTIONS = {"Firearm inventory", "Ammunition inventory", "Range session log", "Maintenance log"};
    private final JSONArray[] records = new JSONArray[SECTIONS.length];
    private LinearLayout root;
    private int currentSection = -1;
    private TextView sensorStatus;
    private SensorManager sensorManager;
    private Sensor lightSensor;
    private ToneGenerator tone;
    private final int ink = Color.rgb(20,43,59), teal = Color.rgb(8,127,120);

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        for (int i=0; i<records.length; i++) {
            try { records[i] = new JSONArray(getPreferences(MODE_PRIVATE).getString("records_"+i,"[]")); }
            catch (Exception e) { records[i] = new JSONArray(); }
        }
        sensorManager = (SensorManager)getSystemService(Context.SENSOR_SERVICE);
        lightSensor = sensorManager == null ? null : sensorManager.getDefaultSensor(Sensor.TYPE_LIGHT);
        try { tone = new ToneGenerator(AudioManager.STREAM_NOTIFICATION, 35); } catch (RuntimeException ignored) { }
        int section = state == null ? -1 : state.getInt("section", -1);
        if (section >= 0 && section < SECTIONS.length) showSection(section); else showHome();
    }
    @Override protected void onSaveInstanceState(Bundle out) { super.onSaveInstanceState(out); out.putInt("section",currentSection); }
    @Override protected void onResume() { super.onResume(); if (lightSensor != null) sensorManager.registerListener(this, lightSensor, SensorManager.SENSOR_DELAY_NORMAL); }
    @Override protected void onPause() { if (sensorManager != null) sensorManager.unregisterListener(this); super.onPause(); }
    @Override protected void onDestroy() { if (tone != null) tone.release(); super.onDestroy(); }
    @Override public void onAccuracyChanged(Sensor s,int accuracy) { }
    @Override public void onSensorChanged(SensorEvent event) {
        if (sensorStatus != null && event.sensor.getType()==Sensor.TYPE_LIGHT) sensorStatus.setText("Ambient light sensor: available (not stored)");
    }
    private int dp(int n) { return (int)(n*getResources().getDisplayMetrics().density+0.5f); }
    private TextView text(String value,int size) { TextView v=new TextView(this); v.setText(value); v.setTextSize(size); v.setTextColor(ink); v.setPadding(0,dp(5),0,dp(5)); return v; }
    private void button(String label, View.OnClickListener handler) { Button b=new Button(this); b.setText(label); b.setAllCaps(false); b.setOnClickListener(handler); root.addView(b,new LinearLayout.LayoutParams(-1,-2)); }
    private void screen(String title) {
        sensorStatus=null;
        ScrollView scroll=new ScrollView(this); scroll.setFillViewport(true);
        root=new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL); root.setPadding(dp(22),dp(16),dp(22),dp(22)); root.setBackgroundColor(Color.rgb(245,248,249));
        scroll.addView(root); setContentView(scroll);
        root.addView(text(title,27));
    }
    private void showHome() {
        currentSection=-1; screen("Armory Ledger");
        ImageView image=new ImageView(this); image.setImageResource(com.example.armoryledger.R.drawable.ic_ledger); image.setContentDescription("Ledger icon"); root.addView(image,new LinearLayout.LayoutParams(dp(56),dp(56)));
        root.addView(text("Private recordkeeping dashboard",16));
        root.addView(new SummaryView(this),new LinearLayout.LayoutParams(-1,dp(72)));
        for(int i=0;i<SECTIONS.length;i++){ final int section=i; button(SECTIONS[i]+"  ("+records[i].length()+" records)",v->showSection(section)); }
        sensorStatus=text(lightSensor==null?"Ambient light sensor: not available":"Ambient light sensor: waiting",13); root.addView(sensorStatus);
        root.addView(text("Records remain on this device. Do not publish personal inventory data.",13));
    }
    private void showSection(int section) {
        currentSection=section; screen(SECTIONS[section]); button("Back to dashboard",v->showHome()); button("Add record",v->editRecord(section,-1));
        if(records[section].length()==0) root.addView(text("No records yet.",16));
        for(int i=0;i<records[section].length();i++){
            final int index=i; JSONObject r=records[section].optJSONObject(i); if(r==null) continue;
            root.addView(text(r.optString("title")+"\n"+r.optString("details"),16));
            button("Edit record "+(i+1),v->editRecord(section,index));
            button("Delete record "+(i+1),v->new AlertDialog.Builder(this).setTitle("Delete this record?").setNegativeButton("Cancel",null).setPositiveButton("Delete",(d,w)->{ records[section].remove(index); save(section); showSection(section); }).show());
        }
    }
    private void editRecord(int section,int index) {
        JSONObject old=index<0?null:records[section].optJSONObject(index);
        LinearLayout form=new LinearLayout(this); form.setOrientation(LinearLayout.VERTICAL); form.setPadding(dp(20),0,dp(20),0);
        EditText title=new EditText(this); title.setHint(section>=2?"Date / record label":"Item label"); title.setSingleLine(true);
        EditText details=new EditText(this); details.setHint(section==1?"Quantity / administrative notes":section==2?"Session record / notes":"Administrative notes"); details.setMinLines(3);
        if(old!=null){ title.setText(old.optString("title")); details.setText(old.optString("details")); }
        form.addView(title); form.addView(details);
        AlertDialog dialog=new AlertDialog.Builder(this).setTitle(index<0?"New record":"Edit record").setView(form).setNegativeButton("Cancel",null).setPositiveButton("Save",null).create();
        dialog.setOnShowListener(d->dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v->{
            String name=title.getText().toString().trim(), note=details.getText().toString().trim();
            if(name.isEmpty()){ title.setError("A label is required"); return; }
            try { JSONObject item=new JSONObject(); item.put("title",name); item.put("details",note); if(index<0) records[section].put(item); else records[section].put(index,item); save(section); dialog.dismiss(); showSection(section); }
            catch(Exception e){ Toast.makeText(this,"Unable to update record",Toast.LENGTH_LONG).show(); }
        })); dialog.show();
    }
    private void save(int section){
        getPreferences(MODE_PRIVATE).edit().putString("records_"+section,records[section].toString()).apply();
        if(tone!=null) try { tone.startTone(ToneGenerator.TONE_PROP_ACK,100); } catch(RuntimeException ignored) { }
        Toast.makeText(this,"Record updated",Toast.LENGTH_SHORT).show();
    }
    @Override public void onBackPressed(){ if(currentSection>=0) showHome(); else super.onBackPressed(); }
    private class SummaryView extends View {
        final Paint paint=new Paint(Paint.ANTI_ALIAS_FLAG);
        SummaryView(Context c){ super(c); setContentDescription("Record count summary"); }
        @Override protected void onDraw(Canvas canvas){
            super.onDraw(canvas); int total=0; for(JSONArray a:records) total+=a.length();
            paint.setColor(teal); canvas.drawRoundRect(0,dp(4),getWidth(),getHeight()-dp(4),dp(10),dp(10),paint);
            paint.setColor(Color.WHITE); paint.setTextSize(dp(20)); canvas.drawText(total+" total records",dp(14),dp(42),paint);
        }
    }
}
