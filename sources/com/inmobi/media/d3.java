package com.inmobi.media;

import android.content.Context;
import androidx.annotation.WorkerThread;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.SignalsConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
public final class d3 {

    @NotNull
    public static final d3 a = null;

    @NotNull
    public static LinkedList<e4> b;

    @NotNull
    public static LinkedList<e4> c;

    @Nullable
    public static SignalsConfig d;

    @Nullable
    public static AdConfig e;

    @Nullable
    public static byte[] f;

    @NotNull
    public static String g;

    public static final class a implements u2.e {
        public a() {
        }

        @Override // com.inmobi.media.u2.e
        public void a(@NotNull Config r8) {
            Intrinsics.checkNotNullParameter(r8, "config");
            monitor-enter(this);
            d3 r0 = d3.a;     // Catch: Throwable -> L10
            Intrinsics.checkNotNullExpressionValue("d3", "TAG");     // Catch: Throwable -> L10
            d3.e = (AdConfig) r8;     // Catch: Throwable -> L10
            String r9 = d3.g;     // Catch: Throwable -> L10
            String r1 = r0.a(r0.f());     // Catch: Throwable -> L10
            d3.g = r1;     // Catch: Throwable -> L10
            if (Intrinsics.c(r1, r9) == true) goto L7;
            r0.h();     // Catch: Throwable -> L10
        L7:
            Intrinsics.checkNotNullExpressionValue("d3", "TAG");     // Catch: Throwable -> L10
            long r2 = System.currentTimeMillis() - (((long) r0.d()) * 1000);     // Catch: Throwable -> L10
            r0.a(r2, r0.e());     // Catch: Throwable -> L10
            d3.c = (LinkedList) d3.b.clone();     // Catch: Throwable -> L10
            r0.a(null, r0.e(), r2);     // Catch: Throwable -> L10
            Unit r10 = Unit.a;     // Catch: Throwable -> L10
            monitor-exit(this);
            return;
        L10:
            th = move-exception;
            throw th;
        }
    }

    public static final class b implements u2.e {
        public b() {
        }

        @Override // com.inmobi.media.u2.e
        public void a(@NotNull Config r4) {
            Intrinsics.checkNotNullParameter(r4, "config");
            monitor-enter(this);
            d3 r0 = d3.a;     // Catch: Throwable -> L11
            Intrinsics.checkNotNullExpressionValue("d3", "TAG");     // Catch: Throwable -> L11
            d3.d = (SignalsConfig) r4;     // Catch: Throwable -> L11
            f4 r5 = f4.a;     // Catch: Throwable -> L11
            SignalsConfig r1 = d3.d;     // Catch: Throwable -> L11
            if (r1 != null) goto L7;
            String r2 = null;
        L8:
            d3.f = r5.a(r2);     // Catch: Throwable -> L11
            r0.a();     // Catch: Throwable -> L11
            Unit r6 = Unit.a;     // Catch: Throwable -> L11
            monitor-exit(this);
            return;
        L7:
            r2 = r1.getAK();     // Catch: Throwable -> L11
        L11:
            th = move-exception;
            throw th;
        }
    }

    static {
        d3 r0 = new d3();
        a = r0;
        LinkedList<e4> r1 = new LinkedList();
        b = r1;
        c = (LinkedList) r1.clone();
        b r2 = new b();
        a r3 = new a();
        u2.b r4 = u2.a;
        Config r5 = r4.a("signals", vc.b(), r2);
        String r6 = null;
        if ((r5 instanceof SignalsConfig) == false) goto L5;
        SignalsConfig r7 = (SignalsConfig) r5;
    L6:
        d = r7;
        Config r8 = r4.a("ads", vc.b(), r3);
        if ((r8 instanceof AdConfig) == false) goto L9;
        AdConfig r9 = (AdConfig) r8;
    L10:
        e = r9;
        f4 r10 = f4.a;
        SignalsConfig r11 = d;
        if (r11 == null) goto L14;
        r6 = r11.getAK();
    L14:
        f = r10.a(r6);
        g = r0.a(r0.f());
        r0.a();
        return;
    L9:
        r9 = null;
        goto L10
    L5:
        r7 = null;
        goto L6
    }

    public d3() {
    }

    public final String a(List<String> r10) {
        ArrayList r0 = new ArrayList();
        r0.addAll(e3.k);
        r0.removeAll(r10);
        return kotlin.collections.r.r0(r0, ",", null, null, 0, null, null, 62, null);
    }

    public final void a() {
        Context r0 = vc.d();
        if (r0 == null) goto L18;
        Intrinsics.checkNotNullExpressionValue("d3", "TAG");
        t6 r1 = t6.b.a(r0, "c_data_store");
        int r3 = b();
        SignalsConfig r4 = d;
        if (r4 != null) goto L8;
    L10:
        boolean r5 = false;
    L11:
        if (r5 == true) goto L19;
        Intrinsics.checkNotNullExpressionValue("d3", "TAG");
        SignalsConfig r2 = d;
        if (r2 == null) goto L16;
        r3 = r2.getAKV();
    L16:
        r1.b("akv", r3);
        h();
        return;
    L19:
        return;
    L8:
        if (r4.getAKV() != r3) goto L10;
        r5 = true;
        goto L11
    }

