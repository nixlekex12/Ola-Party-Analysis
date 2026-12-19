package com.yy.mediaframework.stat;

import com.yy.mediaframework.BuildConfig;
import com.yy.mediaframework.CameraInterface;
import com.yy.mediaframework.YYVideoCodec;
import com.yy.mediaframework.utils.CPUTool;
import com.yy.mediaframework.utils.CommonUtil;
import com.yy.mediaframework.utils.YMFLog;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes9.dex */
public class VideoDataStatistic {
    private static LinkedHashMap<String, Object> mAssistantUploadDataHashMap;
    private static LinkedHashMap<String, Object> mBaseUploadDataHashMap;
    private static int mCameraCaptureMeanLatency;
    private static int mCameraCaptureRealFrameRate;
    private static int mCaptureType;
    private static LinkedHashMap<String, Object> mCoreUploadDataHashMap;
    private static String mCpuName;
    private static HashMap<Integer, Integer> mDesiredBitrate;
    private static HashMap<Integer, Integer> mDesiredFps;
    private static HashMap<Integer, Integer> mEncodeMaxLatency;
    private static HashMap<Integer, Integer> mEncodeMeanLatency;
    private static String mGpuName;
    private static HashMap<Integer, Integer> mHmCaptureRealResolutionHeight;
    private static HashMap<Integer, Integer> mHmCaptureRealResolutionWidth;
    private static HashMap<Integer, Integer> mPmDesiredEncodeBitrate;
    private static HashMap<Integer, Integer> mPmDesiredEncodeFps;
    private static HashMap<Integer, Integer> mPmDesiredEncodeHeight;
    private static HashMap<Integer, Integer> mPmDesiredEncodeWidth;
    private static int mPreProcessMaxLatency;
    private static int mPreProcessMeanLatency;
    private static HashMap<Integer, Integer> mRealFps;
    private static HashMap<Integer, Integer> mRealMaxBitrate;
    private static HashMap<Integer, Integer> mRealMeanBitrate;
    private static HashMap<Integer, Integer> mRealMinFps;
    private static String mVersion;
    private static HashMap<Integer, Integer> mVideoCapture2EncodeLatency;
    private static int mVideoCaptureStallingIndication;
    private static HashMap<Integer, Integer> mVideoEncodeHeight;
    private static HashMap<Integer, Integer> mVideoEncodeId;
    private static HashMap<Integer, Integer> mVideoEncodeTimeDiff;
    private static HashMap<Integer, Integer> mVideoEncodeWidth;
    private static HashMap<Integer, Integer> mVideoPtsDtsMaxDiff;
    private static int mVideoPtsMaxDiff;

    private interface AnchorHiidoAssistantStatisticKey {
    }

    public interface AnchorHiidoCoreStatisticKey {
    }

    static {
        mCoreUploadDataHashMap = new LinkedHashMap();
        mAssistantUploadDataHashMap = new LinkedHashMap();
        mBaseUploadDataHashMap = new LinkedHashMap();
        mCpuName = "";
        mVersion = "";
        mGpuName = "";
        mCameraCaptureRealFrameRate = 0;
        mCameraCaptureMeanLatency = 0;
        mPreProcessMeanLatency = 0;
        mPreProcessMaxLatency = 0;
        mVideoPtsMaxDiff = 0;
        mVideoCaptureStallingIndication = 0;
        mHmCaptureRealResolutionWidth = new HashMap();
        mHmCaptureRealResolutionHeight = new HashMap();
        mPmDesiredEncodeWidth = new HashMap();
        mPmDesiredEncodeHeight = new HashMap();
        mPmDesiredEncodeBitrate = new HashMap();
        mPmDesiredEncodeFps = new HashMap();
        mCaptureType = -1;
        mVideoEncodeId = new HashMap();
        mVideoEncodeWidth = new HashMap();
        mVideoEncodeHeight = new HashMap();
        mDesiredFps = new HashMap();
        mRealFps = new HashMap();
        mRealMinFps = new HashMap();
        mDesiredBitrate = new HashMap();
        mRealMeanBitrate = new HashMap();
        mRealMaxBitrate = new HashMap();
        mEncodeMeanLatency = new HashMap();
        mEncodeMaxLatency = new HashMap();
        mVideoCapture2EncodeLatency = new HashMap();
        mVideoPtsDtsMaxDiff = new HashMap();
        mVideoEncodeTimeDiff = new HashMap();
    }

    public VideoDataStatistic() {
        initInfo();
    }

