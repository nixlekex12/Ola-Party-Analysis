package com.yy.weight.drawable;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class c extends b {

    @NotNull
    private final Drawable b;

    public c(@NotNull Drawable r2) {
        Intrinsics.checkNotNullParameter(r2, "drawable");
        super(r2);
        this.b = r2;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NotNull Canvas r5) {
        Intrinsics.checkNotNullParameter(r5, "canvas");
        r5.scale(-1.0f, 1.0f, getBounds().width() / 2.0f, getBounds().height() / 2.0f);
        this.b.draw(r5);
    }
}
