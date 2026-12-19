package com.yy.hiyo.linkmic.business.receiveinvite;

import android.app.Dialog;
import android.content.DialogInterface;
import android.view.View;
import androidx.lifecycle.LiveData;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x1;
import com.yy.hiyo.linkmic.LinkMicMvpContext;
import com.yy.hiyo.linkmic.business.dialog.AudienceLinkPayDialog;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.mvp.base.callback.n;
import com.yy.hiyo.wallet.base.m;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.JoinMicStatus;
import net.ihago.channel.srv.mgr.JoinMicType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class ReceiveInviteViewModel extends BasePresenter<LinkMicMvpContext> implements com.yy.hiyo.linkmic.business.receiveinvite.a {

    @NotNull
    private com.yy.hiyo.linkmic.data.entity.a a;

    @NotNull
    private final com.yy.appbase.safelivedata.a<String> b;

    @NotNull
    private final com.yy.appbase.safelivedata.a<String> c;

    @Nullable
    private com.yy.framework.core.ui.dialog.frame.h d;

    public static final class a implements t {
        final /* synthetic */ ReceiveInviteViewModel a;

        a(ReceiveInviteViewModel r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<? extends UserInfoKS> r4) {
            Intrinsics.checkNotNullParameter(r4, "userInfo");
            UserInfoKS r0 = (UserInfoKS) r.k0(r4, 0);
            if (r0 == null) goto L7;
            String r1 = r0.avatar;
            if (r1 == null) goto L7;
            this.a.cf().q(r1 + x1.r());
        L7:
            UserInfoKS r5 = (UserInfoKS) r.k0(r4, 1);
            if (r5 == null) goto L13;
            String r6 = r5.avatar;
            if (r6 == null) goto L14;
            this.a.ef().q(r6 + x1.r());
            return;
        L14:
            return;
        }
    }

    public static final class b implements com.yy.framework.core.ui.dialog.frame.f {
        final /* synthetic */ ReceiveInviteViewModel a;
        final /* synthetic */ long b;

        b(ReceiveInviteViewModel r1, long r2) {
            this.a = r1;
            this.b = r2;
        }

        public static /* synthetic */ void a(Dialog r0) {
            b(r0);
        }

        private static final void b(Dialog r1) {
            Intrinsics.checkNotNullParameter(r1, "$dialog");
            r1.dismiss();
        }

        @Override // com.yy.framework.core.ui.dialog.frame.f
        public /* synthetic */ void beforeShow(Dialog r1) {
            com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
        }

        @Override // com.yy.framework.core.ui.dialog.frame.f
        public int getId() {
            return 0;
        }

        @Override // com.yy.framework.core.ui.dialog.frame.f
        public void init(@NotNull final Dialog r11) {
            Intrinsics.checkNotNullParameter(r11, "dialog");
            ReceiveInviteView r0 = new ReceiveInviteView(r11, this.a.getMvpContext().getContext(), this.b, null, 0, 24, null);
            r0.setPresenter(this.a);
            r11.setCancelable(false);
            r11.setCanceledOnTouchOutside(false);
            r11.setContentView(r0);
            u.X(n.f(this.a, new k(r11)), CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
        }
    }

    public ReceiveInviteViewModel() {
        this.a = new com.yy.hiyo.linkmic.data.entity.a(0, 0, "", 0);
        this.b = new com.yy.appbase.safelivedata.a();
        this.c = new com.yy.appbase.safelivedata.a();
    }

    public static /* synthetic */ void Xe(ReceiveInviteViewModel r0, DialogInterface r1) {
        mf(r0, r1);
    }

    public static /* synthetic */ void Ye(boolean r0, ReceiveInviteViewModel r1, long r2, Function2 r4, View r5) {
        pf(r0, r1, r2, r4, r5);
    }

    public static /* synthetic */ void Ze(LinkMicMvpContext r0, ReceiveInviteViewModel r1, com.yy.hiyo.linkmic.data.entity.a r2) {
        hf(r0, r1, r2);
    }

    public static /* synthetic */ void af(ReceiveInviteViewModel r0, LinkMicMvpContext r1, com.yy.hiyo.linkmic.data.entity.e r2) {
        m787if(r0, r1, r2);
    }

    private final void bf(long r2) {
        ((g0) ServiceManagerProxy.getService(g0.class)).O6(r.r(new Long[]{Long.valueOf(r2), Long.valueOf(com.yy.appbase.account.b.n())}), new a(this));
    }

    private final void ff(JoinMicType r9, long r10, kotlin.jvm.functions.n<? super Integer, ? super String, ? super Long, Unit> r12) {
        if (r10 <= 0) goto L8;
        long r2 = ((m) ServiceManagerProxy.getService(m.class)).Sf().getDiamondAmount();
        com.yy.base.logger.m.l("FTLinkMic.ReceiveInvite", "linkMic type:" + r9 + ", price:" + r10 + ", amount:" + r2, new Object[0]);
        if (r2 >= r10) goto L8;
        ((com.yy.hiyo.linkmic.base.d) ServiceManagerProxy.getService(com.yy.hiyo.linkmic.base.d.class)).showPayErrorToast(false, getMvpContext().g());
        return;
    L8:
        com.yy.base.logger.m.l("FTLinkMic.ReceiveInvite", "linkMic " + r9.getValue() + ", " + df(), new Object[0]);
        getMvpContext().h().t(df().b(), getMvpContext().g(), r10, r9.getValue(), r12);
    }

    private static final void hf(LinkMicMvpContext r7, ReceiveInviteViewModel r8, com.yy.hiyo.linkmic.data.entity.a r9) {
        Intrinsics.checkNotNullParameter(r7, "$this_with");
        Intrinsics.checkNotNullParameter(r8, "this$0");
        com.yy.hiyo.linkmic.data.entity.e r10 = r7.h().c().f();
        if (r10 != null) goto L5;
    L7:
        if (r9 != null) goto L9;
        return;
    L9:
        if (r9.c() != com.yy.appbase.account.b.n()) goto L19;
        com.yy.framework.core.ui.dialog.frame.h r11 = r8.d;
        if (r11 == null) goto L13;
        Boolean r12 = Boolean.valueOf(r11.m());
    L15:
        if (com.yy.appbase.extension.a.a(r12) == true) goto L20;
        r8.kf(r9);
        r8.jf(r9.a(), r9.c(), r9.d());
        return;
    L20:
        return;
    L13:
        r12 = null;
        goto L15
    L19:
        return;
    L5:
        if (r10.h() != JoinMicStatus.JOIN_MIC_GOING.getValue()) goto L7;
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    private static final void m787if(ReceiveInviteViewModel r1, LinkMicMvpContext r2, com.yy.hiyo.linkmic.data.entity.e r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$mvpContext");
        if (r3 != null) goto L6;
        return;
    L6:
        if (r3.h() != JoinMicStatus.JOIN_MIC_GOING.getValue()) goto L13;
        com.yy.framework.core.ui.dialog.frame.h r4 = r1.d;
        if (r4 != null) goto L10;
        return;
    L10:
        if (r4.m() == false) goto L15;
        r4.a();
        ToastUtils.l(r2.getContext(), R.string.tips_anchor_linking);
        return;
    L15:
        return;
    }

    private final void jf(long r1, long r3, long r5) {
        bf(r1);
        lf(r1, r5);
    }

    private final void lf(long r3, long r5) {
        com.yy.base.logger.m.l("FTLinkMic.ReceiveInvite", "showDialog " + r3, new Object[0]);
        com.yy.framework.core.ui.dialog.frame.h r4 = new com.yy.framework.core.ui.dialog.frame.h(getMvpContext().getContext());
        r4.x(new b(this, r5));
        this.d = r4;
        r4.r(new j(this));
        com.yy.hiyo.linkmic.report.a.a.w(c(), l1());
    }

    private static final void mf(ReceiveInviteViewModel r0, DialogInterface r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.d = null;
    }

    private final boolean nf(final boolean r10, final long r11, final Function2<? super Integer, ? super Long, Unit> r13) {
        if (com.yy.appbase.account.a.a().getBoolean("audience_link_pay_dialog_no_tips", false) == false) goto L5;
        return false;
    L5:
        new AudienceLinkPayDialog.a(getMvpContext().getContext()).o(r11, r10).n(new i(r10, this, r11, r13)).h(false).a().v();
        return true;
    }

    private static final void pf(boolean r0, ReceiveInviteViewModel r1, long r2, Function2 r4, View r5) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$callback");
        if (r0 == false) goto L5;
        r1.L4(true, r2, r4);
        return;
    L5:
        r1.I8(true, r2, r4);
    }

    @Override // com.yy.hiyo.linkmic.business.receiveinvite.a
    public void I8(boolean r5, long r6, @NotNull final Function2<? super Integer, ? super Long, Unit> r8) {
        Intrinsics.checkNotNullParameter(r8, "callback");
        if (r5 == false) goto L5;
    L10:
        com.yy.base.logger.m.l("FTLinkMic.ReceiveInvite", "linkAudio", new Object[0]);
        ff(JoinMicType.JAT_RADIO, r6, new ReceiveInviteViewModel$linkAudio$1(r8));
        return;
    L5:
        if (r6 <= 0) goto L10;
        if (nf(false, r6, r8) == false) goto L10;
        com.yy.base.logger.m.l("FTLinkMic.ReceiveInvite", "linkVideo show Pay dialog tips", new Object[0]);
    }

    @Override // com.yy.hiyo.linkmic.business.receiveinvite.a
    public void L4(boolean r5, long r6, @NotNull final Function2<? super Integer, ? super Long, Unit> r8) {
        Intrinsics.checkNotNullParameter(r8, "callback");
        if (r5 == false) goto L5;
    L10:
        com.yy.base.logger.m.l("FTLinkMic.ReceiveInvite", "linkVideo", new Object[0]);
        ff(JoinMicType.JAT_VIDEO, r6, new ReceiveInviteViewModel$linkVideo$1(r8));
        return;
    L5:
        if (r6 <= 0) goto L10;
        if (nf(true, r6, r8) == false) goto L10;
        com.yy.base.logger.m.l("FTLinkMic.ReceiveInvite", "linkVideo show Pay dialog tips", new Object[0]);
    }

    @Override // com.yy.hiyo.linkmic.business.receiveinvite.a
    public /* bridge */ /* synthetic */ LiveData V2() {
        return ef();
    }

    @Override // com.yy.hiyo.linkmic.business.receiveinvite.a
    public void We() {
        com.yy.base.logger.m.l("FTLinkMic.ReceiveInvite", "rejectLink", new Object[0]);
        getMvpContext().h().G(df().b(), getMvpContext().g(), ReceiveInviteViewModel$rejectLink$1.INSTANCE);
    }

    @Override // com.yy.hiyo.linkmic.business.receiveinvite.a
    public boolean c() {
        return getMvpContext().k().a().c();
    }

    @NotNull
    public com.yy.appbase.safelivedata.a<String> cf() {
        return this.b;
    }

    @NotNull
    public com.yy.hiyo.linkmic.data.entity.a df() {
        return this.a;
    }

    @NotNull
    public com.yy.appbase.safelivedata.a<String> ef() {
        return this.c;
    }

    public void gf(@NotNull final LinkMicMvpContext r4) {
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        super.onInit(r4);
        r4.h().z().j(r4.G2(), new g(r4, this));
        r4.h().c().j(r4.G2(), new h(this, r4));
    }

    public void kf(@NotNull com.yy.hiyo.linkmic.data.entity.a r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }

    @Override // com.yy.hiyo.linkmic.business.receiveinvite.a
    public long l1() {
        Long r0 = getMvpContext().h().l().f();
        if (r0 != null) goto L6;
        return 0;
    L6:
        return r0.longValue();
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        gf((LinkMicMvpContext) r1);
    }

    @Override // com.yy.hiyo.linkmic.business.receiveinvite.a
    public /* bridge */ /* synthetic */ LiveData r7() {
        return cf();
    }
}
