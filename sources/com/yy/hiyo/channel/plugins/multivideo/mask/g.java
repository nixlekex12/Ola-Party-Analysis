package com.yy.hiyo.channel.plugins.multivideo.mask;

import android.view.View;
import com.yy.hiyo.channel.cbase.widget.GalleryLayoutManager;

/* JADX INFO: loaded from: classes7.dex */
public class g implements GalleryLayoutManager.d {
    public g() {
    }

    @Override // com.yy.hiyo.channel.cbase.widget.GalleryLayoutManager.d
    public void a(GalleryLayoutManager r2, View r3, float r4) {
        r3.setPivotX(r3.getWidth() / 2.0f);
        r3.setPivotY(r3.getHeight() / 2.0f);
        float r5 = 1.0f - (Math.abs(r4) * 0.179f);
        if (Float.isNaN(r5) == false) goto L5;
        return;
    L5:
        if (Float.isInfinite(r5) == true) goto L10;
        r3.setScaleX(r5);
        r3.setScaleY(r5);
        return;
    }
}
