package com.applovin.impl;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes.dex */
final class hp {
    public final String a;
    public final String b;
    public final boolean c;
    public final long d;
    public final long e;
    public final kp f;
    private final String[] g;
    public final String h;
    public final String i;
    public final hp j;
    private final HashMap k;
    private final HashMap l;
    private List m;

    private hp(String r1, String r2, long r3, long r5, kp r7, String[] r8, String r9, String r10, hp r11) {
        this.a = r1;
        this.b = r2;
        this.i = r10;
        this.f = r7;
        this.g = r8;
        if (r2 == null) goto L5;
        boolean r4 = true;
    L6:
        this.c = r4;
        this.d = r3;
        this.e = r5;
        this.h = (String) a1.a(r9);
        this.j = r11;
        this.k = new HashMap();
        this.l = new HashMap();
        return;
    L5:
        r4 = false;
        goto L6
    }

    private static SpannableStringBuilder a(String r2, Map r3) {
        if (r3.containsKey(r2) == true) goto L6;
        z4.b r0 = new z4.b();
        r0.a(new SpannableStringBuilder());
        r3.put(r2, r0);
    L6:
        return (SpannableStringBuilder) a1.a(((z4.b) r3.get(r2)).e());
    }

    public static hp a(String r13) {
        return new hp(null, jp.a(r13), -9223372036854775807L, -9223372036854775807L, null, null, "", null, null);
    }

    public static hp a(String r13, long r14, long r16, kp r18, String[] r19, String r20, String r21, hp r22) {
        return new hp(r13, null, r14, r16, r18, r19, r20, r21, r22);
    }

    private void a(long r3, String r5, List r6) {
        if ("".equals(this.h) == true) goto L7;
        r5 = this.h;
    L7:
        if (a(r3) == true) goto L9;
    L14:
        int r0 = 0;
    L16:
        if (r0 >= a()) goto L18;
        a(r0).a(r3, r5, r6);
        r0 = r0 + 1;
        goto L16
    L18:
        return;
    L9:
        if ("div".equals(this.a) == false) goto L14;
        if (this.i == null) goto L14;
        r6.add(new Pair(r5, this.i));
    }

    private void a(long r17, Map r19, Map r20, String r21, Map r22) {
        if (a(r17) == true) goto L6;
        return;
    L6:
        if ("".equals(this.h) == false) goto L8;
        String r14 = r21;
    L9:
        Iterator r7 = this.l.entrySet().iterator();
    L10:
        int r1 = 0;
        if (r7.hasNext() == false) goto L22;
        Map.Entry r0 = (Map.Entry) r7.next();
        String r2 = (String) r0.getKey();
        if (this.k.containsKey(r2) == false) goto L15;
        int r3 = ((Integer) this.k.get(r2)).intValue();
    L16:
        int r4 = ((Integer) r0.getValue()).intValue();
        if (r3 == r4) goto L10;
        a(r19, (z4.b) a1.a((z4.b) r22.get(r2)), r3, r4, ((ip) a1.a((ip) r20.get(r14))).j);
        goto L10
    L15:
        r3 = 0;
    L22:
        if (r1 >= a()) goto L24;
        a(r1).a(r17, r19, r20, r14, r22);
        r1 = r1 + 1;
        goto L22
    L24:
        return;
    L8:
        r14 = this.h;
        goto L9
    }

