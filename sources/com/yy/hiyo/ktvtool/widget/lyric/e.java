package com.yy.hiyo.ktvtool.widget.lyric;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

/* JADX INFO: loaded from: classes8.dex */
public class e {
    public static Bitmap a(Context r2, int r3, int r4) {
        BitmapFactory.Options r0 = new BitmapFactory.Options();
        r0.inJustDecodeBounds = true;
        com.yy.base.memoryrecycle.b.m(r2.getResources(), r3, r0);
        r0.inJustDecodeBounds = false;
        r0.inDensity = r0.outWidth;
        r0.inTargetDensity = r4;
        return com.yy.base.memoryrecycle.b.m(r2.getResources(), r3, r0);
    }
}