    public static String getBaseUploadVideoStatistics(int r3) {
        if (r3 >= 3) goto L6;
        mBaseUploadDataHashMap.put("vver", CommonUtil.toURLEncoded(mVersion));
        mBaseUploadDataHashMap.put("cpu", CommonUtil.toURLEncoded(mCpuName));
        mBaseUploadDataHashMap.put("gpu", CommonUtil.toURLEncoded(mGpuName));
        mBaseUploadDataHashMap.put("hevc", CommonUtil.toURLEncoded(String.valueOf(YYVideoCodec.getSupportH265())));
        String r4 = CommonUtil.getParamsOrderByKey(mBaseUploadDataHashMap);
        YMFLog.info("VideoDataStatistic", "[Procedur]", "upload hiido data:" + r4);
        return r4;
    L6:
        return "";
    }

    public static String getUploadVideoStatistics(boolean r8, int r9) {
        if (r8 == false) goto L33;
        LinkedHashMap<String, Object> r10 = mCoreUploadDataHashMap;
        if (mPmDesiredEncodeWidth.containsKey(Integer.valueOf(r9)) == false) goto L6;
        int r0 = mPmDesiredEncodeWidth.get(Integer.valueOf(r9)).intValue();
    L7:
        r10.put("pmw", Integer.valueOf(r0));
        LinkedHashMap<String, Object> r11 = mCoreUploadDataHashMap;
        if (mPmDesiredEncodeHeight.containsKey(Integer.valueOf(r9)) == false) goto L10;
        int r1 = mPmDesiredEncodeHeight.get(Integer.valueOf(r9)).intValue();
    L11:
        r11.put("pmh", Integer.valueOf(r1));
        LinkedHashMap<String, Object> r12 = mCoreUploadDataHashMap;
        if (mPmDesiredEncodeBitrate.containsKey(Integer.valueOf(r9)) == false) goto L14;
        int r2 = mPmDesiredEncodeBitrate.get(Integer.valueOf(r9)).intValue();
    L15:
        r12.put("pmbr", Integer.valueOf(r2));
        LinkedHashMap<String, Object> r13 = mCoreUploadDataHashMap;
        if (mPmDesiredEncodeFps.containsKey(Integer.valueOf(r9)) == false) goto L18;
        int r3 = mPmDesiredEncodeFps.get(Integer.valueOf(r9)).intValue();
    L19:
        r13.put("pmfr", Integer.valueOf(r3));
        mCoreUploadDataHashMap.put("vct", Integer.valueOf(mCaptureType));
        int r14 = mCaptureType;
        if (r14 != 1) goto L26;
        mCoreUploadDataHashMap.put("sw", Integer.valueOf(CameraInterface.getInstance().getCameraPreviewDesiredWidth()));
        mCoreUploadDataHashMap.put("sh", Integer.valueOf(CameraInterface.getInstance().getCameraPreviewDesiredHeight()));
        mCoreUploadDataHashMap.put("sfr", Integer.valueOf(CameraInterface.getInstance().getDesiredFps()));
        if (CameraInterface.getInstance().getPreviewSize() == null) goto L24;
        mCoreUploadDataHashMap.put("rw", Integer.valueOf(CameraInterface.getInstance().getPreviewSize().width));
        LinkedHashMap<String, Object> r15 = mCoreUploadDataHashMap;
        Integer r4 = Integer.valueOf(CameraInterface.getInstance().getPreviewSize().height);
    L32:
        r15.put("rh", r4);
        mCoreUploadDataHashMap.put("rfr", Integer.valueOf(mCameraCaptureRealFrameRate));
        mCoreUploadDataHashMap.put("cal", Integer.valueOf(mCameraCaptureMeanLatency));
        mCoreUploadDataHashMap.put("fal", Integer.valueOf(mPreProcessMeanLatency));
        mCoreUploadDataHashMap.put("fml", Integer.valueOf(mPreProcessMaxLatency));
        mCoreUploadDataHashMap.put("eid", mVideoEncodeId.get(Integer.valueOf(r9)));
        mCoreUploadDataHashMap.put("ew", mVideoEncodeWidth.get(Integer.valueOf(r9)));
        mCoreUploadDataHashMap.put("eh", mVideoEncodeHeight.get(Integer.valueOf(r9)));
        mCoreUploadDataHashMap.put("esfr", mDesiredFps.get(Integer.valueOf(r9)));
        mCoreUploadDataHashMap.put("erfr", mRealFps.get(Integer.valueOf(r9)));
        mCoreUploadDataHashMap.put("epbr", mDesiredBitrate.get(Integer.valueOf(r9)));
        mCoreUploadDataHashMap.put("ebr", mRealMeanBitrate.get(Integer.valueOf(r9)));
        mCoreUploadDataHashMap.put("embr", mRealMaxBitrate.get(Integer.valueOf(r9)));
        mCoreUploadDataHashMap.put("eal", mEncodeMeanLatency.get(Integer.valueOf(r9)));
        mCoreUploadDataHashMap.put("eml", mEncodeMaxLatency.get(Integer.valueOf(r9)));
        mCoreUploadDataHashMap.put("c2el", mVideoCapture2EncodeLatency.get(Integer.valueOf(r9)));
        mCoreUploadDataHashMap.put("epd", Integer.valueOf(mVideoPtsMaxDiff));
        mCoreUploadDataHashMap.put("vcsi", Integer.valueOf(mVideoCaptureStallingIndication));
        mCoreUploadDataHashMap.put("pdmd", mVideoPtsDtsMaxDiff.get(Integer.valueOf(r9)));
        mCoreUploadDataHashMap.put("emd", mVideoEncodeTimeDiff.get(Integer.valueOf(r9)));
        LinkedHashMap<String, Object> r16 = mCoreUploadDataHashMap;
    L34:
        String r17 = CommonUtil.getParamsOrderByKey(r16);
        YMFLog.info("VideoDataStatistic", "[Procedur]", "upload hiido data:" + r17 + " publishId:" + r9);
        return r17;
    L24:
        mCoreUploadDataHashMap.put("rw", 0);
        r15 = mCoreUploadDataHashMap;
        r4 = 0;
        goto L32
    L26:
        if (r14 != 3) goto L28;
    L31:
        mCoreUploadDataHashMap.put("sw", 0);
        mCoreUploadDataHashMap.put("sh", 0);
        mCoreUploadDataHashMap.put("sfr", 0);
        mCoreUploadDataHashMap.put("rw", mHmCaptureRealResolutionWidth.get(Integer.valueOf(r9)));
        r15 = mCoreUploadDataHashMap;
        r4 = mHmCaptureRealResolutionHeight.get(Integer.valueOf(r9));
        goto L32
    L28:
        if (r14 == 2) goto L31;
        mCoreUploadDataHashMap.put("sw", -1);
        mCoreUploadDataHashMap.put("sh", -1);
        mCoreUploadDataHashMap.put("sfr", -1);
        mCoreUploadDataHashMap.put("rw", -1);
        r15 = mCoreUploadDataHashMap;
        r4 = -1;
        goto L32
    L18:
        r3 = -1;
        goto L19
    L14:
        r2 = -1;
        goto L15
    L10:
        r1 = -1;
        goto L11
    L6:
        r0 = -1;
        goto L7
    L33:
        r16 = mAssistantUploadDataHashMap;
        goto L34
    }

