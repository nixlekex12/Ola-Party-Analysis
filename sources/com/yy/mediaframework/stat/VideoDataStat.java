package com.yy.mediaframework.stat;

import android.provider.Settings;
import com.yy.mediaframework.CameraInterface;
import com.yy.mediaframework.GetAnchorStatInfoInterface;
import com.yy.mediaframework.YYVideoSDK;
import com.yy.mediaframework.utils.CPUTool;
import com.yy.mediaframework.utils.InfoUtil;
import com.yy.mediaframework.utils.YMFLog;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes9.dex */
public class VideoDataStat {
    private static LinkedHashMap<String, Object> mAnchorHashMap;
    private static long mCameraCaptureFrameRate;
    private static long mDynamicEncodeFrameRate;
    private static long mEncodeFrameRate;
    private static VideoDataStat mInstance;
    private static AtomicBoolean mIsVideoEncodingOn;
    private static long mLibMgrBitrate;
    private static long mPreviewFrameRate;
    private static String mVideoEncodingState;
    private static String mVideoRenderPtsMaxDiff;
    private static String mVideoRenderPtsMeanDiff;
    private static VideoRenderTimeStamp mVideoRenderTimeStamp;
    private String mARID;
    private String mAppPackage;
    private String mCpuName;
    private final Object mEncodeObject;
    private ArrayList<Long> mEncodeTimeArr;
    private GetAnchorStatInfoInterface.IGetCurrentCameraEncodeStatInfo mIGetCurrentCameraEncodeStatInfo;
    private GetAnchorStatInfoInterface.IGetImageFilterInfo mIGetImageFilterInfo;
    private String mIMEI;
    private String mMAC;
    private final Object mPreprocessObject;
    private ArrayList<Long> mPreprocessTimeArr;
    private final Object mQuitObjet;
    private String mVersionName;
    private int mVideoEncodeId;
    private final Object syncLock;

    private interface AnchorHiidoStatInfoKey {
    }

    public static class VideoRenderTimeStamp {
        public int mFpsCount;
        public long mLastStamp;
        public long mMaxTimeStampDiffPerSecond;
        public long mMeanTimeStampDiffPerSecond;
        public long mStartStamp;
        public List<Integer> mVideoEncodeOnStateList;
        public List<Long> mVideoRenderPtsMaxDiffList;
        public List<Long> mVideoRenderPtsMeanDiffList;

        public VideoRenderTimeStamp() {
            this.mVideoRenderPtsMaxDiffList = new ArrayList();
            this.mVideoRenderPtsMeanDiffList = new ArrayList();
            this.mVideoEncodeOnStateList = new ArrayList();
            this.mStartStamp = 0;
            this.mLastStamp = 0;
            this.mFpsCount = 0;
            this.mMeanTimeStampDiffPerSecond = 0;
            this.mMaxTimeStampDiffPerSecond = 0;
        }
    }

    static {
        mAnchorHashMap = new LinkedHashMap();
        mVideoRenderPtsMeanDiff = null;
        mVideoRenderPtsMaxDiff = null;
        mVideoEncodingState = null;
        mVideoRenderTimeStamp = new VideoRenderTimeStamp();
        mIsVideoEncodingOn = new AtomicBoolean(true);
        mCameraCaptureFrameRate = 0;
        mPreviewFrameRate = 0;
        mEncodeFrameRate = 0;
        mDynamicEncodeFrameRate = 0;
        mLibMgrBitrate = 0;
    }

    public VideoDataStat() {
        this.mIMEI = "";
        this.mMAC = "";
        this.mARID = "";
        this.mAppPackage = "";
        this.mVersionName = "";
        this.mCpuName = "";
        this.mEncodeTimeArr = new ArrayList();
        this.mPreprocessTimeArr = new ArrayList();
        this.mQuitObjet = new Object();
        this.mEncodeObject = new Object();
        this.mPreprocessObject = new Object();
        this.syncLock = new Object();
        initInfo();
    }

    private int convertToInt(boolean r2) {
        if (r2 == true) goto L7;
        return 0;
    L7:
        return 1;
    }

