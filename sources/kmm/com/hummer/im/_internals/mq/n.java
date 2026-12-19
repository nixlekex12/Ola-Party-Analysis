package kmm.com.hummer.im._internals.mq;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kmm.com.hummer.im._internals.proto.d0;
import kmm.com.hummer.im._internals.proto.e0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class n extends kmm.com.hummer.im._internals.c<d0, e0> {

    @NotNull
    private final kmm.com.hummer.im.model.completion.g<Integer> d;

    @NotNull
    private final String e;

    public n(@NotNull kmm.com.hummer.im.model.completion.g<Integer> r2) {
        Intrinsics.checkNotNullParameter(r2, "completion");
        this.d = r2;
        kmm.com.hummer.im._internals.e r3 = kmm.com.hummer.im.d.a.v();
        if (r3 == null) goto L6;
        String r4 = r3.toString();
        if (r4 == null) goto L6;
    L7:
        this.e = r4;
        return;
    L6:
        r4 = "";
        goto L7
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public kmm.com.hummer.im._internals.c.b<d0> d(long r2, long r4, long r6) throws Throwable {
        d0 r3 = d0.Companion.a().c(r2).b(r4).e(r6).d(this.e).a();
        return new kmm.com.hummer.im._internals.c.b(r3, r3.a());
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public kmm.com.hummer.im._internals.c.C2748c<e0> e(@NotNull byte[] r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        e0 r5 = e0.Companion.a().b(r4).a();
        return new kmm.com.hummer.im._internals.c.C2748c(r5.a(), r5.b(), r5);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ String f(d0 r1) {
        return m(r1);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ String g(e0 r1) {
        return n(r1);
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public String h() {
        return "GetQueueConfig";
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ void k(e0 r1, kmm.com.hummer.im.f r2) {
        o(r1, r2);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ void l(e0 r1) {
        p(r1);
    }

    @NotNull
    public String m(@NotNull d0 r3) {
        Intrinsics.checkNotNullParameter(r3, "request");
        return new kmm.com.hummer.im._internals.shared.k().b("region", this.e).toString();
    }

    @NotNull
    public String n(@Nullable e0 r4) {
        if (r4 != null) goto L6;
        return "null";
    L6:
        return new kmm.com.hummer.im._internals.shared.k().a().b("code", Integer.valueOf(r4.a())).b("desc", r4.b()).b("queueCount", Integer.valueOf(r4.c())).toString();
    }

    public void o(@Nullable e0 r1, @NotNull kmm.com.hummer.im.f r2) {
        Intrinsics.checkNotNullParameter(r2, "error");
        kmm.com.hummer.im.model.completion.a.b(this.d, r2);
    }

    public void p(@NotNull e0 r2) throws Throwable {
        Intrinsics.checkNotNullParameter(r2, "res");
        kmm.com.hummer.im.model.completion.a.e(this.d, Integer.valueOf(r2.c()));
    }
}
