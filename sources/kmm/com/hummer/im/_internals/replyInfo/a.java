package kmm.com.hummer.im._internals.replyInfo;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kmm.com.hummer.im._internals.c;
import kmm.com.hummer.im._internals.proto.ReplyProto;
import kmm.com.hummer.im._internals.shared.k;
import kmm.com.hummer.im.f;
import kmm.com.hummer.im.model.chat.replyInfo.MessageReference;
import kmm.com.hummer.im.model.chat.roaming.Direction;
import kmm.com.hummer.im.model.completion.g;
import kmm.com.hummer.im.model.id.d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class a extends c<ReplyProto.a, ReplyProto.b> {

    @NotNull
    private final d d;

    @NotNull
    private final kmm.com.hummer.im.model.chat.replyInfo.b e;

    @NotNull
    private final g<ReplyProto.b> f;

    public a(@NotNull d r2, @NotNull kmm.com.hummer.im.model.chat.replyInfo.b r3, @NotNull g<ReplyProto.b> r4) {
        Intrinsics.checkNotNullParameter(r2, "target");
        Intrinsics.checkNotNullParameter(r3, "clauses");
        Intrinsics.checkNotNullParameter(r4, "completion");
        this.d = r2;
        this.e = r3;
        this.f = r4;
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public c.b<ReplyProto.a> d(long r2, long r4, long r6) throws Throwable {
        ReplyProto.a.b r3 = ReplyProto.a.Companion.a().f(r2).b(r4).h(r6);
        MessageReference r5 = this.e.c();
        String r7 = "";
        if (r5 == null) goto L8;
        ReplyProto.e.b r8 = ReplyProto.e.Companion.a();
        String r9 = r5.c();
        if (r9 != null) goto L7;
        r9 = "";
    L7:
        r3.c(r8.c(r9).b(r5.a()).a());
    L8:
        MessageReference r10 = this.e.d();
        if (r10 == null) goto L15;
        ReplyProto.e.b r11 = ReplyProto.e.Companion.a();
        String r12 = r10.c();
        if (r12 != null) goto L13;
        r12 = "";
    L13:
        r3.g(r11.c(r12).b(r10.a()).a()).k(r10.b().getNumber());
    L15:
        if (this.e.a() != Direction.OLD) goto L17;
        int r13 = 1;
    L18:
        ReplyProto.a.b r14 = r3.d(r13).e(Math.max(this.e.b(), 1));
        String r15 = kmm.com.hummer.im._internals.chatsvc.b.b(this.d);
        if (r15 == null) goto L22;
        r7 = r15;
    L22:
        r14.j(r7).i(this.d.a());
        ReplyProto.a r16 = r3.a();
        return new c.b(r16, r16.a());
    L17:
        r13 = 0;
        goto L18
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public c.C2748c<ReplyProto.b> e(@NotNull byte[] r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        ReplyProto.b r5 = ReplyProto.b.Companion.a().b(r4).a();
        return new c.C2748c(r5.a(), r5.c(), r5);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ String f(ReplyProto.a r1) {
        return m(r1);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ String g(ReplyProto.b r1) {
        return n(r1);
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public String h() {
        return "ListChatReply";
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ void k(ReplyProto.b r1, f r2) {
        o(r1, r2);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ void l(ReplyProto.b r1) {
        p(r1);
    }

    @NotNull
    public String m(@NotNull ReplyProto.a r3) {
        Intrinsics.checkNotNullParameter(r3, "request");
        return new k().b("target", this.d).b("clauses", this.e).toString();
    }

    @NotNull
    public String n(@Nullable ReplyProto.b r4) {
        if (r4 != null) goto L6;
        return "null";
    L6:
        return new k().a().b("code", Integer.valueOf(r4.a())).b("desc", r4.c()).b("hasMore", Boolean.valueOf(r4.b())).b("msgSize", Integer.valueOf(r4.d().size())).toString();
    }

    public void o(@Nullable ReplyProto.b r1, @NotNull f r2) {
        Intrinsics.checkNotNullParameter(r2, "error");
        kmm.com.hummer.im.model.completion.a.b(this.f, r2);
    }

    public void p(@NotNull ReplyProto.b r2) throws Throwable {
        Intrinsics.checkNotNullParameter(r2, "res");
        kmm.com.hummer.im.model.completion.a.e(this.f, r2);
    }
}
