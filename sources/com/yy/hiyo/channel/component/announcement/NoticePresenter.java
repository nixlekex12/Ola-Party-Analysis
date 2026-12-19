package com.yy.hiyo.channel.component.announcement;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.m0;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.e;
import com.yy.hiyo.channel.component.announcement.ui.NoticeView;
import com.yy.hiyo.channel.component.announcement.ui.d;
import com.yy.hiyo.channel.component.announcement.ui.i;
import com.yy.hiyo.channel.component.topact.PlayToolsTopPresenter;
import com.yy.hiyo.channel.component.topbar.TopPresenter;
import com.yy.weight.YYPlaceHolderView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import net.ihago.inform.srv.mgr.PunishType;

/* JADX INFO: loaded from: classes6.dex */
public class NoticePresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> implements e {
    private static final Pattern o = null;

    @Nullable
    protected NoticeView h;
    private String i;
    private String j;
    private h k;
    private com.yy.framework.core.ui.dialog.frame.YYDialog.b l;
    private final List<com.yy.hiyo.channel.component.announcement.a> m;
    public View n;

    class a implements y.l {
        final /* synthetic */ String a;
        final /* synthetic */ NoticePresenter b;

        a(NoticePresenter r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void a(String r1, int r2, String r3, Exception r4) {
            NoticePresenter.kf(this.b).a();
            String r5 = "response code: " + r2;
            if (r2 != 1006) goto L5;
            Context r6 = g.b;
            int r7 = R.string.tip_save_notice_contains_sensitive;
        L6:
            ToastUtils.m(r6, r7, 0);
            RoomTrack.INSTANCE.saveNoticeFailed(NoticePresenter.lf(this.b), r5);
            return;
        L5:
            r6 = g.b;
            r7 = R.string.tip_save_notice_failed;
            goto L6
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void b(j r4) {
            NoticePresenter.kf(this.b).a();
            RoomTrack.INSTANCE.saveNoticeSuccess(NoticePresenter.lf(this.b));
            this.b.Bf(this.a);
            NoticePresenter.mf(this.b);
            Iterator r5 = NoticePresenter.nf(this.b).iterator();
        L4:
            if (r5.hasNext() == false) goto L6;
            ((com.yy.hiyo.channel.component.announcement.a) r5.next()).a(this.a);
            goto L4
        L6:
            ((com.yy.hiyo.report.base.a) ServiceManagerProxy.getService(com.yy.hiyo.report.base.a.class)).om(new PunishType[]{PunishType.PT_LIMIT_ROOM_BULLETIN});
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void c() {
            NoticePresenter.kf(this.b).a();
            ToastUtils.m(g.b, R.string.tips_channel_no_permission, 0);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void d() {
            NoticePresenter.kf(this.b).a();
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void e() {
            NoticePresenter.kf(this.b).a();
            ToastUtils.q(g.b, x0.k(R.string.tips_modify_failed), 0);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void f(String r3) {
            NoticePresenter.kf(this.b).a();
            ToastUtils.q(g.b, r3, 0);
        }
    }

    static {
        o = Pattern.compile("\n{3,}");
    }

    public NoticePresenter() {
        this.m = new ArrayList();
    }

    private h getDialogLinkManager() {
        if (this.k != null) goto L6;
        this.k = new h(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
    L6:
        return this.k;
    }

    public static /* synthetic */ void jf(NoticePresenter r0, View r1) {
        r0.yf(r1);
    }

    static /* synthetic */ h kf(NoticePresenter r0) {
        return r0.getDialogLinkManager();
    }

    static /* synthetic */ String lf(NoticePresenter r0) {
        return r0.i;
    }

    static /* synthetic */ void mf(NoticePresenter r0) {
        r0.qf();
    }

    static /* synthetic */ List nf(NoticePresenter r0) {
        return r0.m;
    }

    private void qf() {
        com.yy.framework.core.ui.dialog.frame.YYDialog.b r0 = this.l;
        if (r0 == null) goto L6;
        r0.dismiss();
        return;
    }

    private String rf(String r2) {
        return o.matcher(r2).replaceAll("\n\n");
    }

    private void wf(String r4) {
        m.l("NoticePresenter", "handlerNoticeNotify notice: %s", new Object[]{r4});
        Bf(r4);
        Ef();
    }

    private /* synthetic */ void yf(View r1) {
        vf();
    }

    public void Af(String r5, boolean r6) {
        RoomTrack r0 = RoomTrack.INSTANCE;
        r0.clickSaveNotice(this.i, r6);
        if (r5 != null) goto L6;
        r5 = "";
    L6:
        if (p1.k(r5, this.j) == false) goto L10;
        m.l("NoticePresenter", "save notice content not change!!", new Object[0]);
        qf();
        return;
    L10:
        if (com.yy.base.utils.network.g.N(g.b) == true) goto L13;
        ToastUtils.m(g.b, R.string.tip_save_notice_not_network, 0);
        r0.saveNoticeFailed(this.i, "Network unavailable");
        m.l("NoticePresenter", "save notice network error!!!", new Object[0]);
        return;
    L13:
        String r7 = rf(r5);
        m.l("NoticePresenter", "saveNotice notice: %s", new Object[]{r7});
        getDialogLinkManager().x(new m0());
        getChannel().x().Y3(r7, r6, new a(this, r7));
    }

    public void Bf(String r4) {
        m.l("NoticePresenter", "mChannelId Id: %s  setNotice value: %s", new Object[]{this.i, r4});
        this.j = r4;
    }

    public void Cf() {
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext() != null) goto L5;
        return;
    L5:
        if (this.l != null) goto L7;
        this.l = new d(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), this);
    L7:
        this.l.show();
    }

    public void Df() {
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext() != null) goto L5;
        return;
    L5:
        if (this.l != null) goto L7;
        this.l = new i(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), this);
    L7:
        this.l.show();
    }

    public void Ef() {
        boolean r0 = xf();
        boolean r1 = getChannel().x().z0();
        boolean r2 = ((PlayToolsTopPresenter) getPresenter(PlayToolsTopPresenter.class)).mf();
        boolean r5 = false;
        m.l("NoticePresenter", "updateNoticeView isRoomOwnerOrAnchor: %s, isVisible %s", new Object[]{Boolean.valueOf(r0), Boolean.valueOf(r2)});
        NoticeView r3 = this.h;
        if (r3 == null) goto L12;
        int r4 = r3.getVisibility();
        NoticeView r6 = this.h;
        if (r2 == true) goto L7;
        if (r1 == true) goto L7;
    L8:
        r6.u(r0, r5, this.j);
        int r7 = this.h.getVisibility();
        if (r4 == r7) goto L12;
        if (r7 != 0) goto L12;
        com.yy.hiyo.channel.cbase.channelhiido.a.a.X2();
    L7:
        r5 = true;
    L12:
        if (r1 == false) goto L15;
        ((TopPresenter) getPresenter(TopPresenter.class)).xg();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.base.service.y.b
    public void g5(String r2, ChannelDetailInfo r3) {
        if (p1.k(r2, this.i) == false) goto L7;
        if (r3 == null) goto L8;
        wf(r3.baseInfo.announcement);
        return;
    L8:
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(com.yy.hiyo.channel.cbase.context.c<c> r3) {
        super.mo751if(r3);
        if (getChannel() != null) goto L5;
    L9:
        m.l("NoticePresenter", "onInit group data is empty!!!!!!", new Object[0]);
        return;
    L5:
        if (r.e(getChannel().e()) == true) goto L9;
        this.i = getChannel().e();
        Bf(Ze().baseInfo.announcement);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void la(c r1) {
        super.la(r1);
        qf();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        NoticeView r0 = this.h;
        if (r0 == null) goto L6;
        r0.setClickListener(null);
    L6:
        if (ff() == false) goto L10;
        NoticeView r1 = this.h;
        if (r1 == null) goto L10;
        r1.ec();
    L10:
        this.h = null;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.base.service.d1.m
    public void onMyRoleChanged(String r1, int r2) {
        qf();
        this.l = null;
        Ef();
    }

    public void pf(com.yy.hiyo.channel.component.announcement.a r2) {
        if (this.m.contains(r2) == true) goto L6;
        this.m.add(r2);
        return;
    }

    public String sf() {
        return this.j;
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NonNull View r3) {
        if ((r3 instanceof YYPlaceHolderView) == false) goto L6;
        NoticeView r0 = new NoticeView(r3.getContext());
        this.h = r0;
        ((YYPlaceHolderView) r3).c(r0);
    L10:
        this.h.setClickListener(new b(this));
        ViewGroup.LayoutParams r4 = this.h.getLayoutParams();
        if ((r4 instanceof ConstraintLayout.LayoutParams) == false) goto L13;
        ((ConstraintLayout.LayoutParams) r4).setMarginEnd(w0.d(10.0f));
    L13:
        Ef();
        return;
    L6:
        if (this.h != null) goto L10;
        if ((r3 instanceof NoticeView) == false) goto L10;
        com.yy.hiyo.channel.cbase.utils.a.a(r3.getClass());
        this.h = (NoticeView) r3;
        goto L10
    }

    public View tf() {
        View r0 = this.n;
        if (r0 == null) goto L6;
        return r0;
    L6:
        return this.h;
    }

    public NoticeView uf() {
        return this.h;
    }

    public void vf() {
        com.yy.hiyo.channel.cbase.channelhiido.a.a.B3();
        Df();
    }

    public boolean xf() {
        if (getChannel() != null) goto L6;
        return false;
    L6:
        if (getChannel().t3().J() == false) goto L9;
        return true;
    L9:
        if (getChannel().t3().d4() < 10) goto L12;
        return true;
    L12:
        return false;
    }

    public void zf(com.yy.hiyo.channel.component.announcement.a r2) {
        this.m.remove(r2);
    }
}
