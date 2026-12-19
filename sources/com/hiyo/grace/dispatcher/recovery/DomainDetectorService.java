package com.hiyo.grace.dispatcher.recovery;

import com.hago.kmmbase.g;
import com.hago.kmmbase.h;
import com.hago.kmmbase.k;
import com.hago.kmmbase.l;
import com.hiyo.grace.a0;
import com.hiyo.grace.bridge.NetworkChangeReceiver;
import com.hiyo.grace.bridge.j;
import com.hiyo.grace.c0;
import com.hiyo.grace.common.i;
import com.hiyo.grace.dispatcher.backup.FailureHostInfo;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class DomainDetectorService implements i {

    @NotNull
    public static final a i = null;

    @NotNull
    private final com.hiyo.grace.dispatcher.backup.b a;

    @NotNull
    private final d b;

    @NotNull
    private final h<c> c;

    @NotNull
    private final ArrayList<String> d;

    @NotNull
    private final kotlinx.atomicfu.a e;

    @NotNull
    private final kotlinx.atomicfu.a f;
    private boolean g;

    @NotNull
    private final k h;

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
        private final long b;

        public b(int r1, long r2) {
            this.a = r1;
            this.b = r2;
        }

        public final int a() {
            return this.a;
        }

        public final long b() {
            return this.b;
        }

        public boolean equals(@Nullable Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if ((r8 instanceof b) == true) goto L8;
            return false;
        L8:
            b r9 = (b) r8;
            if (this.a == r9.a) goto L12;
            return false;
        L12:
            if (this.b == r9.b) goto L14;
            return false;
        L14:
            return true;
        }

        public int hashCode() {
            return (this.a * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b);
        }

        @NotNull
        public String toString() {
            return "DomainDetectBundle(countOnce=" + this.a + ", delayOnce=" + this.b + ')';
        }
    }

    @Metadata
    private static final class c {

        @NotNull
        private final FailureHostInfo a;

        @NotNull
        private final b b;
        private int c;
        private int d;

        public c(@NotNull FailureHostInfo r2, @NotNull b r3) {
            Intrinsics.checkNotNullParameter(r2, "hostInfo");
            Intrinsics.checkNotNullParameter(r3, "arg");
            this.a = r2;
            this.b = r3;
        }

        @NotNull
        public final b a() {
            return this.b;
        }

        public final int b() {
            return this.d;
        }

        public final int c() {
            return this.c;
        }

        @NotNull
        public final FailureHostInfo d() {
            return this.a;
        }

        public final void e(int r1) {
            this.d = r1;
        }

        public final void f(int r1) {
            this.c = r1;
        }

        @NotNull
        public String toString() {
            return "DomainDetectJob(hostInfo=" + this.a + ", arg=" + this.b + ", currentDetectIndex=" + this.c + ", currentConnectIndex=" + this.d + ')';
        }
    }

    @Metadata
    public interface d {
        long a(@NotNull FailureHostInfo r1, int r2, @NotNull Throwable r3);

        long b(@NotNull FailureHostInfo r1);

        void c(@NotNull FailureHostInfo r1, int r2);

        long d(@NotNull FailureHostInfo r1);
    }

    static {
        i = new a(null);
    }

    public DomainDetectorService(@NotNull com.hiyo.grace.dispatcher.backup.b r2, @NotNull d r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "listener");
        this.a = r2;
        this.b = r3;
        this.c = new h();
        this.d = new ArrayList();
        this.e = kotlinx.atomicfu.b.a(false);
        this.f = kotlinx.atomicfu.b.a(false);
        this.h = new k();
        c0 r4 = o();
        if (r4 == null) goto L6;
        r4.execute(new com.hiyo.grace.dispatcher.recovery.c(this));
        return;
    }

    public static /* synthetic */ void b(DomainDetectorService r0) {
        j(r0);
    }

    public static /* synthetic */ void c(DomainDetectorService r0, c r1) {
        m(r0, r1);
    }

    public static /* synthetic */ void d(DomainDetectorService r0) {
        f(r0);
    }

    public static /* synthetic */ void e(DomainDetectorService r0) {
        n(r0);
    }

    private static final void f(DomainDetectorService r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.f.b(com.hiyo.grace.bridge.d.g());
        NetworkChangeReceiver.a.b(r2.a.e(), r2);
    }

    public static final /* synthetic */ ArrayList g(DomainDetectorService r0) {
        return r0.d;
    }

    private final void h() {
        if (this.e.a(false, true) == false) goto L6;
        k();
        return;
    }

    private static final void j(DomainDetectorService r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.k();
    }

    private final void k() {
        if (this.f.c() == false) goto L15;
        this.g = false;
    L6:
        if (this.e.c() == false) goto L29;
        c r2 = this.c.b();
        a0 r3 = this.a.e();
        if (r3 == null) goto L12;
        g r4 = r3.logger();
        if (r4 == null) goto L12;
        r4.i("DomainDetectorService", "run detect job info: " + r2);
    L12:
        if (r2 != null) goto L13;
        this.e.d(false);
        goto L6
    L13:
        l(r2);
        goto L6
    L29:
        return;
    L15:
        this.g = true;
        a0 r0 = this.a.e();
        if (r0 == null) goto L27;
        g r1 = r0.logger();
        if (r1 == null) goto L28;
        r1.i("DomainDetectorService", "execute detect job ignore, wait for net");
        return;
    L28:
        return;
    }

    private final void l(final c r9) {
        Result.a r1 = Result.Companion;     // Catch: Throwable -> L8
        String r2 = r9.d().f();     // Catch: Throwable -> L8
        if (r2 != null) goto L6;
        r2 = "";
    L6:
        new j().a(r2, (int) this.b.b(r9.d()));     // Catch: Throwable -> L8
        l.b(this.h, null, new DomainDetectorService$executeDetectJob$1$1(this, r9), 1, null);     // Catch: Throwable -> L8
        this.b.c(r9.d(), r9.c());     // Catch: Throwable -> L8
        Object r3 = Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L8
    L10:
        Throwable r4 = Result.m829exceptionOrNullimpl(r3);
        if (r4 == null) goto L38;
        a0 r5 = this.a.e();
        if (r5 == null) goto L17;
        g r6 = r5.logger();
        if (r6 == null) goto L17;
        r6.e("DomainDetectorService", "connect fail job: " + r9, r4);
    L17:
        r9.e(r9.b() + 1);
        if (r9.b() < r9.a().a()) goto L22;
        r9.e(0);
        long r7 = this.b.a(r9.d(), r9.c(), r4);
        if (r7 < 0) goto L26;
        r9.f(r9.c() + 1);
    L26:
        if (r7 < 0) goto L39;
        a0 r0 = this.a.e();
        if (r0 == null) goto L32;
        g r8 = r0.logger();
        if (r8 == null) goto L32;
        r8.i("DomainDetectorService", "continue detect job: " + r9 + ", delay: " + r7);
    L32:
        c0 r10 = o();
        if (r10 == null) goto L40;
        r10.execute(r7, new com.hiyo.grace.dispatcher.recovery.d(this, r9));
        return;
    L40:
        return;
    L39:
        return;
    L22:
        r7 = r9.a().b();
        if (r7 >= 0) goto L26;
        r7 = 0;
        goto L26
    L38:
        return;
    L8:
        th = move-exception;
        Result.a r11 = Result.Companion;
        r3 = Result.m826constructorimpl(n.a(th));
        goto L10
    }

    private static final void m(DomainDetectorService r1, c r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$job");
        r1.c.a(r2);
        r1.h();
    }

    private static final void n(DomainDetectorService r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        boolean r0 = com.hiyo.grace.bridge.d.g();
        a0 r1 = r4.a.e();
        if (r1 == null) goto L7;
        g r2 = r1.logger();
        if (r2 == null) goto L7;
        r2.i("DomainDetectorService", "net change: " + r0 + ", wait for net: " + r4.g);
    L7:
        if (r0 == true) goto L9;
        return;
    L9:
        if (r4.f.a(false, true) == true) goto L11;
        return;
    L11:
        if (r4.g == false) goto L16;
        r4.h();
        return;
    }

    private final c0 o() {
        return this.a.e().pool();
    }

    @Override // com.hiyo.grace.common.i
    public void a() {
        c0 r0 = o();
        if (r0 == null) goto L6;
        r0.execute(new com.hiyo.grace.dispatcher.recovery.a(this));
        return;
    }

    public final void i(@NotNull final FailureHostInfo r6, @NotNull b r7) {
        Intrinsics.checkNotNullParameter(r6, "info");
        Intrinsics.checkNotNullParameter(r7, "arg");
        boolean r3 = true;
        if (((Boolean) l.d(this.h, null, new DomainDetectorService$createDetectJob$1(this, r6), 1, null)).booleanValue() == false) goto L5;
        return;
    L5:
        this.c.a(new c(r6, r7));
        if (this.e.a(false, true) == false) goto L15;
        long r2 = this.b.d(r6);
        a0 r8 = this.a.e();
        if (r8 == null) goto L12;
        g r9 = r8.logger();
        if (r9 == null) goto L12;
        r9.i("DomainDetectorService", "begin detect host: " + r6 + " in delay: " + r2);
    L12:
        c0 r10 = o();
        if (r10 == null) goto L28;
        r10.execute(r2, new com.hiyo.grace.dispatcher.recovery.b(this));
        return;
    L28:
        return;
    L15:
        a0 r11 = this.a.e();
        if (r11 != null) goto L18;
    L20:
        r3 = false;
    L21:
        if (r3 == false) goto L30;
        a0 r12 = this.a.e();
        if (r12 == null) goto L31;
        g r13 = r12.logger();
        if (r13 == null) goto L32;
        r13.d("DomainDetectorService", "create detect job ignore because already exist");
        return;
    L32:
        return;
    L31:
        return;
    L30:
        return;
    L18:
        if (r11.isDebuggable() != true) goto L20;
        goto L20
    }
}
