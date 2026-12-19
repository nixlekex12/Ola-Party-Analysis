package com.inmobi.media;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public class o8 {

    @NotNull
    public final String a;

    @NotNull
    public String b;

    @NotNull
    public final String c;

    @NotNull
    public final p8 d;

    @Nullable
    public Object e;

    @NotNull
    public String f;
    public boolean g;
    public byte h;

    @NotNull
    public String i;
    public byte j;
    public byte k;
    public byte l;
    public byte m;
    public int n;
    public int o;

    @JvmField
    @Nullable
    public String p;

    @NotNull
    public String q;

    @Nullable
    public o8 r;

    @NotNull
    public List<p9> s;

    @NotNull
    public HashMap<String, Object> t;

    @Nullable
    public Object u;
    public int v;

    @Nullable
    public o8 w;

    public o8() {
        this(null, null, null, null, null, 31);
    }

    public o8(@NotNull String r2, @NotNull String r3, @NotNull String r4, @NotNull p8 r5, @NotNull List<? extends p9> r6) {
        Intrinsics.checkNotNullParameter(r2, "assetId");
        Intrinsics.checkNotNullParameter(r3, "assetName");
        Intrinsics.checkNotNullParameter(r4, "assetType");
        Intrinsics.checkNotNullParameter(r5, "assetStyle");
        Intrinsics.checkNotNullParameter(r6, "trackers");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.f = "";
        this.i = "";
        this.m = 2;
        this.n = -1;
        this.p = "";
        this.q = "";
        this.s = new ArrayList();
        this.t = new HashMap();
        this.s.addAll(r6);
    }

    public /* synthetic */ o8(String r7, String r8, String r9, p8 r10, List r11, int r12) {
        if ((r12 & 1) == 0) goto L5;
        r7 = "";
    L5:
        String r1 = r7;
        if ((r12 & 2) == 0) goto L8;
        r8 = "root";
    L8:
        String r2 = r8;
        if ((r12 & 4) == 0) goto L11;
        r9 = "CONTAINER";
    L11:
        String r3 = r9;
        if ((r12 & 8) == 0) goto L14;
        r10 = new p8();
    L14:
        p8 r4 = r10;
        if ((r12 & 16) == 0) goto L17;
        LinkedList r13 = new LinkedList();
    L18:
        this(r1, r2, r3, r4, r13);
        return;
    L17:
        r13 = null;
        goto L18
    }

    public final void a(byte r1) {
        this.h = r1;
    }

    public final void a(@NotNull p9 r10, @Nullable Map<String, String> r11, @Nullable z1 r12, @Nullable l5 r13) {
        Intrinsics.checkNotNullParameter(r10, "tracker");
        String r0 = r10.e;
        String r3 = ha.a.a(r0, r11);
        m2.a.a(r3, r10.d, true, r12, hb.b, r13);
    }

    public final void a(@Nullable Object r1) {
        this.e = r1;
    }

    public final void a(@NotNull String r8) {
        Intrinsics.checkNotNullParameter(r8, "value");
        int r0 = r8.length() - 1;
        int r3 = 0;
        boolean r4 = false;
    L3:
        if (r3 > r0) goto L18;
        if (r4 == true) goto L6;
        int r5 = r3;
    L8:
        if (Intrinsics.h(r8.charAt(r5), 32) > 0) goto L10;
        boolean r6 = true;
    L11:
        if (r4 == false) goto L12;
        if (r6 == false) goto L18;
        r0 = r0 - 1;
        goto L3
    L12:
        if (r6 == false) goto L13;
        r3 = r3 + 1;
        goto L3
    L13:
        r4 = true;
        goto L3
    L10:
        r6 = false;
        goto L11
    L6:
        r5 = r0;
    L18:
        this.q = r8.subSequence(r3, r0 + 1).toString();
    }

    public final void a(@NotNull String r4, @Nullable Map<String, String> r5, @Nullable z1 r6, @Nullable l5 r7) {
        Intrinsics.checkNotNullParameter(r4, "eventType");
        Iterator<T> r0 = this.s.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        p9 r1 = (p9) r0.next();
        if (Intrinsics.c(r4, r1.c) == false) goto L4;
        a(r1, r5, r6, r7);
        goto L4
    }

    public final void a(@NotNull List<? extends p9> r2) {
        Intrinsics.checkNotNullParameter(r2, "trackers");
        this.s.addAll(r2);
    }

    public final void b(@Nullable String r8) {
        if (r8 != null) goto L4;
        String r9 = null;
    L21:
        this.p = r9;
        return;
    L4:
        int r0 = r8.length() - 1;
        int r3 = 0;
        boolean r4 = false;
    L5:
        if (r3 > r0) goto L20;
        if (r4 == true) goto L8;
        int r5 = r3;
    L10:
        if (Intrinsics.h(r8.charAt(r5), 32) > 0) goto L12;
        boolean r6 = true;
    L13:
        if (r4 == false) goto L14;
        if (r6 == false) goto L20;
        r0 = r0 - 1;
        goto L5
    L14:
        if (r6 == false) goto L15;
        r3 = r3 + 1;
        goto L5
    L15:
        r4 = true;
        goto L5
    L12:
        r6 = false;
        goto L13
    L8:
        r5 = r0;
    L20:
        r9 = r8.subSequence(r3, r0 + 1).toString();
        goto L21
    }

    public final void c(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }
}
