package com.yy.transvod.player.mediafilter;

import com.yy.transvod.player.common.IQueue;
import com.yy.transvod.player.core.IVodMessageHandler;
import com.yy.transvod.player.mediacodec.MediaSample;

/* JADX INFO: loaded from: classes10.dex */
public interface IMediaFilter {
    void config(String r1, Object r2, int r3, boolean r4);

    IQueue<MediaSample> createInputQueue();

    IQueue<MediaSample> createOutputQueue();

    void handlerror(int r1);

    boolean isFilterEnabled();

    void pause(int r1);

    void processClear();

    void processMediaSample(MediaSample r1);

    void release();

    void resume(int r1);

    void setFilterEnable(boolean r1);

    void setMediaSource(String r1);

    void setMessageHandler(IVodMessageHandler r1);

    void setVolume(int r1);

    void setup();

    void stop();
}
