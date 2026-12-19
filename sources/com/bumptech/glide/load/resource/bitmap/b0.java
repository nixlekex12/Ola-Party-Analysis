package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b0 {
    public static /* bridge */ /* synthetic */ Bitmap a(MediaMetadataRetriever r0, long r1, int r3, int r4, int r5) {
        return r0.getScaledFrameAtTime(r1, r3, r4, r5);
    }
}
