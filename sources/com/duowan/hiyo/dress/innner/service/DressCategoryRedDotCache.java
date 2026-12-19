package com.duowan.hiyo.dress.innner.service;

import androidx.annotation.Keep;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.u1;
import com.yy.base.utils.w1;
import commodity.CommodityType;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
final class DressCategoryRedDotCache {
    private final int a;

    @NotNull
    private final Object b;

    @NotNull
    private Set<c> c;
    private volatile boolean d;

    @Keep
    public static final class Data {

        @NotNull
        private final List<Long> idList;

        /* JADX WARN: Multi-variable type inference failed */
        public Data() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public Data(@NotNull List<Long> r2) {
            Intrinsics.checkNotNullParameter(r2, "idList");
            this.idList = r2;
        }

        public /* synthetic */ Data(List r1, int r2, DefaultConstructorMarker r3) {
            if ((r2 & 1) == 0) goto L5;
            r1 = r.m();
        L5:
            this(r1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Data copy$default(Data r0, List r1, int r2, Object r3) {
            if ((r2 & 1) == 0) goto L6;
            r1 = r0.idList;
        L6:
            return r0.copy(r1);
        }

        @NotNull
        public final List<Long> component1() {
            return this.idList;
        }

        @NotNull
        public final Data copy(@NotNull List<Long> r2) {
            Intrinsics.checkNotNullParameter(r2, "idList");
            return new Data(r2);
        }

        public boolean equals(@Nullable Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof Data) == true) goto L9;
            return false;
        L9:
            if (Intrinsics.c(this.idList, ((Data) r4).idList) == true) goto L11;
            return false;
        L11:
            return true;
        }

        @NotNull
        public final List<Long> getIdList() {
            return this.idList;
        }

        public int hashCode() {
            return this.idList.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(idList=" + this.idList + ')';
        }
    }

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ DressCategoryRedDotCache a;
        final /* synthetic */ Function0 b;

        public a(DressCategoryRedDotCache r1, Function0 r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Object r0 = DressCategoryRedDotCache.c(this.a);
            monitor-enter(r0);
        L42:
            th = move-exception;
            throw th;
        L5:
            if (DressCategoryRedDotCache.d(this.a) == false) goto L11;
            Function0 r1 = this.b;     // Catch: Throwable -> L42
            if (r1 == null) goto L9;
            r1.invoke();     // Catch: Throwable -> L42
        L9:
            monitor-exit(r0);
            return;
        L11:
            DressCategoryRedDotCache.f(this.a);     // Catch: Throwable -> L42
            String r3 = DressCategoryRedDotCache.a(this.a);     // Catch: Exception -> L34 Throwable -> L42
            if (w1.j0(r3) == false) goto L32;
            Data r4 = (Data) com.yy.base.utils.json.a.h(r3, Data.class);     // Catch: Exception -> L34 Throwable -> L42
            if (r4 == null) goto L18;
            List<Long> r5 = r4.getIdList();     // Catch: Exception -> L34 Throwable -> L42
        L19:
            if (r5 != null) goto L21;
        L24:
            boolean r6 = true;
        L25:
            if (r6 == true) goto L31;
            Set r7 = DressCategoryRedDotCache.e(this.a);     // Catch: Exception -> L34 Throwable -> L42
            ArrayList r8 = new ArrayList(r.w(r5, 10));     // Catch: Exception -> L34 Throwable -> L42
            Iterator<T> r9 = r5.iterator();     // Catch: Exception -> L34 Throwable -> L42
        L28:
            if (r9.hasNext() == false) goto L30;
            r8.add(new c(((Number) r9.next()).longValue(), DressCategoryRedDotCache.b(this.a)));     // Catch: Exception -> L34 Throwable -> L42
            goto L28
        L30:
            r7.addAll(r8);     // Catch: Exception -> L34 Throwable -> L42
        L31:
            com.yy.base.logger.m.l("FTDressRedDot", "file no exit " + r3 + ", size: " + DressCategoryRedDotCache.e(this.a).size(), new Object[0]);     // Catch: Exception -> L34 Throwable -> L42
        L36:
            DressCategoryRedDotCache.g(this.a, true);     // Catch: Throwable -> L42
            Function0 r2 = this.b;     // Catch: Throwable -> L42
            if (r2 == null) goto L39;
            r2.invoke();     // Catch: Throwable -> L42
        L39:
            Unit r10 = Unit.a;     // Catch: Throwable -> L42
            goto L9
        L21:
            if (r5.isEmpty() == true) goto L24;
            r6 = false;
            goto L25
        L18:
            r5 = null;
            goto L19
        L32:
            com.yy.base.logger.m.l("FTDressRedDot", "file no exit " + r3, new Object[0]);     // Catch: Exception -> L34 Throwable -> L42
        L34:
            e = move-exception;
            com.yy.base.logger.m.c("FTDressRedDot", "readFile", e, new Object[0]);     // Catch: Throwable -> L42
            w1.D(DressCategoryRedDotCache.a(this.a));     // Catch: Throwable -> L42
            goto L36
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ DressCategoryRedDotCache a;

        public b(DressCategoryRedDotCache r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Object r0 = DressCategoryRedDotCache.c(this.a);
            monitor-enter(r0);
            Set r1 = DressCategoryRedDotCache.e(this.a);     // Catch: Throwable -> L11
            ArrayList r2 = new ArrayList(r.w(r1, 10));     // Catch: Throwable -> L11
            Iterator r3 = r1.iterator();     // Catch: Throwable -> L11
        L6:
            if (r3.hasNext() == false) goto L8;
            r2.add(Long.valueOf(((c) r3.next()).b()));     // Catch: Throwable -> L11
            goto L6
        L8:
            Data r4 = new Data(r2);     // Catch: Throwable -> L11
            com.yy.base.utils.json.a.q(DressCategoryRedDotCache.a(this.a), r4, Data.class);     // Catch: Throwable -> L11
            Unit r5 = Unit.a;     // Catch: Throwable -> L11
            monitor-exit(r0);
            return;
        L11:
            th = move-exception;
            throw th;
        }
    }

