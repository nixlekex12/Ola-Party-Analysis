package com.inmobi.ads;

import androidx.annotation.UiThread;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public interface PreloadManager {
    @UiThread
    void load();

    @UiThread
    void preload();
}
