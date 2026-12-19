package com.bumptech.glide.request.transition;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public interface f<R> {

    public interface a {
        @Nullable
        Drawable c();

        void f(Drawable r1);

        View getView();
    }

    boolean a(R r1, a r2);
}
