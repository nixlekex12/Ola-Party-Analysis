package org.cocos2dx.lib.lua;

import android.app.Activity;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.view.WindowManager;
import org.cocos2dx.lib.Log;

/* JADX INFO: loaded from: classes12.dex */
public class Cocos2dxAccelerometer implements SensorEventListener {
    private static final String TAG = null;
    public final float[] accelerometerValues;
    public final float[] compassFieldValues;
    private final Sensor mAccelerometer;
    private final Sensor mCompass;
    private final Context mContext;
    private final int mNaturalOrientation;
    private final SensorManager mSensorManager;

    static {
        TAG = Cocos2dxAccelerometer.class.getSimpleName();
    }

    public Cocos2dxAccelerometer(Context r3) {
        this.accelerometerValues = new float[3];
        this.compassFieldValues = new float[3];
        this.mContext = r3;
        SensorManager r0 = (SensorManager) r3.getSystemService("sensor");
        this.mSensorManager = r0;
        this.mAccelerometer = r0.getDefaultSensor(1);
        this.mCompass = r0.getDefaultSensor(2);
        this.mNaturalOrientation = ((WindowManager) r3.getSystemService("window")).getDefaultDisplay().getOrientation();
    }

    public static /* synthetic */ void a(float r0, float r1, float r2, SensorEvent r3) {
        lambda$onSensorChanged$0(r0, r1, r2, r3);
    }

    private static /* synthetic */ void lambda$onSensorChanged$0(float r2, float r3, float r4, SensorEvent r5) {
        if (Cocos2dxHelper.isEngineActive() == true) goto L6;
        Log.w(TAG, "queueAccelerometer, engine is not active");
        return;
    L6:
        onSensorChanged(r2, r3, r4, r5.timestamp);
    }

    public static native void onSensorChanged(float r0, float r1, float r2, long r3);

    public void disable() {
        this.mSensorManager.unregisterListener(this);
    }

    public void enableAccel() {
        this.mSensorManager.registerListener(this, this.mAccelerometer, 1);
    }

    public void enableCompass() {
        this.mSensorManager.registerListener(this, this.mCompass, 1);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor r1, int r2) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(final SensorEvent r8) {
        if (r8.sensor.getType() != 1) goto L32;
        float[] r0 = r8.values;
        final float r4 = r0[0];
        float r5 = r0[1];
        final float r1 = r0[2];
        float[] r6 = this.accelerometerValues;
        r6[0] = r4;
        r6[1] = r5;
        r6[2] = r1;
        Context r2 = this.mContext;
        if (r2 != null) goto L7;
        return;
    L7:
        int r3 = r2.getResources().getConfiguration().orientation;
        if (r3 == 2) goto L10;
    L12:
        if (r3 == 1) goto L14;
    L16:
        final float r7 = r4;
        r4 = r5;
    L17:
        Activity r9 = Cocos2dxHelper.getActivity();
        if (r9 != null) goto L20;
        return;
    L20:
        WindowManager r10 = r9.getWindowManager();
        if (r10 != null) goto L23;
        return;
    L23:
        int r11 = r10.getDefaultDisplay().getRotation();
        if (r11 != 2) goto L26;
    L27:
        r7 = -r7;
        r4 = -r4;
    L29:
        if (Cocos2dxHelper.isEngineActive() == false) goto L35;
        Cocos2dxHelper.runOnGLThread(new a(r7, r4, r1, r8));
        return;
    L35:
        return;
    L26:
        if (r11 != 3) goto L29;
    L14:
        if (this.mNaturalOrientation == 0) goto L16;
        r4 = -r4;
        r7 = r5;
        goto L17
    L10:
        if (this.mNaturalOrientation == 0) goto L12;
        r7 = -r5;
        goto L17
    L32:
        if (r8.sensor.getType() != 2) goto L37;
        float[] r12 = this.compassFieldValues;
        float[] r13 = r8.values;
        r12[0] = r13[0];
        r12[1] = r13[1];
        r12[2] = r13[2];
        return;
    }

    public void setInterval(float r4) {
        this.mSensorManager.registerListener(this, this.mAccelerometer, (int) (r4 * 1000000.0f));
    }
}
