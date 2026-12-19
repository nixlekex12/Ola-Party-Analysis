package com.applovin.impl;

import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.util.ArrayDeque;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
abstract class jp {
    private static hp a(hp r2, Map r3) {
    L2:
        if (r2 == null) goto L9;
        kp r0 = a(r2.f, r2.c(), r3);
        if (r0 == null) goto L8;
        if (r0.i() != 1) goto L8;
        return r2;
    L8:
        r2 = r2.j;
        goto L2
    L9:
        return null;
    }

    public static kp a(kp r3, String[] r4, Map r5) {
        int r0 = 0;
        if (r3 != null) goto L17;
        if (r4 != null) goto L8;
        return null;
    L8:
        if (r4.length != 1) goto L12;
        return (kp) r5.get(r4[0]);
    L12:
        if (r4.length <= 1) goto L28;
        kp r6 = new kp();
        int r1 = r4.length;
    L14:
        if (r0 >= r1) goto L16;
        r6.a((kp) r5.get(r4[r0]));
        r0 = r0 + 1;
        goto L14
    L16:
        return r6;
    L28:
        return r3;
    L17:
        if (r4 != null) goto L19;
    L22:
        if (r4 == null) goto L28;
        if (r4.length <= 1) goto L28;
        int r2 = r4.length;
    L26:
        if (r0 >= r2) goto L28;
        r3.a((kp) r5.get(r4[r0]));
        r0 = r0 + 1;
        goto L26
    L19:
        if (r4.length != 1) goto L22;
        return r3.a((kp) r5.get(r4[0]));
    }

    static String a(String r2) {
        return r2.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " ");
    }

    public static void a(Spannable r8, int r9, int r10, kp r11, hp r12, Map r13, int r14) {
        if (r11.k() == (-1)) goto L6;
        r8.setSpan(new StyleSpan(r11.k()), r9, r10, 33);
    L6:
        if (r11.q() == false) goto L9;
        r8.setSpan(new StrikethroughSpan(), r9, r10, 33);
    L9:
        if (r11.r() == false) goto L12;
        r8.setSpan(new UnderlineSpan(), r9, r10, 33);
    L12:
        if (r11.p() == false) goto L15;
        mk.a(r8, new ForegroundColorSpan(r11.b()), r9, r10, 33);
    L15:
        if (r11.o() == false) goto L18;
        mk.a(r8, new BackgroundColorSpan(r11.a()), r9, r10, 33);
    L18:
        if (r11.c() == null) goto L21;
        mk.a(r8, new TypefaceSpan(r11.c()), r9, r10, 33);
    L21:
        if (r11.n() == null) goto L35;
        yn r0 = (yn) a1.a(r11.n());
        int r6 = r0.a;
        if (r6 != (-1)) goto L30;
        if (r14 == 2) goto L28;
        if (r14 == 1) goto L28;
        r6 = 1;
    L29:
        int r15 = 1;
    L31:
        int r1 = r0.c;
        if (r1 != (-2)) goto L34;
        r1 = 1;
    L34:
        mk.a(r8, new zn(r6, r15, r1), r9, r10, 33);
    L28:
        r6 = 3;
        goto L29
    L30:
        r15 = r0.b;
    L35:
        int r16 = r11.i();
        if (r16 == 2) goto L43;
        if (r16 != 3) goto L39;
    L41:
        Object r17 = new m6();
    L42:
        r8.setSpan(r17, r9, r10, 33);
    L64:
        if (r11.m() == false) goto L66;
        mk.a(r8, new la(), r9, r10, 33);
    L66:
        int r18 = r11.e();
        if (r18 == 1) goto L73;
        if (r18 == 2) goto L72;
        if (r18 != 3) goto L76;
        Object r19 = new RelativeSizeSpan(r11.d() / 100.0f);
    L74:
        mk.a(r8, r19, r9, r10, 33);
        return;
    L76:
        return;
    L72:
        r19 = new RelativeSizeSpan(r11.d());
        goto L74
    L73:
        r19 = new AbsoluteSizeSpan((int) r11.d(), true);
        goto L74
    L39:
        if (r16 == 4) goto L41;
    L43:
        hp r110 = a(r12, r13);
        if (r110 == null) goto L64;
        hp r111 = b(r110, r13);
        if (r111 == null) goto L64;
        if (r111.a() == 1) goto L52;
    L62:
        kc.c("TtmlRenderUtil", "Skipping rubyText node without exactly one text child.");
        goto L64
    L52:
        if (r111.a(0).b == null) goto L62;
        String r2 = (String) yp.a(r111.a(0).b);
        kp r112 = a(r111.f, r111.c(), r13);
        if (r112 == null) goto L56;
        int r113 = r112.h();
    L57:
        if (r113 != (-1)) goto L61;
        kp r114 = a(r110.f, r110.c(), r13);
        if (r114 == null) goto L61;
        r113 = r114.h();
    L61:
        r17 = new ui(r2, r113);
        goto L42
    L56:
        r113 = -1;
        goto L57
    }

    static void a(SpannableStringBuilder r3) {
        int r0 = r3.length() - 1;
    L3:
        if (r0 < 0) goto L7;
        if (r3.charAt(r0) != ' ') goto L7;
        r0 = r0 - 1;
    L7:
        if (r0 >= 0) goto L9;
        return;
    L9:
        if (r3.charAt(r0) == '\n') goto L15;
        r3.append('\n');
        return;
    }

    private static hp b(hp r3, Map r4) {
        ArrayDeque r0 = new ArrayDeque();
        r0.push(r3);
    L4:
        if (r0.isEmpty() == true) goto L13;
        hp r5 = (hp) r0.pop();
        kp r1 = a(r5.f, r5.c(), r4);
        if (r1 != null) goto L8;
    L10:
        int r2 = r5.a() - 1;
    L11:
        if (r2 < 0) goto L4;
        r0.push(r5.a(r2));
        r2 = r2 - 1;
        goto L11
    L8:
        if (r1.i() != 3) goto L10;
        return r5;
    L13:
        return null;
    }
}
