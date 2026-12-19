package kmm.com.hummer.im._internals.roaming;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kmm.com.hummer.im._internals.proto.a0;
import kmm.com.hummer.im._internals.proto.z;
import kmm.com.hummer.im._internals.shared.k;
import kmm.com.hummer.im.f;
import kmm.com.hummer.im.model.completion.g;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class c extends kmm.com.hummer.im._internals.c<z, a0> {

    @NotNull
    private final kmm.com.hummer.im.model.id.d d;

    @NotNull
    private final kmm.com.hummer.im.model.chat.roaming.d e;
    private final boolean f;

    @NotNull
    private final g<a0> g;

    public c(@NotNull kmm.com.hummer.im.model.id.d r2, @NotNull kmm.com.hummer.im.model.chat.roaming.d r3, boolean r4, @NotNull g<a0> r5) {
        Intrinsics.checkNotNullParameter(r2, "target");
        Intrinsics.checkNotNullParameter(r3, "clauses");
        Intrinsics.checkNotNullParameter(r5, "completion");
        this.d = r2;
        this.e = r3;
        this.f = r4;
        this.g = r5;
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public kmm.com.hummer.im._internals.c.b<z> d(long r3, long r5, long r7) throws Throwable {
        z.b r4 = z.Companion.a().h(r3).b(r5).i(r7);
        Object r6 = this.e.e();
        if (r6 != null) goto L5;
        r6 = this.e.a();
    L5:
        Long r8 = this.e.b();
        Long r9 = this.e.c();
        String r10 = "";
        if (r6 == null) goto L21;
        String r11 = null;
        if ((r6 instanceof kmm.com.hummer.im.model.chat.roaming.a) == false) goto L14;
        kmm.com.hummer.im.model.chat.roaming.a r12 = (kmm.com.hummer.im.model.chat.roaming.a) r6;
        String r0 = r12.b();
        if (r8 != null) goto L12;
        r8 = r12.a();
    L12:
        r11 = r0;
    L14:
        if ((r6 instanceof kmm.com.hummer.im.model.chat.c) == false) goto L18;
        kmm.com.hummer.im.model.chat.c r13 = (kmm.com.hummer.im.model.chat.c) r6;
        r11 = r13.p();
        if (r8 != null) goto L18;
        r8 = Long.valueOf(r13.o());
    L18:
        if (r11 != null) goto L20;
        r11 = "";
    L20:
        r4.e(r11);
    L21:
        long r1 = 0;
        if (r8 == null) goto L24;
        long r14 = r8.longValue();
    L25:
        r4.c(r14);
        if (r9 == null) goto L28;
        r1 = r9.longValue();
    L28:
        r4.d(r1);
        z.b r15 = r4.f(this.f).g(Math.max(this.e.d(), 1));
        String r16 = kmm.com.hummer.im._internals.chatsvc.b.b(this.d);
        if (r16 == null) goto L32;
        r10 = r16;
    L32:
        r15.k(r10).j(this.d.a());
        z r17 = r4.a();
        return new kmm.com.hummer.im._internals.c.b(r17, r17.a());
    L24:
        r14 = 0;
        goto L25
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public kmm.com.hummer.im._internals.c.C2748c<a0> e(@NotNull byte[] r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        a0 r5 = a0.Companion.a().b(r4).a();
        return new kmm.com.hummer.im._internals.c.C2748c(r5.a(), r5.c(), r5);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ String f(z r1) {
        return m(r1);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ String g(a0 r1) {
        return n(r1);
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public String h() {
        return "ReverseListChatHistory";
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ void k(a0 r1, f r2) {
        o(r1, r2);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ void l(a0 r1) {
        p(r1);
    }

    @NotNull
    public String m(@NotNull z r3) {
        Intrinsics.checkNotNullParameter(r3, "request");
        return new k().b("target", this.d).b("clauses", this.e).b("fromColdData", Boolean.valueOf(this.f)).toString();
    }

    @NotNull
    public String n(@Nullable a0 r4) {
        if (r4 != null) goto L6;
        return "null";
    L6:
        return new k().a().b("code", Integer.valueOf(r4.a())).b("desc", r4.c()).b("hasMore", Boolean.valueOf(r4.b())).b("nextFromColdData", Boolean.valueOf(r4.e())).b("msgSize", Integer.valueOf(r4.d().size())).toString();
    }

    public void o(@Nullable a0 r1, @NotNull f r2) {
        Intrinsics.checkNotNullParameter(r2, "error");
        kmm.com.hummer.im.model.completion.a.b(this.g, r2);
    }

    public void p(@NotNull a0 r2) {
        Intrinsics.checkNotNullParameter(r2, "res");
        kmm.com.hummer.im.model.completion.a.e(this.g, r2);
    }
}