    public DressCategoryRedDotCache(int r1) {
        this.a = r1;
        this.b = new Object();
        this.c = new LinkedHashSet();
    }

    public static final /* synthetic */ String a(DressCategoryRedDotCache r0) {
        return r0.j();
    }

    public static final /* synthetic */ int b(DressCategoryRedDotCache r0) {
        return r0.a;
    }

    public static final /* synthetic */ Object c(DressCategoryRedDotCache r0) {
        return r0.b;
    }

    public static final /* synthetic */ boolean d(DressCategoryRedDotCache r0) {
        return r0.d;
    }

    public static final /* synthetic */ Set e(DressCategoryRedDotCache r0) {
        return r0.c;
    }

    public static final /* synthetic */ boolean f(DressCategoryRedDotCache r0) {
        return r0.l();
    }

    public static final /* synthetic */ void g(DressCategoryRedDotCache r0, boolean r1) {
        r0.d = r1;
    }

    public static final /* synthetic */ void h(DressCategoryRedDotCache r0) {
        r0.o();
    }

    private final String j() {
        com.yy.base.utils.filestorage.b r0 = com.yy.base.utils.filestorage.b.l();
        StringBuilder r1 = new StringBuilder();
        r1.append("dress");
        String r6 = File.separator;
        r1.append(r6);
        r1.append(this.a);
        File r2 = r0.g(r1.toString(), true, true, false, 1);
        if (r2 == null) goto L5;
        String r3 = r2.getAbsolutePath();
    L7:
        return r3 + r6 + "dress_mall_red_dot.txt";
    L5:
        r3 = null;
        goto L7
    }

    private final String k() {
        boolean r0 = com.yy.base.g.a;
        return com.yy.base.utils.filestorage.b.l().h() + File.separator + "dress_mall_red_dot_3.txt";
    }

    private final boolean l() {
        if (this.a == CommodityType.CommodityTypePersonalDecorate.getValue()) goto L5;
    L19:
        return false;
    L5:
        if (u1.a.a("5.2.0") == false) goto L19;
        String r0 = k();     // Catch: Exception -> L17
        if (w1.j0(r0) == false) goto L19;
        JSONObject r3 = new JSONObject(w1.s0(r0));     // Catch: Exception -> L17
        Iterator<String> r1 = r3.keys();     // Catch: Exception -> L17
        Intrinsics.checkNotNullExpressionValue(r1, "json.keys()");     // Catch: Exception -> L17
    L10:
        if (r1.hasNext() == false) goto L14;
        JSONArray r4 = r3.getJSONArray(r1.next());     // Catch: Exception -> L17
        int r5 = r4.length();     // Catch: Exception -> L17
        int r6 = 0;
    L12:
        if (r6 >= r5) goto L10;
        long r7 = r4.optLong(r6);     // Catch: Exception -> L17
        this.c.add(new c(r7, this.a));     // Catch: Exception -> L17
        r6 = r6 + 1;     // Catch: Exception -> L17
        goto L12
    L14:
        w1.D(r0);     // Catch: Exception -> L17
        return true;
    L17:
        e = move-exception;
        com.yy.base.logger.m.c("FTDressRedDot", "migration", e, new Object[0]);
        goto L19
    }

