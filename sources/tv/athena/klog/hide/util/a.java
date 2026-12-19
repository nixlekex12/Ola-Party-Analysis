package tv.athena.klog.hide.util;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.klog.api.IKLogFlush;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class a {
    private static a x;
    private static int y;
    public static final C2844a z = null;
    private int a;
    private int b;

    @NotNull
    private String c;

    @NotNull
    private String d;

    @NotNull
    private String e;

    @NotNull
    private String f;
    private int g;
    private int h;
    private long i;
    private long j;
    private boolean k;
    private int l;

    @NotNull
    private String m;

    @NotNull
    private String n;

    @NotNull
    private String o;

    @NotNull
    private String p;

    @Nullable
    private IKLogFlush q;

    @NotNull
    private String r;

    @NotNull
    private Object[] s;
    private boolean t;
    private final int u;
    private final int v;

    @Nullable
    private a w;

    /* JADX INFO: renamed from: tv.athena.klog.hide.util.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C2844a {
        private C2844a() {
        }

        public /* synthetic */ C2844a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final a a() {
            monitor-enter(a.class);
        L16:
            th = move-exception;
            throw th;
        L5:
            if (a.a() == null) goto L12;
            a r1 = a.a();     // Catch: Throwable -> L16
            if (r1 != null) goto L9;
            Intrinsics.r();     // Catch: Throwable -> L16
        L9:
            a.c(r1.q());     // Catch: Throwable -> L16
            r1.N(null);     // Catch: Throwable -> L16
            a.d(a.b() - 1);     // Catch: Throwable -> L16
            monitor-exit(a.class);
            return r1;
        L12:
            Unit r2 = Unit.a;     // Catch: Throwable -> L16
            monitor-exit(a.class);
            return new a();
        }
    }

    static {
        z = new C2844a(null);
    }

    public a() {
        this.c = "";
        this.d = "";
        this.e = "";
        this.f = "";
        this.m = "";
        this.n = "";
        this.o = "";
        this.p = "";
        this.r = "";
        this.s = new String[]{""};
        this.t = true;
        this.u = 1;
        this.v = 50;
    }

    public static final /* synthetic */ a a() {
        return x;
    }

    public static final /* synthetic */ int b() {
        return y;
    }

    public static final /* synthetic */ void c(a r0) {
        x = r0;
    }

    public static final /* synthetic */ void d(int r0) {
        y = r0;
    }

    public final void A(@NotNull Object[] r2) {
        Intrinsics.g(r2, "<set-?>");
        this.s = r2;
    }

    public final void B(boolean r1) {
        this.t = r1;
    }

    public final void C(@NotNull String r2) {
        Intrinsics.g(r2, "<set-?>");
        this.d = r2;
    }

    public final void D(@Nullable IKLogFlush r1) {
        this.q = r1;
    }

    public final void E(@NotNull String r2) {
        Intrinsics.g(r2, "<set-?>");
        this.r = r2;
    }

    public final void F(@NotNull String r2) {
        Intrinsics.g(r2, "<set-?>");
        this.e = r2;
    }

    public final void G(int r1) {
        this.b = r1;
    }

    public final void H(int r1) {
        this.g = r1;
    }

    public final void I(@NotNull String r2) {
        Intrinsics.g(r2, "<set-?>");
        this.n = r2;
    }

    public final void J(long r1) {
        this.j = r1;
    }

    public final void K(@NotNull String r2) {
        Intrinsics.g(r2, "<set-?>");
        this.p = r2;
    }

    public final void L(@NotNull String r2) {
        Intrinsics.g(r2, "<set-?>");
        this.f = r2;
    }

    public final void M(@NotNull String r2) {
        Intrinsics.g(r2, "<set-?>");
        this.m = r2;
    }

    public final void N(@Nullable a r1) {
        this.w = r1;
    }

    public final void O(int r1) {
        this.h = r1;
    }

    public final void P(@NotNull String r2) {
        Intrinsics.g(r2, "<set-?>");
        this.o = r2;
    }

    public final void Q(int r1) {
        this.l = r1;
    }

    public final void R(@NotNull String r2) {
        Intrinsics.g(r2, "<set-?>");
        this.c = r2;
    }

    public final void S(long r1) {
        this.i = r1;
    }

    public final void T(boolean r1) {
        this.k = r1;
    }

    public final void U(int r1) {
        this.a = r1;
    }

    @NotNull
    public final Object[] e() {
        return this.s;
    }

    @NotNull
    public final String f() {
        return this.d;
    }

    @Nullable
    public final IKLogFlush g() {
        return this.q;
    }

    @NotNull
    public final String h() {
        return this.r;
    }

    @NotNull
    public final String i() {
        return this.e;
    }

    public final int j() {
        return this.b;
    }

    public final int k() {
        return this.g;
    }

    @NotNull
    public final String l() {
        return this.n;
    }

    public final long m() {
        return this.j;
    }

    @NotNull
    public final String n() {
        return this.p;
    }

    @NotNull
    public final String o() {
        return this.f;
    }

    @NotNull
    public final String p() {
        return this.m;
    }

    @Nullable
    public final a q() {
        return this.w;
    }

    public final int r() {
        return this.h;
    }

    @NotNull
    public final String s() {
        return this.o;
    }

    public final int t() {
        return this.l;
    }

    @NotNull
    public final String u() {
        return this.c;
    }

    public final long v() {
        return this.i;
    }

    public final boolean w() {
        return this.k;
    }

    public final int x() {
        return this.a;
    }

    public final boolean y() {
        return this.t;
    }

    public final void z() {
        this.b = 0;
        this.c = "";
        this.d = "";
        this.e = "";
        this.f = "";
        this.g = 0;
        this.h = 0;
        this.i = 0;
        this.j = 0;
        this.k = false;
        this.l = 0;
        this.m = "";
        this.n = "";
        this.o = "";
        this.p = "";
        this.q = null;
        this.r = "";
        this.s = new String[]{""};
        this.t = true;
        monitor-enter(a.class);
        int r2 = y;     // Catch: Throwable -> L10
        if (r2 >= this.v) goto L7;
        this.w = x;     // Catch: Throwable -> L10
        x = this;     // Catch: Throwable -> L10
        y = r2 + 1;     // Catch: Throwable -> L10
    L7:
        Unit r0 = Unit.a;     // Catch: Throwable -> L10
        monitor-exit(a.class);
        return;
    L10:
        th = move-exception;
        throw th;
    }
}