    private void initInfo() {
        mVersion = BuildConfig.VERSION_NAME;
        mCpuName = CPUTool.getCpuInfo();
    }

    public void setCameraCaptureFrameRate(int r1) {
        mCameraCaptureRealFrameRate = r1;
    }

    public void setCameraCaptureMeanLatency(int r1) {
        mCameraCaptureMeanLatency = r1;
    }

    public void setCaptureRealResolutionHeight(int r2, int r3) {
        HashMap<Integer, Integer> r0 = mHmCaptureRealResolutionHeight;
        if (r0 == null) goto L6;
        r0.put(Integer.valueOf(r2), Integer.valueOf(r3));
        return;
    }

    public void setCaptureRealResolutionWidth(int r2, int r3) {
        HashMap<Integer, Integer> r0 = mHmCaptureRealResolutionWidth;
        if (r0 == null) goto L6;
        r0.put(Integer.valueOf(r2), Integer.valueOf(r3));
        return;
    }

    public void setCaptureType(int r1) {
        mCaptureType = r1;
    }

    public void setDesiredParam(int r3, int r4, int r5, int r6, int r7) {
        HashMap<Integer, Integer> r0 = mPmDesiredEncodeWidth;
        if (r0 == null) goto L5;
        r0.put(Integer.valueOf(r3), Integer.valueOf(r4));
    L5:
        HashMap<Integer, Integer> r8 = mPmDesiredEncodeHeight;
        if (r8 == null) goto L8;
        r8.put(Integer.valueOf(r3), Integer.valueOf(r5));
    L8:
        HashMap<Integer, Integer> r9 = mPmDesiredEncodeBitrate;
        if (r9 == null) goto L11;
        r9.put(Integer.valueOf(r3), Integer.valueOf(r6));
    L11:
        HashMap<Integer, Integer> r10 = mPmDesiredEncodeFps;
        if (r10 == null) goto L15;
        r10.put(Integer.valueOf(r3), Integer.valueOf(r7));
        return;
    }

