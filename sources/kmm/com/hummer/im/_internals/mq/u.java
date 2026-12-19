package kmm.com.hummer.im._internals.mq;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kmm.com.hummer.im._internals.proto.b0;
import kmm.com.hummer.im._internals.proto.c0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class u extends kmm.com.hummer.im._internals.c<b0, c0> {

    @NotNull
    private final kmm.com.hummer.im.model.completion.f d;

    @NotNull
    private final String e;

    public u(@NotNull kmm.com.hummer.im.model.completion.f r2) {
        Intrinsics.checkNotNullParameter(r2, "completion");
        this.d = r2;
        kmm.com.hummer.im._internals.e r3 = kmm.com.hummer.im.d.a.v();
        if (r3 == null) goto L6;
        String r4 = r3.b();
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
    public kmm.com.hummer.im._internals.c.b<b0> d(long r2, long r4, long r6) {
        b0.b r3 = b0.Companion.a().c(r2).b(r4).e(r6);
        kmm.com.hummer.im._internals.e r5 = kmm.com.hummer.im.d.a.v();
        if (r5 == null) goto L6;
        String r7 = r5.b();
        if (r7 == null) goto L6;
    L7:
        b0 r8 = r3.d(r7).a();
        return new kmm.com.hummer.im._internals.c.b(r8, r8.a());
    L6:
        r7 = "";
        goto L7
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public kmm.com.hummer.im._internals.c.C2748c<c0> e(@NotNull byte[] r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        c0 r5 = c0.Companion.a().b(r4).a();
        return new kmm.com.hummer.im._internals.c.C2748c(r5.a(), r5.b(), r5);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ String f(b0 r1) {
        return m(r1);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ String g(c0 r1) {
        return n(r1);
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public String h() {
        return "SetUserRegion";
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ void k(c0 r1, kmm.com.hummer.im.f r2) {
        o(r1, r2);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ void l(c0 r1) {
        p(r1);
    }

    @NotNull
    public String m(@NotNull b0 r3) {
        Intrinsics.checkNotNullParameter(r3, "request");
        return new kmm.com.hummer.im._internals.shared.k().b("region", this.e).toString();
    }

    @NotNull
    public String n(@Nullable c0 r4) {
        if (r4 != null) goto L6;
        return "null";
    L6:
        return new kmm.com.hummer.im._internals.shared.k().a().b("code", Integer.valueOf(r4.a())).b("desc", r4.b()).toString();
    }

    public void o(@Nullable c0 r1, @NotNull kmm.com.hummer.im.f r2) {
        Intrinsics.checkNotNullParameter(r2, "error");
        kmm.com.hummer.im.model.completion.a.a(this.d, r2);
    }

    public void p(@NotNull c0 r2) {
        Intrinsics.checkNotNullParameter(r2, "res");
        kmm.com.hummer.im.model.completion.a.d(this.d);
    }
}
