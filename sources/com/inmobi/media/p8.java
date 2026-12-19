package com.inmobi.media;

import android.graphics.Point;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public class p8 {

    @NotNull
    public Point a;

    @NotNull
    public Point b;

    @NotNull
    public Point c;

    @NotNull
    public Point d;

    @NotNull
    public String e;

    @NotNull
    public String f;

    @NotNull
    public String g;
    public float h;

    @NotNull
    public String i;

    @NotNull
    public String j;

    @Nullable
    public m9 k;

    public p8() {
        this.a = new Point(0, 0);
        this.c = new Point(0, 0);
        this.b = new Point(0, 0);
        this.d = new Point(0, 0);
        this.e = "none";
        this.f = "straight";
        this.h = 10.0f;
        this.i = "#ff000000";
        this.j = "#00000000";
        this.g = "fill";
        this.k = null;
    }

    public p8(int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9, @NotNull String r10, @NotNull String r11, @NotNull String r12, @NotNull String r13, @NotNull String r14, @Nullable m9 r15) {
        Intrinsics.checkNotNullParameter(r10, "contentMode");
        Intrinsics.checkNotNullParameter(r11, "borderStrokeStyle");
        Intrinsics.checkNotNullParameter(r12, "borderCornerStyle");
        Intrinsics.checkNotNullParameter(r13, "borderColor");
        Intrinsics.checkNotNullParameter(r14, "backgroundColor");
        this.a = new Point(r4, r5);
        this.b = new Point(r8, r9);
        this.c = new Point(r2, r3);
        this.d = new Point(r6, r7);
        this.e = r11;
        this.f = r12;
        this.h = 10.0f;
        this.g = r10;
        boolean r16 = true;
        if (r13.length() != 0) goto L5;
        boolean r17 = true;
    L6:
        if (r17 == false) goto L8;
        r13 = "#ff000000";
    L8:
        this.i = r13;
        if (r14.length() == 0) goto L12;
        r16 = false;
    L12:
        if (r16 == false) goto L14;
        r14 = "#00000000";
    L14:
        this.j = r14;
        this.k = r15;
        return;
    L5:
        r17 = false;
        goto L6
    }

    public /* synthetic */ p8(int r17, int r18, int r19, int r20, int r21, int r22, int r23, int r24, String r25, String r26, String r27, String r28, String r29, m9 r30, int r31) {
        if ((r31 & 256) == 0) goto L5;
        String r0 = "fill";
    L6:
        this(r17, r18, r19, r20, r21, r22, r23, r24, r0, r26, r27, r28, r29, r30);
        return;
    L5:
        r0 = null;
        goto L6
    }

    @Nullable
    public String a() {
        String r0 = this.j;
        Locale r1 = Locale.US;
        Intrinsics.checkNotNullExpressionValue(r1, "US");
        if (r0 == null) goto L7;
        String r2 = r0.toLowerCase(r1);
        Intrinsics.checkNotNullExpressionValue(r2, "(this as java.lang.String).toLowerCase(locale)");
        return r2;
    L7:
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }
}
