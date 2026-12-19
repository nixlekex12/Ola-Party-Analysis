package com.yy.mediaframework;

import android.content.Context;
import com.yy.mediaframework.gpuimage.custom.PhonePerformanceLevel;
import com.yy.mediaframework.utils.CPUTool;
import com.yy.mediaframework.utils.YMFLog;
import java.util.HashMap;

/* JADX INFO: loaded from: classes8.dex */
public class YYVideoSDK {
    private static byte[] SYNC_FLAG;
    private static volatile YYVideoSDK instance;
    private static long sDeltaPtsDts;
    private String mAppName;
    private String mAppVersion;
    private Context mApplicationContext;
    private String mDeviceModel;
    private String mDeviceOsVersion;
    public boolean mIsEmulator;
    private boolean mIsEnableMTLibrary;
    private boolean mIsEnableSTLibrary;
    private boolean mIsEnableVenusLibrary;
    private String mLogPath;
    private Constant.MultiLianmaiMode mMultiLianmaiMode;
    private int mNewPtsStrategy;
    private PhonePerformanceLevel mPhonePerformanceLevel;
    private boolean mUseGLClear;
    private boolean mUseMultiLianmai;
    private IVideoLibInfo mVideoLibInfo;
    private IYYVideoLib2YCloud mYYVideoLib2YCloudListener;

    static {
        SYNC_FLAG = new byte[1];
    }

    public YYVideoSDK() {
        this.mAppVersion = "";
        this.mAppName = "";
        this.mDeviceOsVersion = "";
        this.mDeviceModel = "";
        this.mPhonePerformanceLevel = PhonePerformanceLevel.Level_0;
        this.mMultiLianmaiMode = Constant.MultiLianmaiMode.NormalMode;
        boolean r0 = CPUTool.isEmulator();
        this.mIsEmulator = r0;
        if (r0 == false) goto L5;
        YMFLiveAPI.getInstance().setYuvCanvasMode(true);
    L5:
        YMFLog.info(this, "[Api     ]", "mIsEmulator:" + this.mIsEmulator);
    }

    public static YYVideoSDK getInstance() {
        if (instance != null) goto L15;
        byte[] r0 = SYNC_FLAG;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (instance != null) goto L9;
        instance = new YYVideoSDK();     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return instance;
    }

    private void handlePassthroughPtsStrategy(Integer r3) {
        YMFLog.info(this, "[Encoder ]", "handlePassthroughPtsStrategy:" + r3.intValue());
        setPtsStrategy(r3.intValue());
    }

    public boolean enableGLClear() {
        return this.mUseGLClear;
    }

    public void enableMTLibrary(boolean r3) {
        this.mIsEnableMTLibrary = r3;
        YMFLog.info(this, "[Beauty  ]", "enableVenusLibrary:" + r3);
        this.mIsEnableSTLibrary = false;
    }

    public void enableSTLibrary(boolean r3) {
        this.mIsEnableSTLibrary = r3;
        YMFLog.info(this, "[Beauty  ]", "enableSTLibrary:" + r3);
        this.mIsEnableMTLibrary = false;
        this.mIsEnableVenusLibrary = false;
    }

    public void enableVenusLibrary(boolean r3) {
        this.mIsEnableVenusLibrary = r3;
        YMFLog.info(this, "[Beauty  ]", "enableVenusLibrary:" + r3);
        this.mIsEnableMTLibrary = false;
        this.mIsEnableSTLibrary = false;
    }

    public Context getAppContext() {
        return this.mApplicationContext;
    }

    public String getAppName() {
        return this.mAppName;
    }

    public String getAppVersion() {
        return this.mAppVersion;
    }

    public long getDeltaYYPtsMillions() {
        return sDeltaPtsDts;
    }

    public String getDeviceModel() {
        return this.mDeviceModel;
    }

    public String getDeviceOsVersion() {
        return this.mDeviceOsVersion;
    }

    public Constant.MultiLianmaiMode getMultiVideoLianmaiMode() {
        return this.mMultiLianmaiMode;
    }

    public String getPackageName() {
        IVideoLibInfo r0 = this.mVideoLibInfo;
        if (r0 != null) goto L7;
        return "";
    L7:
        return r0.getPackageName();
    }

    public PhonePerformanceLevel getPhonePerformanceLevel() {
        return this.mPhonePerformanceLevel;
    }

