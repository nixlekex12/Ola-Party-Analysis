package com.ycloud.mediafilters;

import android.media.MediaFormat;

/* JADX INFO: loaded from: classes4.dex */
public interface IMediaSession {
    void audioMgrCleanup();

    void glMgrCleanup();

    void setInputAudioFormat(MediaFormat r1);

    void setInputVideoFormat(MediaFormat r1);
}