    public void setGpuDeviceName(String r1) {
        mGpuName = r1;
    }

    public void setPreProcessMaxLatency(int r1) {
        mPreProcessMaxLatency = r1;
    }

    public void setPreProcessMeanLatency(int r1) {
        mPreProcessMeanLatency = r1;
    }

    public void setVideoCapture2EncodeLatency(int r2, int r3) {
        HashMap<Integer, Integer> r0 = mVideoCapture2EncodeLatency;
        if (r0 == null) goto L6;
        r0.put(Integer.valueOf(r2), Integer.valueOf(r3));
        return;
    }

    public void setVideoCaptureStallingIndication(int r1) {
        mVideoCaptureStallingIndication = r1;
    }

    public void setVideoDesiredEncodeBitrate(int r2, int r3) {
        HashMap<Integer, Integer> r0 = mDesiredBitrate;
        if (r0 == null) goto L6;
        r0.put(Integer.valueOf(r2), Integer.valueOf(r3));
        return;
    }

    public void setVideoEncodeDesiredFps(int r2, int r3) {
        if (mRealFps == null) goto L6;
        mDesiredFps.put(Integer.valueOf(r2), Integer.valueOf(r3));
        return;
    }

    public void setVideoEncodeHeight(int r2, int r3) {
        HashMap<Integer, Integer> r0 = mVideoEncodeHeight;
        if (r0 == null) goto L6;
        r0.put(Integer.valueOf(r2), Integer.valueOf(r3));
        return;
    }

    public void setVideoEncodeMaxLatency(int r2, int r3) {
        HashMap<Integer, Integer> r0 = mEncodeMaxLatency;
        if (r0 == null) goto L6;
        r0.put(Integer.valueOf(r2), Integer.valueOf(r3));
        return;
    }

    public void setVideoEncodeMeanLatency(int r2, int r3) {
        HashMap<Integer, Integer> r0 = mEncodeMeanLatency;
        if (r0 == null) goto L6;
        r0.put(Integer.valueOf(r2), Integer.valueOf(r3));
        return;
    }

    public void setVideoEncodeTimeDiff(int r2, int r3) {
        HashMap<Integer, Integer> r0 = mVideoEncodeTimeDiff;
        if (r0 == null) goto L6;
        r0.put(Integer.valueOf(r2), Integer.valueOf(r3));
        return;
    }

    public void setVideoEncodeTypeId(int r2, int r3) {
        HashMap<Integer, Integer> r0 = mVideoEncodeId;
        if (r0 == null) goto L6;
        r0.put(Integer.valueOf(r2), Integer.valueOf(r3));
        return;
    }

    public void setVideoEncodeWidth(int r2, int r3) {
        HashMap<Integer, Integer> r0 = mVideoEncodeWidth;
        if (r0 == null) goto L6;
        r0.put(Integer.valueOf(r2), Integer.valueOf(r3));
        return;
    }

    public void setVideoPtsDtsMaxDiff(int r2, int r3) {
        HashMap<Integer, Integer> r0 = mVideoPtsDtsMaxDiff;
        if (r0 == null) goto L6;
        r0.put(Integer.valueOf(r2), Integer.valueOf(r3));
        return;
    }

    public void setVideoPtsMaxDiff(int r1) {
        mVideoPtsMaxDiff = r1;
    }

    public void setVideoRealEncodeFps(int r2, int r3) {
        HashMap<Integer, Integer> r0 = mRealFps;
        if (r0 == null) goto L6;
        r0.put(Integer.valueOf(r2), Integer.valueOf(r3));
        return;
    }

    public void setVideoRealMaxBitrate(int r2, int r3) {
        HashMap<Integer, Integer> r0 = mRealMaxBitrate;
        if (r0 == null) goto L6;
        r0.put(Integer.valueOf(r2), Integer.valueOf(r3));
        return;
    }

    public void setVideoRealMeanBitrate(int r2, int r3) {
        HashMap<Integer, Integer> r0 = mRealMeanBitrate;
        if (r0 == null) goto L6;
        r0.put(Integer.valueOf(r2), Integer.valueOf(r3));
        return;
    }

    public void setVideoRealMinEncodeFps(int r2, int r3) {
        HashMap<Integer, Integer> r0 = mRealMinFps;
        if (r0 == null) goto L6;
        r0.put(Integer.valueOf(r2), Integer.valueOf(r3));
        return;
    }
}