    @WorkerThread
    public final void a(long r5, int r7) {
        Intrinsics.checkNotNullExpressionValue("d3", "TAG");
        int r2 = b.size();
    L3:
        if (r2 <= r7) goto L5;
        b.remove();
        r2 = r2 - 1;
        goto L3
    L5:
        Intrinsics.checkNotNullExpressionValue("d3", "TAG");
        Iterator<e4> r8 = b.iterator();
        Intrinsics.checkNotNullExpressionValue(r8, "contextualDataListInternal.iterator()");
    L7:
        if (r8.hasNext() == false) goto L11;
        e4 r0 = r8.next();
        Intrinsics.checkNotNullExpressionValue(r0, "iterator.next()");
        if (r0.b >= r5) goto L15;
        r8.remove();
        goto L7
    L15:
        return;
    }

    @WorkerThread
    public final void a(e4 r3, int r4, long r5) {
        Intrinsics.checkNotNullExpressionValue("d3", "TAG");
        b3 r0 = nc.a.c();
        r0.getClass();
        Objects.toString(r3);
        if (r3 == null) goto L6;
        r0.a(r3);
    L6:
        u1.a(r0, "id NOT IN (SELECT id FROM ( SELECT id FROM c_data WHERE timestamp > " + r5 + " ORDER BY timestamp DESC LIMIT " + r4 + ") foo);", null, 2, null);
    }

    public final int b() {
        Context r0 = vc.d();
        if (r0 != null) goto L5;
        return 1;
    L5:
        return t6.b.a(r0, "c_data_store").a("akv", 1);
    }

    @NotNull
    public final String c() {
        Intrinsics.checkNotNullExpressionValue("d3", "TAG");
        if (g.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L9;
        return "";
    L9:
        JSONArray r1 = new JSONArray();
        long r3 = System.currentTimeMillis() - (((long) d()) * 1000);
        LinkedList<e4> r5 = c;
        ArrayList r6 = new ArrayList();
        Iterator<T> r7 = r5.iterator();
    L11:
        if (r7.hasNext() == false) goto L18;
        Object r8 = r7.next();
        if (((e4) r8).b < r3) goto L15;
        boolean r9 = true;
    L16:
        if (r9 == false) goto L11;
        r6.add(r8);
        goto L11
    L15:
        r9 = false;
        goto L16
    L18:
        Iterator r2 = r6.iterator();
    L20:
        if (r2.hasNext() == false) goto L26;
        String r4 = ((e4) r2.next()).a;
        if (r4 == null) goto L25;
        r1.put(kotlin.text.h.f1(r4).toString());
        goto L20
    L25:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
    L26:
        String r10 = r1.toString();
        Intrinsics.checkNotNullExpressionValue(r10, "jsonArray.toString()");
        return r10;
    L5:
        r0 = false;
        goto L6
    }

    public final int d() {
        AdConfig r0 = e;
        if (r0 == null) goto L7;
        AdConfig.ContextualDataConfig r1 = r0.getContextualData();
        if (r1 == null) goto L7;
        return r1.getExpiryTime();
    L7:
        return 0;
    }

    public final int e() {
        AdConfig r0 = e;
        if (r0 == null) goto L7;
        AdConfig.ContextualDataConfig r1 = r0.getContextualData();
        if (r1 == null) goto L7;
        return r1.getMaxAdRecords();
    L7:
        return 0;
    }

    public final List<String> f() {
        AdConfig r0 = e;
        if (r0 == null) goto L7;
        AdConfig.ContextualDataConfig r1 = r0.getContextualData();
        if (r1 == null) goto L7;
        List<String> r2 = r1.getSkipFields();
    L9:
        if (r2 == null) goto L11;
        return r2;
    L11:
        return kotlin.collections.r.m();
    L7:
        r2 = null;
        goto L9
    }

    public final boolean g() {
        Context r0 = vc.d();
        boolean r1 = true;
        if (r0 == null) goto L5;
        boolean r2 = t6.b.a(r0, "c_data_store").a("isEnabled", true);
    L7:
        if (r2 == true) goto L10;
        Intrinsics.checkNotNullExpressionValue("d3", "TAG");
        Intrinsics.o("isEnabled 1 ", Boolean.valueOf(r2));
        return false;
    L10:
        AdConfig r3 = e;
        if (r3 == null) goto L15;
        AdConfig.ContextualDataConfig r4 = r3.getContextualData();
        if (r4 == null) goto L15;
        int r5 = r4.getMaxAdRecords();
    L17:
        if (r5 > 0) goto L20;
        r1 = false;
    L20:
        Intrinsics.checkNotNullExpressionValue("d3", "TAG");
        Intrinsics.o("isEnabled 2 ", Boolean.valueOf(r1));
        return r1;
    L15:
        r5 = 1;
        goto L17
    L5:
        r2 = true;
        goto L7
    }

    @WorkerThread
    public final void h() {
        monitor-enter(this);
        Intrinsics.checkNotNullExpressionValue("d3", "TAG");     // Catch: Throwable -> L10
        b3 r0 = nc.a.c();     // Catch: Throwable -> L10
        r0.getClass();     // Catch: Throwable -> L10
        o3.a(r0.a, null, null);     // Catch: Exception -> L6 Throwable -> L10
    L7:
        LinkedList<e4> r1 = new LinkedList();     // Catch: Throwable -> L10
        b = r1;     // Catch: Throwable -> L10
        c = (LinkedList) r1.clone();     // Catch: Throwable -> L10
        Unit r2 = Unit.a;     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L6:
        Intrinsics.o("Exception while deleting from table ", r0.a);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }
}
