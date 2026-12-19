package com.yy.mediaframework.stat;

import android.util.SparseArray;
import com.yy.mediaframework.GetAnchorStatInfoInterface;
import com.yy.mediaframework.utils.YMFLog;
import java.util.HashMap;

/* JADX INFO: loaded from: classes9.dex */
public class UploadStatManager {
    private static final byte[] SYNC_FLAG = null;
    private static volatile UploadStatManager mInstance;
    private SparseArray<Long> mEncodePts2Begin;
    private long mEncodeTimeMax;
    private HashMap<String, Long> mHashMap;
    private long mPreprocessBeginTs;
    private long mPreprocessTimeMax;

    static {
        SYNC_FLAG = new byte[1];
    }

    public UploadStatManager() {
        this.mEncodePts2Begin = new SparseArray();
        this.mEncodeTimeMax = 0;
        this.mHashMap = new HashMap();
    }

    public static synchronized UploadStatManager getInstance() {
        monitor-enter(UploadStatManager.class);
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
        mInstance = new UploadStatManager();     // Catch: Throwable -> L13
    L11:
        monitor-exit(r1);     // Catch: Throwable -> L13
    L16:
        UploadStatManager r2 = mInstance;     // Catch: Throwable -> L19
        monitor-exit(UploadStatManager.class);
        return r2;
    }

    public void beginEncode(int r4) {
        long r0 = System.currentTimeMillis();
        this.mEncodePts2Begin.put(r4, Long.valueOf(r0));
    }

    public void beginPreprocess() {
        this.mPreprocessBeginTs = System.currentTimeMillis();
    }

    public void endEncode(int r5) {
        if (r5 > 0) goto L4;
        return;
    L4:
        Long r6 = this.mEncodePts2Begin.get(r5);
        if (r6 != null) goto L7;
        return;
    L7:
        long r0 = System.currentTimeMillis() - r6.longValue();
        if (r0 <= this.mEncodeTimeMax) goto L10;
        this.mEncodeTimeMax = r0;
    L10:
        VideoDataStat.getInstance().putTimeAVGToStat(r0);
        VideoDataStat.getInstance().putTimeMAXToStat(this.mEncodeTimeMax);
    }

    public void endPreprocess() {
        if (this.mPreprocessBeginTs != 0) goto L5;
        return;
    L5:
        long r0 = System.currentTimeMillis() - this.mPreprocessBeginTs;
        if (r0 <= this.mPreprocessTimeMax) goto L8;
        this.mPreprocessTimeMax = r0;
    L8:
        VideoDataStat.getInstance().putPreprocessTimeArrToStat(r0);
        VideoDataStat.getInstance().putPreprocessTimeMaxToStat(this.mPreprocessTimeMax);
    }

    public void putSettingBitRate(int r2) {
        VideoDataStat.getInstance().putSettingBitRate(r2);
    }

    public void putSettingDPI(String r2) {
        VideoDataStat.getInstance().putSettingDPI(r2);
    }

    public void putSettingFrameRate(int r2) {
        VideoDataStat.getInstance().putSettingFrameRate(r2);
    }

    public void putVideoEncodeIdToStat(int r2) {
        VideoDataStat.getInstance().putVideoEncodeIdToStat(r2);
    }

    public void putVideoPsnr(double r2) {
        VideoDataStat.getInstance().putVideoPsnr(r2);
    }

    public void reportEncException(HashMap<String, Object> r4) {
        VideoLibExceptionDataStat.getInstance().pushDecodeExceptionDataStat(1001, r4);
    }

    public void reportException(String r6, String r7, String r8) {
        HashMap<String, Long> r0 = this.mHashMap;
        if (r0 == null) goto L9;
        Long r1 = r0.get(r7);
        if (r1 == null) goto L9;
        if ((System.currentTimeMillis() - r1.longValue()) >= 5000) goto L9;
        return;
    L9:
        this.mHashMap.put(r7, Long.valueOf(System.currentTimeMillis()));
        VideoLibExceptionDataStat.getInstance().pushDecodeExceptionDataStat(r6, r7, r8);
    }

    public void setDecoderResolution(String r2) {
        VideoLibExceptionDataStat.getInstance().setDecoderResolution(r2);
    }

    public void setIGetCurrentCameraStatInfo(GetAnchorStatInfoInterface.IGetCurrentCameraEncodeStatInfo r2) {
        VideoDataStat.getInstance().setIGetCurrentCameraStatInfo(r2);
    }

    public void setIGetImageFilterInfo(GetAnchorStatInfoInterface.IGetImageFilterInfo r2) {
        VideoDataStat.getInstance().setIGetImageFilterInfo(r2);
    }

    public void startStat() {
        this.mPreprocessTimeMax = 0;
        this.mEncodeTimeMax = 0;
        this.mEncodePts2Begin.clear();
        VideoDataStat.getInstance().clear();
    }

    public void stopStat() {
        YMFLog.info(this, "[Encoder ]", "stopStat");
        VideoDataStat.getInstance().clear();
        VideoDataStat.getInstance().clearVideoRenderPtsStatistics();
    }
}
