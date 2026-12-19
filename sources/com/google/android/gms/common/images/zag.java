package com.google.android.gms.common.images;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Asserts;
import com.google.android.gms.internal.base.zam;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zag {
    final zad zaa;
    protected int zab;

    public zag(Uri r2, int r3) {
        this.zaa = new zad(r2);
        this.zab = r3;
    }

    protected abstract void zaa(@Nullable Drawable r1, boolean r2, boolean r3, boolean r4);

    final void zab(Context r1, zam r2, boolean r3) {
        int r4 = this.zab;
        if (r4 == 0) goto L5;
        Drawable r5 = r1.getResources().getDrawable(r4);
    L6:
        zaa(r5, r3, false, false);
        return;
    L5:
        r5 = null;
        goto L6
    }

    final void zac(Context r1, Bitmap r2, boolean r3) {
        Asserts.checkNotNull(r2);
        zaa(new BitmapDrawable(r1.getResources(), r2), false, false, true);
    }
}
