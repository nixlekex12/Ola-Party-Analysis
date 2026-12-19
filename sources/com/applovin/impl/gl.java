package com.applovin.impl;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class gl extends bk {
    private static final Pattern q = null;
    private static final Pattern r = null;
    private final StringBuilder o;
    private final ArrayList p;

    static {
        q = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*");
        r = Pattern.compile("\\{\\\\.*?\\}");
    }

    public gl() {
        super("SubripDecoder");
        this.o = new StringBuilder();
        this.p = new ArrayList();
    }

    private static long a(Matcher r6, int r7) {
        String r0 = r6.group(r7 + 1);
        if (r0 == null) goto L5;
        long r1 = Long.parseLong(r0) * 3600000;
    L6:
        long r2 = (r1 + (Long.parseLong((String) a1.a(r6.group(r7 + 2))) * 60000)) + (Long.parseLong((String) a1.a(r6.group(r7 + 3))) * 1000);
        String r8 = r6.group(r7 + 4);
        if (r8 == null) goto L10;
        r2 = r2 + Long.parseLong(r8);
    L10:
        return r2 * 1000;
    L5:
        r1 = 0;
        goto L6
    }

    private z4 a(Spanned r17, String r18) {
        z4.b r1 = new z4.b().a(r17);
        if (r18 != null) goto L7;
        return r1.a();
    L7:
        switch(r18.hashCode()) {
            case -685620710: goto L34;
            case -685620679: goto L31;
            case -685620648: goto L28;
            case -685620617: goto L25;
            case -685620586: goto L22;
            case -685620555: goto L19;
            case -685620524: goto L16;
            case -685620493: goto L13;
            case -685620462: goto L10;
            default: goto L36;
        };
    L36:
        byte r2 = -1;
    L37:
        if (r2 == 0) goto L46;
        if (r2 == 1) goto L46;
        if (r2 == 2) goto L46;
        if (r2 == 3) goto L45;
        if (r2 == 4) goto L45;
        if (r2 == 5) goto L45;
        r1.b(1);
    L48:
        switch(r18.hashCode()) {
            case -685620710: goto L75;
            case -685620679: goto L72;
            case -685620648: goto L69;
            case -685620617: goto L66;
            case -685620586: goto L63;
            case -685620555: goto L60;
            case -685620524: goto L57;
            case -685620493: goto L54;
            case -685620462: goto L51;
            default: goto L77;
        };
    L77:
        byte r0 = -1;
    L78:
        if (r0 == 0) goto L88;
        if (r0 == 1) goto L88;
        if (r0 == 2) goto L88;
        if (r0 != 3) goto L83;
    L87:
        r1.a(0);
    L90:
        return r1.b(b(r1.d())).a(b(r1.c()), 0).a();
    L83:
        if (r0 == 4) goto L87;
        if (r0 == 5) goto L87;
        r1.a(1);
    L88:
        r1.a(2);
        goto L90
    L51:
        if (r18.equals("{\\an9}") == false) goto L77;
        r0 = 5;
        goto L78
    L54:
        if (r18.equals("{\\an8}") == false) goto L77;
        r0 = 4;
        goto L78
    L57:
        if (r18.equals("{\\an7}") == false) goto L77;
        r0 = 3;
        goto L78
    L60:
        if (r18.equals("{\\an6}") == false) goto L77;
        r0 = 8;
        goto L78
    L63:
        if (r18.equals("{\\an5}") == false) goto L77;
        r0 = 7;
        goto L78
    L66:
        if (r18.equals("{\\an4}") == false) goto L77;
        r0 = 6;
        goto L78
    L69:
        if (r18.equals("{\\an3}") == false) goto L77;
        r0 = 2;
        goto L78
    L72:
        if (r18.equals("{\\an2}") == false) goto L77;
        r0 = 1;
        goto L78
    L75:
        if (r18.equals("{\\an1}") == false) goto L77;
        r0 = 0;
    L45:
        r1.b(2);
    L46:
        r1.b(0);
        goto L48
    L10:
        if (r18.equals("{\\an9}") == false) goto L36;
        r2 = 5;
        goto L37
    L13:
        if (r18.equals("{\\an8}") == false) goto L36;
        r2 = 8;
        goto L37
    L16:
        if (r18.equals("{\\an7}") == false) goto L36;
        r2 = 2;
        goto L37
    L19:
        if (r18.equals("{\\an6}") == false) goto L36;
        r2 = 4;
        goto L37
    L22:
        if (r18.equals("{\\an5}") == false) goto L36;
        r2 = 7;
        goto L37
    L25:
        if (r18.equals("{\\an4}") == false) goto L36;
        r2 = 1;
        goto L37
    L28:
        if (r18.equals("{\\an3}") == false) goto L36;
        r2 = 3;
        goto L37
    L31:
        if (r18.equals("{\\an2}") == false) goto L36;
        r2 = 6;
        goto L37
    L34:
        if (r18.equals("{\\an1}") == false) goto L36;
        r2 = 0;
        goto L37
    }

    private String a(String r7, ArrayList r8) {
        String r9 = r7.trim();
        StringBuilder r0 = new StringBuilder(r9);
        Matcher r10 = r.matcher(r9);
        int r1 = 0;
    L4:
        if (r10.find() == false) goto L7;
        String r2 = r10.group();
        r8.add(r2);
        int r3 = r10.start() - r1;
        int r4 = r2.length();
        r0.replace(r3, r3 + r4, "");
        r1 = r1 + r4;
        goto L4
    L7:
        return r0.toString();
    }

    static float b(int r1) {
        if (r1 != 0) goto L4;
        return 0.08f;
    L4:
        if (r1 != 1) goto L6;
        return 0.5f;
    L6:
        if (r1 != 2) goto L10;
        return 0.92f;
    L10:
        throw new IllegalArgumentException();
    }

    @Override // com.applovin.impl.bk
    protected kl a(byte[] r7, int r8, boolean r9) {
        ArrayList r0 = new ArrayList();
        mc r1 = new mc();
        yg r2 = new yg(r7, r8);
    L3:
        String r10 = r2.l();
        int r11 = 0;
        if (r10 == null) goto L33;
        if (r10.length() == 0) goto L3;
        Integer.parseInt(r10);     // Catch: NumberFormatException -> L30
        r10 = r2.l();
        if (r10 == null) goto L11;
        Matcher r3 = q.matcher(r10);
        if (r3.matches() == true) goto L14;
        StringBuilder r12 = new StringBuilder();
        String r4 = "Skipping invalid timing: ";
    L31:
        r12.append(r4);
        r12.append(r10);
        kc.d("SubripDecoder", r12.toString());
        goto L3
    L14:
        r1.a(a(r3, 1));
        r1.a(a(r3, 6));
        this.o.setLength(0);
        this.p.clear();
    L15:
        String r13 = r2.l();
        if (TextUtils.isEmpty(r13) == true) goto L21;
        if (this.o.length() <= 0) goto L20;
        this.o.append("<br>");
    L20:
        this.o.append(a(r13, this.p));
        goto L15
    L21:
        Spanned r14 = Html.fromHtml(this.o.toString());
        String r5 = null;
    L23:
        if (r11 >= this.p.size()) goto L28;
        String r6 = (String) this.p.get(r11);
        if (r6.matches("\\{\\\\an[1-9]\\}") == true) goto L26;
        r11 = r11 + 1;
        goto L23
    L26:
        r5 = r6;
    L28:
        r0.add(a(r14, r5));
        r0.add(z4.s);
        goto L3
    L11:
        kc.d("SubripDecoder", "Unexpected end");
    L30:
        r12 = new StringBuilder();
        r4 = "Skipping invalid index: ";
    L33:
        return new hl((z4[]) r0.toArray(new z4[0]), r1.b());
    }
}
