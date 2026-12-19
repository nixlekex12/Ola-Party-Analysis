package kmm.com.hummer.im._internals.roaming;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kmm.com.hummer.im._internals.proto.ImProto;
import kmm.com.hummer.im._internals.proto.e;
import kmm.com.hummer.im._internals.shared.k;
import kmm.com.hummer.im.f;
import kmm.com.hummer.im.model.completion.g;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class b extends kmm.com.hummer.im._internals.c<kmm.com.hummer.im._internals.proto.d, e> {

    @Nullable
    private final kmm.com.hummer.im.model.id.e d;

    @Nullable
    private final List<kmm.com.hummer.im.model.chat.roaming.b> e;

    @NotNull
    private final g<e> f;

    public b(@Nullable kmm.com.hummer.im.model.id.e r2, @Nullable List<kmm.com.hummer.im.model.chat.roaming.b> r3, @NotNull g<e> r4) {
        Intrinsics.checkNotNullParameter(r4, "completion");
        this.d = r2;
        this.e = r3;
        this.f = r4;
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public kmm.com.hummer.im._internals.c.b<kmm.com.hummer.im._internals.proto.d> d(long r5, long r7, long r9) throws Throwable {
        kmm.com.hummer.im._internals.proto.d.b r6 = kmm.com.hummer.im._internals.proto.d.Companion.a().d(r5).b(r7);
        kmm.com.hummer.im.model.id.e r8 = this.d;
        if (r8 == null) goto L5;
        long r10 = r8.a();
    L6:
        kmm.com.hummer.im._internals.proto.d.b r11 = r6.e(r10);
        if (this.e == null) goto L20;
        ArrayList r12 = new ArrayList();
        Iterator<kmm.com.hummer.im.model.chat.roaming.b> r13 = this.e.iterator();
    L10:
        if (r13.hasNext() == false) goto L19;
        kmm.com.hummer.im.model.chat.roaming.b r14 = r13.next();
        kmm.com.hummer.im._internals.proto.c.b r0 = kmm.com.hummer.im._internals.proto.c.Companion.a();
        ImProto.b.C2770b r1 = ImProto.b.Companion.a();
        kmm.com.hummer.im.model.id.d r2 = r14.b();
        if (r2 == null) goto L14;
        long r3 = r2.a();
    L15:
        ImProto.b.C2770b r4 = r1.b(r3);
        String r15 = kmm.com.hummer.im._internals.chatsvc.b.b(r14.b());
        if (r15 != null) goto L18;
        r15 = "";
    L18:
        r12.add(r0.b(r4.c(r15).a()).c(r14.a()).a());
        goto L10
    L14:
        r3 = 0;
        goto L15
    L19:
        r11.c(r12);
    L20:
        kmm.com.hummer.im._internals.proto.d r16 = r11.a();
        return new kmm.com.hummer.im._internals.c.b(r16, r16.a());
    L5:
        r10 = 0;
        goto L6
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public kmm.com.hummer.im._internals.c.C2748c<e> e(@NotNull byte[] r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        e r5 = e.Companion.a().b(r4).a();
        return new kmm.com.hummer.im._internals.c.C2748c(r5.b(), r5.c(), r5);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ String g(e r1) {
        return m(r1);
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public String h() {
        return "GetChatAttr";
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ void k(e r1, f r2) {
        n(r1, r2);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ void l(e r1) {
        o(r1);
    }

    @NotNull
    public String m(@Nullable e r4) {
        if (r4 != null) goto L6;
        return "null";
    L6:
        return new k().a().b("code", Integer.valueOf(r4.b())).b("desc", r4.c()).b("chatAttrSize", Integer.valueOf(r4.a().size())).toString();
    }

    public void n(@Nullable e r1, @NotNull f r2) {
        Intrinsics.checkNotNullParameter(r2, "error");
        kmm.com.hummer.im.model.completion.a.b(this.f, r2);
    }

    public void o(@NotNull e r2) throws Throwable {
        Intrinsics.checkNotNullParameter(r2, "res");
        kmm.com.hummer.im.model.completion.a.e(this.f, r2);
    }
}
