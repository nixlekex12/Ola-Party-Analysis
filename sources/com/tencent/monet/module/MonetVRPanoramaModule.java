package com.tencent.monet.module;

import android.annotation.SuppressLint;
import android.content.Context;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import com.tencent.monet.api.module.singleinput.IMonetVRPanoramaModule;
import com.tencent.monet.e.a.b;
import com.tencent.monet.e.e;
import com.tencent.monet.module.operator.common.MonetOperator;
import com.tencent.monet.module.operator.common.MonetOperatorData;
import com.tencent.monet.module.operator.vr.MonetVRBarrelDistortionOperator;
import com.tencent.monet.module.operator.vr.MonetVRSphereOperator;
import com.tencent.monet.process.common.MonetCommonParams;
import com.tencent.monet.process.core.MonetProcessParams;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
@MonetModuleInner.ModuleAnnotation("MonetVRPanoramaModule")
public class MonetVRPanoramaModule extends MonetModuleInner implements IMonetVRPanoramaModule {
    private static final MonetOperatorData INPUT_DATA = null;
    private float mAngleX;
    private float mAngleY;
    private Context mAppContext;
    private com.tencent.monet.e.a.b.C0618a mBDCameraMatrix;
    private float[] mBDModelPosition;
    private com.tencent.monet.e.a.b mBarrelDistortionCamera;
    private MonetVRBarrelDistortionOperator mBarrelDistortionOperator;
    private float mDeltaY;
    private float mInitAziDiff;
    private float mInitAziSum;
    private float mInitAzimuth;
    private int mSampleTimes;
    private b mSensor;
    private float[] mSensorMatrix;
    private com.tencent.monet.e.a.b.C0618a mSphereCameraMatrix;
    private float[] mSphereModelPosition;
    private MonetVRSphereOperator mSphereOperator;
    private com.tencent.monet.e.a.b mSphereVRCamera;
    private int mVRType;

    static {
        INPUT_DATA = new MonetOperatorData("vr_panorama_input", 6408);
    }

    public MonetVRPanoramaModule() {
        super("MonetVRPanorama", INPUT_DATA);
        this.mSphereOperator = new MonetVRSphereOperator();
        this.mBarrelDistortionOperator = new MonetVRBarrelDistortionOperator();
        this.mSphereVRCamera = new com.tencent.monet.e.a.b();
        this.mBarrelDistortionCamera = new com.tencent.monet.e.a.b();
        this.mBDCameraMatrix = null;
        this.mSphereCameraMatrix = null;
        this.mBDModelPosition = new float[16];
        this.mSensorMatrix = new float[16];
        this.mSphereModelPosition = new float[16];
        this.mAppContext = null;
        this.mSensor = null;
        this.mVRType = 1;
        this.mSampleTimes = 0;
        this.mInitAzimuth = 0.0f;
        this.mInitAziSum = 0.0f;
        this.mInitAziDiff = 0.0f;
        this.mAngleX = 0.0f;
        this.mAngleY = 0.0f;
        this.mDeltaY = 0.0f;
        setUpOps();
        getApplicationContext();
        initSensor();
    }

