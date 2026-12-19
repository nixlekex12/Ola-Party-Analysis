package com.applovin.exoplayer2.ui;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.RelativeSizeSpan;
import com.applovin.exoplayer2.common.base.Predicate;
import com.applovin.impl.a1;
import com.applovin.impl.vb;
import com.applovin.impl.z4;

/* JADX INFO: loaded from: classes.dex */
abstract class h {
    public static float a(int r2, float r3, int r4, int r5) {
        if (r3 != (-3.4028235E38f)) goto L5;
        return -3.4028235E38f;
    L5:
        if (r2 != 0) goto L7;
        float r6 = r5;
    L14:
        return r3 * r6;
    L7:
        if (r2 != 1) goto L9;
        r6 = r4;
        goto L14
    L9:
        if (r2 == 2) goto L11;
        return -3.4028235E38f;
    L11:
        return r3;
    }

    private static void a(Spannable r5, Predicate r6) {
        int r2 = 0;
        Object[] r0 = r5.getSpans(0, r5.length(), Object.class);
        int r1 = r0.length;
    L3:
        if (r2 >= r1) goto L8;
        Object r3 = r0[r2];
        if (r6.apply(r3) == false) goto L7;
        r5.removeSpan(r3);
    L7:
        r2 = r2 + 1;
        goto L3
    }

    public static void a(z4.b r2) {
        r2.b();
        if ((r2.e() instanceof Spanned) == true) goto L5;
    L8:
        b(r2);
        return;
    L5:
        if ((r2.e() instanceof Spannable) == true) goto L7;
        r2.a(SpannableString.valueOf(r2.e()));
    L7:
        a((Spannable) a1.a(r2.e()), new q());
        goto L8
    }

    private static /* synthetic */ boolean a(Object r0) {
        return !(r0 instanceof vb);
    }

    public static void b(z4.b r2) {
        r2.b(-3.4028235E38f, Integer.MIN_VALUE);
        if ((r2.e() instanceof Spanned) == true) goto L5;
        return;
    L5:
        if ((r2.e() instanceof Spannable) == true) goto L7;
        r2.a(SpannableString.valueOf(r2.e()));
    L7:
        a((Spannable) a1.a(r2.e()), new r());
    }

    private static /* synthetic */ boolean b(Object r1) {
        if ((r1 instanceof AbsoluteSizeSpan) == false) goto L5;
    L8:
        return true;
    L5:
        if ((r1 instanceof RelativeSizeSpan) == true) goto L8;
        return false;
    }

    public static /* synthetic */ boolean c(Object r0) {
        return b(r0);
    }

    public static /* synthetic */ boolean d(Object r0) {
        return a(r0);
    }
}
