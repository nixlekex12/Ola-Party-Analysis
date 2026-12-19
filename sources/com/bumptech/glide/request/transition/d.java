package com.bumptech.glide.request.transition;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;

/* JADX INFO: loaded from: classes.dex */
public class d implements f<Drawable> {
    private final int a;
    private final boolean b;

    public d(int r1, boolean r2) {
        this.a = r1;
        this.b = r2;
    }

    @Override // com.bumptech.glide.request.transition.f
    public /* bridge */ /* synthetic */ boolean a(Drawable r1, f.a r2) {
        return b(r1, r2);
    }

    public boolean b(Drawable r5, f.a r6) {
        Drawable r0 = r6.c();
        if (r0 != null) goto L5;
        r0 = new ColorDrawable(0);
    L5:
        TransitionDrawable r2 = new TransitionDrawable(new Drawable[]{r0, r5});
        r2.setCrossFadeEnabled(this.b);
        r2.startTransition(this.a);
        r6.f(r2);
        return true;
    }
}
