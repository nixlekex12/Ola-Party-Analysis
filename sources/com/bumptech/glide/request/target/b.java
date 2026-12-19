package com.bumptech.glide.request.target;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public class b extends f<Bitmap> {
    public b(ImageView r1) {
        super(r1);
    }

    @Override // com.bumptech.glide.request.target.f
    protected /* bridge */ /* synthetic */ void q(Bitmap r1) {
        s(r1);
    }

    protected void s(Bitmap r2) {
        ((ImageView) this.b).setImageBitmap(r2);
    }
}
