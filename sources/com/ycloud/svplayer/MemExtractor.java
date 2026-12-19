package com.ycloud.svplayer;

import android.media.MediaFormat;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public interface MemExtractor {
    boolean advance();

    long getCachedDuration();

    int getSampleFlags();

    long getSampleTime();

    int getSampleTrackIndex();

    MediaFormat getTrackFormat(int r1);

    int readSampleData(ByteBuffer r1, int r2);

    void seekTo(long r1, int r3);

    void selectTrack(int r1);

    void setUseType(int r1);

    void unselectTrack(int r1);
}
