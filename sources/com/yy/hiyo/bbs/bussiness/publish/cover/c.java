package com.yy.hiyo.bbs.bussiness.publish.cover;

import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.media.MediaMetadataRetriever$BitmapParams;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c {
    public static /* bridge */ /* synthetic */ Bitmap a(MediaMetadataRetriever r0, int r1, MediaMetadataRetriever$BitmapParams r2) {
        return r0.getFrameAtIndex(r1, r2);
    }
}