    private void a(long r10, boolean r12, String r13, Map r14) {
        this.k.clear();
        this.l.clear();
        if ("metadata".equals(this.a) == false) goto L6;
        return;
    L6:
        if ("".equals(this.h) == true) goto L10;
        r13 = this.h;
    L10:
        if (this.c == false) goto L14;
        if (r12 == false) goto L14;
        a(r13, r14).append((CharSequence) a1.a(this.b));
        return;
    L14:
        if ("br".equals(this.a) == false) goto L18;
        if (r12 == false) goto L18;
        a(r13, r14).append('\n');
        return;
    L18:
        if (a(r10) == false) goto L46;
        Iterator r0 = r14.entrySet().iterator();
    L21:
        if (r0.hasNext() == false) goto L23;
        Map.Entry r1 = (Map.Entry) r0.next();
        this.k.put((String) r1.getKey(), Integer.valueOf(((CharSequence) a1.a(((z4.b) r1.getValue()).e())).length()));
        goto L21
    L23:
        boolean r6 = "p".equals(this.a);
        int r8 = 0;
    L25:
        if (r8 >= a()) goto L33;
        hp r2 = a(r8);
        if (r12 == true) goto L31;
        if (r6 == true) goto L31;
        boolean r3 = false;
    L32:
        r2.a(r10, r3, r13, r14);
        r8 = r8 + 1;
    L31:
        r3 = true;
        goto L32
    L33:
        if (r6 == false) goto L35;
        jp.a(a(r13, r14));
    L35:
        Iterator r11 = r14.entrySet().iterator();
    L37:
        if (r11.hasNext() == false) goto L47;
        Map.Entry r15 = (Map.Entry) r11.next();
        this.l.put((String) r15.getKey(), Integer.valueOf(((CharSequence) a1.a(((z4.b) r15.getValue()).e())).length()));
        goto L37
    L47:
        return;
    }

    private static void a(SpannableStringBuilder r7) {
        int r2 = 0;
        m6[] r0 = (m6[]) r7.getSpans(0, r7.length(), m6.class);
        int r1 = r0.length;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L5;
        m6 r4 = r0[r3];
        r7.replace(r7.getSpanStart(r4), r7.getSpanEnd(r4), "");
        r3 = r3 + 1;
        goto L3
    L5:
        int r5 = 0;
    L7:
        if (r5 >= r7.length()) goto L21;
        if (r7.charAt(r5) != ' ') goto L19;
        int r6 = r5 + 1;
        int r8 = r6;
    L12:
        if (r8 >= r7.length()) goto L16;
        if (r7.charAt(r8) != ' ') goto L16;
        r8 = r8 + 1;
    L16:
        int r9 = r8 - r6;
        if (r9 <= 0) goto L19;
        r7.delete(r5, r9 + r5);
    L19:
        r5 = r5 + 1;
        goto L7
    L21:
        if (r7.length() > 0) goto L23;
    L25:
        int r10 = 0;
    L27:
        if (r10 >= (r7.length() - 1)) goto L35;
        if (r7.charAt(r10) != '\n') goto L33;
        int r11 = r10 + 1;
        if (r7.charAt(r11) != ' ') goto L33;
        r7.delete(r11, r10 + 2);
    L33:
        r10 = r10 + 1;
        goto L27
    L35:
        if (r7.length() <= 0) goto L40;
        if (r7.charAt(r7.length() - 1) != ' ') goto L40;
        r7.delete(r7.length() - 1, r7.length());
    L40:
        if (r2 >= (r7.length() - 1)) goto L48;
        if (r7.charAt(r2) != ' ') goto L46;
        int r12 = r2 + 1;
        if (r7.charAt(r12) != '\n') goto L46;
        r7.delete(r2, r12);
    L46:
        r2 = r2 + 1;
        goto L40
    L48:
        if (r7.length() > 0) goto L50;
        return;
    L50:
        if (r7.charAt(r7.length() - 1) != '\n') goto L70;
        r7.delete(r7.length() - 1, r7.length());
        return;
    L70:
        return;
    L23:
        if (r7.charAt(0) != ' ') goto L25;
        r7.delete(0, 1);
        goto L25
    }

    private void a(Map r10, z4.b r11, int r12, int r13, int r14) {
        kp r0 = jp.a(this.f, this.g, r10);
        SpannableStringBuilder r1 = (SpannableStringBuilder) r11.e();
        if (r1 != null) goto L5;
        r1 = new SpannableStringBuilder();
        r11.a(r1);
    L5:
        SpannableStringBuilder r2 = r1;
        if (r0 == null) goto L19;
        jp.a(r2, r12, r13, r0, this.j, r10, r14);
        if ("p".equals(this.a) == true) goto L10;
        return;
    L10:
        if (r0.j() == Float.MAX_VALUE) goto L13;
        r11.c((r0.j() * (-90.0f)) / 100.0f);
    L13:
        if (r0.l() == null) goto L16;
        r11.b(r0.l());
    L16:
        if (r0.g() == null) goto L21;
        r11.a(r0.g());
        return;
    L21:
        return;
    }

