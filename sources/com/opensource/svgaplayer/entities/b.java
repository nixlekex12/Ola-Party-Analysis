package com.opensource.svgaplayer.entities;

import android.graphics.Path;
import java.util.StringTokenizer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    @NotNull
    private final String a;

    @Nullable
    private Path b;

    public b(@NotNull String r8) {
        Intrinsics.checkNotNullParameter(r8, "originValue");
        if (h.U(r8, ",", false, 2, null) == false) goto L5;
        r8 = h.J(r8, ",", " ", false, 4, null);
    L5:
        this.a = r8;
    }

    private final void b(Path r16, String r17, StringTokenizer r18) {
        float r1 = 0.0f;
        float r2 = 0.0f;
        float r3 = 0.0f;
        float r4 = 0.0f;
        float r5 = 0.0f;
        float r6 = 0.0f;
        int r10 = 0;
    L73:
        if (r18.hasMoreTokens() == false) goto L27;
        String r11 = r18.nextToken();     // Catch: Exception -> L28
        Intrinsics.checkNotNullExpressionValue(r11, "s");     // Catch: Exception -> L28
        if (r11.length() != 0) goto L8;
        boolean r12 = true;
    L9:
        if (r12 == true) goto L73;
        if (r10 != 0) goto L12;
        r1 = Float.parseFloat(r11);     // Catch: Exception -> L28
    L12:
        if (r10 != 1) goto L15;
        r2 = Float.parseFloat(r11);     // Catch: Exception -> L28
    L15:
        if (r10 != 2) goto L18;
        r3 = Float.parseFloat(r11);     // Catch: Exception -> L28
    L18:
        if (r10 != 3) goto L21;
        r4 = Float.parseFloat(r11);     // Catch: Exception -> L28
    L21:
        if (r10 != 4) goto L24;
        r5 = Float.parseFloat(r11);     // Catch: Exception -> L28
    L24:
        if (r10 != 5) goto L26;
        r6 = Float.parseFloat(r11);     // Catch: Exception -> L28
    L26:
        r10 = r10 + 1;
        goto L73
    L8:
        r12 = false;
    L27:
        float r13 = r1;
        float r14 = r2;
        float r15 = r3;
        float r19 = r4;
        com.opensource.svgaplayer.utils.c r0 = new com.opensource.svgaplayer.utils.c(0.0f, 0.0f, 0.0f);
        if (Intrinsics.c(r17, "M") == false) goto L33;
        r16.moveTo(r13, r14);
        r0 = new com.opensource.svgaplayer.utils.c(r13, r14, 0.0f);
    L35:
        com.opensource.svgaplayer.utils.c r110 = r0;
    L37:
        if (Intrinsics.c(r17, "L") == false) goto L40;
        r16.lineTo(r13, r14);
    L43:
        if (Intrinsics.c(r17, "C") == false) goto L46;
        r16.cubicTo(r13, r14, r15, r19, r5, r6);
    L49:
        if (Intrinsics.c(r17, "Q") == false) goto L52;
        r16.quadTo(r13, r14, r15, r19);
    L55:
        if (Intrinsics.c(r17, "H") == false) goto L58;
        r16.lineTo(r13, r110.b());
    L61:
        if (Intrinsics.c(r17, "V") == false) goto L64;
        r16.lineTo(r110.a(), r13);
    L67:
        if (Intrinsics.c(r17, "Z") == false) goto L70;
    L68:
        r16.close();
        return;
    L70:
        if (Intrinsics.c(r17, "z") == true) goto L68;
        return;
    L64:
        if (Intrinsics.c(r17, "v") == false) goto L67;
        r16.rLineTo(0.0f, r13);
        goto L67
    L58:
        if (Intrinsics.c(r17, "h") == false) goto L61;
        r16.rLineTo(r13, 0.0f);
        goto L61
    L52:
        if (Intrinsics.c(r17, "q") == false) goto L55;
        r16.rQuadTo(r13, r14, r15, r19);
        goto L55
    L46:
        if (Intrinsics.c(r17, "c") == false) goto L49;
        r16.rCubicTo(r13, r14, r15, r19, r5, r6);
        goto L49
    L40:
        if (Intrinsics.c(r17, "l") == false) goto L43;
        r16.rLineTo(r13, r14);
        goto L43
    L33:
        if (Intrinsics.c(r17, "m") == false) goto L35;
        r16.rMoveTo(r13, r14);
        r110 = new com.opensource.svgaplayer.utils.c(r0.a() + r13, r0.b() + r14, 0.0f);
        goto L37
    }

    public final void a(@NotNull Path r9) {
        Intrinsics.checkNotNullParameter(r9, "toPath");
        Path r0 = this.b;
        if (r0 == null) goto L6;
        r9.set(r0);
        return;
    L6:
        Path r1 = new Path();
        StringTokenizer r2 = new StringTokenizer(this.a, "MLHVCSQRAZmlhvcsqraz", true);
        String r3 = "";
    L8:
        if (r2.hasMoreTokens() == false) goto L23;
        String r5 = r2.nextToken();
        Intrinsics.checkNotNullExpressionValue(r5, "segment");
        if (r5.length() != 0) goto L12;
        boolean r6 = true;
    L13:
        if (r6 == true) goto L8;
        if (c.a().contains(r5) == true) goto L17;
        b(r1, r3, new StringTokenizer(r5, " "));
        goto L8
    L17:
        if (Intrinsics.c(r5, "Z") == false) goto L19;
    L20:
        b(r1, r5, new StringTokenizer("", ""));
    L21:
        r3 = r5;
        goto L8
    L19:
        if (Intrinsics.c(r5, "z") == false) goto L21;
    L12:
        r6 = false;
        goto L13
    L23:
        this.b = r1;
        r9.set(r1);
    }
}
