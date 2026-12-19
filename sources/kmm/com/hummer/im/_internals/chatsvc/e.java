package kmm.com.hummer.im._internals.chatsvc;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.Map;
import kmm.com.hummer.im._internals.HummerException;
import kmm.com.hummer.im._internals.proto.g;
import kmm.com.hummer.im._internals.proto.h;
import kmm.com.hummer.im._internals.shared.k;
import kotlin.Metadata;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class e extends kmm.com.hummer.im._internals.c<g, h> {

    @NotNull
    private final kmm.com.hummer.im.model.chat.c d;

    @NotNull
    private final kmm.com.hummer.im.model.completion.g<kmm.com.hummer.im.service.b.c> e;

    public e(@NotNull kmm.com.hummer.im.model.chat.c r2, @NotNull kmm.com.hummer.im.model.completion.g<kmm.com.hummer.im.service.b.c> r3) {
        Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
        Intrinsics.checkNotNullParameter(r3, "completion");
        this.d = r2;
        this.e = r3;
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public kmm.com.hummer.im._internals.c.b<g> d(long r1, long r3, long r5) throws Throwable {
        g.b r2 = g.Companion.a().f(r1).b(r3);
        String r4 = b.b(this.d.e());
        String r6 = "";
        if (r4 != null) goto L5;
        r4 = "";
    L5:
        g.b r7 = r2.h(r4);
        String r8 = this.d.p();
        if (r8 != null) goto L8;
        r8 = "";
    L8:
        g.b r9 = r7.i(r8);
        String r10 = this.d.a();
        if (r10 == null) goto L12;
        r6 = r10;
    L12:
        g.b r11 = r9.d(r6);
        Map<String, String> r12 = this.d.c();
        if (r12 != null) goto L15;
        r12 = j0.h();
    L15:
        g.b r13 = r11.e(r12);
        kmm.com.hummer.im.model.chat.b r14 = this.d.b();
        Integer r15 = null;
        if (r14 == null) goto L18;
        byte[] r16 = kmm.com.hummer.im.model.chat.b.a.b(r14);
    L19:
        if (r14 == null) goto L21;
        r15 = kmm.com.hummer.im.model.chat.b.a.a(r14);
    L21:
        if (r16 == null) goto L26;
        if (r15 == null) goto L26;
        g r17 = r13.g(r15.intValue()).c(r16).a();
        return new kmm.com.hummer.im._internals.c.b(r17, r17.a());
    L26:
        throw new HummerException(1000, "Encode failed");
    L18:
        r16 = null;
        goto L19
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public kmm.com.hummer.im._internals.c.C2748c<h> e(@NotNull byte[] r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        h r5 = h.Companion.a().b(r4).a();
        return new kmm.com.hummer.im._internals.c.C2748c(r5.a(), r5.b(), r5);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ String f(g r1) {
        return m(r1);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ String g(h r1) {
        return n(r1);
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public String h() {
        return "AppSessionChat";
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ void k(h r1, kmm.com.hummer.im.f r2) {
        o(r1, r2);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ void l(h r1) {
        p(r1);
    }

    @NotNull
    public String m(@NotNull g r3) {
        Intrinsics.checkNotNullParameter(r3, HiAnalyticsConstant.Direction.REQUEST);
        return new k().a().b(CrashHianalyticsData.MESSAGE, this.d).toString();
    }

    @NotNull
    public String n(@Nullable h r1) {
        return "null";
    }

    public void o(@Nullable h r1, @NotNull kmm.com.hummer.im.f r2) {
        Intrinsics.checkNotNullParameter(r2, "error");
        kmm.com.hummer.im.model.completion.a.b(this.e, r2);
    }

    public void p(@NotNull h r4) {
        Intrinsics.checkNotNullParameter(r4, "res");
        this.d.L(r4.c());
        this.d.F(r4.c());
        kmm.com.hummer.im.model.completion.a.e(this.e, new kmm.com.hummer.im.service.b.c(this.d));
    }
}
