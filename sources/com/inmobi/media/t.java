package com.inmobi.media;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Display;
import android.widget.RelativeLayout;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public abstract class t {

    @NotNull
    public final RelativeLayout a;

    @NotNull
    public va b;
    public float c;
    public boolean d;

    public t(@NotNull RelativeLayout r2) {
        Intrinsics.checkNotNullParameter(r2, "adBackgroundView");
        this.a = r2;
        this.b = wa.a(w3.a.h());
        this.c = 1.0f;
    }

    public abstract void a();

    public void a(@NotNull va r2) {
        Intrinsics.checkNotNullParameter(r2, "orientation");
        this.b = r2;
    }

    public abstract void b();

    public abstract void c();

    public abstract void d();

    public final void e() {
        if (this.c != 1.0f) goto L5;
        boolean r0 = true;
    L7:
        if (r0 == false) goto L11;
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(-1, -1);
        r1.addRule(10);
        this.a.setLayoutParams(r1);
        return;
    L11:
        if (this.d == false) goto L16;
        w3 r2 = w3.a;
        Context r5 = this.a.getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "adBackgroundView.context");
        Intrinsics.checkNotNullParameter(r5, "context");
        Display r3 = r2.a(r5);
        if (r3 == null) goto L18;
        DisplayMetrics r4 = new DisplayMetrics();
        r3.getRealMetrics(r4);
        w3.a r6 = new w3.a(r4.widthPixels, r4.heightPixels);
    L20:
        w3.a r7 = r6;
    L21:
        Objects.toString(this.b);
        if (wa.b(this.b) == false) goto L24;
        RelativeLayout.LayoutParams r8 = new RelativeLayout.LayoutParams(kotlin.math.a.b(r7.a * this.c), -1);
        r8.addRule(9);
    L25:
        this.a.setLayoutParams(r8);
        return;
    L24:
        RelativeLayout.LayoutParams r9 = new RelativeLayout.LayoutParams(-1, kotlin.math.a.b(r7.b * this.c));
        r9.addRule(10);
        r8 = r9;
    L18:
        r7 = w3.c;
        goto L21
    L16:
        w3 r10 = w3.a;
        Context r11 = this.a.getContext();
        Intrinsics.checkNotNullExpressionValue(r11, "adBackgroundView.context");
        Intrinsics.checkNotNullParameter(r11, "context");
        Display r12 = r10.a(r11);
        if (r12 == null) goto L18;
        DisplayMetrics r13 = new DisplayMetrics();
        r12.getMetrics(r13);
        r6 = new w3.a(r13.widthPixels, r13.heightPixels);
        goto L20
    L5:
        r0 = false;
        goto L7
    }

    public abstract void f();

    public abstract void g();
}
