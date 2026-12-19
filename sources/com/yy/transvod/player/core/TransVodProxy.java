package com.yy.transvod.player.core;

import android.content.Context;
import android.os.Build;
import android.os.Message;
import com.yy.transvod.player.PlayerOptions;
import com.yy.transvod.player.common.AVStream;
import com.yy.transvod.player.common.AVframe;
import com.yy.transvod.player.common.AudioSendStamp;
import com.yy.transvod.player.common.NetRequestStatusInfo;
import com.yy.transvod.player.common.VodConst;
import com.yy.transvod.player.log.TLog;
import com.yy.transvod.player.mediacodec.MediaSample;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes10.dex */
public class TransVodProxy {
    private boolean isQuit;
    private AtomicInteger mCurrentState;
    private int mLogCounter;
    private int mMediaCodec;
    private long mNativeHandle;
    private int mPlayerUID;
    private int mSourceFormat;
    private WeakReference<ITransVodListener> mTransVodHandlerRef;
    private WeakReference<IVodMessageHandler> mVodMessageHandler;

    public interface ITransVodListener {
        void onAVStream(String r1, AVStream r2, boolean r3);

        void onAudioFrameData(AVframe r1, boolean r2);

        void onMediaInfo(boolean r1, boolean r2);

        void onVideoFrameData(AVframe r1, boolean r2, boolean r3);
    }

    TransVodProxy(Context r10, int r11, PlayerOptions r12) {
        this.mTransVodHandlerRef = new WeakReference(null);
        this.mVodMessageHandler = new WeakReference(null);
        this.mCurrentState = new AtomicInteger(1);
        this.mLogCounter = 0;
        this.mNativeHandle = 0;
        this.isQuit = false;
        this.mSourceFormat = 0;
        this.mMediaCodec = 1;
        this.mPlayerUID = r11;
        this.mMediaCodec = r12.videoCodec;
        String r7 = r12.cacheDirectory;
        this.mNativeHandle = nativeSetup(Build.MODEL.replace(' ', '_'), String.format("%s-%s", new Object[]{Build.VERSION.RELEASE, Integer.valueOf(Build.VERSION.SDK_INT)}), "test", String.format("%d", new Object[]{Integer.valueOf(r11)}), r7, r12.playerMode);
    }

    static native void nativeClassInit();

    static native String nativeGetVersion();

    private native void nativeRelease(long r1);

    private native long nativeSetup(String r1, String r2, String r3, String r4, String r5, int r6);

    private native void native_appInbackground(long r1, boolean r3);

    private native void native_error(long r1, int r3);

    private native void native_networkChanged(long r1, int r3);

    private native void native_pause(long r1);

    private native void native_play(long r1, String r3, int r4, int r5, int r6, int r7, boolean r8, int r9);

    private native void native_report(long r1, MediaSample r3);

    private native void native_reportAudioSendStamp(long r1, AudioSendStamp[] r3, int r4);

    private native void native_report_array(long r1, MediaSample[] r3);

    private native void native_resume(long r1);

    private native void native_seekTo(long r1, float r3);

    private native void native_setCacheTime(long r1, long r3, long r5, long r7);

    private native void native_setDashLiveMode(long r1, int r3);

    private native void native_setNumberOfLoops(long r1, int r3);

    private native void native_setQuality(long r1, int r3);

    private native void native_stop(long r1, boolean r3);

    private native void native_updateAVDelta(long r1, long r3, long r5);

    private void onAVStream(String r5, AVStream r6, boolean r7) {
        int r0 = this.mCurrentState.get();
        ITransVodListener r1 = this.mTransVodHandlerRef.get();
        if (r1 != null) goto L5;
        return;
    L5:
        if (r0 == 2) goto L9;
        if (r0 == 4) goto L9;
        TLog.error(this, String.format("TransVodProxy unexpected data. mCurrentState:%s, source:%s", new Object[]{VodConst.PLAYER_STATE_TXT[r0], r5}));
        return;
    L9:
        this.mCurrentState.set(4);
        r1.onAVStream(r5, r6, r7);
    }

