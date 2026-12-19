package kmm.com.hummer.im._internals.chatsvc;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.List;
import java.util.Map;
import kmm.com.hummer.im._internals.proto.ImProto;
import kmm.com.hummer.im._internals.proto.w;
import kmm.com.hummer.im._internals.proto.x;
import kmm.com.hummer.im._internals.shared.k;
import kotlin.Metadata;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class d extends kmm.com.hummer.im._internals.c<w, x> {

    @NotNull
    private final kmm.com.hummer.im.model.chat.c d;

    @NotNull
    private final ImProto.RevokeOption e;

    @NotNull
    private final kmm.com.hummer.im.model.completion.f f;

    public d(@NotNull kmm.com.hummer.im.model.chat.c r2, @NotNull ImProto.RevokeOption r3, @NotNull kmm.com.hummer.im.model.completion.f r4) {
        Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
        Intrinsics.checkNotNullParameter(r3, "option");
        Intrinsics.checkNotNullParameter(r4, "completion");
        this.d = r2;
        this.e = r3;
        this.f = r4;
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public kmm.com.hummer.im._internals.c.b<w> d(long r1, long r3, long r5) throws Throwable {
        w.b r2 = w.Companion.a().f(r1).c(r3);
        kmm.com.hummer.im.model.id.d r4 = this.d.e();
        if (r4 == null) goto L5;
        long r6 = r4.a();
    L6:
        w.b r7 = r2.j(r6);
        String r8 = this.d.p();
        String r9 = "";
        if (r8 != null) goto L9;
        r8 = "";
    L9:
        w.b r10 = r7.k(r8).i(this.d.o());
        String r11 = this.d.a();
        if (r11 == null) goto L13;
        r9 = r11;
    L13:
        w.b r12 = r10.d(r9);
        Map<String, String> r13 = this.d.c();
        if (r13 != null) goto L16;
        r13 = j0.h();
    L16:
        w.b r14 = r12.e(r13).g(ImProto.a.e(this.e));
        List<Integer> r15 = this.d.m();
        if (r15 != null) goto L19;
    L22:
        boolean r16 = true;
    L23:
        if (r16 == true) goto L25;
        r14.h(r15);
    L25:
        w r17 = r14.a();
        return new kmm.com.hummer.im._internals.c.b(r17, r17.h());
    L19:
        if (r15.isEmpty() == true) goto L22;
        r16 = false;
        goto L23
    L5:
        r6 = 0;
        goto L6
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public kmm.com.hummer.im._internals.c.C2748c<x> e(@NotNull byte[] r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        x r5 = x.Companion.a().b(r4).a();
        return new kmm.com.hummer.im._internals.c.C2748c(r5.a(), r5.b(), r5);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ String f(w r1) {
        return m(r1);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ String g(x r1) {
        return n(r1);
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public String h() {
        return "RevokeP2PChat";
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ void k(x r1, kmm.com.hummer.im.f r2) {
        o(r1, r2);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ void l(x r1) {
        p(r1);
    }

    @NotNull
    public String m(@NotNull w r3) {
        Intrinsics.checkNotNullParameter(r3, "request");
        return new k().a().b(CrashHianalyticsData.MESSAGE, this.d).toString();
    }

    @NotNull
    public String n(@Nullable x r4) {
        if (r4 != null) goto L6;
        return "null";
    L6:
        return new k().a().b("code", Integer.valueOf(r4.a())).b("desc", r4.b()).toString();
    }

    public void o(@Nullable x r1, @NotNull kmm.com.hummer.im.f r2) {
        Intrinsics.checkNotNullParameter(r2, "error");
        kmm.com.hummer.im.model.completion.a.a(this.f, r2);
    }

    public void p(@NotNull x r2) throws Throwable {
        Intrinsics.checkNotNullParameter(r2, "res");
        kmm.com.hummer.im.model.completion.a.d(this.f);
    }
}
