package com.applovin.impl;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.applovin.exoplayer2.common.base.Charsets;
import com.inmobi.commons.core.configs.AdConfig;
import java.nio.charset.Charset;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class mp extends bk {
    private final yg o;
    private final boolean p;
    private final int q;
    private final int r;
    private final String s;
    private final float t;
    private final int u;

    public mp(List r7) {
        super("Tx3gDecoder");
        this.o = new yg();
        String r2 = "sans-serif";
        boolean r3 = true;
        if (r7.size() == 1) goto L5;
    L19:
        this.q = 0;
        this.r = -1;
        this.s = "sans-serif";
        this.p = false;
        this.t = 0.85f;
        this.u = -1;
        return;
    L5:
        if (((byte[]) r7.get(0)).length != 48) goto L7;
    L8:
        byte[] r8 = (byte[]) r7.get(0);
        this.q = r8[24];
        this.r = ((((r8[26] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((r8[27] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16)) | ((r8[28] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | (r8[29] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        if ("Serif".equals(yp.a(r8, 43, r8.length - 43)) == false) goto L11;
        r2 = "serif";
    L11:
        this.s = r2;
        int r0 = r8[25] * 20;
        this.u = r0;
        if ((r8[0] & 32) != 0) goto L15;
        r3 = false;
    L15:
        this.p = r3;
        if (r3 == false) goto L18;
        this.t = yp.a(((r8[11] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((r8[10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) / r0, 0.0f, 0.95f);
        return;
    L18:
        this.t = 0.85f;
        return;
    L7:
        if (((byte[]) r7.get(0)).length != 53) goto L19;
        goto L8
    }

    private static String a(yg r3) {
        if (r3.a() < 2) goto L5;
        boolean r0 = true;
    L6:
        a(r0);
        int r1 = r3.C();
        if (r1 != 0) goto L11;
        return "";
    L11:
        if (r3.a() < 2) goto L19;
        char r2 = r3.f();
        if (r2 != 65279) goto L15;
    L16:
        Charset r4 = Charsets.UTF_16;
    L18:
        return r3.a(r1, r4);
    L15:
        if (r2 == 65534) goto L16;
    L19:
        r4 = Charsets.UTF_8;
        goto L18
    L5:
        r0 = false;
        goto L6
    }

    private static void a(SpannableStringBuilder r0, int r1, int r2, int r3, int r4, int r5) {
        if (r1 == r2) goto L5;
        int r6 = (r1 & 255) << 24;
        r0.setSpan(new ForegroundColorSpan((r1 >>> 8) | r6), r3, r4, r5 | 33);
        return;
    }

    private static void a(SpannableStringBuilder r1, String r2, int r3, int r4) {
        if (r2 == "sans-serif") goto L6;
        r1.setSpan(new TypefaceSpan(r2), r3, r4, 16711713);
        return;
    }

    private void a(yg r9, SpannableStringBuilder r10) {
        if (r9.a() < 12) goto L5;
        boolean r0 = true;
    L6:
        a(r0);
        int r1 = r9.C();
        int r2 = r9.C();
        r9.g(2);
        int r3 = r9.w();
        r9.g(1);
        int r11 = r9.j();
        if (r2 <= r10.length()) goto L9;
        kc.d("Tx3gDecoder", "Truncating styl end (" + r2 + ") to cueText.length() (" + r10.length() + ").");
        int r4 = r10.length();
    L10:
        if (r1 < r4) goto L13;
        kc.d("Tx3gDecoder", "Ignoring styl with start (" + r1 + ") >= end (" + r4 + ").");
        return;
    L13:
        int r6 = r4;
        b(r10, r3, this.q, r1, r6, 0);
        a(r10, r11, this.r, r1, r6, 0);
        return;
    L9:
        r4 = r2;
        goto L10
    L5:
        r0 = false;
        goto L6
    }

    private static void a(boolean r1) {
        if (r1 == false) goto L5;
        return;
    L5:
        throw new ml("Unexpected subtitle format.");
    }

    private static void b(SpannableStringBuilder r5, int r6, int r7, int r8, int r9, int r10) {
        if (r6 == r7) goto L30;
        int r11 = r10 | 33;
        boolean r1 = true;
        if ((r6 & 1) == 0) goto L6;
        boolean r12 = true;
    L8:
        if ((r6 & 2) == 0) goto L10;
        boolean r2 = true;
    L11:
        if (r12 == true) goto L13;
        if (r2 == false) goto L20;
        StyleSpan r3 = new StyleSpan(2);
    L18:
        r5.setSpan(r3, r8, r9, r11);
    L20:
        if ((r6 & 4) != 0) goto L23;
        r1 = false;
    L23:
        if (r1 == false) goto L25;
        r5.setSpan(new UnderlineSpan(), r8, r9, r11);
    L25:
        if (r1 == true) goto L31;
        if (r12 == true) goto L32;
        if (r2 == true) goto L33;
        r5.setSpan(new StyleSpan(0), r8, r9, r11);
        return;
    L33:
        return;
    L32:
        return;
    L31:
        return;
    L13:
        if (r2 == false) goto L15;
        r3 = new StyleSpan(3);
        goto L18
    L15:
        r3 = new StyleSpan(1);
        goto L18
    L10:
        r2 = false;
        goto L11
    L6:
        r12 = false;
        goto L8
    }

    @Override // com.applovin.impl.bk
    protected kl a(byte[] r7, int r8, boolean r9) {
        this.o.a(r7, r8);
        String r10 = a(this.o);
        if (r10.isEmpty() == true) goto L5;
        SpannableStringBuilder r11 = new SpannableStringBuilder(r10);
        b(r11, this.q, 0, 0, r11.length(), 16711680);
        a(r11, this.r, -1, 0, r11.length(), 16711680);
        a(r11, this.s, 0, r11.length());
        float r12 = this.t;
    L8:
        if (this.o.a() < 8) goto L29;
        int r13 = this.o.d();
        int r1 = this.o.j();
        int r2 = this.o.j();
        boolean r5 = true;
        if (r2 != 1937013100) goto L19;
        if (this.o.a() >= 2) goto L15;
        r5 = false;
    L15:
        a(r5);
        int r3 = this.o.C();
        int r4 = 0;
    L16:
        if (r4 >= r3) goto L27;
        a(this.o, r11);
        r4 = r4 + 1;
    L27:
        this.o.f(r13 + r1);
        goto L8
    L19:
        if (r2 != 1952608120) goto L27;
        if (this.p == false) goto L27;
        if (this.o.a() >= 2) goto L26;
        r5 = false;
    L26:
        a(r5);
        r12 = yp.a(this.o.C() / this.u, 0.0f, 0.95f);
        goto L27
    L29:
        return new np(new z4.b().a(r11).a(r12, 0).a(0).a());
    L5:
        return np.b;
    }
}
