package com.yy.transvod.player.core;

import android.content.Context;
import android.util.Log;
import com.yy.hiyo.aab.aop.a;
import com.yy.transvod.player.PlayerOptions;
import com.yy.transvod.player.common.AVStream;
import com.yy.transvod.player.common.AVframe;
import com.yy.transvod.player.common.AudioSendStamp;
import com.yy.transvod.player.common.MixAudioExtraInfo;
import com.yy.transvod.player.common.MixVideoExtraInfo;
import com.yy.transvod.player.common.NetRequestStatusInfo;
import com.yy.transvod.player.common.VideoExtraInfo;
import com.yy.transvod.player.log.TLog;
import com.yy.transvod.player.mediacodec.NativeFfmpeg;
import com.yy.transvod.player.mediacodec.NativeIttiam;

/* JADX INFO: loaded from: classes10.dex */
public class TransVodManager {
    private static boolean mLoadLibSuccess = true;
    private Context mContext;
    private volatile TransVodProxy mTransVodProxy;
    private NetStatManager mVodNetMgr;

    static {
        Log.i("TransVodManager", "loadLibrary: yydec265");     // Catch: UnsatisfiedLinkError -> L5
        a.d("yydec265");     // Catch: UnsatisfiedLinkError -> L5
        Log.i("TransVodManager", "loadLibrary: ffmpeg-neon");     // Catch: UnsatisfiedLinkError -> L5
        a.d("ffmpeg-neon");     // Catch: UnsatisfiedLinkError -> L5
        Log.i("TransVodManager", "loadLibrary: transvod");     // Catch: UnsatisfiedLinkError -> L5
        a.d("transvod");     // Catch: UnsatisfiedLinkError -> L5
        return;
    L5:
        e = move-exception;
        TLog.error("TransVodManager", "LoadLibrary failed, UnsatisfiedLinkError " + e.getMessage());
        mLoadLibSuccess = false;
    }

    public TransVodManager() {
        init();
    }

    public TransVodManager(Context r1, PlayerOptions r2) {
        init();
        this.mContext = r1;
    }

    public static boolean getLoadLibSuccess() {
        return mLoadLibSuccess;
    }

    private void init() {
        if (mLoadLibSuccess == true) goto L5;
        return;
    L5:
        Log.i("TransVodManager", "TLog.setLevel()");
        TransVodProxy.nativeClassInit();
        AVframe.nativeClassInit();
        AVStream.nativeClassInit();
        NativeFfmpeg.nativeClassInit();
        NativeIttiam.nativeClassInit();
        VideoExtraInfo.nativeClassInit();
        MixVideoExtraInfo.nativeClassInit();
        MixAudioExtraInfo.nativeClassInit();
        NetRequestStatusInfo.nativeClassInit();
        AudioSendStamp.nativeClassInit();
    }

    public static void loadSoLibForAabMode() {
        Log.i("TransVodManager", "loadSoLibForAabMode : mLoadLibSuccess = " + mLoadLibSuccess);
        if (mLoadLibSuccess == true) goto L11;
        Log.i("TransVodManager", "loadLibrary: yydec265");     // Catch: UnsatisfiedLinkError -> L6
        a.d("yydec265");     // Catch: UnsatisfiedLinkError -> L6
        Log.i("TransVodManager", "loadLibrary: ffmpeg-neon");     // Catch: UnsatisfiedLinkError -> L6
        a.d("ffmpeg-neon");     // Catch: UnsatisfiedLinkError -> L6
        Log.i("TransVodManager", "loadLibrary: transvod");     // Catch: UnsatisfiedLinkError -> L6
        a.d("transvod");     // Catch: UnsatisfiedLinkError -> L6
        mLoadLibSuccess = true;     // Catch: UnsatisfiedLinkError -> L6
        return;
    L6:
        e = move-exception;
        TLog.error("TransVodManager", "LoadLibrary failed, UnsatisfiedLinkError " + e.getMessage());
        return;
    }

    public TransVodProxy newVodProxy(int r3, PlayerOptions r4) {
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L4:
        if (this.mTransVodProxy != null) goto L6;
        this.mTransVodProxy = new TransVodProxy(null, r3, r4);     // Catch: Throwable -> L12
    L6:
        monitor-exit(this);     // Catch: Throwable -> L12
        if (this.mVodNetMgr != null) goto L11;
        NetStatManager r5 = new NetStatManager(this.mContext, this);
        this.mVodNetMgr = r5;
        r5.init();
    L11:
        return this.mTransVodProxy;
    }

    public void notifyNetChange(int r2) {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.mTransVodProxy == null) goto L6;
        this.mTransVodProxy.networkChanged(r2);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);     // Catch: Throwable -> L8
    }

    public void releaseVodProxy() {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.mTransVodProxy == null) goto L6;
        this.mTransVodProxy.release();     // Catch: Throwable -> L11
        this.mTransVodProxy = null;     // Catch: Throwable -> L11
    L6:
        monitor-exit(this);     // Catch: Throwable -> L11
        NetStatManager r0 = this.mVodNetMgr;
        if (r0 == null) goto L16;
        r0.deInit();
        this.mVodNetMgr = null;
        return;
    }

    public synchronized void stopForRelease() {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.mTransVodProxy == null) goto L6;
        this.mTransVodProxy.stop(true);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
    }
}
