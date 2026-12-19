package com.ycloud.mediarecord;

import android.os.Bundle;
import com.ycloud.api.common.g;
import com.ycloud.api.process.b;
import com.ycloud.toolbox.log.c;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class MediaBase {
    private float initProgress;
    private int mExcuteCmdId;
    private IFfmpegCallback mFfmpegCallBack;
    private boolean mIsCancel;
    protected b mMediaListener;
    private MediaNative mMediaNative;
    private int mTotalFrame;
    private final AtomicBoolean misCmdExecuting;

    public MediaBase() {
        this.misCmdExecuting = new AtomicBoolean(false);
        this.mExcuteCmdId = 0;
        this.mIsCancel = false;
        this.initProgress = 0.0f;
        this.mFfmpegCallBack = new AnonymousClass1(this);
        this.mMediaNative = new MediaNative();
    }

    static /* synthetic */ void access$000(MediaBase r0, Bundle r1) {
        r0.processEvent(r1);
    }

    private String mediaProcess(String r11) {
        String r0 = new String();
        long r1 = 1000;
    L4:
        if (isFFMpegRunning() == false) goto L14;
        Thread.sleep(10);     // Catch: Exception -> L8
    L10:
        c.l("MediaBase", "Another FFmpeg task is running! Wait ...  cmd: " + r11);
        r1 = r1 - 10;
        if (r1 > 0) goto L4;
        c.e("MediaBase", "Another FFmpeg task is running! Wait 1000 ms Timeout !!!");
        return String.valueOf(2);
    L8:
        e = move-exception;
        c.e("MediaBase", "Exception: " + e.getMessage());
        goto L10
    L14:
        AtomicBoolean r2 = this.misCmdExecuting;
        monitor-enter(r2);
        MediaNative r3 = this.mMediaNative;     // Catch: Throwable -> L36
        if (r3 == null) goto L19;
        r3.resetMediaProcessNative();     // Catch: Throwable -> L36
    L19:
        monitor-exit(r2);     // Catch: Throwable -> L36
        if (this.misCmdExecuting.compareAndSet(false, true) == true) goto L23;
        r0 = Integer.toString(2);
    L26:
        AtomicBoolean r12 = this.misCmdExecuting;
        monitor-enter(r12);
        MediaNative r4 = this.mMediaNative;     // Catch: Throwable -> L33
        if (r4 == null) goto L31;
        r4.resetMediaProcessNative();     // Catch: Throwable -> L33
    L31:
        monitor-exit(r12);     // Catch: Throwable -> L33
        return r0;
    L33:
        th = move-exception;
        throw th;
    L23:
        if (this.mMediaNative == null) goto L26;
        MediaNative.setFfmpegCallback(this.mFfmpegCallBack);
        r0 = this.mMediaNative.mediaProcessNative(this.mExcuteCmdId, r11);
        MediaNative.setFfmpegCallback(null);
        this.misCmdExecuting.set(false);
    L36:
        th = move-exception;
        throw th;
    }

    private void processEvent(Bundle r8) {
        int r0 = r8.getInt("frame_num", -1);
        int r1 = this.mTotalFrame;
        if (r1 == 0) goto L5;
        float r2 = r0 / r1;
    L6:
        r8.putFloat("progress", r2);
        if (r2 < 1.0d) goto L9;
        return;
    L9:
        if (this.mMediaListener != null) goto L11;
        return;
    L11:
        if (Float.compare(this.initProgress, 0.0f) == 0) goto L13;
        float r9 = this.initProgress;
        r2 = (r2 * ((1.0f - r9) / 1.0f)) + r9;
    L13:
        c.l("MediaBase", " onProgress : " + r2);
        this.mMediaListener.onProgress(r2);
        return;
    L5:
        r2 = 0.0f;
        goto L6
    }

    public void cancel() {
        AtomicBoolean r0 = this.misCmdExecuting;
        monitor-enter(r0);
        c.l("MediaBase", "cancelMediaProcessNative in" + getClass().getSimpleName());     // Catch: Throwable -> L8
        this.mMediaNative.cancelMediaProcessNative();     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        this.mIsCancel = true;
        return;
    L8:
        th = move-exception;
        throw th;
    }

    protected boolean executeCmd(String r9) {
        boolean r1 = false;
        this.mIsCancel = false;
        if (r9.length() <= 3000) goto L12;
        int r2 = 0;
    L6:
        if (r2 >= r9.length()) goto L14;
        int r3 = r2 + 3000;
        if (r3 >= r9.length()) goto L10;
        StringBuilder r5 = new StringBuilder();
        r5.append("execute cmd");
        r5.append(r2);
        r5.append(":");
        String r4 = r9.substring(r2, r3);
    L11:
        r5.append(r4);
        c.l("MediaBase", r5.toString());
        r2 = r3;
        goto L6
    L10:
        r5 = new StringBuilder();
        r5.append("execute cmd");
        r5.append(r2);
        r5.append(":");
        r4 = r9.substring(r2, r9.length());
    L14:
        if (g.c() == false) goto L41;
        MediaNative.mediaSetProgressIntervalNative(20000);
    L41:
        int r6 = Integer.parseInt(mediaProcess(r9));     // Catch: NumberFormatException -> L36
        if (r6 != 0) goto L21;
        r1 = true;
    L21:
        if (this.mIsCancel == false) goto L23;
    L40:
    L39:
        return r1;
    L23:
        if (this.mMediaListener == null) goto L40;
        if (r6 == (-1)) goto L34;
        if (r6 == 0) goto L33;
        if (r6 != 1) goto L29;
        c.e("MediaBase", "execute cmd fail");     // Catch: NumberFormatException -> L36
        this.mMediaListener.onError(1, "execute cmd fail cmd:" + r9);     // Catch: NumberFormatException -> L36
        goto L40
    L29:
        if (r6 != 2) goto L40;
        c.v("MediaBase", "another cmd is running!!!");     // Catch: NumberFormatException -> L36
        this.mMediaListener.onError(2, "another cmd is running!!!");     // Catch: NumberFormatException -> L36
        goto L40
    L33:
        c.l("MediaBase", "execute cmd success");     // Catch: NumberFormatException -> L36
        this.mMediaListener.a();     // Catch: NumberFormatException -> L36
        goto L40
    L34:
        c.e("MediaBase", "execute cmd error");     // Catch: NumberFormatException -> L36
        this.mMediaListener.onError(-1, "execute cmd error cmd:" + r9);     // Catch: NumberFormatException -> L36
    L36:
        c.e("MediaBase", "execute cmd fail with unknown result");
        b r0 = this.mMediaListener;
        if (r0 == null) goto L39;
        r0.onError(1, "execute cmd fail with unknown result");
        goto L39
    L12:
        c.l("MediaBase", "execute cmd:" + r9);
        goto L14
    }

    public boolean isFFMpegProcessCancelled() {
        AtomicBoolean r0 = this.misCmdExecuting;
        monitor-enter(r0);
        boolean r1 = MediaNative.mediaIsFFmpegProcessCancelledNative();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public boolean isFFMpegRunning() {
        return MediaNative.mediaIsFFmpegRunningNative();
    }

    public void release() {
        this.mMediaNative.release();
    }

    protected void setExcuteCmdId(int r1) {
        this.mExcuteCmdId = r1;
    }

    public void setInitializeProgress(float r1) {
        this.initProgress = r1;
    }

    public void setMediaListener(b r1) {
        this.mMediaListener = r1;
    }

    public void setMediaNativeProgressIntervalTime(long r3) {
        MediaNative.mediaSetProgressIntervalNative(r3 * 1000);
    }

    protected void setTotalFrame(int r1) {
        this.mTotalFrame = r1;
    }

    public void setVideoGpuFilter(VideoGpuFilter r2) {
        this.mMediaNative.setVideoGpuFilter(r2);
    }
}
