package com.yy.hiyo.channel.component.bottombar.v2.add.privilege;

import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.s;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.hiyo.channel.base.bean.ChannelTagItem;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.component.play.RoomGameAndActivityListPresenter;
import com.yy.hiyo.channel.component.play.activity.b;
import com.yy.hiyo.channel.component.play.activity.g;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import com.yy.hiyo.wallet.base.action.ActivityActionList;
import com.yy.hiyo.wallet.base.action.PrivilegeAction;
import com.yy.hiyo.wallet.base.e;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.annotation.Nonnull;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class PrivilegePresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> implements b {
    private List<ActivityAction> h;
    private final a i;
    private com.yy.hiyo.channel.component.bottombar.v2.add.privilege.a j;
    private g.a k;

    private static class a implements com.yy.base.callback.a<ActivityActionList> {
        private final WeakReference<PrivilegePresenter> a;

        a(PrivilegePresenter r2) {
            this.a = new WeakReference(r2);
        }

        public void a(ActivityActionList r5) {
            PrivilegePresenter r0 = this.a.get();
            if (r0 != null) goto L6;
            return;
        L6:
            if (r0.isDestroyed() == false) goto L8;
            return;
        L8:
            if (r5 != null) goto L10;
            return;
        L10:
            if (r.f(r5.list) == true) goto L23;
            ArrayList r1 = new ArrayList();
            Iterator<ActivityAction> r6 = r5.list.iterator();
        L14:
            if (r6.hasNext() == false) goto L16;
            r1.add(new PrivilegeAction(r6.next()));
            goto L14
        L16:
            PrivilegePresenter.kf(r0, r1);
            PrivilegePresenter.lf(PrivilegePresenter.jf(r0));
            if (PrivilegePresenter.mf(r0) == null) goto L22;
            PrivilegePresenter.mf(r0).N4(PrivilegePresenter.jf(r0));
            PrivilegePresenter.nf(r0, PrivilegePresenter.jf(r0), "privilege_id", "privilege_pannel_show");
            return;
        L22:
            return;
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(ActivityActionList r1) {
            a(r1);
        }
    }

    public PrivilegePresenter() {
        this.i = new a(this);
    }

    static /* synthetic */ List jf(PrivilegePresenter r0) {
        return r0.h;
    }

    static /* synthetic */ List kf(PrivilegePresenter r0, List r1) {
        r0.h = r1;
        return r1;
    }

    static /* synthetic */ void lf(List r0) {
        pf(r0);
    }

    @NotNull
    private com.yy.hiyo.wallet.base.action.c m3() {
        ChannelTagItem r0 = Ze().baseInfo.tag.getFirstTag();
        com.yy.hiyo.wallet.base.action.c r1 = new com.yy.hiyo.wallet.base.action.c("" + r0.getTagId(), r0.getName(), getChannel().T2().Eb(com.yy.appbase.account.b.n()));
        r1.m(getChannel().R2().yf().getMode());
        r1.k(getChannel().R2().yf().getPluginId());
        r1.l(com.yy.hiyo.channel.base.bean.plugins.a.a(getChannel().R2().yf()));
        r1.j(getChannel().t3().d4());
        return r1;
    }

    static /* synthetic */ com.yy.hiyo.channel.component.bottombar.v2.add.privilege.a mf(PrivilegePresenter r0) {
        return r0.j;
    }

    static /* synthetic */ void nf(PrivilegePresenter r0, List r1, String r2, String r3) {
        r0.qf(r1, r2, r3);
    }

    private static void pf(List<ActivityAction> r3) {
        if (r.f(r3) == true) goto L12;
        s r0 = (s) ServiceManagerProxy.d().U(s.class);
        if (r0.Wx() == false) goto L18;
        Iterator<ActivityAction> r4 = r3.iterator();
    L8:
        if (r4.hasNext() == false) goto L19;
        if (r0.Cg(String.valueOf(r4.next().id)) == false) goto L8;
        r4.remove();
        goto L8
    L19:
        return;
    L18:
        return;
    }

    private void qf(List<ActivityAction> r6, String r7, String r8) {
        if (p1.G(getChannel().e()) == true) goto L5;
        return;
    L5:
        if (r.f(r6) == true) goto L19;
        Iterator<ActivityAction> r9 = r6.iterator();
    L8:
        if (r9.hasNext() == false) goto L20;
        ActivityAction r0 = r9.next();
        if (r0 == null) goto L8;
        com.yy.hiyo.channel.cbase.channelhiido.a.a.V4("" + r0.id, r8, r7, r0.linkUrl);
        goto L8
    L20:
        return;
    }

    private void rf() {
        com.yy.hiyo.wallet.base.action.c r2 = m3();
        ((e) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getServiceManager().U(e.class)).v4(getChannel().e(), r2, 7, this.i, true);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@Nonnull com.yy.hiyo.channel.cbase.context.c r1) {
        super.mo751if(r1);
        rf();
    }

    public void j() {
        g.a r0 = this.k;
        if (r0 == null) goto L5;
        r0.onHide();
    L5:
        this.k = null;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(@Nonnull h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.base.service.d1.m
    public void onMyRoleChanged(String r1, int r2) {
        rf();
    }

    @Override // com.yy.hiyo.channel.component.play.activity.b
    public void p6(@Nullable ActivityAction r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (r6.linkType != null) goto L7;
        return;
    L7:
        if (com.yy.base.utils.network.g.N(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext()) == true) goto L10;
        ToastUtils.l(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), R.string.check_network_and_retry);
        return;
    L10:
        j();
        com.yy.hiyo.channel.cbase.channelhiido.a.a.U4(String.valueOf(r6.id), "privilege_id", "privilege_pannel_click", r6.linkUrl);
        r6.hasRead = true;
        com.yy.hiyo.wallet.base.action.a.a().b(r6);
        ((RoomGameAndActivityListPresenter) getPresenter(RoomGameAndActivityListPresenter.class)).vf();
    }
}
