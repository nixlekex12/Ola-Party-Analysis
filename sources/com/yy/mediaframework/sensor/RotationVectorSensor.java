package com.yy.mediaframework.sensor;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import android.view.WindowManager;
import com.yy.mediaframework.utils.YMFLog;

/* JADX INFO: loaded from: classes9.dex */
public class RotationVectorSensor implements SensorEventListener {
    private static boolean sIsTruncated;
    private float[] mCamModelViewMatrix;
    private Context mContext;
    private int mDeviceRotation;
    private boolean mIsRegistered;
    private boolean mIsSupport;
    private final Object mMatrixLock;
    private float[] mMvpMatrix;
    private float[] mResultMatrix;
    private float[] mTmpMatrix;
    private float[] sTruncatedVector;
    private float[] sUIThreadTmp;

    static {
    }

    public RotationVectorSensor(Context r3) {
        this.mMatrixLock = new Object();
        this.mIsRegistered = false;
        this.mIsSupport = false;
        this.mCamModelViewMatrix = new float[16];
        this.mMvpMatrix = new float[16];
        this.mTmpMatrix = new float[16];
        this.mResultMatrix = new float[16];
        this.sUIThreadTmp = new float[16];
        this.sTruncatedVector = new float[4];
        this.mContext = r3.getApplicationContext();
    }

    private void sensorRotationVector2Matrix(SensorEvent r9, int r10, float[] r11) {
        if (sIsTruncated == false) goto L27;
    L7:
        boolean r0 = sIsTruncated;
        float[] r12 = r9.values;
        if (r0 == false) goto L25;
        System.arraycopy(r12, 0, this.sTruncatedVector, 0, 4);
        SensorManager.getRotationMatrixFromVector(this.sUIThreadTmp, this.sTruncatedVector);
        r12 = this.sTruncatedVector;
    L25:
        if (r10 != 0) goto L12;
    L19:
        SensorManager.getRotationMatrixFromVector(r11, r12);     // Catch: Exception -> L22
    L20:
        Matrix.rotateM(r11, 0, 90.0f, 1.0f, 0.0f, 0.0f);     // Catch: Exception -> L22
        return;
    L12:
        if (r10 == 1) goto L18;
        if (r10 == 2) goto L19;
        if (r10 != 3) goto L20;
        SensorManager.getRotationMatrixFromVector(this.sUIThreadTmp, r12);     // Catch: Exception -> L22
        SensorManager.remapCoordinateSystem(this.sUIThreadTmp, 130, 1, r11);     // Catch: Exception -> L22
        goto L20
    L18:
        SensorManager.getRotationMatrixFromVector(this.sUIThreadTmp, r12);     // Catch: Exception -> L22
        SensorManager.remapCoordinateSystem(this.sUIThreadTmp, 2, 129, r11);     // Catch: Exception -> L22
    L22:
        e = move-exception;
        YMFLog.error(this, "[Util    ]", "getRotationMatrixFromVector exception:" + e.toString());
        return;
    L27:
        SensorManager.getRotationMatrixFromVector(this.sUIThreadTmp, r9.values);     // Catch: Exception -> L6
    L6:
        YMFLog.error(this, "[Util    ]", "maybe SamSung Android 4.3 bug , will truncate vector");
        sIsTruncated = true;
        goto L7
    }

    public float[] getMvpMatrix() {
        Object r0 = this.mMatrixLock;
        monitor-enter(r0);
        System.arraycopy(this.mTmpMatrix, 0, this.mResultMatrix, 0, 16);     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        return this.mResultMatrix;
    L8:
        th = move-exception;
        throw th;
    }

    public boolean isSensorSupport() {
        if (((SensorManager) this.mContext.getSystemService("sensor")).getDefaultSensor(11) == null) goto L5;
        boolean r0 = true;
    L6:
        this.mIsSupport = r0;
        YMFLog.info(this, "[Util    ]", "isSensorSupport:" + this.mIsSupport);
        return this.mIsSupport;
    L5:
        r0 = false;
        goto L6
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor r1, int r2) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent r5) {
        Matrix.setIdentityM(this.mCamModelViewMatrix, 0);
        this.mDeviceRotation = ((WindowManager) this.mContext.getSystemService("window")).getDefaultDisplay().getRotation();
        if (r5.accuracy != 0) goto L5;
        return;
    L5:
        if (r5.sensor.getType() != 11) goto L19;
        sensorRotationVector2Matrix(r5, this.mDeviceRotation, this.mCamModelViewMatrix);
        Object r6 = this.mMatrixLock;
        monitor-enter(r6);
        System.arraycopy(this.mCamModelViewMatrix, 0, this.mTmpMatrix, 0, 16);     // Catch: Throwable -> L12
        monitor-exit(r6);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    }

    public void registerSensor() {
        if (this.mIsRegistered == true) goto L9;
        YMFLog.info(this, "[Util    ]", "registerSensor");
        SensorManager r0 = (SensorManager) this.mContext.getSystemService("sensor");
        Sensor r2 = r0.getDefaultSensor(11);
        if (r2 != null) goto L8;
        YMFLog.error(this, "[Util    ]", " RotationVectorSensor is not support!!!!");
        return;
    L8:
        r0.registerListener(this, r2, 1);
        this.mIsRegistered = true;
        return;
    L9:
        YMFLog.info(this, "[Util    ]", "has registerSensor, not need...");
    }

    public void unregisterSensor() {
        if (this.mIsRegistered == false) goto L5;
        YMFLog.info(this, "[Util    ]", "unregisterSensor");
        ((SensorManager) this.mContext.getSystemService("sensor")).unregisterListener(this);
        this.mIsRegistered = false;
        return;
    L5:
        YMFLog.info(this, "[Util    ]", "has unregisterSensor, not need....");
    }
}
