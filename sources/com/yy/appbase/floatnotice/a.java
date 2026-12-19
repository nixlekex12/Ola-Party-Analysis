package com.yy.appbase.floatnotice;

import com.yy.base.utils.r;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    @NotNull
    public static final C0748a l = null;

    @NotNull
    private c a;

    @Nullable
    private c b;

    @Nullable
    private d c;

    @Nullable
    private d d;

    @NotNull
    private d e;
    private long f;

    @Nullable
    private WeakReference<b> g;

    @Nullable
    private List<String> h;

    @Nullable
    private List<String> i;

    @Nullable
    private HashMap<String, Object> j;

    @NotNull
    private String k;

    /* JADX INFO: renamed from: com.yy.appbase.floatnotice.a$a, reason: collision with other inner class name */
    public static final class C0748a {
        private C0748a() {
        }

        public /* synthetic */ C0748a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final a a(@NotNull a r10) {
            Intrinsics.checkNotNullParameter(r10, "info");
            a r0 = new a(r10.o(), r10.r(), r10.s(), r10.k(), r10.j(), r10.l());
            a.e(r0, a.b(r10));
            a.g(r0, r10.t());
            a.c(r0, r10.i());
            a.d(r0, a.a(r10));
            a.f(r0, r10.q());
            return r0;
        }
    }

    static {
        l = new C0748a(null);
    }

    public a(@NotNull c r2, @Nullable c r3, @Nullable d r4, @Nullable d r5, @NotNull d r6, long r7) {
        Intrinsics.checkNotNullParameter(r2, "leftIcon");
        Intrinsics.checkNotNullParameter(r6, "btnTxt");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r7;
        this.k = "";
        this.k = "FLOAT_NOTICE_" + System.currentTimeMillis();
    }

    public static final /* synthetic */ HashMap a(a r0) {
        return r0.j;
    }

    public static final /* synthetic */ WeakReference b(a r0) {
        return r0.g;
    }

    public static final /* synthetic */ void c(a r0, List r1) {
        r0.i = r1;
    }

    public static final /* synthetic */ void d(a r0, HashMap r1) {
        r0.j = r1;
    }

    public static final /* synthetic */ void e(a r0, WeakReference r1) {
        r0.g = r1;
    }

    public static final /* synthetic */ void f(a r0, String r1) {
        r0.k = r1;
    }

    public static final /* synthetic */ void g(a r0, List r1) {
        r0.h = r1;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if (r8 == null) goto L8;
        Class<?> r2 = r8.getClass();
    L10:
        if (Intrinsics.c(a.class, r2) == true) goto L12;
        return false;
    L12:
        Intrinsics.f(r8, "null cannot be cast to non-null type com.yy.appbase.floatnotice.FloatNoticeInfo");
        a r9 = (a) r8;
        if (Intrinsics.c(this.a, r9.a) == true) goto L16;
        return false;
    L16:
        if (Intrinsics.c(this.b, r9.b) == true) goto L19;
        return false;
    L19:
        if (Intrinsics.c(this.c, r9.c) == true) goto L22;
        return false;
    L22:
        if (Intrinsics.c(this.d, r9.d) == true) goto L25;
        return false;
    L25:
        if (Intrinsics.c(this.e, r9.e) == true) goto L28;
        return false;
    L28:
        if (this.f == r9.f) goto L31;
        return false;
    L31:
        if (Intrinsics.c(this.g, r9.g) == true) goto L33;
        return false;
    L33:
        return true;
    L8:
        r2 = null;
        goto L10
    }

    public final void h(@NotNull String... r5) {
        Intrinsics.checkNotNullParameter(r5, "winName");
        if (this.h != null) goto L5;
        this.h = new ArrayList();
    L5:
        int r0 = 0;
        int r1 = r5.length;
    L6:
        if (r0 >= r1) goto L11;
        String r2 = r5[r0];
        List<String> r3 = this.h;
        Intrinsics.e(r3);
        if (r3.contains(r2) == true) goto L10;
        List<String> r4 = this.h;
        Intrinsics.e(r4);
        r4.add(r2);
    L10:
        r0 = r0 + 1;
        goto L6
    }

    public int hashCode() {
        int r0 = this.a.hashCode() * 31;
        c r1 = this.b;
        int r2 = 0;
        if (r1 == null) goto L5;
        int r3 = r1.hashCode();
    L6:
        int r4 = (r0 + r3) * 31;
        d r5 = this.c;
        if (r5 == null) goto L9;
        int r6 = r5.hashCode();
    L10:
        int r7 = (r4 + r6) * 31;
        d r8 = this.d;
        if (r8 == null) goto L13;
        int r9 = r8.hashCode();
    L14:
        int r10 = (((((r7 + r9) * 31) + this.e.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.f)) * 31;
        WeakReference<b> r11 = this.g;
        if (r11 == null) goto L18;
        r2 = r11.hashCode();
    L18:
        return r10 + r2;
    L13:
        r9 = 0;
        goto L14
    L9:
        r6 = 0;
        goto L10
    L5:
        r3 = 0;
        goto L6
    }

    @Nullable
    public final List<String> i() {
        return this.i;
    }

    @NotNull
    public final d j() {
        return this.e;
    }

    @Nullable
    public final d k() {
        return this.d;
    }

    public final long l() {
        return this.f;
    }

    @Nullable
    public final Object m(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "key");
        if (r.g(this.j) == false) goto L5;
        return null;
    L5:
        HashMap<String, Object> r0 = this.j;
        if (r0 != null) goto L8;
        return null;
    L8:
        return r0.get(r3);
    }

    @NotNull
    public final <T> T n(@NotNull String r2, @NotNull T r3) {
        Intrinsics.checkNotNullParameter(r2, "key");
        Intrinsics.checkNotNullParameter(r3, "defaultValue");
        if (r.g(this.j) == false) goto L5;
        return r3;
    L5:
        HashMap<String, Object> r0 = this.j;
        if (r0 == null) goto L8;
        T r4 = (T) r0.get(r2);
    L10:
        if (r3.getClass().isInstance(r4) == false) goto L13;
        Intrinsics.f(r4, "null cannot be cast to non-null type T of com.yy.appbase.floatnotice.FloatNoticeInfo.getExtend");
        return r4;
    L13:
        return r3;
    L8:
        r4 = null;
        goto L10
    }

    @NotNull
    public final c o() {
        return this.a;
    }

    @Nullable
    public final b p() {
        WeakReference<b> r0 = this.g;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.get();
    }

    @NotNull
    public final String q() {
        return this.k;
    }

    @Nullable
    public final c r() {
        return this.b;
    }

    @Nullable
    public final d s() {
        return this.c;
    }

    @Nullable
    public final List<String> t() {
        return this.h;
    }

    @NotNull
    public String toString() {
        return "FloatNoticeInfo(leftIcon=" + this.a + ", smallIcon=" + this.b + ", title=" + this.c + ", des=" + this.d + ", btnTxt=" + this.e + ", duration=" + this.f + ')';
    }

    public final void u(@NotNull String r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r2, "key");
        Intrinsics.checkNotNullParameter(r3, "value");
        if (this.j != null) goto L5;
        this.j = new HashMap();
    L5:
        HashMap<String, Object> r0 = this.j;
        if (r0 == null) goto L9;
        r0.put(r2, r3);
        return;
    }

    public final void v(@NotNull d r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.e = r2;
    }

    public final void w(@Nullable d r1) {
        this.d = r1;
    }

    public final void x(long r1) {
        this.f = r1;
    }

    public final void y(@Nullable b r2) {
        if (r2 != null) goto L4;
        this.g = null;
        return;
    L4:
        this.g = new WeakReference(r2);
    }
}
