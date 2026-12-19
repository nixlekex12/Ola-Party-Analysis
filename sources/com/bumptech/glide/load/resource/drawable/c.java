package com.bumptech.glide.load.resource.drawable;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.j;

/* JADX INFO: loaded from: classes.dex */
public final class c extends j<c, Drawable> {
    public c() {
    }

    @NonNull
    public static c j() {
        return new c().g();
    }

    @NonNull
    public static c k(@NonNull com.bumptech.glide.request.transition.c r1) {
        return new c().i(r1);
    }

    @NonNull
    public c g() {
        return h(new com.bumptech.glide.request.transition.c.a());
    }

    @NonNull
    public c h(@NonNull com.bumptech.glide.request.transition.c.a r1) {
        return i(r1.a());
    }

    @NonNull
    public c i(@NonNull com.bumptech.glide.request.transition.c r1) {
        return f(r1);
    }
}
