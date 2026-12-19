package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class e extends f<Drawable> {
    public e(ImageView r1) {
        super(r1);
    }

    @Override // com.bumptech.glide.request.target.f
    protected /* bridge */ /* synthetic */ void q(@Nullable Drawable r1) {
        s(r1);
    }

    protected void s(@Nullable Drawable r2) {
        ((ImageView) this.b).setImageDrawable(r2);
    }
}
