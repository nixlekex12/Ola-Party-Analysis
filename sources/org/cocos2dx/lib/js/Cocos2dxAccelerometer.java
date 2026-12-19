package org.cocos2dx.lib.js;

import android.app.Activity;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;

/* JADX INFO: loaded from: classes12.dex */
public class Cocos2dxAccelerometer implements SensorEventListener {
    private Sensor mAcceleration;
    private Sensor mAccelerationIncludingGravity;
    private DeviceMotionEvent mDeviceMotionEvent;
    private Sensor mGyroscope;
    private int mSamplingPeriodUs;
    private SensorManager mSensorManager;

    public class Acceleration {
        public final /* synthetic */ Cocos2dxAccelerometer this$0;
        public float x;
        public float y;
        public float z;

        public Acceleration(Cocos2dxAccelerometer r1) {
            this.this$0 = r1;
            this.x = 0.0f;
            this.y = 0.0f;
            this.z = 0.0f;
        }
    }

    public class DeviceMotionEvent {
        public Acceleration acceleration;
        public Acceleration accelerationIncludingGravity;
        public RotationRate rotationRate;
        public final /* synthetic */ Cocos2dxAccelerometer this$0;

        public DeviceMotionEvent(Cocos2dxAccelerometer r2) {
            this.this$0 = r2;
            this.acceleration = new Acceleration(r2);
            this.accelerationIncludingGravity = new Acceleration(r2);
            this.rotationRate = new RotationRate(r2);
        }
    }

    public class RotationRate {
        public float alpha;
        public float beta;
        public float gamma;
        public final /* synthetic */ Cocos2dxAccelerometer this$0;

        public RotationRate(Cocos2dxAccelerometer r1) {
            this.this$0 = r1;
            this.alpha = 0.0f;
            this.beta = 0.0f;
            this.gamma = 0.0f;
        }
    }

    public Cocos2dxAccelerometer() {
        this.mSamplingPeriodUs = 1;
        this.mDeviceMotionEvent = new DeviceMotionEvent(this);
    }

    private void lazyInit(int r2) {
        Activity r3 = Cocos2dxHelper.getActivity(r2);
        if (r3 != null) goto L6;
        return;
    L6:
        if (this.mSensorManager != null) goto L8;
        this.mSensorManager = (SensorManager) r3.getSystemService("sensor");
    L8:
        SensorManager r4 = this.mSensorManager;
        if (r4 != null) goto L11;
        return;
    L11:
        if (this.mAcceleration != null) goto L14;
        this.mAcceleration = r4.getDefaultSensor(1);
    L14:
        if (this.mAccelerationIncludingGravity != null) goto L17;
        this.mAccelerationIncludingGravity = this.mSensorManager.getDefaultSensor(10);
    L17:
        if (this.mGyroscope != null) goto L21;
        this.mGyroscope = this.mSensorManager.getDefaultSensor(4);
        return;
    }

    public void disable(int r1) {
        SensorManager r2 = this.mSensorManager;
        if (r2 == null) goto L6;
        r2.unregisterListener(this);
        return;
    }

    public void enable(int r3) {
        lazyInit(r3);
        disable(r3);
        SensorManager r4 = this.mSensorManager;
        if (r4 == null) goto L14;
        Sensor r0 = this.mAcceleration;
        if (r0 == null) goto L7;
        r4.registerListener(this, r0, this.mSamplingPeriodUs);
    L7:
        Sensor r5 = this.mAccelerationIncludingGravity;
        if (r5 == null) goto L10;
        this.mSensorManager.registerListener(this, r5, this.mSamplingPeriodUs);
    L10:
        Sensor r6 = this.mGyroscope;
        if (r6 == null) goto L15;
        this.mSensorManager.registerListener(this, r6, this.mSamplingPeriodUs);
        return;
    L15:
        return;
    }

    public DeviceMotionEvent getDeviceMotionEvent() {
        return this.mDeviceMotionEvent;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor r1, int r2) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent r7) {
        int r0 = r7.sensor.getType();
        if (r0 != 1) goto L7;
        Acceleration r1 = this.mDeviceMotionEvent.accelerationIncludingGravity;
        float[] r8 = r7.values;
        r1.x = r8[0];
        r1.y = r8[1];
        float r9 = r8[2];
    L5:
        r1.z = r9;
        return;
    L7:
        if (r0 != 10) goto L10;
        r1 = this.mDeviceMotionEvent.acceleration;
        float[] r10 = r7.values;
        r1.x = r10[0];
        r1.y = r10[1];
        r9 = r10[2];
        goto L5
    L10:
        if (r0 != 4) goto L14;
        this.mDeviceMotionEvent.rotationRate.alpha = (float) Math.toDegrees(r7.values[0]);
        this.mDeviceMotionEvent.rotationRate.beta = (float) Math.toDegrees(r7.values[1]);
        this.mDeviceMotionEvent.rotationRate.gamma = (float) Math.toDegrees(r7.values[2]);
        return;
    }

    public void setInterval(int r2, float r3) {
        this.mSamplingPeriodUs = (int) (r3 * 1000000.0f);
        disable(r2);
        enable(r2);
    }
}
