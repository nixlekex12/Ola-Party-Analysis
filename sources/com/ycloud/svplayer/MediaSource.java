package com.ycloud.svplayer;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public interface MediaSource {
    MediaExtractor getAudioExtractor() throws IOException;

    MediaExtractor getVideoExtractor() throws IOException;
}
