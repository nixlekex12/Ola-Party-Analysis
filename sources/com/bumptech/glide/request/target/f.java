package com.bumptech.glide.request.target;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public abstract class f<Z> extends l<ImageView, Z> implements com.bumptech.glide.request.transition.f.a {

    @Nullable
    private Animatable j;

    public f(ImageView r1) {
        super(r1);
    }

    private void p(@Nullable Z r2) {
        if ((r2 instanceof Animatable) == false) goto L5;
        Animatable r3 = (Animatable) r2;
        this.j = r3;
        r3.start();
        return;
    L5:
        this.j = null;
    }

    private void r(@Nullable Z r1) {
        q(r1);
        p(r1);
    }

    @Override // com.bumptech.glide.request.transition.f.a
    @Nullable
    public Drawable c() {
        return ((ImageView) this.b).getDrawable();
    }

    @Override // com.bumptech.glide.request.target.l, com.bumptech.glide.request.target.a, com.bumptech.glide.request.target.k
    public void d(@Nullable Drawable r2) {
        super.d(r2);
        Animatable r0 = this.j;
        if (r0 == null) goto L5;
        r0.stop();
    L5:
        r(null);
        f(r2);
    }

    @Override // com.bumptech.glide.request.target.k
    public void e(@NonNull Z r1, @Nullable com.bumptech.glide.request.transition.f<? super Z> r2) {
        if (r2 != null) goto L4;
    L7:
        r(r1);
        return;
    L4:
        if (r2.a(r1, this) == false) goto L7;
        p(r1);
    }

    @Override // com.bumptech.glide.request.transition.f.a
    public void f(Drawable r2) {
        ((ImageView) this.b).setImageDrawable(r2);
    }

    @Override // com.bumptech.glide.request.target.l, com.bumptech.glide.request.target.a, com.bumptech.glide.request.target.k
    public void g(@Nullable Drawable r2) {
        super.g(r2);
        r(null);
        f(r2);
    }

    @Override // com.bumptech.glide.request.target.a, com.bumptech.glide.request.target.k
    public void i(@Nullable Drawable r2) {
        super.i(r2);
        r(null);
        f(r2);
    }

    @Override // com.bumptech.glide.request.target.a, com.bumptech.glide.manager.m
    public void onStart() {
        Animatable r0 = this.j;
        if (r0 == null) goto L6;
        r0.start();
        return;
    }

    @Override // com.bumptech.glide.request.target.a, com.bumptech.glide.manager.m
    public void onStop() {
        Animatable r0 = this.j;
        if (r0 == null) goto L6;
        r0.stop();
        return;
    }

    protected abstract void q(@Nullable Z r1);
}
