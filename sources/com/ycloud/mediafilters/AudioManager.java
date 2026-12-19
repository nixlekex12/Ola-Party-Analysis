package com.ycloud.mediafilters;

import android.os.Handler;
import android.os.HandlerThread;
import com.ycloud.toolbox.log.c;
import com.yy.base.taskexecutor.hook.b;
import com.yy.base.taskexecutor.hook.f;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class AudioManager {
    public static final String TAG = "AudioManager";
    private HandlerThread mAudioThread;
    private ArrayList<AbstractYYMediaFilter> mFilterArray;
    private Handler mHandler;
    private IMediaSession mMediaSession;

    static {
    }

    public AudioManager() {
        this.mFilterArray = new ArrayList();
        this.mMediaSession = null;
        b r0 = new b("ymrsdk_" + TAG, "\u200bcom.ycloud.mediafilters.AudioManager", "com.ycloud.mediafilters.AudioManager#<init>");
        this.mAudioThread = r0;
        f.h(r0, "\u200bcom.ycloud.mediafilters.AudioManager").start();
        this.mHandler = new Handler(this.mAudioThread.getLooper());
    }

    static /* synthetic */ IMediaSession access$000(AudioManager r0) {
        return r0.mMediaSession;
    }

    static /* synthetic */ HandlerThread access$100(AudioManager r0) {
        return r0.mAudioThread;
    }

    public boolean post(Runnable r3) {
        return this.mHandler.post(r3);
    L4:
        th = move-exception;
        c.e(this, "[exception] AudioManager PostRunnable exeception:" + th.toString());
        return false;
    }

    public void quit() {
        c.l(TAG, "[tracer] quit AudioManager thread.");
        this.mHandler.post(new AnonymousClass1(this));
    }

    public void registerFilter(AbstractYYMediaFilter r3) {
        ArrayList<AbstractYYMediaFilter> r0 = this.mFilterArray;
        monitor-enter(r0);
        this.mFilterArray.add(r3);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void setMediaSession(IMediaSession r1) {
        this.mMediaSession = r1;
    }
}
