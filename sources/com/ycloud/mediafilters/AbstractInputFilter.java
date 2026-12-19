package com.ycloud.mediafilters;

import com.ycloud.api.process.b;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public class AbstractInputFilter extends AbstractYYMediaFilter {
    protected MediaBufferQueue mAudioOutputBufferQueue;
    protected AtomicReference<b> mMediaListener;
    protected IMediaSession mMediaSession;
    protected MediaBufferQueue mVideoOutputBufferQueue;

    public AbstractInputFilter() {
        this.mMediaListener = new AtomicReference(null);
    }

    public void setAudioOutputQueue(MediaBufferQueue r1) {
        this.mAudioOutputBufferQueue = r1;
    }

    public void setMediaListener(b r2) {
        this.mMediaListener = new AtomicReference(r2);
    }

    public void setMediaSession(IMediaSession r1) {
        this.mMediaSession = r1;
    }

    public void setVideoOutputQueue(MediaBufferQueue r1) {
        this.mVideoOutputBufferQueue = r1;
    }

    public void start() {
    }

    public void stop() {
    }

    public void videoSeekTo(long r1) {
    }
}