    private final void m(Function0<Unit> r12) {
        if (this.d == false) goto L8;
        if (r12 == null) goto L53;
        r12.invoke();
        return;
    L53:
        return;
    L8:
        if (u.O() == false) goto L10;
        u.S(new a(this, r12));
        return;
    L10:
        Object r0 = c(this);
        monitor-enter(r0);
    L47:
        th = move-exception;
        throw th;
    L13:
        if (d(this) == false) goto L16;
        if (r12 == null) goto L45;
        r12.invoke();     // Catch: Throwable -> L47
    L45:
        monitor-exit(r0);
        return;
    L16:
        f(this);     // Catch: Throwable -> L47
        String r3 = a(this);     // Catch: Exception -> L39 Throwable -> L47
        if (w1.j0(r3) == false) goto L37;
        Data r4 = (Data) com.yy.base.utils.json.a.h(r3, Data.class);     // Catch: Exception -> L39 Throwable -> L47
        if (r4 == null) goto L23;
        List<Long> r5 = r4.getIdList();     // Catch: Exception -> L39 Throwable -> L47
    L24:
        if (r5 != null) goto L26;
    L29:
        boolean r6 = true;
    L30:
        if (r6 == true) goto L36;
        Set r7 = e(this);     // Catch: Exception -> L39 Throwable -> L47
        ArrayList r8 = new ArrayList(r.w(r5, 10));     // Catch: Exception -> L39 Throwable -> L47
        Iterator<T> r9 = r5.iterator();     // Catch: Exception -> L39 Throwable -> L47
    L33:
        if (r9.hasNext() == false) goto L35;
        r8.add(new c(((Number) r9.next()).longValue(), b(this)));     // Catch: Exception -> L39 Throwable -> L47
        goto L33
    L35:
        r7.addAll(r8);     // Catch: Exception -> L39 Throwable -> L47
    L36:
        com.yy.base.logger.m.l("FTDressRedDot", "file no exit " + r3 + ", size: " + e(this).size(), new Object[0]);     // Catch: Exception -> L39 Throwable -> L47
    L41:
        g(this, true);     // Catch: Throwable -> L47
        if (r12 == null) goto L44;
        r12.invoke();     // Catch: Throwable -> L47
    L44:
        Unit r13 = Unit.a;     // Catch: Throwable -> L47
        goto L45
    L26:
        if (r5.isEmpty() == true) goto L29;
        r6 = false;
        goto L30
    L23:
        r5 = null;
        goto L24
    L37:
        com.yy.base.logger.m.l("FTDressRedDot", "file no exit " + r3, new Object[0]);     // Catch: Exception -> L39 Throwable -> L47
    L39:
        e = move-exception;
        com.yy.base.logger.m.c("FTDressRedDot", "readFile", e, new Object[0]);     // Catch: Throwable -> L47
        w1.D(a(this));     // Catch: Throwable -> L47
        goto L41
    }

    private final void o() {
        if (u.O() == false) goto L5;
        u.S(new b(this));
        return;
    L5:
        Object r0 = c(this);
        monitor-enter(r0);
        Set r1 = e(this);     // Catch: Throwable -> L14
        ArrayList r2 = new ArrayList(r.w(r1, 10));     // Catch: Throwable -> L14
        Iterator r3 = r1.iterator();     // Catch: Throwable -> L14
    L9:
        if (r3.hasNext() == false) goto L11;
        r2.add(Long.valueOf(((c) r3.next()).b()));     // Catch: Throwable -> L14
        goto L9
    L11:
        Data r4 = new Data(r2);     // Catch: Throwable -> L14
        com.yy.base.utils.json.a.q(a(this), r4, Data.class);     // Catch: Throwable -> L14
        Unit r5 = Unit.a;     // Catch: Throwable -> L14
        monitor-exit(r0);
        return;
    L14:
        th = move-exception;
        throw th;
    }

    public final void i(@NotNull SubMallTab r4) {
        Intrinsics.checkNotNullParameter(r4, "sub");
        if (r4.getItems().isEmpty() == false) goto L5;
        return;
    L5:
        boolean r0 = false;
        Iterator<T> r5 = r4.getItems().iterator();
    L7:
        if (r5.hasNext() == false) goto L11;
        MallBaseItem r1 = (MallBaseItem) r5.next();
        if (this.c.add(r1.getKey()) == false) goto L7;
        r0 = true;
        goto L7
    L11:
        if (r0 == false) goto L19;
        m(new DressCategoryRedDotCache$clearTabRed$2(this));
        return;
    }

    public final void n(@NotNull final SubMallTab r2, @NotNull final Function1<? super Boolean, Unit> r3) {
        Intrinsics.checkNotNullParameter(r2, "sub");
        Intrinsics.checkNotNullParameter(r3, "callback");
        m(new DressCategoryRedDotCache$tabHadRed$1(r2, this, r3));
    }
}
