package com.yy.mediaframework.stat;

import com.yy.mediaframework.utils.VideoStatisticTool;
import com.yy.mediaframework.utils.YMFLog;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes9.dex */
public class YMFLiveStatisticManager {
    private static final byte[] SYNC_FLAG = null;
    private static volatile YMFLiveStatisticManager mInstance;
    private VideoStatisticTool mCaptureDataStatistic;
    private long mDesiredEncodeBitrate;
    private HashMap<Integer, VideoStatisticTool> mEncodeDiffStatistic;
    private HashMap<Integer, HashMap<Long, Long>> mEncodeLatency;
    private HashMap<Integer, VideoStatisticTool> mEncodeLatencyStatistic;
    private long mLastCalcCap2EncodeTime;
    private long mLastCalcEncodeTime;
    private long mLastCalcPreProcessTime;
    private long mLastCameraCaptureTime;
    private long mLastPrintTime;
    private long mLastPts;
    private int mMaxDeltaPts;
    private VideoStatisticTool mPreProcessStatistic;
    private HashMap<Integer, VideoStatisticTool> mPtsDtsStatistic;
    private VideoStatisticTool mPtsStatistic;
    private long mPureCap2EncodeFlowTime;
    private long mPureCap2EncodeStartFlowTime;
    private long mPureEncodeFlowTime;
    private long mPurePreProcessTime;
    private HashMap<Integer, VideoStatisticTool> mRealEncodeBitrateStatic;
    private HashMap<Integer, VideoStatisticTool> mRealEncodeFpsStatistic;
    private HashMap<Integer, Boolean> mResetVideoEncodeTimeDiff;
    private long mStartResetTime;
    HashMap<Long, Long> mVideoCapture2EncodeLatency;
    private HashMap<Integer, VideoStatisticTool> mVideoCapture2EncodeLatencyStatistic;
    private VideoDataStatistic mVideoDataStatistic;

    static {
        SYNC_FLAG = new byte[1];
    }

    private YMFLiveStatisticManager() {
        this.mVideoDataStatistic = new VideoDataStatistic();
        this.mCaptureDataStatistic = null;
        this.mPreProcessStatistic = null;
        this.mPtsStatistic = null;
        this.mRealEncodeBitrateStatic = new HashMap();
        this.mRealEncodeFpsStatistic = new HashMap();
        this.mEncodeLatencyStatistic = new HashMap();
        this.mPtsDtsStatistic = new HashMap();
        this.mVideoCapture2EncodeLatencyStatistic = new HashMap();
        this.mEncodeDiffStatistic = new HashMap();
        this.mEncodeLatency = new HashMap();
        this.mVideoCapture2EncodeLatency = new HashMap();
        this.mResetVideoEncodeTimeDiff = new HashMap();
        this.mLastCameraCaptureTime = 0;
        this.mDesiredEncodeBitrate = 0;
        this.mLastPts = 0;
        this.mLastPrintTime = 0;
        this.mMaxDeltaPts = 0;
        this.mStartResetTime = -1;
        this.mPureEncodeFlowTime = 0;
        this.mPureCap2EncodeFlowTime = 0;
        this.mPurePreProcessTime = 0;
        this.mPureCap2EncodeStartFlowTime = 0;
        this.mLastCalcPreProcessTime = 0;
        this.mLastCalcCap2EncodeTime = 0;
        this.mLastCalcEncodeTime = 0;
        init();
    }

