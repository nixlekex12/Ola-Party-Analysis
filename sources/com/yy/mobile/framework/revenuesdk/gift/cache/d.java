package com.yy.mobile.framework.revenuesdk.gift.cache;

import android.content.Context;
import android.os.SystemClock;
import com.yy.mobile.framework.revenuesdk.gift.GiftListFrom;
import com.yy.mobile.framework.revenuesdk.gift.bean.f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class d implements com.yy.mobile.framework.revenuesdk.gift.cache.a {

    @NotNull
    public static final a c = null;

    @NotNull
    private final Map<b, f> a;

    @NotNull
    private final Map<C2664d, c> b;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public static final class b {
        private final int a;

        @Nullable
        private final String b;
        private final boolean c;
        private int d;

        public b(int r1, @Nullable String r2, boolean r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public final int a() {
            return this.a;
        }

        public final int b() {
            return this.d;
        }

        public final void c(int r1) {
            this.d = r1;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof b) == true) goto L8;
            return false;
        L8:
            b r6 = (b) r5;
            if (this.a == r6.a) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.b, r6.b) == true) goto L15;
            return false;
        L15:
            if (this.c == r6.c) goto L17;
            return false;
        L17:
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v4, types: [int] */
        /* JADX WARN: Type inference failed for: r1v4, types: [int] */
        /* JADX WARN: Type inference failed for: r1v5 */
        /* JADX WARN: Type inference failed for: r1v7 */
        public int hashCode() {
            int r0 = this.a * 31;
            String r1 = this.b;
            if (r1 != null) goto L5;
            int r2 = 0;
        L6:
            int r3 = (r0 + r2) * 31;
            boolean r4 = this.c;
            ?? r5 = r4;
            if (r4 == false) goto L10;
            r5 = 1;
        L10:
            return r3 + r5;
        L5:
            r2 = r1.hashCode();
            goto L6
        }

        @NotNull
        public String toString() {
            return "GiftKey(propId=" + this.a + ", cacheKey=" + this.b + ", visible=" + this.c + ')';
        }
    }

    @Metadata
    public final class c {

        @NotNull
        private final String a;

        @NotNull
        private final String b;

        @NotNull
        private final List<b> c;
        final /* synthetic */ d d;

        public c(@NotNull d r2, @NotNull String r3, @NotNull String r4, List<b> r5) {
            Intrinsics.checkNotNullParameter(r3, "md5Version");
            Intrinsics.checkNotNullParameter(r4, "reduceJsonMsg");
            Intrinsics.checkNotNullParameter(r5, "giftKeyList");
            this.d = r2;
            this.a = r3;
            this.b = r4;
            this.c = r5;
        }

        @NotNull
        public final List<f> a() {
            List<b> r0 = this.c;
            d r1 = this.d;
            ArrayList r2 = new ArrayList(r.w(r0, 10));
            Iterator<T> r3 = r0.iterator();
        L4:
            if (r3.hasNext() == false) goto L7;
            b r4 = (b) r3.next();
            r2.add((f) d.j(r1).get(r4));
            goto L4
        L7:
            return r.e0(r2);
        }

        @NotNull
        public final String b() {
            return this.a;
        }

        @NotNull
        public final String c() {
            return this.b;
        }
    }

    /* JADX INFO: renamed from: com.yy.mobile.framework.revenuesdk.gift.cache.d$d, reason: collision with other inner class name */
    @Metadata
    public static final class C2664d {
        private final int a;
        private final int b;
        private final int c;

        public C2664d(int r1, int r2, int r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof C2664d) == true) goto L8;
            return false;
        L8:
            C2664d r6 = (C2664d) r5;
            if (this.a == r6.a) goto L12;
            return false;
        L12:
            if (this.b == r6.b) goto L15;
            return false;
        L15:
            if (this.c == r6.c) goto L17;
            return false;
        L17:
            return true;
        }

        public int hashCode() {
            return (((this.a * 31) + this.b) * 31) + this.c;
        }

        @NotNull
        public String toString() {
            return "GiftListKey(usedChannel=" + this.a + ", liveCategoryId=" + this.b + ", currencyType=" + this.c + ')';
        }
    }

    static {
        c = new a(null);
    }

    public d() {
        this.a = new HashMap(Segment.SHARE_MINIMUM);
        this.b = new HashMap();
    }

    public static final /* synthetic */ Map j(d r0) {
        return r0.a;
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.cache.a
    @NotNull
    public synchronized com.yy.mobile.framework.revenuesdk.gift.cache.a.c a(int r2, int r3, int r4, @NotNull String r5, @NotNull List<Integer> r6) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r5, "language");     // Catch: Throwable -> L23
        Intrinsics.checkNotNullParameter(r6, "propsIdList");     // Catch: Throwable -> L23
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.GiftListMemoryCache", "loadGiftListByPropsIdList start");     // Catch: Throwable -> L23
        c r7 = (c) r.u0(this.b.values());     // Catch: Throwable -> L23
        Map<b, f> r8 = this.a;     // Catch: Throwable -> L23
        LinkedHashMap r9 = new LinkedHashMap(j0.d(r8.size()));     // Catch: Throwable -> L23
        Iterator<T> r10 = r8.entrySet().iterator();     // Catch: Throwable -> L23
    L5:
        if (r10.hasNext() == false) goto L7;
        Object r11 = r10.next();     // Catch: Throwable -> L23
        r9.put(Integer.valueOf(((b) ((Map.Entry) r11).getKey()).a()), ((Map.Entry) r11).getValue());     // Catch: Throwable -> L23
        goto L5
    L7:
        ArrayList r12 = new ArrayList(r.w(r6, 10));     // Catch: Throwable -> L23
        Iterator<T> r13 = r6.iterator();     // Catch: Throwable -> L23
    L9:
        if (r13.hasNext() == false) goto L11;
        r12.add((f) r9.get(Integer.valueOf(((Number) r13.next()).intValue())));     // Catch: Throwable -> L23
        goto L9
    L11:
        List r14 = r.e0(r12);     // Catch: Throwable -> L23
        if (r7 == null) goto L15;
        String r15 = r7.b();     // Catch: Throwable -> L23
        if (r15 == null) goto L15;
    L16:
        if (r7 == null) goto L19;
        String r16 = r7.c();     // Catch: Throwable -> L23
        if (r16 == null) goto L19;
    L20:
        com.yy.mobile.framework.revenuesdk.gift.cache.a.c r17 = new com.yy.mobile.framework.revenuesdk.gift.cache.a.c(r14, r15, r16, i());     // Catch: Throwable -> L23
        monitor-exit(this);
        return r17;
    L19:
        r16 = "";
    L15:
        r15 = "";
    L23:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.cache.a
    @NotNull
    public synchronized com.yy.mobile.framework.revenuesdk.gift.cache.a.c b(int r2, int r3, int r4, @NotNull String r5) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r5, "language");     // Catch: Throwable -> L19
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.GiftListMemoryCache", "loadGiftList start");     // Catch: Throwable -> L19
        C2664d r6 = new C2664d(r2, r3, r4);     // Catch: Throwable -> L19
        c r7 = this.b.get(r6);     // Catch: Throwable -> L19
        if (r7 == null) goto L7;
        List<f> r8 = r7.a();     // Catch: Throwable -> L19
        if (r8 == null) goto L7;
    L8:
        if (r7 == null) goto L11;
        String r9 = r7.b();     // Catch: Throwable -> L19
        if (r9 == null) goto L11;
    L12:
        if (r7 == null) goto L15;
        String r10 = r7.c();     // Catch: Throwable -> L19
        if (r10 == null) goto L15;
    L16:
        com.yy.mobile.framework.revenuesdk.gift.cache.a.c r11 = new com.yy.mobile.framework.revenuesdk.gift.cache.a.c(r8, r9, r10, i());     // Catch: Throwable -> L19
        monitor-exit(this);
        return r11;
    L15:
        r10 = "";
    L11:
        r9 = "";
    L7:
        r8 = r.m();     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.cache.a
    @Nullable
    public synchronized com.yy.mobile.framework.revenuesdk.gift.cache.a.C2663a c(int r5, int r6, int r7, int r8, @NotNull String r9) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r9, "language");     // Catch: Throwable -> L25
        c r10 = this.b.get(new C2664d(r7, r6, r8));     // Catch: Throwable -> L25
        if (r10 == null) goto L7;
        String r11 = r10.c();     // Catch: Throwable -> L25
        if (r11 == null) goto L7;
    L8:
        Iterator<Map.Entry<b, f>> r12 = this.a.entrySet().iterator();     // Catch: Throwable -> L25
        com.yy.mobile.framework.revenuesdk.gift.cache.a.C2663a r13 = null;
        f r0 = null;
    L10:
        if (r12.hasNext() == false) goto L21;
        Map.Entry<b, f> r1 = r12.next();     // Catch: Throwable -> L25
        b r2 = r1.getKey();     // Catch: Throwable -> L25
        f r3 = r1.getValue();     // Catch: Throwable -> L25
        if (r2.a() != r5) goto L15;
        r0 = r3;
    L15:
        if (r2.a() != r5) goto L10;
        if (r2.b() != r7) goto L10;
        com.yy.mobile.framework.revenuesdk.gift.cache.a.C2663a r14 = new com.yy.mobile.framework.revenuesdk.gift.cache.a.C2663a(r3, r11);     // Catch: Throwable -> L25
        monitor-exit(this);
        return r14;
    L21:
        if (r0 == null) goto L23;
        r13 = new com.yy.mobile.framework.revenuesdk.gift.cache.a.C2663a(r0, r11);     // Catch: Throwable -> L25
    L23:
        monitor-exit(this);
        return r13;
    L7:
        r11 = "";
    L25:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.cache.a
    public void d(@NotNull Context r2, @NotNull com.yy.mobile.framework.revenuesdk.baseapi.config.a r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "giftListCacheConfig");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.GiftListMemoryCache", "init");
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.cache.a
    @NotNull
    public synchronized String e(int r2, int r3, int r4, @NotNull String r5) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r5, "language");     // Catch: Throwable -> L10
        C2664d r6 = new C2664d(r2, r3, r4);     // Catch: Throwable -> L10
        c r7 = this.b.get(r6);     // Catch: Throwable -> L10
        if (r7 == null) goto L7;
        String r8 = r7.b();     // Catch: Throwable -> L10
        if (r8 == null) goto L7;
    L8:
        monitor-exit(this);
        return r8;
    L7:
        r8 = "";
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.cache.a
    public synchronized void f(int r2, int r3, int r4, @NotNull String r5, @NotNull Map<Integer, Integer> r6) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r5, "language");     // Catch: Throwable -> L22
        Intrinsics.checkNotNullParameter(r6, "propsIdVersionMap");     // Catch: Throwable -> L22
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.GiftListMemoryCache", "clean expired cache start");     // Catch: Throwable -> L22
        ArrayList r7 = new ArrayList();     // Catch: Throwable -> L22
        Iterator<Map.Entry<b, f>> r8 = this.a.entrySet().iterator();     // Catch: Throwable -> L22
    L5:
        if (r8.hasNext() == false) goto L14;
        Map.Entry<b, f> r9 = r8.next();     // Catch: Throwable -> L22
        Integer r10 = r6.get(Integer.valueOf(r9.getValue().h()));     // Catch: Throwable -> L22
        if (r10 == null) goto L9;
        int r11 = r10.intValue();     // Catch: Throwable -> L22
    L11:
        if (r11 <= r9.getValue().k()) goto L5;
        r7.add(r9.getKey());     // Catch: Throwable -> L22
        goto L5
    L9:
        r11 = Integer.MIN_VALUE;
        goto L11
    L14:
        if ((!r7.isEmpty()) == false) goto L20;
        Iterator r12 = r7.iterator();     // Catch: Throwable -> L22
    L17:
        if (r12.hasNext() == false) goto L19;
        this.a.remove((b) r12.next());     // Catch: Throwable -> L22
        goto L17
    L19:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.GiftListMemoryCache", "clean expired cache end: needRemoveKeys.size = " + r7.size());     // Catch: Throwable -> L22
    L20:
        monitor-exit(this);
        return;
    L22:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.cache.a
    public synchronized void g(int r8, int r9, int r10, @NotNull String r11, @NotNull com.yy.mobile.framework.revenuesdk.gift.cache.a.b r12) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r11, "language");     // Catch: Throwable -> L19
        Intrinsics.checkNotNullParameter(r12, "cacheRequest");     // Catch: Throwable -> L19
        C2664d r13 = new C2664d(r8, r9, r10);     // Catch: Throwable -> L19
        c r14 = this.b.get(r13);     // Catch: Throwable -> L19
        if (r14 == null) goto L6;
        String r15 = r14.b();     // Catch: Throwable -> L19
    L8:
        if (Intrinsics.c(r15, r12.b()) == false) goto L12;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.GiftListMemoryCache", "updateGiftList but not changed: md5Version = " + r12.b());     // Catch: Throwable -> L19
        monitor-exit(this);
        return;
    L12:
        long r16 = SystemClock.elapsedRealtime();     // Catch: Throwable -> L19
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.GiftListMemoryCache", "updateGiftList start: md5Version = " + r12.b());     // Catch: Throwable -> L19
        ArrayList r0 = new ArrayList();     // Catch: Throwable -> L19
        c r1 = new c(this, r12.b(), r12.d(), r0);     // Catch: Throwable -> L19
        Iterator<f> r17 = r12.c().iterator();     // Catch: Throwable -> L19
    L14:
        if (r17.hasNext() == false) goto L16;
        f r2 = r17.next();     // Catch: Throwable -> L19
        b r3 = new b(r2.h(), r2.b(), r2.l());     // Catch: Throwable -> L19
        r3.c(r8);     // Catch: Throwable -> L19
        this.a.put(r3, r2);     // Catch: Throwable -> L19
        r0.add(r3);     // Catch: Throwable -> L19
        goto L14
    L16:
        this.b.put(r13, r1);     // Catch: Throwable -> L19
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.GiftListMemoryCache", "updateGiftList end: cost = " + (SystemClock.elapsedRealtime() - r16) + "ms");     // Catch: Throwable -> L19
        monitor-exit(this);
        return;
    L6:
        r15 = null;
    L19:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.cache.a
    public synchronized void h(int r3, int r4, int r5, @NotNull String r6, @NotNull List<f> r7) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r6, "language");     // Catch: Throwable -> L10
        Intrinsics.checkNotNullParameter(r7, "propsList");     // Catch: Throwable -> L10
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.GiftListMemoryCache", "updateGift");     // Catch: Throwable -> L10
        Iterator<T> r8 = r7.iterator();     // Catch: Throwable -> L10
    L5:
        if (r8.hasNext() == false) goto L8;
        f r9 = (f) r8.next();     // Catch: Throwable -> L10
        b r10 = new b(r9.h(), r9.b(), r9.l());     // Catch: Throwable -> L10
        r10.c(r3);     // Catch: Throwable -> L10
        this.a.put(r10, r9);     // Catch: Throwable -> L10
        goto L5
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.cache.a
    @NotNull
    public GiftListFrom i() {
        return GiftListFrom.MEMORY;
    }
}
