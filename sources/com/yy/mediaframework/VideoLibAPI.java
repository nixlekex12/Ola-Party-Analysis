package com.yy.mediaframework;

import android.content.Context;

/* JADX INFO: loaded from: classes8.dex */
public class VideoLibAPI {
    private static VideoLibAPI sInstance;
    private YMFLiveAPI mVideoPublisher;

    static {
    }

    private VideoLibAPI() {
        this.mVideoPublisher = YMFLiveAPI.getInstance();
    }

    public static VideoLibAPI instance() {
        if (sInstance != null) goto L15;
        monitor-enter(VideoLibAPI.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (sInstance != null) goto L9;
        sInstance = new VideoLibAPI();     // Catch: Throwable -> L11
    L9:
        monitor-exit(VideoLibAPI.class);     // Catch: Throwable -> L11
    L15:
        return sInstance;
    }

    public YMFLiveAPI getPublisher() {
        return this.mVideoPublisher;
    }

    public boolean initVideoLib(long r8, long r10, Context r12) {
        YYVideoSDK.getInstance().initSDK(r12, "1", "Demo", "0.1", "Demo", "yyvideolib");
        return true;
    }
}
