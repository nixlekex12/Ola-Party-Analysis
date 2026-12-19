package kmm.com.hummer.im._internals.chatsvc;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.List;
import java.util.Map;
import kmm.com.hummer.im._internals.HummerException;
import kmm.com.hummer.im._internals.bridge.h;
import kmm.com.hummer.im._internals.proto.ImProto;
import kmm.com.hummer.im._internals.proto.t;
import kmm.com.hummer.im._internals.proto.u;
import kmm.com.hummer.im._internals.shared.k;
import kmm.com.hummer.im.model.completion.g;
import kotlin.Metadata;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class f extends kmm.com.hummer.im._internals.c<t, u> {

    @NotNull
    private final kmm.com.hummer.im.model.chat.c d;

    @NotNull
    private final g<kmm.com.hummer.im.service.b.c> e;

    public f(@NotNull kmm.com.hummer.im.model.chat.c r2, @NotNull g<kmm.com.hummer.im.service.b.c> r3) {
        Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
        Intrinsics.checkNotNullParameter(r3, "completion");
        this.d = r2;
        this.e = r3;
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public kmm.com.hummer.im._internals.c.b<t> d(long r1, long r3, long r5) throws Throwable {
        kmm.com.hummer.im.model.chat.d r6 = this.d.d();
        t.b r2 = t.Companion.a().g(r1).c(r3);
        boolean r4 = false;
        String r7 = "";
        if (r6 == null) goto L17;
        ImProto.d.b r8 = ImProto.d.Companion.a();
        String r9 = r6.d();
        if (r9 != null) goto L7;
        r9 = "";
    L7:
        ImProto.d.b r10 = r8.e(r9);
        String r11 = r6.a();
        if (r11 != null) goto L10;
        r11 = "";
    L10:
        ImProto.d.b r12 = r10.b(r11);
        byte[] r13 = r6.c();
        if (r13 != null) goto L13;
        r13 = new byte[0];
    L13:
        ImProto.d.b r14 = r12.d(r13);
        String r15 = r6.b();
        if (r15 != null) goto L16;
        r15 = "";
    L16:
        r2.i(r14.c(r15).a());
    L17:
        kmm.com.hummer.im.model.chat.store.a r16 = this.d.l();
        if (r16 != null) goto L20;
    L24:
        kmm.com.hummer.im.model.id.d r17 = this.d.e();
        if (r17 == null) goto L27;
        long r18 = r17.a();
    L28:
        t.b r19 = r2.l(r18);
        String r20 = this.d.p();
        if (r20 != null) goto L31;
        r20 = "";
    L31:
        t.b r21 = r19.m(r20);
        String r22 = this.d.a();
        if (r22 == null) goto L35;
        r7 = r22;
    L35:
        t.b r23 = r21.e(r7);
        Map<String, String> r24 = this.d.c();
        if (r24 != null) goto L38;
        r24 = j0.h();
    L38:
        r23.f(r24);
        kmm.com.hummer.im.model.chat.b r25 = this.d.b();
        Integer r26 = null;
        if (r25 == null) goto L41;
        byte[] r27 = kmm.com.hummer.im.model.chat.b.a.b(r25);
    L42:
        if (r25 == null) goto L44;
        r26 = kmm.com.hummer.im.model.chat.b.a.a(r25);
    L44:
        if (r27 == null) goto L56;
        if (r26 == null) goto L56;
        List<Integer> r28 = this.d.m();
        if (r28 != null) goto L49;
    L50:
        r4 = true;
    L51:
        if (r4 == true) goto L53;
        r2.k(r28);
    L53:
        r2.d(r27).h(r26.intValue());
        t r29 = r2.a();
        return new kmm.com.hummer.im._internals.c.b(r29, r29.j());
    L49:
        if (r28.isEmpty() == false) goto L51;
    L56:
        throw new HummerException(1000, "Encode failed");
    L41:
        r27 = null;
        goto L42
    L27:
        r18 = 0;
        goto L28
    L20:
        if (r16.a() == false) goto L22;
        String r30 = "yes";
    L23:
        r2.j(r30);
        goto L24
    L22:
        r30 = "no";
        goto L23
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public kmm.com.hummer.im._internals.c.C2748c<u> e(@NotNull byte[] r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        u r5 = u.Companion.a().b(r4).a();
        return new kmm.com.hummer.im._internals.c.C2748c(r5.a(), r5.b(), r5);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ String f(t r1) {
        return m(r1);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ String g(u r1) {
        return n(r1);
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public String h() {
        if ((this.d.e() instanceof kmm.com.hummer.im.model.id.e) == false) goto L6;
        return "P2PChat";
    L6:
        h.b("RPCSendMessage", kmm.com.hummer.im._internals.log.trace.a.f.a("performStarting").c("不支持的消息Receiver类型: ", this.d.e()));
        return "";
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ void k(u r1, kmm.com.hummer.im.f r2) {
        o(r1, r2);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ void l(u r1) {
        p(r1);
    }

    @NotNull
    public String m(@NotNull t r3) {
        Intrinsics.checkNotNullParameter(r3, HiAnalyticsConstant.Direction.REQUEST);
        return new k().a().b(CrashHianalyticsData.MESSAGE, this.d).toString();
    }

    @NotNull
    public String n(@Nullable u r4) {
        if (r4 != null) goto L6;
        return "null";
    L6:
        return new k().a().b("code", Integer.valueOf(r4.a())).b("desc", r4.b()).b("timestamp", Long.valueOf(r4.d())).toString();
    }

    public void o(@Nullable u r1, @NotNull kmm.com.hummer.im.f r2) {
        Intrinsics.checkNotNullParameter(r2, "error");
        kmm.com.hummer.im.model.completion.a.b(this.e, r2);
    }

    public void p(@NotNull u r4) {
        Intrinsics.checkNotNullParameter(r4, "res");
        this.d.L(r4.d());
        this.d.F(r4.d());
        this.d.D(r4.c());
        kmm.com.hummer.im.model.completion.a.e(this.e, new kmm.com.hummer.im.service.b.c(this.d));
    }
}
