package kmm.com.hummer.im._internals.mq;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kmm.com.hummer.im._internals.proto.r0;
import kmm.com.hummer.im._internals.proto.s0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class j extends kmm.com.hummer.im._internals.c<r0, s0> {
    private final int d;

    @Nullable
    private final String e;

    @NotNull
    private final kmm.com.hummer.im.model.completion.g<Long> f;

    public j(int r2, @Nullable String r3, @NotNull kmm.com.hummer.im.model.completion.g<Long> r4) {
        Intrinsics.checkNotNullParameter(r4, "completion");
        this.d = r2;
        this.e = r3;
        this.f = r4;
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public kmm.com.hummer.im._internals.c.b<r0> d(long r2, long r4, long r6) throws Throwable {
        r0.b r3 = r0.Companion.a().c(r2).b(r4).e(r6).d(this.d);
        String r5 = this.e;
        if (r5 != null) goto L5;
        r5 = "";
    L5:
        r0 r7 = r3.f(r5).a();
        return new kmm.com.hummer.im._internals.c.b(r7, r7.a());
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public kmm.com.hummer.im._internals.c.C2748c<s0> e(@NotNull byte[] r4) throws Throwable {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        s0 r5 = s0.Companion.a().b(r4).a();
        return new kmm.com.hummer.im._internals.c.C2748c(r5.a(), r5.c(), r5);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ String f(r0 r1) {
        return m(r1);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ String g(s0 r1) {
        return n(r1);
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public String h() {
        return "GetMaxSeqId";
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ void k(s0 r1, kmm.com.hummer.im.f r2) {
        o(r1, r2);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ void l(s0 r1) {
        p(r1);
    }

    @NotNull
    public String m(@NotNull r0 r3) {
        Intrinsics.checkNotNullParameter(r3, "request");
        return new kmm.com.hummer.im._internals.shared.k().b("queueId", Integer.valueOf(this.d)).b("topic", this.e).toString();
    }

    @NotNull
    public String n(@Nullable s0 r4) {
        if (r4 != null) goto L6;
        return "null";
    L6:
        return new kmm.com.hummer.im._internals.shared.k().a().b("code", Integer.valueOf(r4.a())).b("desc", r4.c()).b("maxSeqId", Long.valueOf(r4.b())).toString();
    }

    public void o(@Nullable s0 r1, @NotNull kmm.com.hummer.im.f r2) {
        Intrinsics.checkNotNullParameter(r2, "error");
        kmm.com.hummer.im.model.completion.a.b(this.f, r2);
    }

    public void p(@NotNull s0 r4) throws Throwable {
        Intrinsics.checkNotNullParameter(r4, "res");
        kmm.com.hummer.im.model.completion.a.e(this.f, Long.valueOf(r4.b()));
    }
}
