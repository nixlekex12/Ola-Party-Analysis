package com.tencent.tcr.sdk.api.data;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes4.dex */
public class CursorImageInfo {
    public Bitmap cursorBitmap;
    public int hotSpotX;
    public int hotSpotY;

    public CursorImageInfo(Bitmap r1, int r2, int r3) {
        this.cursorBitmap = r1;
        this.hotSpotX = r2;
        this.hotSpotY = r3;
    }
}
