package com.yy.weight.extensions;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@RequiresApi
public final class m extends ViewOutlineProvider {
    private final int a;
    private final int b;
    private final float c;
    private final boolean d;
    private final float e;

    public m(@Px int r1, @Px int r2, float r3, boolean r4, float r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.e = r5;
    }

    public /* synthetic */ m(int r4, int r5, float r6, boolean r7, float r8, int r9, DefaultConstructorMarker r10) {
        boolean r0 = false;
        if ((r9 & 1) == 0) goto L5;
        int r11 = 0;
    L7:
        if ((r9 & 2) == 0) goto L9;
        int r1 = 0;
    L11:
        if ((r9 & 4) == 0) goto L13;
        float r2 = 0.5f;
    L15:
        if ((r9 & 8) != 0) goto L19;
        r0 = r7;
    L19:
        if ((r9 & 16) == 0) goto L21;
        r8 = com.yy.base.extensions.b.a(8).floatValue();
    L21:
        float r12 = r8;
        this(r11, r1, r2, r0, r12);
        return;
    L13:
        r2 = r6;
        goto L15
    L9:
        r1 = r5;
        goto L11
    L5:
        r11 = r4;
        goto L7
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(@NotNull View r8, @NotNull Outline r9) {
        Intrinsics.checkNotNullParameter(r8, "view");
        Intrinsics.checkNotNullParameter(r9, "outline");
        r9.setAlpha(this.c);
        if (this.d == false) goto L5;
        r9.setRoundRect(this.a, this.b, r8.getWidth(), r8.getHeight(), this.e);
        return;
    L5:
        r9.setRect(this.a, this.b, r8.getWidth(), r8.getHeight());
    }
}
