package com.yy.im.module.room.ai;

import com.live.party.R;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import java.util.Random;
import kotlin.collections.j0;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlin.o;
import net.ihago.social.api.aiencourage.ExtendKey;
import net.ihago.social.api.aiencourage.InvokeType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class AiPresenter {

    @NotNull
    public static final a i = null;
    private d a;
    private d b;
    private d c;
    private long d;
    private boolean e;
    private com.yy.appbase.im.a f;

    @NotNull
    private final com.yy.weight.reddot.c g;

    @NotNull
    private final j h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        i = new a(null);
    }

    public AiPresenter() {
        this.g = new com.yy.weight.reddot.e();
        this.h = k.b(new AiPresenter$mImLifeListener$2(this));
        m();
    }

    public static /* synthetic */ void a(AiPresenter r0, boolean r1) {
        n(r0, r1);
    }

    public static final /* synthetic */ boolean b(AiPresenter r0) {
        return r0.e;
    }

    public static final /* synthetic */ long c(AiPresenter r2) {
        return r2.d;
    }

    public static final /* synthetic */ d d(AiPresenter r0) {
        return r0.a;
    }

    public static final /* synthetic */ d e(AiPresenter r0) {
        return r0.b;
    }

    public static final /* synthetic */ d f(AiPresenter r0) {
        return r0.c;
    }

    public static final /* synthetic */ void g(AiPresenter r0) {
        r0.k();
    }

    public static final /* synthetic */ void h(AiPresenter r0) {
        r0.o();
    }

    public static final /* synthetic */ void i(AiPresenter r0, boolean r1) {
        r0.e = r1;
    }

    private final AiPresenter$mImLifeListener$2.a j() {
        return (AiPresenter$mImLifeListener$2.a) this.h.getValue();
    }

    private final void k() {
        m.l("AiPresenter", "invitePk aiUid %d", new Object[]{Long.valueOf(this.d)});
        com.yy.appbase.analogai.b.a().b(InvokeType.AiInviteGame.getValue(), this.d, null, new e("AiPresenter invitePk"));
        if (g.f == false) goto L6;
        ToastUtils.q(g.b, "debug: AI 邀请pk", 0);
        return;
    }

    private final void m() {
        com.yy.weight.reddot.d r2 = com.yy.weight.reddot.d.b(true);
        Intrinsics.checkNotNullExpressionValue(r2, "obtain(true)");
        this.a = new d(r2, new AiPresenter$onInit$1(this));
        com.yy.weight.reddot.d r3 = com.yy.weight.reddot.d.b(true);
        Intrinsics.checkNotNullExpressionValue(r3, "obtain(true)");
        this.b = new d(r3, new AiPresenter$onInit$2(this));
        com.yy.weight.reddot.d r1 = com.yy.weight.reddot.d.b(true);
        Intrinsics.checkNotNullExpressionValue(r1, "obtain(true)");
        this.c = new d(r1, new AiPresenter$onInit$3(this));
        d r0 = this.b;
        d r4 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("mSayHelloTask");
        r0 = null;
    L5:
        u.X(r0, 3000);
        r();
        com.yy.weight.reddot.c r5 = this.g;
        d r6 = this.a;
        if (r6 != null) goto L8;
        Intrinsics.x("mInvitePkTask");
        r6 = null;
    L8:
        r5.a(r6);
        com.yy.weight.reddot.c r7 = this.g;
        d r8 = this.b;
        if (r8 != null) goto L11;
        Intrinsics.x("mSayHelloTask");
        r8 = null;
    L11:
        r7.a(r8);
        com.yy.weight.reddot.c r9 = this.g;
        d r10 = this.c;
        if (r10 != null) goto L14;
        Intrinsics.x("mSaySmileTask");
    L15:
        r9.a(r4);
        this.g.b(new com.yy.im.module.room.ai.a(this));
        return;
    L14:
        r4 = r10;
        goto L15
    }

    private static final void n(AiPresenter r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 == true) goto L6;
        r1.l();
        return;
    }

    private final void o() {
        m.l("AiPresenter", "sayHello %d", new Object[]{Long.valueOf(this.d)});
        int r1 = new Random().nextInt(3);
        if (r1 == 0) goto L11;
        if (r1 != 1) goto L6;
        int r0 = R.string.short_summary_im_ai_say_hello_b;
    L10:
        String r2 = x0.k(r0);
    L12:
        com.yy.appbase.analogai.b.a().b(InvokeType.AiSendIMMsg.getValue(), this.d, j0.e(o.a(Integer.valueOf(ExtendKey.ForwardIMMsg.getValue()), r2)), new e("AiPresenter sayHello"));
        if (g.f == false) goto L16;
        ToastUtils.q(g.b, "debug: AI 打招呼", 0);
        return;
    L16:
        return;
    L6:
        if (r1 != 2) goto L11;
        r0 = R.string.short_summary_im_ai_say_hello_c;
    L11:
        r2 = x0.k(R.string.short_summary_im_ai_say_hello_a);
        goto L12
    }

    private final void r() {
        m.l("AiPresenter", "startInvitePkTaskDelay", new Object[0]);
        d r0 = this.a;
        d r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("mInvitePkTask");
        r0 = null;
    L5:
        u.Z(r0);
        d r2 = this.a;
        if (r2 != null) goto L8;
        Intrinsics.x("mInvitePkTask");
    L9:
        u.X(r1, 4000);
        return;
    L8:
        r1 = r2;
        goto L9
    }

    public final void l() {
        m.l("AiPresenter", "onDestroy", new Object[0]);
        com.yy.appbase.im.a r0 = this.f;
        if (r0 != null) goto L5;
        Intrinsics.x("mImLifeEventDispatcher");
        r0 = null;
    L5:
        r0.b(j());
        s();
    }

    public final void p() {
        m.l("AiPresenter", "saySmile %d", new Object[]{Long.valueOf(this.d)});
        com.yy.appbase.analogai.b.a().b(InvokeType.AiSendIMMsg.getValue(), this.d, j0.e(o.a(Integer.valueOf(ExtendKey.ForwardIMMsg.getValue()), "😀")), new e("AiPresenter saySmile"));
        if (g.f == false) goto L6;
        ToastUtils.q(g.b, "debug: AI 发送smile emoji", 0);
        return;
    }

    public final void q(long r2, @NotNull com.yy.appbase.im.a r4) {
        Intrinsics.checkNotNullParameter(r4, "dispatcher");
        this.f = r4;
        this.d = r2;
        r4.a(j());
    }

    public final void s() {
        m.l("AiPresenter", "stopInvitePkTask", new Object[0]);
        d r1 = this.a;
        d r2 = null;
        if (r1 != null) goto L5;
        Intrinsics.x("mInvitePkTask");
        r1 = null;
    L5:
        u.Z(r1);
        d r3 = this.a;
        if (r3 != null) goto L8;
        Intrinsics.x("mInvitePkTask");
    L9:
        r2.setVisible(false);
        return;
    L8:
        r2 = r3;
        goto L9
    }
}
