package com.duowan.hiyo.dress.innner.business.page;

import android.widget.ImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
final class a {
    private final int a;

    @NotNull
    private final ImageView b;
    private final int c;
    private final int d;
    private boolean e;

    public a(int r2, @NotNull ImageView r3, int r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "view");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    public final boolean a() {
        return this.e;
    }

    public final void b(boolean r3) {
        if (this.e == r3) goto L10;
        ImageView r0 = this.b;
        if (r3 == false) goto L7;
        int r1 = this.d;
    L8:
        r0.setImageResource(r1);
        this.e = r3;
        return;
    L7:
        r1 = this.c;
        goto L8
    }
}
