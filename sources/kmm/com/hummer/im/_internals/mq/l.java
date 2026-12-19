package kmm.com.hummer.im._internals.mq;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kmm.com.hummer.im._internals.proto.p0;
import kmm.com.hummer.im._internals.proto.q0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class l extends kmm.com.hummer.im._internals.c<p0, q0> {
    private final int d;

    @Nullable
    private final String e;
    private final long f;

    @Nullable
    private final String g;

    @NotNull
    private final kmm.com.hummer.im.model.completion.g<Long> h;

    public l(int r2, @Nullable String r3, long r4, @Nullable String r6, @NotNull kmm.com.hummer.im.model.completion.g<Long> r7) {
        Intrinsics.checkNotNullParameter(r7, "completion");
        this.d = r2;
        this.e = r3;
        this.f = r4;
        this.g = r6;
        this.h = r7;
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public kmm.com.hummer.im._internals.c.b<p0> d(long r2, long r4, long r6) throws Throwable {
        p0.b r3 = p0.Companion.a().e(r2).b(r4).g(r6).f(this.d);
        String r5 = this.e;
        String r7 = "";
        if (r5 != null) goto L5;
        r5 = "";
    L5:
        p0.b r8 = r3.h(r5).c(this.f);
        String r9 = this.g;
        if (r9 == null) goto L9;
        r7 = r9;
    L9:
        p0 r10 = r8.d(r7).a();
        return new kmm.com.hummer.im._internals.c.b(r10, r10.a());
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public kmm.com.hummer.im._internals.c.C2748c<q0> e(@NotNull byte[] r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        q0 r5 = q0.Companion.a().b(r4).a();
        return new kmm.com.hummer.im._internals.c.C2748c(r5.a(), r5.c(), r5);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ String f(p0 r1) {
        return m(r1);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ String g(q0 r1) {
        return n(r1);
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public String h() {
        return "GetGrpSysMaxSeqId";
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ void k(q0 r1, kmm.com.hummer.im.f r2) {
        t(r1, r2);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ void l(q0 r1) {
        u(r1);
    }

    @NotNull
    public String m(@NotNull p0 r3) {
        Intrinsics.checkNotNullParameter(r3, "request");
        return new kmm.com.hummer.im._internals.shared.k().b("queueId", Integer.valueOf(this.d)).b("topic", this.e).b("groupId", Long.valueOf(this.f)).b("region", this.g).toString();
    }

    @NotNull
    public String n(@Nullable q0 r4) {
        if (r4 != null) goto L6;
        return "null";
    L6:
        return new kmm.com.hummer.im._internals.shared.k().a().b("code", Integer.valueOf(r4.a())).b("desc", r4.c()).b("maxSeqId", Long.valueOf(r4.b())).toString();
    }

    @NotNull
    public final kmm.com.hummer.im.model.completion.g<Long> o() {
        return this.h;
    }

    public final long p() {
        return this.f;
    }

    public final int q() {
        return this.d;
    }

    @Nullable
    public final String r() {
        return this.g;
    }

    @Nullable
    public final String s() {
        return this.e;
    }

    public void t(@Nullable q0 r1, @NotNull kmm.com.hummer.im.f r2) {
        Intrinsics.checkNotNullParameter(r2, "error");
        kmm.com.hummer.im.model.completion.a.b(this.h, r2);
    }

    public void u(@NotNull q0 r4) throws Throwable {
        Intrinsics.checkNotNullParameter(r4, "res");
        kmm.com.hummer.im.model.completion.a.e(this.h, Long.valueOf(r4.b()));
    }
}
