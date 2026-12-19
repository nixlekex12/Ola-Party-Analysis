package com.yy.hiyo.videorecord.video.preload.request;

import com.yy.transvod.downloader.MediaDownloader;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public interface a {
    void onDownloaderCompletion(@NotNull MediaDownloader r1, @NotNull String r2);

    void onDownloaderProgressUpdate(@NotNull MediaDownloader r1, @NotNull String r2, int r3, int r4);
}