    private void a(TreeSet r7, boolean r8) {
        boolean r0 = "p".equals(this.a);
        boolean r1 = "div".equals(this.a);
        if (r8 == true) goto L8;
        if (r0 == true) goto L8;
        if (r1 == false) goto L15;
        if (this.i != null) goto L8;
    L15:
        if (this.m != null) goto L17;
        return;
    L17:
        int r2 = 0;
    L19:
        if (r2 >= this.m.size()) goto L27;
        hp r3 = (hp) this.m.get(r2);
        if (r8 == true) goto L25;
        if (r0 == true) goto L25;
        boolean r4 = false;
    L26:
        r3.a(r7, r4);
        r2 = r2 + 1;
    L25:
        r4 = true;
        goto L26
    L27:
        return;
    L8:
        long r5 = this.d;
        if (r5 == (-9223372036854775807L)) goto L11;
        r7.add(Long.valueOf(r5));
    L11:
        long r6 = this.e;
        if (r6 == (-9223372036854775807L)) goto L15;
        r7.add(Long.valueOf(r6));
        goto L15
    }

    public int a() {
        List r0 = this.m;
        if (r0 != null) goto L6;
        return 0;
    L6:
        return r0.size();
    }

    public hp a(int r2) {
        List r0 = this.m;
        if (r0 == null) goto L7;
        return (hp) r0.get(r2);
    L7:
        throw new IndexOutOfBoundsException();
    }

    public List a(long r10, Map r12, Map r13, Map r14) {
        List r0 = new ArrayList();
        a(r10, this.h, r0);
        TreeMap r1 = new TreeMap();
        a(r10, false, this.h, r1);
        a(r10, r12, r13, this.h, r1);
        ArrayList r11 = new ArrayList();
        Iterator r15 = r0.iterator();
    L4:
        if (r15.hasNext() == false) goto L9;
        Pair r16 = (Pair) r15.next();
        String r2 = (String) r14.get(r16.second);
        if (r2 == null) goto L4;
        byte[] r3 = Base64.decode(r2, 0);
        Bitmap r4 = BitmapFactory.decodeByteArray(r3, 0, r3.length);
        ip r17 = (ip) a1.a((ip) r13.get(r16.first));
        r11.add(new z4.b().a(r4).b(r17.b).b(0).a(r17.c, 0).a(r17.e).d(r17.f).a(r17.g).c(r17.j).a());
        goto L4
    L9:
        Iterator r18 = r1.entrySet().iterator();
    L11:
        if (r18.hasNext() == false) goto L13;
        Map.Entry r19 = (Map.Entry) r18.next();
        ip r110 = (ip) a1.a((ip) r13.get(r19.getKey()));
        z4.b r111 = (z4.b) r19.getValue();
        a((SpannableStringBuilder) a1.a(r111.e()));
        r111.a(r110.c, r110.d);
        r111.a(r110.e);
        r111.b(r110.b);
        r111.d(r110.f);
        r111.b(r110.i, r110.h);
        r111.c(r110.j);
        r11.add(r111.a());
        goto L11
    L13:
        return r11;
    }

    public void a(hp r2) {
        if (this.m != null) goto L5;
        this.m = new ArrayList();
    L5:
        this.m.add(r2);
    }

    public boolean a(long r9) {
        long r0 = this.d;
        if (r0 != (-9223372036854775807L)) goto L7;
        if (this.e != (-9223372036854775807L)) goto L7;
    L16:
        return true;
    L7:
        if (r0 <= r9) goto L9;
    L10:
        if (r0 == (-9223372036854775807L)) goto L12;
    L13:
        if (r0 <= r9) goto L15;
    L17:
        return false;
    L15:
        if (r9 >= this.e) goto L17;
    L12:
        if (r9 < this.e) goto L16;
    L9:
        if (this.e == (-9223372036854775807L)) goto L16;
        goto L10
    }

    public long[] b() {
        TreeSet r0 = new TreeSet();
        int r1 = 0;
        a(r0, false);
        long[] r2 = new long[r0.size()];
        Iterator r3 = r0.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r2[r1] = ((Long) r3.next()).longValue();
        r1 = r1 + 1;
        goto L4
    L6:
        return r2;
    }

    public String[] c() {
        return this.g;
    }
}
