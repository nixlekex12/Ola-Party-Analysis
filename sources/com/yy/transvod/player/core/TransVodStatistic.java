package com.yy.transvod.player.core;

import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import com.yy.transvod.player.common.ModelsHelper;
import com.yy.transvod.player.log.TLog;
import com.yy.transvod.player.mediacodec.MediaSample;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public final class TransVodStatistic {
    private static final String[] TVSTAB_TEXT = null;
    private static long mBaselineTick;
    static int updateMuteTag;
    private boolean hasAudio;
    private boolean hasVideo;
    private AtomicLong mAudioDelta;
    private AtomicLong mAudioDts;
    private AudioManager mAudioManager;
    private long mDelta;
    private long mFixDelay;
    private int mFramesCounter;
    private boolean mIsMute;
    private AtomicLong mVideoDelta;
    private AtomicLong mVideoDts;
    private TransVodProxy mVodProxy;
    private ArrayList<MediaSample> reportList;

    static {
        TVSTAB_TEXT = new String[]{"Codec", "Seq", "Dts", "Pts", "Receive", "BeforeDecode", "AfterDecode", "BeforePresent", "AfterPresent"};
    }

    public TransVodStatistic(TransVodProxy r8, Context r9) {
        this.reportList = new ArrayList();
        this.mAudioDts = new AtomicLong(0);
        this.mAudioDelta = new AtomicLong(0);
        this.mVideoDts = new AtomicLong(0);
        this.mVideoDelta = new AtomicLong(0);
        this.hasAudio = false;
        this.hasVideo = false;
        this.mFramesCounter = 0;
        this.mDelta = 50;
        this.mVodProxy = r8;
        long r5 = getDeltaFormJsonFile();
        this.mDelta = r5;
        if (r5 != 0) goto L5;
        this.mDelta = ModelsHelper.getAudioHardwareDelay();
        TLog.warn(this, "jitter set avdelta " + this.mDelta);
    L5:
        String r10 = Build.MODEL;
        if (r10.equals("OPPO R9s") == false) goto L9;
        this.mFixDelay = 230;
    L11:
        TLog.warn(this, "mFixDelay = " + this.mFixDelay);
        this.mAudioManager = (AudioManager) r9.getSystemService("audio");
        return;
    L9:
        if (r10.equals("CPH1803") == false) goto L11;
        this.mFixDelay = 50;
        goto L11
    }

    public static int getDeltaFormJsonFile() {
        if (new File("/sdcard/transvod.json").exists() == true) goto L12;
        TLog.info("[vod-java]", "getDeltaFormJsonFile file not exist!!, /sdcard/transvod.json");
        return 0;
    L12:
        return new JSONObject(getJson("/sdcard/transvod.json")).getInt("avdelta");
    L9:
        e = move-exception;
        e.printStackTrace();
        return 0;
    }

    public static String getJson(String r3) {
        StringBuilder r0 = new StringBuilder();
        BufferedReader r1 = new BufferedReader(new InputStreamReader(new FileInputStream(new File(r3))));     // Catch: IOException -> L8
    L4:
        String r4 = r1.readLine();     // Catch: IOException -> L8
        if (r4 == null) goto L11;
        r0.append(r4);     // Catch: IOException -> L8
    L11:
        return r0.toString();
    L8:
        e = move-exception;
        e.printStackTrace();
        goto L11
    }

    public static void plant(MediaSample r4, int r5) {
        plant(r4, r5, System.currentTimeMillis() - mBaselineTick);
    }

    public static void plant(MediaSample r0, int r1, long r2) {
        switch(r1) {
            case 0: goto L14;
            case 1: goto L13;
            case 2: goto L12;
            case 3: goto L11;
            case 4: goto L10;
            case 5: goto L9;
            case 6: goto L8;
            case 7: goto L26;
            case 8: goto L7;
            case 9: goto L6;
            case 10: goto L5;
            case 11: goto L4;
            default: goto L26;
        };
    L4:
        r0.renderType = (int) r2;
        return;
    L5:
        r0.afterRenderTick = r2;
        return;
    L6:
        r0.beforeRenderTick = r2;
        return;
    L7:
        r0.pendingRenderQueueStamp = r2;
        return;
    L8:
        r0.afterDecodeTick = r2;
        return;
    L9:
        r0.beforeDecodeTick = r2;
        return;
    L10:
        r0.pendingDecodeQueueStamp = r2;
        return;
    L11:
        r0.pts = r2;
        return;
    L12:
        r0.dts = r2;
        return;
    L13:
        r0.seq = r2;
        return;
    L14:
        r0.codecType = (int) r2;
        return;
    }

    private void updateSilence() {
        int r0 = updateMuteTag + 1;
        updateMuteTag = r0;
        if (r0 > 1000) goto L5;
        return;
    L5:
        if (this.mAudioManager.getStreamVolume(3) != 0) goto L7;
        this.mIsMute = true;
    L8:
        updateMuteTag = 0;
        return;
    L7:
        this.mIsMute = false;
        goto L8
    }

    public long getAudioHardwareDelay() {
        return this.mDelta;
    }

    public long getCurAudioPts() {
        return this.mAudioDts.get();
    }

    public boolean report(MediaSample r17, boolean r18) {
        monitor-enter(this);
        boolean r3 = true;
        this.mFramesCounter++;     // Catch: Throwable -> L39
        if (r17.isAudio == false) goto L8;
        this.hasAudio = true;     // Catch: Throwable -> L39
        this.mAudioDts.set(r17.pts);     // Catch: Throwable -> L39
        AtomicLong r2 = this.mAudioDelta;     // Catch: Throwable -> L39
        long r4 = r17.afterRenderTick;     // Catch: Throwable -> L39
        long r6 = r17.pts;     // Catch: Throwable -> L39
    L7:
        r2.set(r4 - r6);     // Catch: Throwable -> L39
        long r5 = this.mAudioDelta.get() - this.mVideoDelta.get();     // Catch: Throwable -> L39
        int r9 = 0;
        if (this.mFramesCounter <= 30) goto L20;
        if (r18 == true) goto L13;
    L16:
        long r10 = this.mFixDelay + r5;     // Catch: Throwable -> L39
        this.mVodProxy.updateAVDelta(r10, 0);     // Catch: Throwable -> L39
        if (TLog.isDebug() == false) goto L19;
        TLog.traceLog(this, "[trace-av-sync]", " syncDelta = " + r10 + " fixDelay = " + this.mFixDelay + " mDelta = " + this.mDelta + " diffPts = " + (this.mVideoDts.get() - this.mAudioDts.get()) + " diffRendTime = " + ((this.mAudioDelta.get() + this.mAudioDts.get()) - (this.mVideoDelta.get() + this.mVideoDts.get())));     // Catch: Throwable -> L39
    L19:
        this.hasVideo = false;     // Catch: Throwable -> L39
        this.hasAudio = false;     // Catch: Throwable -> L39
        this.mFramesCounter = 0;     // Catch: Throwable -> L39
    L21:
        updateSilence();     // Catch: Throwable -> L39
        MediaSample r7 = MediaSample.alloc(0);     // Catch: Throwable -> L39
        r7.copyPerf(r17);     // Catch: Throwable -> L39
        r7.isMute = this.mIsMute;     // Catch: Throwable -> L39
        if (this.mAudioDelta.get() != 0) goto L24;
    L26:
        this.reportList.add(r7);     // Catch: Throwable -> L39
        if (r17.firstFrameOfStream == false) goto L29;
    L32:
        MediaSample[] r0 = new MediaSample[this.reportList.size()];     // Catch: Throwable -> L39
    L34:
        if (r9 >= this.reportList.size()) goto L36;
        r0[r9] = this.reportList.get(r9);     // Catch: Throwable -> L39
        r9 = r9 + 1;     // Catch: Throwable -> L39
        goto L34
    L36:
        this.mVodProxy.report(r0);     // Catch: Throwable -> L39
        this.reportList.clear();     // Catch: Throwable -> L39
    L37:
        monitor-exit(this);     // Catch: Throwable -> L39
        return r3;
    L29:
        if (r17.firstVideoRenderFrame == true) goto L32;
        if (this.reportList.size() <= 200) goto L37;
    L24:
        if (this.mVideoDelta.get() == 0) goto L26;
        r7.avDelta = r5;     // Catch: Throwable -> L39
        goto L26
    L13:
        if (this.hasAudio == false) goto L21;
        if (this.hasVideo == false) goto L21;
    L20:
        r3 = false;
        goto L21
    L8:
        this.hasVideo = true;     // Catch: Throwable -> L39
        this.mVideoDts.set(r17.pts);     // Catch: Throwable -> L39
        r2 = this.mVideoDelta;     // Catch: Throwable -> L39
        r4 = r17.afterRenderTick;     // Catch: Throwable -> L39
        r6 = r17.pts;     // Catch: Throwable -> L39
    L39:
        th = move-exception;
        throw th;
    }

    public void reset() {
        monitor-enter(this);
        this.reportList.clear();     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