    private void getFluencyToStat(long r2) {
        int r3 = VideoDataStatUtil.getFluency(r2);
        if (r3 != (-1)) goto L5;
        return;
    L5:
        mAnchorHashMap.put("dr38", Integer.valueOf(r3));
    }

    public static VideoDataStat getInstance() {
        if (mInstance != null) goto L6;
        mInstance = new VideoDataStat();
    L6:
        return mInstance;
    }

    private long getPreprocessTimeArrToStat() {
        Object r0 = this.mPreprocessObject;
        monitor-enter(r0);
        long r2 = 0;
        if (this.mPreprocessTimeArr.size() == 0) goto L11;
        Iterator<Long> r1 = this.mPreprocessTimeArr.iterator();     // Catch: Throwable -> L13
    L8:
        if (r1.hasNext() == false) goto L10;
        r2 = r2 + r1.next().longValue();     // Catch: Throwable -> L13
        goto L8
    L10:
        r2 = r2 / ((long) this.mPreprocessTimeArr.size());     // Catch: Throwable -> L13
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L13
        return r2;
    L13:
        th = move-exception;
        throw th;
    }

    private int getSystemBrightness() {
        return Settings.System.getInt(YYVideoSDK.getInstance().getAppContext().getContentResolver(), "screen_brightness");
    L4:
        e = move-exception;
        e.printStackTrace();
        return 0;
    }

    private long getTimeAVGToStat() {
        Object r0 = this.mEncodeObject;
        monitor-enter(r0);
        long r2 = 0;
        if (this.mEncodeTimeArr.size() == 0) goto L11;
        Iterator<Long> r1 = this.mEncodeTimeArr.iterator();     // Catch: Throwable -> L13
    L8:
        if (r1.hasNext() == false) goto L10;
        r2 = r2 + r1.next().longValue();     // Catch: Throwable -> L13
        goto L8
    L10:
        r2 = r2 / ((long) this.mEncodeTimeArr.size());     // Catch: Throwable -> L13
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L13
        return r2;
    L13:
        th = move-exception;
        throw th;
    }

    private void initInfo() {
        this.mIMEI = "";
        this.mMAC = InfoUtil.getMacAddr();
        this.mARID = InfoUtil.getAndroidId();
        this.mAppPackage = InfoUtil.getAppPackage();
        this.mVersionName = InfoUtil.getVersionName();
        this.mCpuName = CPUTool.getCpuInfo();
    }

    public void clear() {
        Object r0 = this.mEncodeObject;
        monitor-enter(r0);
        ArrayList<Long> r1 = this.mEncodeTimeArr;     // Catch: Throwable -> L18
        if (r1 == null) goto L7;
        r1.clear();     // Catch: Throwable -> L18
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L18
        Object r2 = this.mPreprocessObject;
        monitor-enter(r2);
        ArrayList<Long> r3 = this.mPreprocessTimeArr;     // Catch: Throwable -> L15
        if (r3 == null) goto L13;
        r3.clear();     // Catch: Throwable -> L15
    L13:
        monitor-exit(r2);     // Catch: Throwable -> L15
        return;
    L15:
        th = move-exception;
        throw th;
    L18:
        th = move-exception;
        throw th;
    }