    private void flush(boolean r4, int r5) {
        if (r4 == false) goto L59;
        VideoStatisticTool r6 = this.mCaptureDataStatistic;
        if (r6 == null) goto L8;
        if (r5 != 0) goto L7;
        r6.flush();
    L7:
        VideoStatisticTool.VideoStatisticResult r7 = this.mCaptureDataStatistic.getStatisticResult();
        this.mVideoDataStatistic.setCameraCaptureFrameRate(r7.meanCount);
        this.mVideoDataStatistic.setCameraCaptureMeanLatency(r7.meanDeal);
    L8:
        VideoStatisticTool r8 = this.mPreProcessStatistic;
        if (r8 == null) goto L13;
        if (r5 != 0) goto L12;
        r8.flush();
    L12:
        VideoStatisticTool.VideoStatisticResult r9 = this.mPreProcessStatistic.getStatisticResult();
        this.mVideoDataStatistic.setPreProcessMeanLatency(r9.meanDeal);
        this.mVideoDataStatistic.setPreProcessMaxLatency(r9.maxDeal);
    L13:
        HashMap<Integer, VideoStatisticTool> r10 = this.mRealEncodeFpsStatistic;
        int r0 = -1;
        if (r10 != null) goto L16;
    L18:
        this.mVideoDataStatistic.setVideoRealEncodeFps(r5, -1);
        this.mVideoDataStatistic.setVideoRealMinEncodeFps(r5, -1);
    L19:
        HashMap<Integer, VideoStatisticTool> r11 = this.mRealEncodeBitrateStatic;
        if (r11 != null) goto L22;
    L24:
        this.mVideoDataStatistic.setVideoRealMaxBitrate(r5, -1);
        this.mVideoDataStatistic.setVideoRealMeanBitrate(r5, -1);
    L25:
        HashMap<Integer, VideoStatisticTool> r12 = this.mEncodeLatencyStatistic;
        if (r12 != null) goto L28;
    L30:
        this.mVideoDataStatistic.setVideoEncodeMeanLatency(r5, -1);
        this.mVideoDataStatistic.setVideoEncodeMaxLatency(r5, -1);
    L31:
        HashMap<Integer, VideoStatisticTool> r13 = this.mVideoCapture2EncodeLatencyStatistic;
        if (r13 != null) goto L34;
    L36:
        this.mVideoDataStatistic.setVideoCapture2EncodeLatency(r5, -1);
    L37:
        VideoStatisticTool r14 = this.mPtsStatistic;
        if (r14 == null) goto L42;
        if (r5 != 0) goto L41;
        r14.flush();
    L41:
        VideoStatisticTool.VideoStatisticResult r15 = this.mPtsStatistic.getStatisticResult();
        this.mVideoDataStatistic.setVideoPtsMaxDiff(r15.maxDeal);
        this.mVideoDataStatistic.setVideoCaptureStallingIndication(r15.other);
    L42:
        HashMap<Integer, VideoStatisticTool> r16 = this.mPtsDtsStatistic;
        if (r16 != null) goto L45;
    L47:
        this.mVideoDataStatistic.setVideoPtsDtsMaxDiff(r5, -1);
    L48:
        HashMap<Integer, VideoStatisticTool> r17 = this.mEncodeDiffStatistic;
        if (r17 != null) goto L51;
    L57:
        this.mVideoDataStatistic.setVideoEncodeTimeDiff(r5, r0);
        return;
    L51:
        if (r17.get(Integer.valueOf(r5)) == null) goto L57;
        this.mEncodeDiffStatistic.get(Integer.valueOf(r5)).flush();
        VideoStatisticTool.VideoStatisticResult r18 = this.mEncodeDiffStatistic.get(Integer.valueOf(r5)).getStatisticResult();
        int r1 = r18.maxDeal;
        if (r1 <= (-1)) goto L57;
        int r19 = r18.minDeal;
        if (r19 <= (-1)) goto L57;
        r0 = r1 - r19;
        goto L57
    L45:
        if (r16.get(Integer.valueOf(r5)) == null) goto L47;
        this.mPtsDtsStatistic.get(Integer.valueOf(r5)).flush();
        this.mVideoDataStatistic.setVideoPtsDtsMaxDiff(r5, this.mPtsDtsStatistic.get(Integer.valueOf(r5)).getStatisticResult().maxDeal);
        goto L48
    L34:
        if (r13.get(Integer.valueOf(r5)) == null) goto L36;
        this.mVideoCapture2EncodeLatencyStatistic.get(Integer.valueOf(r5)).flush();
        this.mVideoDataStatistic.setVideoCapture2EncodeLatency(r5, this.mVideoCapture2EncodeLatencyStatistic.get(Integer.valueOf(r5)).getStatisticResult().meanDeal);
        goto L37
    L28:
        if (r12.get(Integer.valueOf(r5)) == null) goto L30;
        this.mEncodeLatencyStatistic.get(Integer.valueOf(r5)).flush();
        VideoStatisticTool.VideoStatisticResult r20 = this.mEncodeLatencyStatistic.get(Integer.valueOf(r5)).getStatisticResult();
        this.mVideoDataStatistic.setVideoEncodeMeanLatency(r5, r20.meanDeal);
        this.mVideoDataStatistic.setVideoEncodeMaxLatency(r5, r20.maxDeal);
        goto L31
    L22:
        if (r11.get(Integer.valueOf(r5)) == null) goto L24;
        this.mRealEncodeBitrateStatic.get(Integer.valueOf(r5)).flush();
        VideoStatisticTool.VideoStatisticResult r21 = this.mRealEncodeBitrateStatic.get(Integer.valueOf(r5)).getStatisticResult();
        this.mVideoDataStatistic.setVideoRealMaxBitrate(r5, r21.maxDeal);
        this.mVideoDataStatistic.setVideoRealMeanBitrate(r5, r21.meanDeal);
        goto L25
    L16:
        if (r10.get(Integer.valueOf(r5)) == null) goto L18;
        this.mRealEncodeFpsStatistic.get(Integer.valueOf(r5)).flush();
        VideoStatisticTool.VideoStatisticResult r22 = this.mRealEncodeFpsStatistic.get(Integer.valueOf(r5)).getStatisticResult();
        this.mVideoDataStatistic.setVideoRealEncodeFps(r5, r22.meanDeal);
        this.mVideoDataStatistic.setVideoRealMinEncodeFps(r5, r22.minDeal);
        goto L19
    }

