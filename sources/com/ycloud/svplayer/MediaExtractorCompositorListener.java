package com.ycloud.svplayer;

import android.media.MediaFormat;

/* JADX INFO: loaded from: classes5.dex */
public interface MediaExtractorCompositorListener {
    void onExtractorAdd(String r1, MediaExtractor r2, MediaFormat r3);

    void onExtractorChanged(MediaFormat r1, MediaFormat r2, MediaFormat r3, MediaExtractor r4, boolean r5);
}