    private /* synthetic */ void a(int r1, long r2, float[] r4) {
        int r3 = ((WindowManager) this.mAppContext.getSystemService("window")).getDefaultDisplay().getRotation();
        monitor-enter(this);
        e.a(r4, r3, this.mSensorMatrix);     // Catch: Throwable -> L7
        measureDeviceOrientation(this.mSensorMatrix);     // Catch: Throwable -> L7
        monitor-exit(this);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static /* synthetic */ void a(MonetVRPanoramaModule r0, int r1, long r2, float[] r4) {
        r0.a(r1, r2, r4);
    }

    private void calcBDCameraMatrix() {
        this.mBarrelDistortionCamera.c(2);
        Matrix.setIdentityM(this.mBDModelPosition, 0);
        this.mBDCameraMatrix = this.mBarrelDistortionCamera.b(this.mBDModelPosition);
    }

    private synchronized void calcSphereCameraMatrix() {
        monitor-enter(this);
        updateSurfaceSize();     // Catch: Throwable -> L6
        this.mSphereVRCamera.g(this.mSensorMatrix);     // Catch: Throwable -> L6
        this.mSphereVRCamera.d(2, this.mAngleX);     // Catch: Throwable -> L6
        this.mSphereVRCamera.d(1, this.mAngleY);     // Catch: Throwable -> L6
        Matrix.setIdentityM(this.mSphereModelPosition, 0);     // Catch: Throwable -> L6
        Matrix.rotateM(this.mSphereModelPosition, 0, this.mInitAziDiff, 0.0f, 0.0f, 1.0f);     // Catch: Throwable -> L6
        this.mSphereCameraMatrix = this.mSphereVRCamera.b(this.mSphereModelPosition);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @SuppressLint({"PrivateApi"})
    private void getApplicationContext() {
        this.mAppContext = MonetCommonParams.getApplicationContext();
    }

    private ArrayList<MonetProcessParams> getVRParamsList() {
        ArrayList<MonetProcessParams> r0 = new ArrayList();
        if (this.mVRType != 2) goto L5;
        int r1 = 1;
    L6:
        r0.add(createMonetParam(this.mBarrelDistortionOperator, "enable_barrel_distortion", Integer.toString(r1)));
        r0.add(createMonetParam(this.mSphereOperator, "sphere_vr_width", this.mModuleCommonParams.get("surface_width")));
        r0.add(createMonetParam(this.mSphereOperator, "sphere_vr_height", this.mModuleCommonParams.get("surface_height")));
        r0.add(createMonetParam(this.mBarrelDistortionOperator, "barrel_distortion_width", this.mModuleCommonParams.get("surface_width")));
        r0.add(createMonetParam(this.mBarrelDistortionOperator, "barrel_distortion_height", this.mModuleCommonParams.get("surface_height")));
        r0.add(createMonetParam(this.mSphereOperator, "sphere_vr_mvp_matrix", Arrays.toString(this.mSphereCameraMatrix.b)));
        r0.add(createMonetParam(this.mBarrelDistortionOperator, "barrel_distortion_mvp_matrix", Arrays.toString(this.mBDCameraMatrix.b)));
        return r0;
    L5:
        r1 = 0;
        goto L6
    }

    private void initSensor() {
        this.mSensor = new b(this.mAppContext, null);
        Matrix.setIdentityM(this.mSensorMatrix, 0);
        this.mSensor.b(new a(this));
        this.mSensor.a();     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        com.tencent.monet.e.b.c("MonetVRPanoramaModule", "sensor start failed " + e.toString());
    }

    private void measureDeviceOrientation(float[] r5) {
        if (this.mSampleTimes < 3) goto L5;
        return;
    L5:
        float[] r0 = {r2, 0.0f, 0.0f};
        SensorManager.getOrientation(r5, r0);
        float r2 = (float) Math.toDegrees(r0[0]);
        float r6 = this.mInitAziSum + r2;
        this.mInitAziSum = r6;
        int r1 = this.mSampleTimes + 1;
        this.mSampleTimes = r1;
        if (r1 != 3) goto L9;
        float r7 = r6 / r1;
        this.mInitAzimuth = r7;
        this.mInitAziDiff = (-90.0f) - r7;
        com.tencent.monet.e.b.f("MonetVRPanoramaModule", "device init azimuth: " + this.mInitAzimuth + ", with diff: " + this.mInitAziDiff);
        return;
    }

    private void setUpOps() {
        this.mSphereOperator.addInput(INPUT_DATA);
        this.mBarrelDistortionOperator.addInput(this.mSphereOperator.getOutput().get(0));
    }

    private void updateSurfaceSize() {
        int r0 = Integer.parseInt(this.mModuleCommonParams.get("surface_width"));
        int r1 = Integer.parseInt(this.mModuleCommonParams.get("surface_height"));
        this.mSphereVRCamera.e(r0, r1);
    }

    @Override // com.tencent.monet.module.MonetModuleInner
    @NonNull
    protected ArrayList<MonetOperator> build() {
        ArrayList<MonetOperator> r0 = new ArrayList();
        r0.add(this.mSphereOperator);     // Catch: Exception -> L5
        r0.add(this.mBarrelDistortionOperator);     // Catch: Exception -> L5
    L7:
        return r0;
    L5:
        e = move-exception;
        com.tencent.monet.e.b.c("MonetVRPanoramaModule", "build protocol, ex=" + e.toString());
        goto L7
    }

    MonetProcessParams createMonetParam(@NonNull MonetOperator r2, String r3, String r4) {
        return new MonetProcessParams(r2.getOpIdentifier(), r3, r4);
    }

    @Override // com.tencent.monet.api.module.singleinput.IMonetVRPanoramaModule
    public void doRotate(float r2, float r3, float r4) {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (Math.abs(r2) <= 0.03f) goto L7;
        this.mAngleX -= r2;     // Catch: Throwable -> L11
    L7:
        if (Math.abs(r3) <= 0.03f) goto L9;
        this.mAngleY += r3;     // Catch: Throwable -> L11
    L9:
        monitor-exit(this);     // Catch: Throwable -> L11
    }

    @Override // com.tencent.monet.module.MonetModuleInner
    public ArrayList<MonetProcessParams> getModuleProcessParams() {
        calcSphereCameraMatrix();
        calcBDCameraMatrix();
        return getVRParamsList();
    }

    @Override // com.tencent.monet.api.module.IMonetModule
    public String getModuleType() {
        return "MonetVRPanoramaModule";
    }

    @Override // com.tencent.monet.module.MonetModuleInner
    public void moduleWillRemove() {
        com.tencent.monet.e.b.f("MonetVRPanoramaModule", "module will remove, stop sensor");
        this.mSensor.c();
    }

    @Override // com.tencent.monet.module.MonetModuleInner
    public void setCommonParameters(@NonNull String r2, String r3) {
        if (r2.equals("surface_width") == false) goto L5;
    L6:
        this.mModuleCommonParams.put(r2, r3);
        return;
    L5:
        if (r2.equals("surface_height") == true) goto L6;
    }

    @Override // com.tencent.monet.api.module.singleinput.IMonetVRPanoramaModule
    public synchronized void setVRType(int r1) {
        monitor-enter(this);
        this.mVRType = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
