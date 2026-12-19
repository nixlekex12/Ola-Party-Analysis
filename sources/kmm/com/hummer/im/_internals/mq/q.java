package kmm.com.hummer.im._internals.mq;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kmm.com.hummer.im._internals.proto.t0;
import kmm.com.hummer.im._internals.proto.u0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class q extends kmm.com.hummer.im._internals.c<t0, u0> {

    @NotNull
    public static final a m = null;
    private final int d;
    private final long e;

    @Nullable
    private final String f;

    @Nullable
    private final String g;
    private final long h;
    private final int i;
    private final boolean j;

    @NotNull
    private final kmm.com.hummer.im.model.completion.g<kmm.com.hummer.im._internals.services.mq.d> k;

    @NotNull
    private final kmm.com.hummer.im._internals.log.trace.a.b l;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        m = new a(null);
    }

    public q(int r2, long r3, @Nullable String r5, @Nullable String r6, long r7, int r9, boolean r10, @NotNull kmm.com.hummer.im.model.completion.g<kmm.com.hummer.im._internals.services.mq.d> r11) {
        Intrinsics.checkNotNullParameter(r11, "completion");
        this.d = r2;
        this.e = r3;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r9;
        this.j = r10;
        this.k = r11;
        this.l = new kmm.com.hummer.im._internals.log.trace.a.b();
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public kmm.com.hummer.im._internals.c.b<t0> d(long r2, long r4, long r6) throws Throwable {
        t0.b r3 = t0.Companion.a().g(r2).b(r4).i(r6).d(this.e).l(kmm.com.hummer.im.d.a.x());
        String r5 = this.f;
        String r7 = "";
        if (r5 != null) goto L5;
        r5 = "";
    L5:
        t0.b r8 = r3.k(r5).c(this.h).f(this.i).j(!this.j).h(this.d);
        String r9 = this.g;
        if (r9 == null) goto L9;
        r7 = r9;
    L9:
        t0 r10 = r8.e(r7).a();
        return new kmm.com.hummer.im._internals.c.b(r10, r10.a());
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public kmm.com.hummer.im._internals.c.C2748c<u0> e(@NotNull byte[] r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        u0 r5 = u0.Companion.a().b(r4).a();
        return new kmm.com.hummer.im._internals.c.C2748c(r5.a(), r5.d(), r5);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ String f(t0 r1) {
        return m(r1);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ String g(u0 r1) {
        return n(r1);
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public String h() {
        return "PullGroupSysMsg";
    }

    @Override // kmm.com.hummer.im._internals.c
    public long i() {
        return this.l.b();
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ void k(u0 r1, kmm.com.hummer.im.f r2) {
        v(r1, r2);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ void l(u0 r1) {
        w(r1);
    }

    @NotNull
    public String m(@NotNull t0 r3) {
        Intrinsics.checkNotNullParameter(r3, "request");
        return new kmm.com.hummer.im._internals.shared.k().b("queueId", Integer.valueOf(this.d)).b("groupId", Long.valueOf(this.e)).b("topic", this.f).b("region", this.g).b("seqId", Long.valueOf(this.h)).b("count", Integer.valueOf(this.i)).b("isInitialDrain", Boolean.valueOf(this.j)).toString();
    }

    @NotNull
    public String n(@Nullable u0 r4) {
        if (r4 != null) goto L6;
        return "null";
    L6:
        return new kmm.com.hummer.im._internals.shared.k().a().b("code", Integer.valueOf(r4.a())).b("desc", r4.d()).toString();
    }

    @NotNull
    public final kmm.com.hummer.im.model.completion.g<kmm.com.hummer.im._internals.services.mq.d> o() {
        return this.k;
    }

    public final int p() {
        return this.i;
    }

    public final long q() {
        return this.e;
    }

    public final int r() {
        return this.d;
    }

    @Nullable
    public final String s() {
        return this.g;
    }

    public final long t() {
        return this.h;
    }

    @Nullable
    public final String u() {
        return this.f;
    }

    public void v(@Nullable u0 r1, @NotNull kmm.com.hummer.im.f r2) {
        Intrinsics.checkNotNullParameter(r2, "error");
        kmm.com.hummer.im.model.completion.a.b(this.k, r2);
    }

    public void w(@NotNull u0 r6) throws Throwable {
        Intrinsics.checkNotNullParameter(r6, "res");
        if (r6.c() <= 0) goto L5;
        Long r0 = Long.valueOf(r6.c());
    L6:
        kmm.com.hummer.im.model.completion.a.e(this.k, new kmm.com.hummer.im._internals.services.mq.d(r6.e(), r6.b(), r0));
        return;
    L5:
        r0 = null;
        goto L6
    }

    public final boolean x() {
        return this.j;
    }
}