    private void onAudioFrameData(AVframe r4, boolean r5) {
        int r0 = this.mCurrentState.get();
        ITransVodListener r1 = this.mTransVodHandlerRef.get();
        if (r1 != null) goto L5;
        r4.freeData();
        TLog.error(this, "TransVodProxy ITransVodListener is null");
        return;
    L5:
        if (r0 != 4) goto L7;
        r1.onAudioFrameData(r4, r5);
        return;
    L7:
        r4.freeData();
        int r6 = this.mLogCounter;
        this.mLogCounter = r6 + 1;
        if ((r6 % 100) != 0) goto L13;
        TLog.warn(this, "TransVodProxy mCurrentState:" + VodConst.PLAYER_STATE_TXT[r0]);
        return;
    }

    private void onMediaInfo(boolean r5, boolean r6) {
        int r0 = this.mCurrentState.get();
        ITransVodListener r1 = this.mTransVodHandlerRef.get();
        if (r1 != null) goto L5;
        return;
    L5:
        if (r0 != 4) goto L7;
        r1.onMediaInfo(r5, r6);
        return;
    L7:
        TLog.error(this, String.format("TransVodProxy unexpected data. mCurrentState:%s, hasAudio %d hasVideo %d", new Object[]{VodConst.PLAYER_STATE_TXT[r0], Boolean.valueOf(r5), Boolean.valueOf(r6)}));
    }

    private void onNativeCallback(String r3, int r4, int r5, int r6) {
        IVodMessageHandler r0 = this.mVodMessageHandler.get();
        if (r0 == null) goto L6;
        r0.handleMessage(Message.obtain(null, r4, r5, r6, r3));
        return;
    }

    private void onNativeCatonTimes(int r3, int[] r4) {
        IVodMessageHandler r0 = this.mVodMessageHandler.get();
        if (r0 == null) goto L6;
        r0.handleMessage(Message.obtain(null, r3, r4));
        return;
    }

    private void onNativeDashCallback(String r3, int r4) {
        IVodMessageHandler r0 = this.mVodMessageHandler.get();
        if (r0 == null) goto L6;
        r0.handleMessage(Message.obtain(null, r4, r3));
        return;
    }

    private void onNativeNetRequestStatusCallback(int r3, String r4, int r5, NetRequestStatusInfo r6) {
        IVodMessageHandler r7 = this.mVodMessageHandler.get();
        if (r7 == null) goto L6;
        r7.handleMessage(Message.obtain(null, r3, r5, 0, r6));
        return;
    }

    private void onNativeSpeedCallback(int r4, boolean r5, int r6, int r7) {
        IVodMessageHandler r0 = this.mVodMessageHandler.get();
        if (r0 == null) goto L6;
        r0.handleMessage(Message.obtain(null, r4, r6, r7, new Boolean(r5)));
        return;
    }

    private void onNativeVideoCacheCompleted(int r2, String r3, String r4) {
        IVodMessageHandler r5 = this.mVodMessageHandler.get();
        if (r5 == null) goto L6;
        r5.handleMessage(Message.obtain(null, r2, r4));
        return;
    }

    private void onStatics(int r6, byte[] r7) {
        IVodMessageHandler r0 = this.mVodMessageHandler.get();
        if (r0 == null) goto L6;
        r0.handleMessage(Message.obtain(null, 5009, r6, 0, new String(r7)));
        return;
    }

