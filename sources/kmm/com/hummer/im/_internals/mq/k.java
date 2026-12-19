package kmm.com.hummer.im._internals.mq;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kmm.com.hummer.im._internals.proto.f1;
import kmm.com.hummer.im._internals.proto.g1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class k extends kmm.com.hummer.im._internals.c<f1, g1> {

    @NotNull
    public static final a h = null;
    private final int d;

    @Nullable
    private final String e;

    @NotNull
    private final kmm.com.hummer.im.model.completion.g<Long> f;

    @NotNull
    private final kmm.com.hummer.im._internals.log.trace.a.b g;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        h = new a(null);
    }

    public k(int r2, @Nullable String r3, @NotNull kmm.com.hummer.im.model.completion.g<Long> r4) {
        Intrinsics.checkNotNullParameter(r4, "completion");
        this.d = r2;
        this.e = r3;
        this.f = r4;
        this.g = new kmm.com.hummer.im._internals.log.trace.a.b();
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public kmm.com.hummer.im._internals.c.b<f1> d(long r2, long r4, long r6) throws Throwable {
        f1.b r3 = f1.Companion.a().c(r2).b(r4).e(r6).d(this.d);
        String r5 = this.e;
        if (r5 != null) goto L5;
        r5 = "";
    L5:
        f1 r7 = r3.f(r5).a();
        return new kmm.com.hummer.im._internals.c.b(r7, r7.a());
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public kmm.com.hummer.im._internals.c.C2748c<g1> e(@NotNull byte[] r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        g1 r5 = g1.Companion.a().b(r4).a();
        return new kmm.com.hummer.im._internals.c.C2748c(r5.a(), r5.b(), r5);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ String f(f1 r1) {
        return m(r1);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ String g(g1 r1) {
        return n(r1);
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public String h() {
        return "GetMaxAcquiredSeqID";
    }

    @Override // kmm.com.hummer.im._internals.c
    public long i() {
        return this.g.b();
    }

    @Override // kmm.com.hummer.im._internals.c
    public int j(int r2) {
        if (r2 != 2004) goto L6;
        return 0;
    L6:
        return r2;
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ void k(g1 r1, kmm.com.hummer.im.f r2) {
        o(r1, r2);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ void l(g1 r1) {
        p(r1);
    }

    @NotNull
    public String m(@NotNull f1 r3) {
        Intrinsics.checkNotNullParameter(r3, "request");
        return new kmm.com.hummer.im._internals.shared.k().b("queueId", Integer.valueOf(this.d)).b("topic", this.e).toString();
    }

    @NotNull
    public String n(@Nullable g1 r4) {
        if (r4 != null) goto L6;
        return "null";
    L6:
        return new kmm.com.hummer.im._internals.shared.k().a().b("code", Integer.valueOf(r4.a())).b("desc", r4.b()).b("seqId", Long.valueOf(r4.c())).toString();
    }

    public void o(@Nullable g1 r3, @NotNull kmm.com.hummer.im.f r4) {
        Intrinsics.checkNotNullParameter(r4, "error");
        if (r4.a != 2004) goto L5;
        kmm.com.hummer.im.model.completion.a.e(this.f, 0L);
        return;
    L5:
        kmm.com.hummer.im.model.completion.a.b(this.f, r4);
    }

    public void p(@NotNull g1 r4) throws Throwable {
        Intrinsics.checkNotNullParameter(r4, "res");
        kmm.com.hummer.im.model.completion.a.e(this.f, Long.valueOf(r4.c()));
    }
}