    public int getPtsStrategy() {
        YMFLog.info(this, "[Encoder ]", "getPtsStrategy:" + this.mNewPtsStrategy);
        return this.mNewPtsStrategy;
    }

    public long getSubSid() {
        IVideoLibInfo r0 = this.mVideoLibInfo;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.getSubSid();
    }

    public long getTopSid() {
        IVideoLibInfo r0 = this.mVideoLibInfo;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.getTopSid();
    }

    public long getUid() {
        IVideoLibInfo r0 = this.mVideoLibInfo;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.getUid();
    }

    public IYYVideoLib2YCloud getYYVideoLib2YCloudListener() {
        return this.mYYVideoLib2YCloudListener;
    }

    public void initSDK(Context r1, String r2, String r3, String r4, String r5, String r6) {
        this.mApplicationContext = r1.getApplicationContext();
        this.mAppVersion = r2;
        this.mAppName = r3;
        setDeviceOsVersion(r4);
        setDeviceModel(r5);
        this.mLogPath = r6;
        YMFLog.setFilePath(r6);
        if (this.mIsEmulator == false) goto L5;
        YMFLiveAPI.getInstance().setYuvCanvasMode(true);
    L5:
        YMFLog.info(this, "[Api     ]", "initSDK");
        YMFLog.info(this, "[Api     ]", "********************************************************************");
        YMFLog.info(this, "[Api     ]", "YYVideoLib Version  : 200.3.8.4");
        YMFLog.info(this, "[Api     ]", "Application Name    : " + this.mAppName);
        YMFLog.info(this, "[Api     ]", "Device Model        : " + this.mDeviceModel);
        YMFLog.info(this, "[Api     ]", "Android Version     : " + this.mDeviceOsVersion);
        YMFLog.info(this, "[Api     ]", "Flavor              : fullvideo");
        YMFLog.info(this, "[Api     ]", "********************************************************************");
    }

    public boolean isEnableMTLibrary() {
        return this.mIsEnableMTLibrary;
    }

    public boolean isEnableSTLibrary() {
        return this.mIsEnableSTLibrary;
    }

    public boolean isEnableVenusLibrary() {
        return this.mIsEnableVenusLibrary;
    }

    public boolean isMultiVideoLianmaiMode() {
        return this.mUseMultiLianmai;
    }

    public void setAppContext(Context r1) {
        this.mApplicationContext = r1;
    }

    public void setAppVersion(String r1) {
        this.mAppVersion = r1;
    }

    public void setDeltaYYPtsMillions(long r1) {
        sDeltaPtsDts = r1;
    }

    public void setDeviceModel(String r1) {
        this.mDeviceModel = r1;
    }

    public void setDeviceOsVersion(String r1) {
        this.mDeviceOsVersion = r1;
    }

    public void setMultiVideoLianmaiMode(Constant.MultiLianmaiMode r3) {
        YMFLog.info(this, "[Procedur]", "setMultiVideoLianmaiMode:" + r3);
        this.mMultiLianmaiMode = r3;
        if (r3 == Constant.MultiLianmaiMode.NormalMode) goto L5;
        boolean r4 = true;
    L6:
        this.mUseMultiLianmai = r4;
        return;
    L5:
        r4 = false;
        goto L6
    }

    public void setMultiVideoLianmaiMode(boolean r3) {
        YMFLog.info(this, "[Procedur]", "setMultiVideoLianmaiMode:" + r3);
        this.mUseMultiLianmai = r3;
    }

    public void setPassthroughDataDown(int r2, HashMap r3) {
        if (r2 != 1) goto L7;
        handlePassthroughPtsStrategy((Integer) r3.get("DATA_USE_NEW_PTS_STRATEGY"));
        return;
    }

    public void setPhonePerformanceLevel(PhonePerformanceLevel r3) {
        YMFLog.info(this, "[Beauty  ]", "set beauty_level:" + r3);
        this.mPhonePerformanceLevel = r3;
    }

    public void setPtsStrategy(int r3) {
        YMFLog.info(this, "[Encoder ]", "setPtsStrategy:" + r3);
        this.mNewPtsStrategy = r3;
    }

    public void setUseGLClear(boolean r1) {
        this.mUseGLClear = r1;
    }

    public void setVideoInfoListener(IVideoLibInfo r1) {
        this.mVideoLibInfo = r1;
    }

    public void setYYVideoLib2YCloudListener(IYYVideoLib2YCloud r1) {
        this.mYYVideoLib2YCloudListener = r1;
    }
}
