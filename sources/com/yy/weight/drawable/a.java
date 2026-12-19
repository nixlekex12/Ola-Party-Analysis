package com.yy.weight.drawable;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import com.yy.base.utils.e0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class a extends b {

    @NotNull
    private final Drawable b;

    public a(@NotNull Drawable r2) {
        Intrinsics.checkNotNullParameter(r2, "drawable");
        super(r2);
        this.b = r2;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NotNull Canvas r6) {
        Intrinsics.checkNotNullParameter(r6, "canvas");
        if (e0.i() == false) goto L5;
        r6.scale(-1.0f, 1.0f, getBounds().width() / 2.0f, getBounds().height() / 2.0f);
    L5:
        this.b.draw(r6);
    }
}
