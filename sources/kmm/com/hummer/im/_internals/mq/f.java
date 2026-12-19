package kmm.com.hummer.im._internals.mq;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kmm.com.hummer.im._internals.proto.l0;
import kmm.com.hummer.im._internals.proto.m0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class f extends kmm.com.hummer.im._internals.c<l0, m0> {

    @NotNull
    public static final a k = null;
    private final long d;

    @Nullable
    private final String e;
    private final long f;
    private final long g;
    private final int h;

    @Nullable
    private final kmm.com.hummer.im.model.completion.f i;

    @NotNull
    private final kmm.com.hummer.im._internals.log.trace.a.b j;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        k = new a(null);
    }

    public f(long r1, @Nullable String r3, long r4, long r6, int r8, @Nullable kmm.com.hummer.im.model.completion.f r9) {
        this.d = r1;
        this.e = r3;
        this.f = r4;
        this.g = r6;
        this.h = r8;
        this.i = r9;
        this.j = new kmm.com.hummer.im._internals.log.trace.a.b();
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public kmm.com.hummer.im._internals.c.b<l0> d(long r2, long r4, long r6) {
        l0.b r3 = l0.Companion.a().e(r2).b(r4).g(r6).d(this.d);
        String r5 = this.e;
        if (r5 != null) goto L5;
        r5 = "";
    L5:
        l0 r7 = r3.i(r5).h(this.f).c(this.g).f(this.h).a();
        return new kmm.com.hummer.im._internals.c.b(r7, r7.a());
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public kmm.com.hummer.im._internals.c.C2748c<m0> e(@NotNull byte[] r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        m0 r5 = m0.Companion.a().b(r4).a();
        return new kmm.com.hummer.im._internals.c.C2748c(r5.a(), r5.b(), r5);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ String g(m0 r1) {
        return m(r1);
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public String h() {
        return "CheckGrpSysMsgIntegrity";
    }

    @Override // kmm.com.hummer.im._internals.c
    public long i() {
        return this.j.b();
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ void k(m0 r1, kmm.com.hummer.im.f r2) {
        n(r1, r2);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ void l(m0 r1) {
        o(r1);
    }

    @NotNull
    public String m(@Nullable m0 r4) {
        if (r4 != null) goto L6;
        return "null";
    L6:
        return new kmm.com.hummer.im._internals.shared.k().a().b("srvCode", Integer.valueOf(r4.a())).b("srvDesc", r4.b()).toString();
    }

    public void n(@Nullable m0 r1, @NotNull kmm.com.hummer.im.f r2) {
        Intrinsics.checkNotNullParameter(r2, "error");
        kmm.com.hummer.im.model.completion.a.a(this.i, r2);
    }

    public void o(@NotNull m0 r2) {
        Intrinsics.checkNotNullParameter(r2, "res");
        kmm.com.hummer.im.model.completion.a.d(this.i);
    }
}
