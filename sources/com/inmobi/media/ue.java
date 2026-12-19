package com.inmobi.media;

import com.inmobi.commons.core.configs.AdConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class ue implements ve {

    @NotNull
    public final AdConfig.VastVideoConfig a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    @NotNull
    public final List<pe> f;

    @Nullable
    public String g;

    @Nullable
    public String h;

    @NotNull
    public ArrayList<p9> i;

    @NotNull
    public List<oe> j;

    @Nullable
    public oe k;

    @Nullable
    public String l;
    public int m;

    public ue(@Nullable String r7, @Nullable String r8, @Nullable String r9, @NotNull List<? extends p9> r10, @NotNull List<oe> r11, @NotNull AdConfig.VastVideoConfig r12) {
        Intrinsics.checkNotNullParameter(r10, "trackers");
        Intrinsics.checkNotNullParameter(r11, "companionAds");
        Intrinsics.checkNotNullParameter(r12, "vastVideoConfig");
        this(r10, r12);
        if ((!r11.isEmpty()) == false) goto L5;
        this.j = new ArrayList(r11);
    L5:
        if (r7 == null) goto L7;
        this.f.add(new pe(r7, null, null, this.e, 6));
    L7:
        this.g = r7;
        this.h = r8;
        this.l = r9;
    }

    public ue(@NotNull List<? extends p9> r2, @NotNull AdConfig.VastVideoConfig r3) {
        Intrinsics.checkNotNullParameter(r2, "trackers");
        Intrinsics.checkNotNullParameter(r3, "vastVideoConfig");
        this.a = r3;
        this.b = 1048576;
        this.c = Segment.SIZE;
        this.d = 60;
        this.e = 1000;
        ArrayList<p9> r4 = new ArrayList();
        this.i = r4;
        r4.addAll(r2);
        this.f = new ArrayList();
        this.j = new ArrayList();
        this.m = 0;
    }

    public /* synthetic */ ue(List r1, AdConfig.VastVideoConfig r2, int r3) {
        if ((r3 & 1) == 0) goto L5;
        List r4 = kotlin.collections.r.m();
    L6:
        this(r4, r2);
        return;
    L5:
        r4 = null;
        goto L6
    }

    public final pe a(pe r4, pe r5, double r6) {
        if (r4 == null) goto L6;
        if (r6 > r4.c) goto L6;
        return r4;
    L6:
        return r5;
    }

    @Override // com.inmobi.media.ve
    @Nullable
    public String a() {
        String r0 = this.g;
        if (r0 == null) goto L5;
        return r0;
    L5:
        a1 r9 = nc.a.a();
        r9.getClass();
        List r1 = u1.a(r9, null, null, null, null, "created_ts DESC ", null, 47, null);
        ArrayList r2 = new ArrayList();
        Iterator r3 = r1.iterator();
    L7:
        if (r3.hasNext() == false) goto L11;
        f r4 = (f) r3.next();
        if (r4 == null) goto L7;
        r2.add(r4);
        goto L7
    L11:
        ArrayList r5 = new ArrayList(kotlin.collections.r.w(r2, 10));
        Iterator r6 = r2.iterator();
    L13:
        if (r6.hasNext() == false) goto L16;
        r5.add(((f) r6.next()).b);
        goto L13
    L16:
        if (r5.isEmpty() == true) goto L24;
        Iterator<T> r7 = this.f.iterator();
    L20:
        if (r7.hasNext() == false) goto L24;
        pe r8 = (pe) r7.next();
        if (r5.contains(r8.a) == false) goto L20;
    L25:
        if (r8 == null) goto L28;
        String r10 = r8.a;
        this.g = r10;
        return r10;
    L28:
        double r11 = (this.a.getOptimalVastVideoSize() * 2.0d) / ((double) this.b);
        double r12 = 1.0d;
        double r13 = (this.a.getVastMaxAssetSize() * 1.0d) / ((double) this.b);
        Iterator r15 = this.f.iterator();
        pe r14 = null;
        pe r16 = r8;
    L29:
        int r17 = 0;
        if (r15.hasNext() == false) goto L45;
        pe r18 = (pe) r15.next();
        r17 = g();     // Catch: ArrayIndexOutOfBoundsException -> L34
    L36:
        double r19 = ((((double) r18.b) * r12) * ((double) r17)) / ((double) this.c);
        r18.c = r19;
        pe r110 = r14;
        Iterator r20 = r15;
        pe r111 = r16;
        if (a(0.0d, r11, r19) == false) goto L40;
        r16 = a(r111, r18, r19);
        r14 = r110;
    L44:
        r15 = r20;
        r12 = 1.0d;
        goto L29
    L40:
        if (a(r11, r13, r19) == false) goto L42;
        r14 = b(r110, r18, r19);
    L43:
        r16 = r111;
        goto L44
    L42:
        r14 = r110;
    L34:
        e = move-exception;
        w5.a.a(new g2(e));
        goto L36
    L45:
        pe r112 = r14;
        pe r113 = r16;
        a(r113, r112);
        String r21 = this.g;
        if (r21 != null) goto L48;
    L49:
        r17 = 1;
    L50:
        if (r17 == 0) goto L96;
        AdConfig.BitRateConfig r22 = this.a.getBitRate();
        if (r22.isBitRateMandatory() == true) goto L94;
        if (this.f.size() == 0) goto L94;
        CountDownLatch r23 = new CountDownLatch(this.f.size());
        a(r22, r23);     // Catch: Throwable -> L67 Exception -> L69
        Intrinsics.o("countdown result - ", Boolean.valueOf(r23.await(r22.getHeaderTimeout(), TimeUnit.MILLISECONDS)));     // Catch: Throwable -> L67 Exception -> L69
        Iterator<T> r24 = this.f.iterator();
    L60:
        if (r24.hasNext() == false) goto L80;
        pe r114 = (pe) r24.next();
        double r25 = r114.c;
        if (a(0.0d, r11, r25) == true) goto L63;
        if (a(r11, r13, r25) == false) goto L60;
        r112 = b(r112, r114, r25);
        goto L60
    L63:
        r113 = a(r113, r114, r25);
    L80:
        a(r113, r112);
        goto L96
    L67:
        th = move-exception;
        Iterator r115 = this.f.iterator();
    L83:
        if (r115.hasNext() == false) goto L91;
        pe r26 = (pe) r115.next();
        double r27 = r26.c;
        Iterator r116 = r115;
        if (a(0.0d, r11, r27) == false) goto L88;
        r113 = a(r113, r26, r27);
    L90:
        r115 = r116;
        goto L83
    L88:
        if (a(r11, r13, r27) == false) goto L90;
        r112 = b(r112, r26, r27);
        goto L90
    L91:
        a(r113, r112);
        throw th;
    L69:
        e = move-exception;
        Intrinsics.o("SDK encountered an unexpected error in getting vast header response; ", e.getMessage());     // Catch: Throwable -> L67
        w5.a.a(new g2(e));     // Catch: Throwable -> L67
        Iterator<T> r28 = this.f.iterator();
    L73:
        if (r28.hasNext() == false) goto L80;
        pe r117 = (pe) r28.next();
        double r29 = r117.c;
        if (a(0.0d, r11, r29) == true) goto L76;
        if (a(r11, r13, r29) == false) goto L73;
        r112 = b(r112, r117, r29);
        goto L73
    L76:
        r113 = a(r113, r117, r29);
    L94:
        return this.g;
    L96:
        return this.g;
    L48:
        if (r21.length() != 0) goto L50;
    L24:
        r8 = null;
        goto L25
    }

    public final void a(AdConfig.BitRateConfig r6, CountDownLatch r7) {
        Iterator<T> r0 = this.f.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        new qe((pe) r0.next(), r6.getHeaderTimeout(), r7, null).a();
        goto L4
    }

    @Override // com.inmobi.media.ve
    public void a(@NotNull oe r2) {
        Intrinsics.checkNotNullParameter(r2, "companionAd");
        this.k = r2;
    }

    public final void a(pe r1, pe r2) {
        if (r1 == null) goto L5;
        String r3 = r1.a;
    L4:
        this.g = r3;
        return;
    L5:
        if (r2 == null) goto L8;
        r3 = r2.a;
        goto L4
    }

    public final boolean a(double r2, double r4, double r6) {
        if (r6 > r2) goto L5;
    L7:
        return false;
    L5:
        if (r6 > r4) goto L7;
        return true;
    }

    public final pe b(pe r4, pe r5, double r6) {
        if (r4 == null) goto L6;
        if (r6 < r4.c) goto L6;
        return r4;
    L6:
        return r5;
    }

    @Override // com.inmobi.media.ve
    @NotNull
    public List<oe> b() {
        return this.j;
    }

    @Override // com.inmobi.media.ve
    @Nullable
    public String c() {
        return this.l;
    }

    @Override // com.inmobi.media.ve
    @NotNull
    public List<p9> d() {
        return this.i;
    }

    @Override // com.inmobi.media.ve
    @NotNull
    public List<pe> e() {
        return this.f;
    }

    @Override // com.inmobi.media.ve
    @Nullable
    public oe f() {
        return this.k;
    }

    public final int g() {
        String r0 = this.h;
        if (r0 == null) goto L7;
        List<String> r1 = new Regex(":").split(r0, 0);
        if (r1 == null) goto L7;
        Object[] r2 = r1.toArray(new String[0]);
        if (r2 == null) goto L21;
        String[] r3 = (String[]) r2;
    L11:
        if (r3 != null) goto L14;
        return 0;
    L14:
        if (r3.length > 2) goto L23;
    L19:
        return 0;
    L23:
        int r4 = Integer.parseInt(r3[1]) * this.d;     // Catch: NumberFormatException -> L22
        return r4 + ((int) Float.parseFloat(r3[2]));
    L21:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    L7:
        r3 = null;
        goto L11
    }
}
