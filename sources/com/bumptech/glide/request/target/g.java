package com.bumptech.glide.request.target;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class g {
    public g() {
    }

    @NonNull
    public <Z> l<ImageView, Z> a(@NonNull ImageView r3, @NonNull Class<Z> r4) {
        if (Bitmap.class.equals(r4) == false) goto L7;
        return new b(r3);
    L7:
        if (Drawable.class.isAssignableFrom(r4) == false) goto L11;
        return new e(r3);
    L11:
        throw new IllegalArgumentException("Unhandled class: " + r4 + ", try .as*(Class).transcode(ResourceTranscoder)");
    }
}
