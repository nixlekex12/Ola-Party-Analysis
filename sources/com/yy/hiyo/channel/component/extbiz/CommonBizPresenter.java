package com.yy.hiyo.channel.component.extbiz;

import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.permission.helper.e;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.j;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.mvp.base.callback.n;
import com.yy.hiyo.mvp.base.h;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class CommonBizPresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> {

    @NotNull
    public static final a h = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        h = new a(null);
    }

    public CommonBizPresenter() {
    }

    public static /* synthetic */ void jf(CommonBizPresenter r0) {
        mf(r0);
    }

    public static /* synthetic */ void kf(CommonBizPresenter r0) {
        nf(r0);
    }

    private final boolean lf() {
        if (com.yy.hiyo.channel.module.recommend.base.c.a.a() == true) goto L5;
    L8:
        return false;
    L5:
        if (d1.g("key_has_sent_welcome_msg", false) == true) goto L8;
        return true;
    }

    private static final void mf(CommonBizPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.qf();
    }

    private static final void nf(CommonBizPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.pf();
    }

    private final void pf() {
        d1.u("key_send_location_permission_msg", false);
        UserInfoKS r0 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r0, "serviceOf<IUserInfoServi…nfo(AccountUtil.getUid())");
        BaseImMsg r1 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().L(e(), 1, r0.nick);
        j r2 = ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).pf();
        if (r2 == null) goto L6;
        r2.b8(r1);
        return;
    }

    private final void qf() {
        if (d1.g("key_has_sent_welcome_msg", false) == false) goto L5;
        return;
    L5:
        String r2 = null;
        ChannelDetailInfo r0 = getChannel().x().U5(null);
        if (r0 == null) goto L8;
        ChannelInfo r1 = r0.baseInfo;
    L9:
        if (r1 == null) goto L11;
        long r3 = r1.ownerUid;
    L12:
        long r9 = r3;
        if (r9 != com.yy.appbase.account.b.n()) goto L15;
        return;
    L15:
        if (r1 == null) goto L17;
        r2 = r1.getChannelId();
    L17:
        String r4 = "";
        if (r2 != null) goto L20;
        String r6 = "";
    L22:
        if (r6.length() != 0) goto L24;
        boolean r5 = true;
    L25:
        if (r5 == false) goto L27;
        return;
    L27:
        UserInfoKS r7 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        if (r7 == null) goto L34;
        String r8 = r7.nick;
        if (r8 == null) goto L34;
        r4 = r8;
    L34:
        if (r4.length() != 0) goto L36;
        boolean r10 = true;
    L37:
        if (r10 == false) goto L39;
        return;
    L39:
        PureTextMsg r11 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().j(r6, p1.p(x0.k(R.string.tips_welcome_new_channel_list_user), new Object[]{r4}), 15, r9);
        r11.setMsgState(1);
        j r12 = ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).pf();
        if (r12 == null) goto L43;
        r12.b8(r11);
        return;
    L43:
        return;
    L36:
        r10 = false;
        goto L37
    L24:
        r5 = false;
        goto L25
    L20:
        r6 = r2;
        goto L22
    L11:
        r3 = 0;
        goto L12
    L8:
        r1 = null;
        goto L9
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<c> r6) {
        Intrinsics.checkNotNullParameter(r6, "mvpContext");
        super.mo751if(r6);
        e0 r0 = getChannel();
        boolean r1 = false;
        if (r0 == null) goto L11;
        com.yy.hiyo.channel.base.service.plugin.a r2 = r0.R2();
        if (r2 == null) goto L11;
        ChannelPluginData r3 = r2.yf();
        if (r3 == null) goto L11;
        if (r3.mode != 1) goto L11;
        r1 = true;
    L11:
        if (r1 == false) goto L14;
        return;
    L14:
        if (lf() == false) goto L17;
        u.X(n.f(this, new com.yy.hiyo.channel.component.extbiz.a(this)), 1000);
        d1.u("key_has_sent_welcome_msg", true);
    L17:
        if (Ze().baseInfo.isSameCity == true) goto L19;
        return;
    L19:
        if (e.v(r6.getContext()) == false) goto L21;
        return;
    L21:
        if (d1.g("key_send_location_permission_msg", true) == false) goto L26;
        u.X(n.f(this, new b(this)), 3500);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }
}
