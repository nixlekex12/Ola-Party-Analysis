package kmm.com.hummer.im._internals.roaming;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kmm.com.hummer.im._internals.proto.l;
import kmm.com.hummer.im._internals.proto.m;
import kmm.com.hummer.im.model.completion.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class a extends kmm.com.hummer.im._internals.c<l, m> {

    @NotNull
    private final kmm.com.hummer.im.model.chat.c d;

    @NotNull
    private final f e;

    public a(@NotNull kmm.com.hummer.im.model.chat.c r2, @NotNull f r3) {
        Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
        Intrinsics.checkNotNullParameter(r3, "completion");
        this.d = r2;
        this.e = r3;
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public kmm.com.hummer.im._internals.c.b<l> d(long r2, long r4, long r6) throws Throwable {
        l.b r3 = l.Companion.a().c(r2).b(r4).d(r6);
        String r5 = kmm.com.hummer.im._internals.chatsvc.b.b(this.d.e());
        String r7 = "";
        if (r5 != null) goto L5;
        r5 = "";
    L5:
        l.b r8 = r3.g(r5);
        kmm.com.hummer.im.model.id.d r9 = this.d.e();
        if (r9 == null) goto L8;
        long r10 = r9.a();
    L9:
        l.b r11 = r8.f(r10).e(this.d.o());
        String r12 = this.d.p();
        if (r12 == null) goto L13;
        r7 = r12;
    L13:
        l r13 = r11.h(r7).a();
        return new kmm.com.hummer.im._internals.c.b(r13, r13.a());
    L8:
        r10 = 0;
        goto L9
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public kmm.com.hummer.im._internals.c.C2748c<m> e(@NotNull byte[] r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        m r5 = m.Companion.a().b(r4).a();
        return new kmm.com.hummer.im._internals.c.C2748c(r5.a(), r5.b(), r5);
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public String h() {
        return "DeleteChatHistory";
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ void k(m r1, kmm.com.hummer.im.f r2) {
        m(r1, r2);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ void l(m r1) {
        n(r1);
    }

    public void m(@Nullable m r1, @NotNull kmm.com.hummer.im.f r2) {
        Intrinsics.checkNotNullParameter(r2, "error");
        kmm.com.hummer.im.model.completion.a.a(this.e, r2);
    }

    public void n(@NotNull m r2) throws Throwable {
        Intrinsics.checkNotNullParameter(r2, "res");
        kmm.com.hummer.im.model.completion.a.d(this.e);
    }
}
