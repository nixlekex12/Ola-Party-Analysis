package com.bumptech.glide.load.resource.drawable;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.o;
import com.bumptech.glide.load.engine.t;
import com.bumptech.glide.util.l;

/* JADX INFO: loaded from: classes.dex */
public abstract class b<T extends Drawable> implements t<T>, o {
    protected final T a;

    public b(T r1) {
        this.a = (T) l.d(r1);
    }

    @NonNull
    public final T c() {
        Drawable.ConstantState r0 = this.a.getConstantState();
        if (r0 != null) goto L7;
        return this.a;
    L7:
        return (T) r0.newDrawable();
    }

    @Override // com.bumptech.glide.load.engine.t
    @NonNull
    public /* bridge */ /* synthetic */ Object get() {
        return c();
    }

    @Override // com.bumptech.glide.load.engine.o
    public void initialize() {
        T r0 = this.a;
        if ((r0 instanceof BitmapDrawable) == false) goto L7;
        Bitmap r1 = ((BitmapDrawable) r0).getBitmap();
    L5:
        r1.prepareToDraw();
        return;
    L7:
        if ((r0 instanceof com.bumptech.glide.load.resource.gif.c) == false) goto L10;
        r1 = ((com.bumptech.glide.load.resource.gif.c) r0).e();
        goto L5
    }
}
