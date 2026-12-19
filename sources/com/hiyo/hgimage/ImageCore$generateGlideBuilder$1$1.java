package com.hiyo.hgimage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.engine.s;
import com.hiyo.hgimage.api.ImageData;
import com.hiyo.hgimage.glide.RuntimeContextKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes.dex */
public final class ImageCore$generateGlideBuilder$1$1<T> implements com.bumptech.glide.request.h<T> {
    final /* synthetic */ ImageData<T> a;

    ImageCore$generateGlideBuilder$1$1(ImageData<T> r1) {
        this.a = r1;
    }

    public static /* synthetic */ void a(ImageData r0, Object r1, boolean r2, DataSource r3) {
        h(r0, r1, r2, r3);
    }

    public static /* synthetic */ void b(ImageData r0, GlideException r1) {
        g(r0, r1);
    }

    public static /* synthetic */ void d(ImageData r0, GlideException r1) {
        e(r0, r1);
    }

    private static final void e(final ImageData r2, GlideException r3) {
        Intrinsics.checkNotNullParameter(r2, "$data");
        ImageCore.w(ImageCore.a, r2, r3, new ImageCore$generateGlideBuilder$1$1$onLoadFailed$command$1$1(r2));
    }

    private static final void g(ImageData r3, GlideException r4) {
        Intrinsics.checkNotNullParameter(r3, "$data");
        com.hiyo.hgimage.api.g<T> r0 = r3.r();
        Exception r5 = r4;
        if (r0 == null) goto L9;
        if (r4 != null) goto L7;
        r5 = new Exception("Load fail,url: " + r3.s());
    L7:
        r0.onLoadFailed(r5);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void h(ImageData r1, Object r2, boolean r3, DataSource r4) {
        Intrinsics.checkNotNullParameter(r1, "$data");
        com.hiyo.hgimage.api.g<T> r5 = r1.r();
        if (r5 == null) goto L6;
        r5.onResourceReady(r2, r3, r4);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bumptech.glide.request.h
    public boolean c(final T r17, @Nullable Object r18, @Nullable com.bumptech.glide.request.target.k<T> r19, @Nullable final DataSource r20, final boolean r21, @Nullable s r22) {
        Object r1 = this.a.s();
        if (this.a.E() == true) goto L5;
    L20:
        com.hiyo.hgimage.glide.m r8 = RuntimeContextKt.d();
        final ImageData<T> r2 = this.a;
        com.hiyo.hgimage.glide.m.a.a(r8, 0, new o(r2, r17, r21, r20), 1, null);
        com.hiyo.hgimage.glide.j r3 = RuntimeContextKt.e();
        if (r3 == null) goto L23;
        r3.debug("HGImageLoader", "loadBitmap onReady: " + r1);
    L23:
        ImageCore.v(ImageCore.a, this.a, r17, true, r20, r22);
        if (this.a.I() == false) goto L28;
        return true;
    L28:
        return com.bumptech.glide.request.g.b(this, r17, r18, r19, r20, r21, r22);
    L5:
        if ((r1 instanceof String) == false) goto L20;
        if ((r17 instanceof Bitmap) == false) goto L14;
        a r4 = b.a();
        if (r4 == null) goto L20;
        c r5 = r4.g();
        if (r5 == null) goto L20;
        r5.a((String) r1, (Bitmap) r17);
        goto L20
    L14:
        if ((r17 instanceof Drawable) == false) goto L20;
        a r6 = b.a();
        if (r6 == null) goto L20;
        c r7 = r6.g();
        if (r7 == null) goto L20;
        r7.b((String) r1, (Drawable) r17);
        goto L20
    }

    @Override // com.bumptech.glide.request.h
    public boolean f(@Nullable final GlideException r7, @Nullable Object r8, @Nullable com.bumptech.glide.request.target.k<T> r9, boolean r10) {
        ImageCore r11 = ImageCore.a;
        ImageCore.u(r11, this.a, r7);
        if (ImageCore.r(r11, this.a.f(), this.a, r7) == false) goto L5;
        final ImageData<T> r12 = this.a;
        ImageCore.s(r11, new m(r12, r7), this.a);
        ImageCore.t(r11, this.a, r7);
        return false;
    L5:
        com.hiyo.hgimage.glide.j r13 = RuntimeContextKt.e();
        if (r13 == null) goto L8;
        r13.debug("HGImageLoader", "handleLoadFail, check can not retry, url: " + this.a.s() + ", exception: " + r7);
    L8:
        com.hiyo.hgimage.glide.m r0 = RuntimeContextKt.d();
        final ImageData<T> r14 = this.a;
        com.hiyo.hgimage.glide.m.a.a(r0, 0, new n(r14, r7), 1, null);
        return false;
    }

    @Override // com.bumptech.glide.request.h
    public /* synthetic */ boolean j(Object r1, Object r2, com.bumptech.glide.request.target.k r3, DataSource r4, boolean r5) {
        return com.bumptech.glide.request.g.a(this, r1, r2, r3, r4, r5);
    }
}
