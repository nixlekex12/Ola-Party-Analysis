package com.ycloud.mediacodec.engine;

import android.media.MediaFormat;

/* JADX INFO: loaded from: classes4.dex */
public interface TrackTranscoder {
    MediaFormat getDeterminedFormat();

    long getWrittenPresentationTimeUs();

    boolean isFinished();

    void release();

    void setDuration(float r1);

    void setMediaTime(float r1, float r2);

    void setSnapshotFrequency(float r1);

    void setSnapshotPath(String r1);

    void setup();

    boolean stepPipeline();
}
