package com.applovin.impl;

import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.applovin.exoplayer2.common.base.Ascii;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class uk extends bk {
    private static final Pattern t = null;
    private final boolean o;
    private final vk p;
    private Map q;
    private float r;
    private float s;

    static {
        t = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");
    }

    public uk(List r4) {
        super("SsaDecoder");
        this.r = -3.4028235E38f;
        this.s = -3.4028235E38f;
        if (r4 != null) goto L5;
    L7:
        this.o = false;
        this.p = null;
        return;
    L5:
        if (r4.isEmpty() == true) goto L7;
        this.o = true;
        String r0 = yp.a((byte[]) r4.get(0));
        a1.a(r0.startsWith("Format:"));
        this.p = (vk) a1.a(vk.a(r0));
        a(new yg((byte[]) r4.get(1)));
    }

    private static int a(long r4, List r6, List r7) {
        int r0 = r6.size() - 1;
    L3:
        if (r0 < 0) goto L11;
        if (((Long) r6.get(r0)).longValue() == r4) goto L6;
        if (((Long) r6.get(r0)).longValue() < r4) goto L9;
        r0 = r0 - 1;
        goto L3
    L9:
        int r1 = r0 + 1;
    L12:
        r6.add(r1, Long.valueOf(r4));
        if (r1 != 0) goto L15;
        ArrayList r5 = new ArrayList();
    L16:
        r7.add(r1, r5);
        return r1;
    L15:
        r5 = new ArrayList((Collection) r7.get(r1 - 1));
        goto L16
    L6:
        return r0;
    L11:
        r1 = 0;
        goto L12
    }

    private static long a(String r6) {
        Matcher r7 = t.matcher(r6.trim());
        if (r7.matches() == true) goto L7;
        return -9223372036854775807L;
    L7:
        return (((Long.parseLong((String) yp.a(r7.group(1))) * 3600000000L) + (Long.parseLong((String) yp.a(r7.group(2))) * 60000000)) + (Long.parseLong((String) yp.a(r7.group(3))) * 1000000)) + (Long.parseLong((String) yp.a(r7.group(4))) * 10000);
    }

    private static z4 a(String r7, wk r8, wk.b r9, float r10, float r11) {
        SpannableString r0 = new SpannableString(r7);
        z4.b r12 = new z4.b().a(r0);
        if (r8 != null) goto L5;
    L29:
        int r1 = r9.a;
        if (r1 != (-1)) goto L35;
        if (r8 == null) goto L34;
        r1 = r8.b;
        goto L35
    L34:
        r1 = -1;
    L35:
        r12.b(e(r1)).b(d(r1)).a(c(r1));
        PointF r13 = r9.b;
        if (r13 != null) goto L38;
    L42:
        r12.b(b(r12.d()));
        float r14 = b(r12.c());
    L43:
        r12.a(r14, 0);
        return r12.a();
    L38:
        if (r11 == (-3.4028235E38f)) goto L42;
        if (r10 == (-3.4028235E38f)) goto L42;
        r12.b(r13.x / r10);
        r14 = r9.b.y / r11;
        goto L43
    L5:
        if (r8.c == null) goto L7;
        r0.setSpan(new ForegroundColorSpan(r8.c.intValue()), 0, r0.length(), 33);
    L7:
        float r3 = r8.d;
        if (r3 != (-3.4028235E38f)) goto L10;
    L12:
        boolean r4 = r8.e;
        if (r4 == true) goto L15;
    L17:
        if (r4 == false) goto L21;
        StyleSpan r5 = new StyleSpan(1);
    L19:
        r0.setSpan(r5, 0, r0.length(), 33);
    L24:
        if (r8.g == false) goto L27;
        r0.setSpan(new UnderlineSpan(), 0, r0.length(), 33);
    L27:
        if (r8.h == false) goto L29;
        r0.setSpan(new StrikethroughSpan(), 0, r0.length(), 33);
        goto L29
    L21:
        if (r8.f == false) goto L24;
        r5 = new StyleSpan(2);
        goto L19
    L15:
        if (r8.f == false) goto L17;
        r5 = new StyleSpan(3);
        goto L19
    L10:
        if (r11 == (-3.4028235E38f)) goto L12;
        r12.b(r3 / r11, 1);
        goto L12
    }

    private void a(yg r3) {
    L2:
        String r0 = r3.l();
        if (r0 == null) goto L15;
        if ("[Script Info]".equalsIgnoreCase(r0) == true) goto L6;
        if ("[V4+ Styles]".equalsIgnoreCase(r0) == true) goto L9;
        if ("[V4 Styles]".equalsIgnoreCase(r0) == true) goto L12;
        if ("[Events]".equalsIgnoreCase(r0) == false) goto L2;
        return;
    L12:
        kc.c("SsaDecoder", "[V4 Styles] are not supported");
        goto L2
    L9:
        this.q = c(r3);
        goto L2
    L6:
        b(r3);
        goto L2
    }

    private void a(yg r5, List r6, List r7) {
        if (this.o == false) goto L5;
        vk r0 = this.p;
    L6:
        String r1 = r5.l();
        if (r1 == null) goto L16;
        if (r1.startsWith("Format:") == true) goto L10;
        if (r1.startsWith("Dialogue:") == false) goto L6;
        if (r0 == null) goto L14;
        a(r1, r0, r6, r7);
        goto L6
    L14:
        kc.d("SsaDecoder", "Skipping dialogue line before complete format: " + r1);
        goto L6
    L10:
        r0 = vk.a(r1);
        goto L6
    L16:
        return;
    L5:
        r0 = null;
        goto L6
    }

    private void a(String r11, vk r12, List r13, List r14) {
        a1.a(r11.startsWith("Dialogue:"));
        String[] r0 = r11.substring(9).split(",", r12.e);
        if (r0.length == r12.e) goto L7;
        StringBuilder r15 = new StringBuilder();
        r15.append("Skipping dialogue line with fewer columns than format: ");
    L5:
        r15.append(r11);
        kc.d("SsaDecoder", r15.toString());
        return;
    L7:
        long r1 = a(r0[r12.a]);
        if (r1 != (-9223372036854775807L)) goto L11;
        r15 = new StringBuilder();
    L10:
        r15.append("Skipping invalid timing: ");
        goto L5
    L11:
        long r7 = a(r0[r12.b]);
        if (r7 != (-9223372036854775807L)) goto L14;
        r15 = new StringBuilder();
        goto L10
    L14:
        Map r16 = this.q;
        if (r16 == null) goto L19;
        int r3 = r12.c;
        if (r3 == (-1)) goto L19;
        wk r17 = (wk) r16.get(r0[r3].trim());
    L20:
        String r18 = r0[r12.d];
        wk.b r2 = wk.b.b(r18);
        z4 r19 = a(wk.b.d(r18).replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " "), r17, r2, this.r, this.s);
        int r110 = a(r1, r14, r13);
        int r111 = a(r7, r14, r13);
    L21:
        if (r110 >= r111) goto L23;
        ((List) r13.get(r110)).add(r19);
        r110 = r110 + 1;
        goto L21
    L23:
        return;
    L19:
        r17 = null;
        goto L20
    }

    private static float b(int r1) {
        if (r1 != 0) goto L4;
        return 0.05f;
    L4:
        if (r1 != 1) goto L6;
        return 0.5f;
    L6:
        if (r1 == 2) goto L9;
        return -3.4028235E38f;
    L9:
        return 0.95f;
    }

    private void b(yg r5) {
    L2:
        String r0 = r5.l();
        if (r0 == null) goto L20;
        if (r5.a() != 0) goto L7;
    L8:
        String[] r1 = r0.split(":");
        if (r1.length != 2) goto L2;
        String r2 = Ascii.toLowerCase(r1[0].trim());
        r2.hashCode();
        if (r2.equals("playresx") == false) goto L14;
        this.r = Float.parseFloat(r1[1].trim());     // Catch: NumberFormatException -> L19
        goto L2
    L14:
        if (r2.equals("playresy") == false) goto L2;
        this.s = Float.parseFloat(r1[1].trim());     // Catch: NumberFormatException -> L19
        goto L2
    L7:
        if (r5.g() != 91) goto L8;
        return;
    }

    private static int c(int r3) {
        switch(r3) {
            case -1: goto L12;
            case 0: goto L4;
            case 1: goto L10;
            case 2: goto L10;
            case 3: goto L10;
            case 4: goto L8;
            case 5: goto L8;
            case 6: goto L8;
            case 7: goto L6;
            case 8: goto L6;
            case 9: goto L6;
            default: goto L4;
        };
    L4:
        kc.d("SsaDecoder", "Unknown alignment: " + r3);
        return Integer.MIN_VALUE;
    L6:
        return 0;
    L8:
        return 1;
    L10:
        return 2;
    L12:
        return Integer.MIN_VALUE;
    }

    private static Map c(yg r5) {
        LinkedHashMap r0 = new LinkedHashMap();
        wk.a r1 = null;
    L3:
        String r2 = r5.l();
        if (r2 == null) goto L19;
        if (r5.a() == 0) goto L10;
        if (r5.g() == 91) goto L19;
    L10:
        if (r2.startsWith("Format:") == true) goto L11;
        if (r2.startsWith("Style:") == false) goto L3;
        if (r1 == null) goto L15;
        wk r3 = wk.a(r2, r1);
        if (r3 == null) goto L3;
        r0.put(r3.a, r3);
        goto L3
    L15:
        kc.d("SsaDecoder", "Skipping 'Style:' line before 'Format:' line: " + r2);
        goto L3
    L11:
        r1 = wk.a.a(r2);
    L19:
        return r0;
    }

    private static int d(int r3) {
        switch(r3) {
            case -1: goto L12;
            case 0: goto L4;
            case 1: goto L10;
            case 2: goto L8;
            case 3: goto L6;
            case 4: goto L10;
            case 5: goto L8;
            case 6: goto L6;
            case 7: goto L10;
            case 8: goto L8;
            case 9: goto L6;
            default: goto L4;
        };
    L4:
        kc.d("SsaDecoder", "Unknown alignment: " + r3);
        return Integer.MIN_VALUE;
    L6:
        return 2;
    L8:
        return 1;
    L10:
        return 0;
    L12:
        return Integer.MIN_VALUE;
    }

    private static Layout.Alignment e(int r3) {
        switch(r3) {
            case -1: goto L12;
            case 0: goto L4;
            case 1: goto L11;
            case 2: goto L9;
            case 3: goto L7;
            case 4: goto L11;
            case 5: goto L9;
            case 6: goto L7;
            case 7: goto L11;
            case 8: goto L9;
            case 9: goto L7;
            default: goto L4;
        };
    L4:
        kc.d("SsaDecoder", "Unknown alignment: " + r3);
        return null;
    L12:
        return null;
    L7:
        return Layout.Alignment.ALIGN_OPPOSITE;
    L9:
        return Layout.Alignment.ALIGN_CENTER;
    L11:
        return Layout.Alignment.ALIGN_NORMAL;
    }

    @Override // com.applovin.impl.bk
    protected kl a(byte[] r3, int r4, boolean r5) {
        ArrayList r6 = new ArrayList();
        ArrayList r0 = new ArrayList();
        yg r1 = new yg(r3, r4);
        if (this.o == true) goto L5;
        a(r1);
    L5:
        a(r1, r6, r0);
        return new xk(r6, r0);
    }
}
