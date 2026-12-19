package com.yy.hiyo.im.session.presenter;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvomodule.module.ImModule;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.h5;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.im.session.model.ChatSession;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.base.api.accessrecords.AccessInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class w1 extends f {

    @NotNull
    public static final a h = null;

    @NotNull
    private final com.yy.hiyo.im.session.bean.f d;

    @NotNull
    private final com.yy.hiyo.im.session.bean.e f;

    @Nullable
    private com.yy.hiyo.im.session.localpush.d g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.ui.dialog.h0 {
        final /* synthetic */ ChatSession<?> a;
        final /* synthetic */ w1 b;

        b(ChatSession<?> r1, w1 r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            com.yy.hiyo.im.session.base.report.a.a.f();
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            com.yy.appbase.ui.dialog.g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            com.yy.appbase.ui.dialog.g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            this.a.y0(0);
            w1.F(this.b).b(0);
            this.b.b.q(this.a);
            ToastUtils.l(com.yy.base.g.b, R.string.tips_who_has_seen_me_closed_notification);
            this.a.p0(true);
            com.yy.hiyo.im.session.base.report.a.a.g();
        }
    }

    static {
        h = new a(null);
    }

    public w1() {
        this.d = new com.yy.hiyo.im.session.bean.f(0, 0);
        this.f = new com.yy.hiyo.im.session.bean.e(17, List.class, com.yy.hiyo.im.session.model.l0.class);
    }

    private final void B(ChatSession<?> r3) {
        com.yy.appbase.ui.dialog.i0 r4 = new com.yy.appbase.ui.dialog.i0.d().c(true).f(com.yy.base.utils.x0.k(R.string.ok)).g(com.yy.base.utils.x0.k(R.string.cancel)).e(com.yy.base.utils.x0.k(R.string.desc_who_has_seen_me_notice_dialog)).j(com.yy.base.utils.x0.k(R.string.title_who_has_seen_me_notice_dialog)).d(new b(r3, this)).a();
        this.a.x(r4);
        com.yy.hiyo.im.session.base.report.a.a.h();
    }

    public static /* synthetic */ void D(ChatSession r0, w1 r1) {
        M(r0, r1);
    }

    public static /* synthetic */ void E(w1 r0, ChatSession r1) {
        I(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.im.session.bean.f F(w1 r0) {
        return r0.d;
    }

    private final void G(ChatSession<?> r4) {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.GROWTH_BUSINESS);
        if (r0 != null) goto L5;
    L14:
        int r1 = 1;
    L16:
        if (H() >= r1) goto L18;
        return;
    L18:
        if (r4.F() != 0) goto L22;
        r4.y0(1);
        return;
    L22:
        return;
    L5:
        if ((r0 instanceof h5) == false) goto L7;
        h5 r2 = (h5) r0;
    L8:
        if (r2 == null) goto L14;
        h5.m r3 = r2.a();
        if (r3 == null) goto L14;
        h5.i0 r5 = r3.w();
        if (r5 == null) goto L14;
        r1 = r5.c();
        goto L16
    L7:
        r2 = null;
        goto L8
    }

    private final int H() {
        String r2 = com.yy.base.utils.d1.p("key_open_who_has_seen_me_list_times", "");
        if (com.yy.base.utils.r.e(r2) == false) goto L5;
        return 0;
    L5:
        Intrinsics.checkNotNullExpressionValue(r2, "times");
        String[] r0 = (String[]) kotlin.text.h.J0(r2, new String[]{" "}, false, 0, 6, null).toArray(new String[0]);
        if (r0.length == 2) goto L8;
        return 0;
    L8:
        String r3 = com.yy.base.utils.l.a(Calendar.getInstance().getTime(), "yyyy-MM-dd");
        if (com.yy.base.utils.p1.n(r0[0], r3) == true) goto L17;
        return 0;
    L17:
        Integer r1 = Integer.valueOf(kotlin.text.h.f1(r0[1]).toString());     // Catch: Exception -> L14
        Intrinsics.checkNotNullExpressionValue(r1, "valueOf(strs[1].trim())");     // Catch: Exception -> L14
        return r1.intValue();
    L14:
        e = move-exception;
        com.yy.base.logger.m.c("WhoHasSeenMeSessionPresenter", "readTodayReadTimes ex: %s", e, new Object[0]);
        return 0;
    }

    private static final void I(w1 r1, ChatSession r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.O();
        Intrinsics.e(r2);
        r1.G(r2);
    }

    private final boolean J() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.GROWTH_BUSINESS);
        if ((r0 instanceof h5) == false) goto L10;
        h5 r1 = (h5) r0;
        if (r1.a().w().b() == false) goto L8;
        return true;
    L8:
        if (r1.a().w().a().contains(Long.valueOf(com.yy.appbase.account.b.n())) == false) goto L12;
        return true;
    L12:
        return false;
    L10:
        return false;
    }

    private final void K(List<AccessInfo> r3) {
        com.yy.hiyo.im.session.h.a r0 = this.b;
        if (r0 == null) goto L11;
        ChatSession r1 = r0.b("10");
        if (r1 == null) goto L9;
        r1.D0(r3);
    L7:
        this.b.q(r1);
        N(r1);
        return;
    L9:
        if ((!r3.isEmpty()) == false) goto L13;
        r1 = new com.yy.hiyo.im.session.model.l0(r3);
        goto L7
    L13:
        return;
    }

    private final void L(final ChatSession<?> r6) {
        ArrayList r0 = new ArrayList();
        if (r6.F() != 0) goto L5;
        int r1 = R.string.tips_short_open_msg_notify;
    L6:
        r0.add(new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(r1), 4, new v1(r6, this)));
        A(r0);
        return;
    L5:
        r1 = R.string.tips_short_close_msg_notify;
        goto L6
    }

    private static final void M(ChatSession r3, w1 r4) {
        Intrinsics.checkNotNullParameter(r3, "$session");
        Intrinsics.checkNotNullParameter(r4, "this$0");
        com.yy.hiyo.im.session.report.b.a.j(r3, "2");
        com.yy.hiyo.im.session.base.report.a r0 = com.yy.hiyo.im.session.base.report.a.a;
        if (r3.F() != 0) goto L5;
        String r1 = "1";
    L6:
        r0.m(r1);
        if (r3.F() != 0) goto L9;
        r3.y0(0);
        r4.d.b(0);
        ToastUtils.l(com.yy.base.g.b, R.string.tips_who_has_seen_me_open_notification);
        r4.b.q(r3);
        r3.p0(false);
        return;
    L9:
        r4.B(r3);
        return;
    L5:
        r1 = "0";
        goto L6
    }

    private final void N(ChatSession<?> r3) {
        if ((r3 instanceof com.yy.hiyo.im.session.model.l0) == false) goto L8;
        Object r0 = com.yy.framework.core.v.r().i(com.yy.hiyo.im.session.constant.a.f);
        if ((r0 instanceof Long) == false) goto L9;
        ((com.yy.hiyo.im.session.model.l0) r3).E0(((Number) r0).longValue());
        return;
    L9:
        return;
    }

    private final void O() {
        com.yy.base.utils.d1.y("key_open_who_has_seen_me_list_times", com.yy.base.utils.l.a(Calendar.getInstance().getTime(), "yyyy-MM-dd") + ' ' + (H() + 1));
    }

    @Override // com.yy.hiyo.im.session.presenter.f
    public void C(@NotNull com.yy.framework.core.m r2, @NotNull com.yy.hiyo.im.session.h.a r3) {
        Intrinsics.checkNotNullParameter(r2, "environment");
        Intrinsics.checkNotNullParameter(r3, "callback");
        if (J() == false) goto L6;
        com.yy.base.logger.m.l("WhoHasSeenMeSessionPresenter", "return by hideEntrance.", new Object[0]);
        return;
    L6:
        super.C(r2, r3);
        this.g = r3.d();
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.G0, this);
        com.yy.framework.core.z.i().p(com.yy.hiyo.im.session.constant.b.j, this);
    }

    @Override // com.yy.hiyo.im.session.h
    @NotNull
    public com.yy.hiyo.im.session.bean.e c() {
        return this.f;
    }

    @Override // com.yy.hiyo.im.session.h
    public long f(@Nullable ChatSession<?> r3) {
        return 0;
    }

    @Override // com.yy.hiyo.im.session.h
    @NotNull
    public com.yy.hiyo.im.session.bean.f i() {
        return this.d;
    }

    @Override // com.yy.hiyo.im.session.presenter.f, com.yy.hiyo.im.session.h
    public void j(@Nullable final ChatSession<?> r1, @Nullable View r2, int r3, int r4) {
        super.j(r1, r2, r3, r4);
        if (r1 == null) goto L6;
        r1.x0(0);
    L6:
        com.yy.base.taskexecutor.u.q(new u1(this, r1));
        ((ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class)).m(r1);
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.hiyo.im.session.model.WhoHasSeenMeSession");
        List<? extends AccessInfo> r5 = ((com.yy.hiyo.im.session.model.l0) r1).q();
        com.yy.framework.core.v.r().e(com.yy.framework.core.d.OPEN_WHO_HAS_SEEN_ME_LIST, r5);
    }

    @Override // com.yy.hiyo.im.session.presenter.f, com.yy.hiyo.im.session.h
    public void m(@NotNull ChatSession<?> r1, @Nullable View r2, int r3, int r4) {
        Intrinsics.checkNotNullParameter(r1, "chatSession");
        L(r1);
    }

    @Override // com.yy.hiyo.im.session.presenter.f, com.yy.framework.core.t
    public void notify(@NotNull com.yy.framework.core.y r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.NOTIFICATION);
        int r0 = r4.a;
        if (r0 != com.yy.appbase.notify.a.G0) goto L10;
        Object r5 = r4.b;
        com.yy.base.logger.m.l("WhoHasSeenMeSessionPresenter", "new notification: " + r5, new Object[0]);
        if (r5 != null) goto L7;
        return;
    L7:
        if ((r5 instanceof List) == false) goto L18;
        K((List) r5);
        return;
    L18:
        return;
    L10:
        if (r0 != com.yy.hiyo.im.session.constant.b.j) goto L20;
        ChatSession r1 = this.b.b("10");
        if (r1 != null) goto L14;
        return;
    L14:
        if ((r1 instanceof com.yy.hiyo.im.session.model.l0) == false) goto L22;
        Object r6 = r4.b;
        Intrinsics.f(r6, "null cannot be cast to non-null type kotlin.Long");
        ((com.yy.hiyo.im.session.model.l0) r1).E0(((Long) r6).longValue());
        return;
    L22:
        return;
    }
}