    private void onVideoFrameData(AVframe r4, boolean r5, boolean r6) {
        int r0 = this.mCurrentState.get();
        ITransVodListener r1 = this.mTransVodHandlerRef.get();
        if (r1 != null) goto L5;
        r4.freeData();
        TLog.error(this, "TransVodProxy ITransVodListener is null");
        return;
    L5:
        if (r0 != 4) goto L7;
        r1.onVideoFrameData(r4, r5, r6);
        return;
    L7:
        r4.freeData();
        int r7 = this.mLogCounter;
        this.mLogCounter = r7 + 1;
        if ((r7 % 100) != 0) goto L13;
        TLog.warn(this, "TransVodProxy mCurrentState:" + VodConst.PLAYER_STATE_TXT[r0]);
        return;
    }

    public void appInbackground(boolean r3) {
        native_appInbackground(this.mNativeHandle, r3);
    }

    public void error(int r3) {
        native_error(this.mNativeHandle, r3);
    }

    public int getSourceFormat() {
        return this.mSourceFormat;
    }

    public boolean isVideoSWCodec() {
        if (this.mMediaCodec != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public void networkChanged(int r3) {
        native_networkChanged(this.mNativeHandle, r3);
    }

    public void notifyAudioStamp(ArrayList<AudioSendStamp> r5) {
        if (this.mCurrentState.get() == 4) goto L5;
        return;
    L5:
        if (r5.isEmpty() == true) goto L14;
        int r0 = r5.size();
        AudioSendStamp[] r1 = new AudioSendStamp[r0];
        int r2 = 0;
    L8:
        if (r2 >= r5.size()) goto L10;
        r1[r2] = r5.get(r2);
        r2 = r2 + 1;
        goto L8
    L10:
        native_reportAudioSendStamp(this.mNativeHandle, r1, r0);
        return;
    }

    public void pause() {
        native_pause(this.mNativeHandle);
    }

    public void play(String r12, int r13, int r14, int r15, int r16, boolean r17, long r18, int r20) {
        if (this.isQuit == false) goto L6;
        TLog.info(this, "TransVodProxy play is already quit");
        return;
    L6:
        this.mSourceFormat = r14;
        this.mCurrentState.set(2);
        native_play(this.mNativeHandle, r12, r13, r14, r15, r16, r17, r20);
    }

    public void registerHandler(ITransVodListener r2) {
        this.mTransVodHandlerRef = new WeakReference(r2);
    }

    public void release() {
        TLog.info(this, "transVodProxy release");
        nativeRelease(this.mNativeHandle);
        this.mNativeHandle = 0;
        this.isQuit = true;
    }

    public void report(MediaSample r3) {
        if (this.mCurrentState.get() != 4) goto L6;
        native_report(this.mNativeHandle, r3);
        return;
    }

    public void report(MediaSample[] r3) {
        if (this.mCurrentState.get() != 4) goto L6;
        native_report_array(this.mNativeHandle, r3);
        return;
    }

    public void resume() {
        native_resume(this.mNativeHandle);
    }

    public void seekTo(float r3) {
        native_seekTo(this.mNativeHandle, r3);
    }

    public void setCacheTime(long r10, long r12, long r14) {
        native_setCacheTime(this.mNativeHandle, r10, r12, r14);
    }

    public void setDashLiveMode(int r3) {
        native_setDashLiveMode(this.mNativeHandle, r3);
    }

    public void setMessageHandler(IVodMessageHandler r2) {
        this.mVodMessageHandler = new WeakReference(r2);
    }

    public void setNumberOfLoops(int r3) {
        native_setNumberOfLoops(this.mNativeHandle, r3);
    }

    public void setQuality(int r3) {
        native_setQuality(this.mNativeHandle, r3);
    }

    public void stop(boolean r3) {
        this.mCurrentState.set(1);
        native_stop(this.mNativeHandle, r3);
    }

    public void unregissterHandler(ITransVodListener r2) {
        this.mTransVodHandlerRef = new WeakReference(null);
    }

    public void updateAVDelta(long r10, long r12) {
        if (this.mCurrentState.get() != 4) goto L6;
        native_updateAVDelta(this.mNativeHandle, r10, r12);
        return;
    }
}
