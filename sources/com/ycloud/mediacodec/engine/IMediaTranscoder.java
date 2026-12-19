package com.ycloud.mediacodec.engine;

import com.ycloud.api.process.b;

/* JADX INFO: loaded from: classes4.dex */
public interface IMediaTranscoder {
    void cancel();

    void release();

    void setBitrate(int r1);

    void setBitrateRange(int r1, int r2, int r3);

    void setCrf(int r1);

    void setCropField(int r1, int r2, int r3, int r4);

    void setForceRotateAngle(float r1);

    void setFrameRate(int r1);

    void setGop(int r1);

    void setMediaListener(b r1);

    void setMediaTime(float r1, float r2);

    void setNoAudio(boolean r1);

    void setPath(String r1, String r2);

    void setSnapshotFileType(String r1);

    void setSnapshotFrequency(float r1);

    void setSnapshotPath(String r1);

    void setSnapshotPrefix(String r1);

    void setVideoSize(int r1, int r2);

    void transcode();
}