    public static synchronized YMFLiveStatisticManager getInstance() {
        monitor-enter(YMFLiveStatisticManager.class);
    L19:
        th = move-exception;
        throw th;
    L5:
        if (mInstance != null) goto L16;
        byte[] r1 = SYNC_FLAG;     // Catch: Throwable -> L19
        monitor-enter(r1);     // Catch: Throwable -> L19
    L13:
        th = move-exception;
        throw th;     // Catch: Throwable -> L19
    L9:
        if (mInstance != null) goto L11;
        mInstance = new YMFLiveStatisticManager();     // Catch: Throwable -> L13
    L11:
        monitor-exit(r1);     // Catch: Throwable -> L13
    L16:
        YMFLiveStatisticManager r2 = mInstance;     // Catch: Throwable -> L19
        monitor-exit(YMFLiveStatisticManager.class);
        return r2;
    }

    private void init() {
        this.mCaptureDataStatistic = new VideoStatisticTool();
        this.mPreProcessStatistic = new VideoStatisticTool();
        this.mPtsStatistic = new VideoStatisticTool();
    }

    public void beginCalcPureCap2PreProcessLatency() {
        this.mPureCap2EncodeStartFlowTime = System.currentTimeMillis();
    }

    public synchronized void beginCapture2Encode(long r4) {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.mVideoCapture2EncodeLatency.size() <= 3000) goto L6;
        this.mVideoCapture2EncodeLatency.clear();     // Catch: Throwable -> L9
    L6:
        long r0 = System.currentTimeMillis();     // Catch: Throwable -> L9
        this.mVideoCapture2EncodeLatency.put(Long.valueOf(r4), Long.valueOf(r0));     // Catch: Throwable -> L9
        monitor-exit(this);
    }

    public synchronized void beginEncode(int r4, long r5) {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.mEncodeLatency.containsKey(Integer.valueOf(r4)) == true) goto L6;
        HashMap<Long, Long> r0 = new HashMap();     // Catch: Throwable -> L9
        this.mEncodeLatency.put(Integer.valueOf(r4), r0);     // Catch: Throwable -> L9
    L6:
        long r1 = System.currentTimeMillis();     // Catch: Throwable -> L9
        this.mEncodeLatency.get(Integer.valueOf(r4)).put(Long.valueOf(r5), Long.valueOf(r1));     // Catch: Throwable -> L9
        monitor-exit(this);
    }

    public void calcPreProcessLatency(long r3) {
        if (this.mPreProcessStatistic == null) goto L6;
        long r0 = System.currentTimeMillis() - r3;
        this.mPreProcessStatistic.triggerStatisticCalcBySecond((int) r0);
        return;
    }

    public void calcPureEncodeLatency(long r8) {
        long r0 = System.currentTimeMillis();
        long r2 = this.mLastCalcEncodeTime;
        if (r2 != 0) goto L5;
    L6:
        YMFLog.info("VideoStatisticManager ", "[Util    ]", "VideoEncodeLastTime: " + r0 + " calcPureEncodeLatency: " + (r0 - r8));
        this.mLastCalcEncodeTime = r0;
        return;
    L5:
        if ((r0 - r2) > 10000) goto L6;
    }

    public void calcPurePreProcessLatency(long r8) {
        long r0 = System.currentTimeMillis();
        long r2 = this.mLastCalcPreProcessTime;
        if (r2 != 0) goto L5;
    L6:
        YMFLog.info("VideoStatisticManager ", "[Util    ]", "calcPurePreProcessLatency: " + (r0 - r8));
        this.mLastCalcPreProcessTime = r0;
        return;
    L5:
        if ((r0 - r2) > 10000) goto L6;
    }

    public void endCalcPureCap2PreProcessLatency() {
        long r0 = System.currentTimeMillis();
        long r2 = this.mLastCalcCap2EncodeTime;
        if (r2 != 0) goto L5;
    L6:
        YMFLog.info("VideoStatisticManager ", "[Util    ]", "calcPureCap2PreProcessLatency: " + (r0 - this.mPureCap2EncodeStartFlowTime));
        this.mLastCalcCap2EncodeTime = r0;
        return;
    L5:
        if ((r0 - r2) > 10000) goto L6;
    }

    public synchronized void endEncode(int r5, long r6) {
        monitor-enter(this);
    L21:
        th = move-exception;
        throw th;
    L4:
        if (this.mEncodeLatencyStatistic.containsKey(Integer.valueOf(r5)) == true) goto L7;
        VideoStatisticTool r0 = new VideoStatisticTool();     // Catch: Throwable -> L21
        this.mEncodeLatencyStatistic.put(Integer.valueOf(r5), r0);     // Catch: Throwable -> L21
    L7:
        if (this.mVideoCapture2EncodeLatencyStatistic.containsKey(Integer.valueOf(r5)) == true) goto L10;
        VideoStatisticTool r1 = new VideoStatisticTool();     // Catch: Throwable -> L21
        this.mVideoCapture2EncodeLatencyStatistic.put(Integer.valueOf(r5), r1);     // Catch: Throwable -> L21
    L10:
        if (this.mEncodeLatency.containsKey(Integer.valueOf(r5)) == false) goto L17;
        if (this.mEncodeLatency.get(Integer.valueOf(r5)).containsKey(Long.valueOf(r6)) == false) goto L17;
        int r2 = (int) (System.currentTimeMillis() - this.mEncodeLatency.get(Integer.valueOf(r5)).get(Long.valueOf(r6)).longValue());     // Catch: Throwable -> L21
        this.mEncodeLatencyStatistic.get(Integer.valueOf(r5)).triggerStatistic(r2);     // Catch: Throwable -> L21
        this.mEncodeLatency.get(Integer.valueOf(r5)).remove(Long.valueOf(r6));     // Catch: Throwable -> L21
        if (this.mEncodeLatency.get(Integer.valueOf(r5)).size() <= 3000) goto L17;
        this.mEncodeLatency.get(Integer.valueOf(r5)).clear();     // Catch: Throwable -> L21
    L17:
        if (this.mVideoCapture2EncodeLatency.get(Long.valueOf(r6)) == null) goto L19;
        int r7 = (int) (System.currentTimeMillis() - this.mVideoCapture2EncodeLatency.get(Long.valueOf(r6)).longValue());     // Catch: Throwable -> L21
        this.mVideoCapture2EncodeLatencyStatistic.get(Integer.valueOf(r5)).triggerStatistic(r7);     // Catch: Throwable -> L21
    L19:
        monitor-exit(this);
    }

    public String getBaseUploadVideoStatistics(int r2) {
        if (this.mVideoDataStatistic != null) goto L5;
        return "";
    L5:
        return VideoDataStatistic.getBaseUploadVideoStatistics(r2);
    }

    public String getUploadVideoStatistics(boolean r2, int r3) {
        if (this.mVideoDataStatistic == null) goto L5;
        flush(r2, r3);
        return VideoDataStatistic.getUploadVideoStatistics(r2, r3);
    L5:
        return "";
    }

    public synchronized void reset() {
        monitor-enter(this);
        YMFLog.info(this, "[Preview ]", "resetData");     // Catch: Throwable -> L14
        Iterator<Integer> r0 = this.mEncodeLatency.keySet().iterator();     // Catch: Throwable -> L14
    L5:
        if (r0.hasNext() == false) goto L7;
        int r1 = r0.next().intValue();     // Catch: Throwable -> L14
        YMFLog.info(this, "[Preview ]", "clear mEncodeLatency publishId:" + r1 + " count：" + this.mEncodeLatency.size());     // Catch: Throwable -> L14
        this.mEncodeLatency.get(Integer.valueOf(r1)).clear();     // Catch: Throwable -> L14
        goto L5
    L7:
        YMFLog.info(this, "[Preview ]", "clear mVideoCapture2EncodeLatency count：" + this.mVideoCapture2EncodeLatency.size());     // Catch: Throwable -> L14
        this.mVideoCapture2EncodeLatency.clear();     // Catch: Throwable -> L14
        Iterator<Integer> r2 = this.mResetVideoEncodeTimeDiff.keySet().iterator();     // Catch: Throwable -> L14
    L9:
        if (r2.hasNext() == false) goto L11;
        this.mResetVideoEncodeTimeDiff.put(Integer.valueOf(r2.next().intValue()), Boolean.TRUE);     // Catch: Throwable -> L14
        goto L9
    L11:
        this.mLastCameraCaptureTime = 0;     // Catch: Throwable -> L14
        this.mStartResetTime = System.currentTimeMillis();     // Catch: Throwable -> L14
        monitor-exit(this);
        return;
    L14:
        th = move-exception;
        throw th;
    }

    public void setCameraCaptureFrameRate() {
        if (this.mCaptureDataStatistic == null) goto L10;
        long r0 = System.currentTimeMillis();
        long r2 = this.mLastCameraCaptureTime;
        if (r2 != 0) goto L8;
        this.mLastCameraCaptureTime = System.currentTimeMillis();
        return;
    L8:
        int r3 = (int) (r0 - r2);
        this.mLastCameraCaptureTime = r0;
        this.mCaptureDataStatistic.triggerStatisticCalcBySecond(r3);
        return;
    }

    public void setCaptureRealResolutionHeight(int r2, int r3) {
        this.mVideoDataStatistic.setCaptureRealResolutionHeight(r2, r3);
    }

    public void setCaptureRealResolutionWidth(int r2, int r3) {
        this.mVideoDataStatistic.setCaptureRealResolutionWidth(r2, r3);
    }

    public void setCaptureType(int r2) {
        this.mVideoDataStatistic.setCaptureType(r2);
    }

    public void setDesiredParam(int r7, int r8, int r9, int r10, int r11) {
        this.mVideoDataStatistic.setDesiredParam(r7, r8, r9, r10, r11);
    }

    public void setGpuDeviceName(String r2) {
        this.mVideoDataStatistic.setGpuDeviceName(r2);
    }

    public void setVideoDesiredEncodeBitrate(int r3, int r4) {
        int r5 = r4 / 1000;
        this.mDesiredEncodeBitrate = r5;
        this.mVideoDataStatistic.setVideoDesiredEncodeBitrate(r3, r5);
    }

    public void setVideoEncodeDesiredFps(int r2, int r3) {
        this.mVideoDataStatistic.setVideoEncodeDesiredFps(r2, r3);
    }

    public void setVideoEncodeHeight(int r2, int r3) {
        this.mVideoDataStatistic.setVideoEncodeHeight(r2, r3);
    }

    public void setVideoEncodeTimeDiff(int r4, int r5) {
        HashMap<Integer, VideoStatisticTool> r0 = this.mEncodeDiffStatistic;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.containsKey(Integer.valueOf(r4)) == true) goto L8;
        VideoStatisticTool r1 = new VideoStatisticTool();
        this.mEncodeDiffStatistic.put(Integer.valueOf(r4), r1);
    L8:
        if (this.mResetVideoEncodeTimeDiff.containsKey(Integer.valueOf(r4)) == false) goto L14;
        if (this.mResetVideoEncodeTimeDiff.get(Integer.valueOf(r4)).booleanValue() == false) goto L14;
        this.mResetVideoEncodeTimeDiff.put(Integer.valueOf(r4), Boolean.FALSE);
        YMFLog.info("VideoStatisticManager ", "[Procedur]", "isResetVideoEncodeTimeDiff==true,give up the data");
        return;
    L14:
        if (this.mResetVideoEncodeTimeDiff.containsKey(Integer.valueOf(r4)) == true) goto L16;
        this.mResetVideoEncodeTimeDiff.put(Integer.valueOf(r4), Boolean.FALSE);
    L16:
        this.mEncodeDiffStatistic.get(Integer.valueOf(r4)).triggerStatistic(r5);
    }

    public void setVideoEncodeTypeId(int r2, int r3) {
        this.mVideoDataStatistic.setVideoEncodeTypeId(r2, r3);
    }

    public void setVideoEncodeWidth(int r2, int r3) {
        this.mVideoDataStatistic.setVideoEncodeWidth(r2, r3);
    }

    public void setVideoPtsDtsMaxDiff(int r6, int r7) {
        HashMap<Integer, VideoStatisticTool> r0 = this.mPtsDtsStatistic;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.containsKey(Integer.valueOf(r6)) == true) goto L8;
        VideoStatisticTool r1 = new VideoStatisticTool();
        this.mPtsDtsStatistic.put(Integer.valueOf(r6), r1);
    L8:
        if (this.mStartResetTime != (-1)) goto L10;
    L12:
        this.mPtsDtsStatistic.get(Integer.valueOf(r6)).triggerStatistic(r7);
        return;
    L10:
        if ((System.currentTimeMillis() - this.mStartResetTime) >= 5000) goto L12;
    }

    public void setVideoPtsMaxDiff(long r8) {
        if (this.mPtsStatistic == null) goto L20;
        long r0 = System.currentTimeMillis();
        long r2 = this.mLastPts;
        if (r2 != 0) goto L7;
        this.mLastPrintTime = r0;
        this.mLastPts = r8;
        return;
    L7:
        int r3 = (int) (r8 - r2);
        this.mLastPts = r8;
        if (this.mStartResetTime != (-1)) goto L10;
    L12:
        int r9 = this.mMaxDeltaPts;
        if (r9 < r3) goto L16;
        r3 = r9;
    L16:
        this.mMaxDeltaPts = r3;
        if ((r0 - this.mLastPrintTime) < 1000) goto L22;
        this.mLastPrintTime = r0;
        this.mPtsStatistic.triggerStatisticCalcStalling(r3);
        this.mMaxDeltaPts = 0;
        return;
    L22:
        return;
    L10:
        if ((System.currentTimeMillis() - this.mStartResetTime) >= 5000) goto L12;
        return;
    }

    public void setVideoRealBitrate(int r4, int r5) {
        HashMap<Integer, VideoStatisticTool> r0 = this.mRealEncodeBitrateStatic;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.containsKey(Integer.valueOf(r4)) == true) goto L7;
        VideoStatisticTool r1 = new VideoStatisticTool();
        this.mRealEncodeBitrateStatic.put(Integer.valueOf(r4), r1);
    L7:
        this.mRealEncodeBitrateStatic.get(Integer.valueOf(r4)).triggerStatisticCalcBySecond(r5);
    }

    public void setVideoRealEncodeFps(int r4, int r5) {
        HashMap<Integer, VideoStatisticTool> r0 = this.mRealEncodeFpsStatistic;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.containsKey(Integer.valueOf(r4)) == true) goto L7;
        VideoStatisticTool r1 = new VideoStatisticTool();
        this.mRealEncodeFpsStatistic.put(Integer.valueOf(r4), r1);
    L7:
        this.mRealEncodeFpsStatistic.get(Integer.valueOf(r4)).triggerStatisticCalcBySecond(r5);
    }
}