    public void clearVideoRenderPtsStatistics() {
        if (mVideoRenderTimeStamp == null) goto L12;
        updateVideoRenderPtsDiff();
        Object r0 = this.syncLock;
        monitor-enter(r0);
        mVideoRenderTimeStamp.mVideoRenderPtsMaxDiffList.clear();     // Catch: Throwable -> L9
        mVideoRenderTimeStamp.mVideoRenderPtsMeanDiffList.clear();     // Catch: Throwable -> L9
        mVideoRenderTimeStamp.mVideoEncodeOnStateList.clear();     // Catch: Throwable -> L9
        VideoRenderTimeStamp r1 = mVideoRenderTimeStamp;     // Catch: Throwable -> L9
        r1.mFpsCount = 0;     // Catch: Throwable -> L9
        r1.mLastStamp = 0;     // Catch: Throwable -> L9
        r1.mStartStamp = 0;     // Catch: Throwable -> L9
        r1.mMeanTimeStampDiffPerSecond = 0;     // Catch: Throwable -> L9
        r1.mMaxTimeStampDiffPerSecond = 0;     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public String getAnchorVideoData(long r3) {
        mAnchorHashMap.put("dr5", Integer.valueOf(CameraInterface.getInstance().getDesiredFps()));
        mAnchorHashMap.put("dr6", toURLEncoded(this.mCpuName));
        mAnchorHashMap.put("dr43", Integer.valueOf(CPUTool.getMaxCpuFreq()));
        mAnchorHashMap.put("dr44", Integer.valueOf(CPUTool.getMinCpuFreq()));
        mAnchorHashMap.put("dr7", Integer.valueOf(CPUTool.getCurCpuFreq()));
        mAnchorHashMap.put("dr10", toURLEncoded(VideoDataStatUtil.getAndroidInfo()));
        Object r4 = this.mQuitObjet;
        monitor-enter(r4);
        GetAnchorStatInfoInterface.IGetCurrentCameraEncodeStatInfo r5 = this.mIGetCurrentCameraEncodeStatInfo;     // Catch: Throwable -> L31
        if (r5 == null) goto L7;
        mAnchorHashMap.put("dr13", Integer.valueOf(r5.onGetAnchorCurrentFrameRate()));     // Catch: Throwable -> L31
        mAnchorHashMap.put("dr15", Integer.valueOf(this.mIGetCurrentCameraEncodeStatInfo.onGetAnchorCurrentBitRate()));     // Catch: Throwable -> L31
        mAnchorHashMap.put("dr14", this.mIGetCurrentCameraEncodeStatInfo.onGetAnchorCurrentDIPRate());     // Catch: Throwable -> L31
    L7:
        monitor-exit(r4);     // Catch: Throwable -> L31
        mAnchorHashMap.put("dr26", this.mIMEI);
        mAnchorHashMap.put("dr30", this.mARID);
        mAnchorHashMap.put("dr27", this.mMAC);
        mAnchorHashMap.put("dr28", this.mVersionName);
        mAnchorHashMap.put("dr29", toURLEncoded(this.mAppPackage));
        int r0 = 0;
        mAnchorHashMap.put("dr17", 0);
        mAnchorHashMap.put("dr18", Integer.valueOf(CameraInterface.getInstance().getOrginalCameraFacing()));
        if (CameraInterface.getInstance().getDisplayRotation() == 0) goto L11;
        r0 = 1;
    L11:
        mAnchorHashMap.put("dr19", Integer.valueOf(r0));
        Object r6 = this.mQuitObjet;
        monitor-enter(r6);
        GetAnchorStatInfoInterface.IGetImageFilterInfo r7 = this.mIGetImageFilterInfo;     // Catch: Throwable -> L28
        if (r7 == null) goto L16;
        mAnchorHashMap.put("dr20", Integer.valueOf(convertToInt(r7.onGetHasBeauty())));     // Catch: Throwable -> L28
        mAnchorHashMap.put("dr21", Float.valueOf(this.mIGetImageFilterInfo.onGetBeautyLevel()));     // Catch: Throwable -> L28
        mAnchorHashMap.put("dr22", Integer.valueOf(convertToInt(this.mIGetImageFilterInfo.onGetHasFaceLift())));     // Catch: Throwable -> L28
        mAnchorHashMap.put("dr23", Float.valueOf(this.mIGetImageFilterInfo.onGetFaceLiftLevel()));     // Catch: Throwable -> L28
        mAnchorHashMap.put("dr24", Integer.valueOf(convertToInt(this.mIGetImageFilterInfo.onGetHasSticker())));     // Catch: Throwable -> L28
        mAnchorHashMap.put("dr25", Integer.valueOf(convertToInt(this.mIGetImageFilterInfo.onGetHasDynamicSticker())));     // Catch: Throwable -> L28
    L16:
        monitor-exit(r6);     // Catch: Throwable -> L28
        getFluencyToStat(1001);
        mAnchorHashMap.put("dr33", YYVideoSDK.getInstance().getPhonePerformanceLevel());
        mAnchorHashMap.put("dr34", Long.valueOf(getTimeAVGToStat()));
        mAnchorHashMap.put("dr36", Long.valueOf(getPreprocessTimeArrToStat()));
        clear();
        String r8 = mVideoRenderPtsMaxDiff;
        if (r8 == null) goto L20;
        mAnchorHashMap.put("dr47", r8);
        mVideoRenderPtsMaxDiff = null;
    L20:
        String r9 = mVideoRenderPtsMeanDiff;
        if (r9 == null) goto L23;
        mAnchorHashMap.put("dr46", r9);
        mVideoRenderPtsMeanDiff = null;
    L23:
        String r10 = mVideoEncodingState;
        if (r10 == null) goto L26;
        mAnchorHashMap.put("dr45", r10);
        mVideoEncodingState = null;
    L26:
        mAnchorHashMap.put("dr40", Integer.valueOf(getSystemBrightness()));
        mAnchorHashMap.put("it", VideoDataStatUtil.getCaptureType());
        mAnchorHashMap.put("dr51", Long.valueOf(mCameraCaptureFrameRate));
        mAnchorHashMap.put("dr52", Long.valueOf(mPreviewFrameRate));
        mAnchorHashMap.put("dr53", Long.valueOf(mEncodeFrameRate));
        mAnchorHashMap.put("dr54", VideoDataStatUtil.getBeautyTime());
        mAnchorHashMap.put("dr55", VideoDataStatUtil.getMaxBeautyTime());
        String r11 = VideoDataStatUtil.getParamsOrderByKey(mAnchorHashMap);
        YMFLog.info(this, "[Procedur]", "upload hiido data:" + r11);
        mAnchorHashMap.remove("dr8");
        return r11;
    L28:
        th = move-exception;
        throw th;
    L31:
        th = move-exception;
        throw th;
    }

    public int getDynamicEncodeFrameRate() {
        return (int) mDynamicEncodeFrameRate;
    }

    public int getPreviewFrameRate() {
        return (int) mPreviewFrameRate;
    }

    public int getVideoEncodeId() {
        return this.mVideoEncodeId;
    }

    public int getVideoEncodingFlag() {
        return mIsVideoEncodingOn.get() ? 1 : 0;
    }

    public void putPreprocessTimeArrToStat(long r3) {
        Object r0 = this.mPreprocessObject;
        monitor-enter(r0);
        this.mPreprocessTimeArr.add(Long.valueOf(r3));     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void putPreprocessTimeMaxToStat(long r2) {
        mAnchorHashMap.put("dr37", Long.valueOf(r2));
    }

    public void putSettingBitRate(int r3) {
        mAnchorHashMap.put("dr16", Integer.valueOf(r3));
    }

    public void putSettingDPI(String r3) {
        mAnchorHashMap.put("dr11", r3);
    }

    public void putSettingFrameRate(int r3) {
        mAnchorHashMap.put("dr12", Integer.valueOf(r3));
    }

    public void putTimeAVGToStat(long r3) {
        Object r0 = this.mEncodeObject;
        monitor-enter(r0);
        this.mEncodeTimeArr.add(Long.valueOf(r3));     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void putTimeMAXToStat(long r2) {
        mAnchorHashMap.put("dr35", Long.valueOf(r2));
    }

    public void putVideoEncodeIdToStat(int r3) {
        this.mVideoEncodeId = r3;
        mAnchorHashMap.put("dr1", Integer.valueOf(r3));
    }

    public void putVideoPsnr(double r5) {
        if (mAnchorHashMap.get("dr8") != null) goto L5;
        String r0 = "";
    L6:
        String r6 = r0 + String.format("%.2f", new Object[]{Double.valueOf(r5)});
        mAnchorHashMap.put("dr8", r6);
        YMFLog.info(this, "[Encoder ]", "putVideoPsnr:" + r6);
        return;
    L5:
        r0 = ((String) mAnchorHashMap.get("dr8")) + ",";
        goto L6
    }

    public void putVideoRenderPtsStatistics(long r17, boolean r19) {
        if (mVideoRenderTimeStamp == null) goto L36;
        Object r4 = this.syncLock;
        monitor-enter(r4);
        VideoRenderTimeStamp r0 = mVideoRenderTimeStamp;     // Catch: Throwable -> L33
        long r5 = r0.mStartStamp;     // Catch: Throwable -> L33
        if (r5 == 0) goto L30;
        long r10 = r0.mLastStamp;     // Catch: Throwable -> L33
        if (r10 == 0) goto L30;
        long r11 = r17 - r10;     // Catch: Throwable -> L33
        if (r11 < r0.mMaxTimeStampDiffPerSecond) goto L14;
        r0.mMaxTimeStampDiffPerSecond = r11;     // Catch: Throwable -> L33
    L14:
        long r12 = r0.mMeanTimeStampDiffPerSecond + r11;     // Catch: Throwable -> L33
        r0.mMeanTimeStampDiffPerSecond = r12;     // Catch: Throwable -> L33
        r0.mLastStamp = r17;     // Catch: Throwable -> L33
        int r13 = r0.mFpsCount + 1;     // Catch: Throwable -> L33
        r0.mFpsCount = r13;     // Catch: Throwable -> L33
        if ((r17 - r5) <= 1000) goto L18;
        if (r13 == 0) goto L18;
        long r14 = r12 / ((long) r13);     // Catch: Throwable -> L33
        r0.mMeanTimeStampDiffPerSecond = r14;     // Catch: Throwable -> L33
        r0.mVideoRenderPtsMeanDiffList.add(Long.valueOf(r14));     // Catch: Throwable -> L33
        VideoRenderTimeStamp r1 = mVideoRenderTimeStamp;     // Catch: Throwable -> L33
        r1.mVideoRenderPtsMaxDiffList.add(Long.valueOf(r1.mMaxTimeStampDiffPerSecond));     // Catch: Throwable -> L33
        mVideoRenderTimeStamp.mVideoEncodeOnStateList.add(Integer.valueOf(getVideoEncodingFlag()));     // Catch: Throwable -> L33
        VideoRenderTimeStamp r2 = mVideoRenderTimeStamp;     // Catch: Throwable -> L33
        r2.mStartStamp = r17;     // Catch: Throwable -> L33
        r2.mFpsCount = 0;     // Catch: Throwable -> L33
        r2.mMeanTimeStampDiffPerSecond = 0;     // Catch: Throwable -> L33
        r2.mMaxTimeStampDiffPerSecond = 0;     // Catch: Throwable -> L33
    L18:
        monitor-exit(r4);     // Catch: Throwable -> L33
        if (mVideoRenderTimeStamp.mVideoRenderPtsMaxDiffList.size() > 19) goto L22;
        if (r19 == true) goto L22;
        return;
    L22:
        updateVideoRenderPtsDiff();
        Object r3 = this.syncLock;
        monitor-enter(r3);
        mVideoRenderTimeStamp.mVideoRenderPtsMaxDiffList.clear();     // Catch: Throwable -> L27
        mVideoRenderTimeStamp.mVideoRenderPtsMeanDiffList.clear();     // Catch: Throwable -> L27
        mVideoRenderTimeStamp.mVideoEncodeOnStateList.clear();     // Catch: Throwable -> L27
        monitor-exit(r3);     // Catch: Throwable -> L27
        VideoRenderTimeStamp r6 = mVideoRenderTimeStamp;
        r6.mFpsCount = 0;
        r6.mLastStamp = 0;
        r6.mStartStamp = 0;
        r6.mMeanTimeStampDiffPerSecond = 0;
        r6.mMaxTimeStampDiffPerSecond = 0;
        return;
    L27:
        th = move-exception;
        throw th;
    L30:
        r0.mFpsCount = 0;     // Catch: Throwable -> L33
        r0.mLastStamp = r17;     // Catch: Throwable -> L33
        r0.mStartStamp = r17;     // Catch: Throwable -> L33
        r0.mMeanTimeStampDiffPerSecond = 0;     // Catch: Throwable -> L33
        r0.mMaxTimeStampDiffPerSecond = 0;     // Catch: Throwable -> L33
        monitor-exit(r4);     // Catch: Throwable -> L33
        return;
    L33:
        th = move-exception;
        throw th;
    }

    public void setCameraCaptureFrameRate(long r1) {
        mCameraCaptureFrameRate = r1;
    }

    public void setDynamicEncodeFrameRate(long r1) {
        mDynamicEncodeFrameRate = r1;
    }

    public void setEncodeFrameRate(long r1) {
        mEncodeFrameRate = r1;
    }

    public void setIGetCurrentCameraStatInfo(GetAnchorStatInfoInterface.IGetCurrentCameraEncodeStatInfo r2) {
        Object r0 = this.mQuitObjet;
        monitor-enter(r0);
        this.mIGetCurrentCameraEncodeStatInfo = r2;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void setIGetImageFilterInfo(GetAnchorStatInfoInterface.IGetImageFilterInfo r2) {
        Object r0 = this.mQuitObjet;
        monitor-enter(r0);
        this.mIGetImageFilterInfo = r2;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void setPreviewFrameRate(long r1) {
        mPreviewFrameRate = r1;
    }

    public void setVideoEncodingState(boolean r3) {
        YMFLog.warn(this, "[Encoder ]", "upload hiido set VideoLiveFlag:" + r3);
        mIsVideoEncodingOn.set(r3);
        if (r3 == true) goto L6;
        mVideoRenderTimeStamp.mVideoEncodeOnStateList.add(0);
        return;
    }

    public String toURLEncoded(String r4) {
        if (r4 != null) goto L5;
    L11:
        return "";
    L5:
        if (r4.equals("") == true) goto L11;
        return URLEncoder.encode(new String(r4.getBytes(), "UTF-8"), "UTF-8");
    L9:
        e = move-exception;
        YMFLog.error(this, "[Encoder ]", "toURLEncoded exception:" + e.toString());
        goto L11
    }

    public void updateVideoRenderPtsDiff() {
        if (mVideoRenderTimeStamp == null) goto L28;
        StringBuilder r0 = new StringBuilder();
        StringBuilder r1 = new StringBuilder();
        Object r2 = this.syncLock;
        monitor-enter(r2);
        Iterator<Long> r3 = mVideoRenderTimeStamp.mVideoRenderPtsMeanDiffList.iterator();     // Catch: Throwable -> L25
    L8:
        if (r3.hasNext() == false) goto L12;
        Long r4 = r3.next();     // Catch: Throwable -> L25
        if (r4.longValue() == 0) goto L8;
        r0.append(r4);     // Catch: Throwable -> L25
        r0.append("-");     // Catch: Throwable -> L25
        goto L8
    L12:
        Iterator<Long> r5 = mVideoRenderTimeStamp.mVideoRenderPtsMaxDiffList.iterator();     // Catch: Throwable -> L25
    L14:
        if (r5.hasNext() == false) goto L19;
        Long r6 = r5.next();     // Catch: Throwable -> L25
        if (r6.longValue() == 0) goto L14;
        r1.append(r6);     // Catch: Throwable -> L25
        r1.append("-");     // Catch: Throwable -> L25
        goto L14
    L19:
        if (mVideoRenderTimeStamp.mVideoEncodeOnStateList.contains(0) == false) goto L22;
        String r7 = String.valueOf(0);     // Catch: Throwable -> L25
    L21:
        mVideoEncodingState = r7;     // Catch: Throwable -> L25
        monitor-exit(r2);     // Catch: Throwable -> L25
        mVideoRenderPtsMeanDiff = r0.toString();
        mVideoRenderPtsMaxDiff = r1.toString();
        return;
    L22:
        r7 = String.valueOf(1);     // Catch: Throwable -> L25
    L25:
        th = move-exception;
        throw th;
    }
}
