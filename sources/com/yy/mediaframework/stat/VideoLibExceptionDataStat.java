package com.yy.mediaframework.stat;

import android.os.Build;
import androidx.annotation.NonNull;
import com.yy.mediaframework.IYYVideoLib2YCloud;
import com.yy.mediaframework.YYVideoSDK;
import com.yy.mediaframework.utils.InfoUtil;
import com.yy.mediaframework.utils.YMFLog;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes9.dex */
public class VideoLibExceptionDataStat {
    private static VideoLibExceptionDataStat mInstance;
    private static LinkedHashMap<String, Object> mVideoLibExceptionHashMap;

    public interface EncodeExceptionID {
    }

    public interface RenderExceptionID {
    }

    public interface VideoLibExceptionInfoKey {
    }

    static {
        mVideoLibExceptionHashMap = new LinkedHashMap();
    }

    private VideoLibExceptionDataStat() {
        initInfo();
    }

    public static VideoLibExceptionDataStat getInstance() {
        if (mInstance != null) goto L15;
        monitor-enter(VideoLibExceptionDataStat.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (mInstance != null) goto L9;
        mInstance = new VideoLibExceptionDataStat();     // Catch: Throwable -> L11
    L9:
        monitor-exit(VideoLibExceptionDataStat.class);     // Catch: Throwable -> L11
    L15:
        return mInstance;
    }

    private void initInfo() {
        mVideoLibExceptionHashMap.put("dr1", VideoDataStatUtil.toURLEncoded(VideoDataStatUtil.getAndroidInfo()));
        mVideoLibExceptionHashMap.put("dr2", "0");
        mVideoLibExceptionHashMap.put("dr13", 1);
        mVideoLibExceptionHashMap.put("dr14", InfoUtil.getVersionName());
        mVideoLibExceptionHashMap.put("dr8", VideoDataStatUtil.toURLEncoded(Build.MODEL));
    }

    public synchronized void pushDecodeExceptionDataStat(long r5, HashMap<String, Object> r7) {
        monitor-enter(this);
        IYYVideoLib2YCloud r0 = YYVideoSDK.getInstance().getYYVideoLib2YCloudListener();     // Catch: Throwable -> L9
        if (r0 == null) goto L6;
        mVideoLibExceptionHashMap.put("dr4", Integer.valueOf(VideoDataStatUtil.getVideoEncodeId()));     // Catch: Throwable -> L9
        mVideoLibExceptionHashMap.put("dr7", Long.valueOf(r5));     // Catch: Throwable -> L9
        mVideoLibExceptionHashMap.put("dr3", "0");     // Catch: Throwable -> L9
        mVideoLibExceptionHashMap.put("dr11", VideoDataStatUtil.getCurrentTime());     // Catch: Throwable -> L9
        mVideoLibExceptionHashMap.put("tableName", "mobilevideoexceptionstatist");     // Catch: Throwable -> L9
        mVideoLibExceptionHashMap.putAll(r7);     // Catch: Throwable -> L9
        YMFLog.error(this, "[Procedur]", "exception data:" + mVideoLibExceptionHashMap.toString());     // Catch: Throwable -> L9
        r0.onPassthroughDataUp(2, 1, mVideoLibExceptionHashMap);     // Catch: Throwable -> L9
    L7:
        monitor-exit(this);
        return;
    L6:
        YMFLog.error(this, "[Procedur]", "IYYVideoLib2YCloud is null");     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    @NonNull
    public synchronized void pushDecodeExceptionDataStat(String r4, String r5, String r6) {
        monitor-enter(this);
        IYYVideoLib2YCloud r0 = YYVideoSDK.getInstance().getYYVideoLib2YCloudListener();     // Catch: Throwable -> L9
        if (r0 == null) goto L6;
        HashMap r1 = new HashMap();     // Catch: Throwable -> L9
        r1.put("dr5", r5);     // Catch: Throwable -> L9
        r1.put("dr6", VideoDataStatUtil.toURLEncoded(r6));     // Catch: Throwable -> L9
        mVideoLibExceptionHashMap.put("dr4", Integer.valueOf(VideoDataStatUtil.getVideoEncodeId()));     // Catch: Throwable -> L9
        mVideoLibExceptionHashMap.put("dr7", 1001);     // Catch: Throwable -> L9
        mVideoLibExceptionHashMap.put("dr3", r4);     // Catch: Throwable -> L9
        mVideoLibExceptionHashMap.put("dr11", VideoDataStatUtil.getCurrentTime());     // Catch: Throwable -> L9
        mVideoLibExceptionHashMap.put("tableName", "mobilevideoexceptionstatist");     // Catch: Throwable -> L9
        mVideoLibExceptionHashMap.putAll(r1);     // Catch: Throwable -> L9
        YMFLog.error(this, "[Procedur]", "exception data:" + mVideoLibExceptionHashMap.toString());     // Catch: Throwable -> L9
        r0.onPassthroughDataUp(2, 1, mVideoLibExceptionHashMap);     // Catch: Throwable -> L9
    L7:
        monitor-exit(this);
        return;
    L6:
        YMFLog.error(this, "[Procedur]", "IYYVideoLib2YCloud is null");     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    public void setDecoderDTS(String r3) {
        mVideoLibExceptionHashMap.put("dr10", r3);
    }

    public void setDecoderPTS(String r3) {
        mVideoLibExceptionHashMap.put("dr9", r3);
    }

    public void setDecoderResolution(String r3) {
        mVideoLibExceptionHashMap.put("dr12", r3);
    }
}
