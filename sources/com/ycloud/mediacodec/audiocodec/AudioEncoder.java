package com.ycloud.mediacodec.audiocodec;

import com.ycloud.ymrmodel.YYMediaSample;

/* JADX INFO: loaded from: classes4.dex */
public interface AudioEncoder {
    void init() throws Exception;

    int pushToEncoder(YYMediaSample r1) throws Exception;

    void releaseEncoder();

    void setEncodeListener(AudioEncodeListener r1);

    void stopAudioRecord();
}
