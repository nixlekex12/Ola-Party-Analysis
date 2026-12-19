package com.opensource.svgaplayer;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.media.SoundPool;
import android.widget.ImageView;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class h extends Drawable {

    @NotNull
    private final z a;

    @NotNull
    private final SVGADynamicEntity b;
    private boolean c;
    private int d;

    @NotNull
    private ImageView.ScaleType e;

    @NotNull
    private final com.opensource.svgaplayer.drawer.b f;

    public h(@NotNull z r2) {
        Intrinsics.checkNotNullParameter(r2, "videoItem");
        this(r2, new SVGADynamicEntity());
    }

    public h(@NotNull z r2, @NotNull SVGADynamicEntity r3) {
        Intrinsics.checkNotNullParameter(r2, "videoItem");
        Intrinsics.checkNotNullParameter(r3, "dynamicItem");
        this.a = r2;
        this.b = r3;
        this.c = true;
        this.e = ImageView.ScaleType.MATRIX;
        this.f = new com.opensource.svgaplayer.drawer.b(r2, r3);
    }

    public final void a() {
        Iterator<T> r0 = this.a.o().iterator();
    L4:
        if (r0.hasNext() == false) goto L14;
        com.opensource.svgaplayer.entities.a r1 = (com.opensource.svgaplayer.entities.a) r0.next();
        Integer r2 = r1.b();
        if (r2 == null) goto L13;
        int r3 = r2.intValue();
        x r4 = x.a;
        if (r4.g() == false) goto L10;
        r4.m(r3);
        goto L13
    L10:
        SoundPool r5 = this.a.y();
        if (r5 == null) goto L13;
        r5.stop(r3);
    L13:
        r1.e(null);
        goto L4
    L14:
        this.a.b();
    }

    public final void b() {
        this.a.c();
    }

    public final boolean c() {
        return this.c;
    }

    public final int d() {
        return this.d;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NotNull Canvas r4) {
        Intrinsics.checkNotNullParameter(r4, "canvas");
        if (this.c == false) goto L5;
        return;
    L5:
        this.f.a(r4, this.d, this.e);
    }

    @NotNull
    public final SVGADynamicEntity e() {
        return this.b;
    }

    @NotNull
    public final z f() {
        return this.a;
    }

    public final void g(boolean r2) {
        if (this.c != r2) goto L5;
        return;
    L5:
        this.c = r2;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    public final void h(int r2) {
        if (this.d != r2) goto L5;
        return;
    L5:
        this.d = r2;
        invalidateSelf();
    }

    public final void i(@NotNull ImageView.ScaleType r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.e = r2;
    }

    public final void j() {
        Iterator<T> r0 = this.a.o().iterator();
    L4:
        if (r0.hasNext() == false) goto L13;
        Integer r1 = ((com.opensource.svgaplayer.entities.a) r0.next()).b();
        if (r1 == null) goto L4;
        int r2 = r1.intValue();
        x r3 = x.a;
        if (r3.g() == true) goto L9;
        SoundPool r4 = this.a.y();
        if (r4 == null) goto L4;
        r4.stop(r2);
        goto L4
    L9:
        r3.m(r2);
        goto L4
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int r1) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter r1) {
    }
}
