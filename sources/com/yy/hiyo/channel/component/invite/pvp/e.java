package com.yy.hiyo.channel.component.invite.pvp;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.view.View;
import androidx.lifecycle.u;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.y;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.d5;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.s;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.r;
import com.yy.hiyo.channel.component.invite.friend.FriendListPageContext;
import com.yy.hiyo.channel.component.invite.friend.viewholder.BindFriendsViewHolder;
import com.yy.hiyo.relation.base.RelationNumInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"ViewConstructor"})
public class e extends YYFrameLayout implements com.yy.hiyo.channel.component.invite.base.a, f.InterfaceC1319f, n.b, View.OnClickListener {
    private com.yy.hiyo.mvp.base.h a;
    private CommonStatusLayout b;
    private RecyclerView c;
    private SmartRefreshLayout d;
    private List<Object> f;
    private me.drakeet.multitype.f g;
    private com.yy.hiyo.channel.component.invite.pvp.a h;
    private PvpInviteBehavior i;
    private com.yy.hiyo.channel.component.invite.friend.data.b j;
    private RelationNumInfo k;
    private d5 l;
    private int m;
    private boolean n;
    private boolean o;
    private boolean p;
    private boolean q;
    private boolean r;
    private u s;

    class a implements com.yy.hiyo.channel.component.invite.callback.b {
        final /* synthetic */ com.yy.appbase.invite.a a;
        final /* synthetic */ e b;

        a(e r1, com.yy.appbase.invite.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.component.invite.callback.b
        public void a(int r3) {
            if (r3 != 4) goto L6;
            ToastUtils.m(com.yy.base.g.b, R.string.tips_cross_region_invite_channel, 0);
            return;
        }

        @Override // com.yy.hiyo.channel.component.invite.callback.b
        public void onSuccess() {
            com.yy.appbase.invite.a r0 = this.a;
            if (r0.b != 1) goto L5;
            int r1 = 2;
        L6:
            r0.b = r1;
            int r2 = e.lc(this.b).indexOf(this.a);
            if (r2 >= 0) goto L9;
            return;
        L9:
            if (r2 < e.lc(this.b).size()) goto L11;
            return;
        L11:
            if (e.mc(this.b) == null) goto L16;
            s.e(e.pc(this.b), e.mc(this.b), r2);
            return;
        L16:
            return;
        L5:
            r1 = 4;
            goto L6
        }
    }

    public e(@NotNull com.yy.hiyo.mvp.base.h r3) {
        super(r3.getContext());
        this.f = new ArrayList();
        this.m = 0;
        this.n = false;
        this.o = false;
        this.p = false;
        this.q = false;
        this.r = false;
        this.s = new c(this);
        this.a = new FriendListPageContext(this);
        qc();
        me.drakeet.multitype.f r0 = new me.drakeet.multitype.f(this.f);
        this.g = r0;
        this.c.setAdapter(r0);
        Fc();
        com.yy.hiyo.channel.component.invite.friend.data.b r1 = (com.yy.hiyo.channel.component.invite.friend.data.b) this.a.getViewModel(com.yy.hiyo.channel.component.invite.friend.data.b.class);
        this.j = r1;
        r1.rf((Activity) r3.getContext());
        this.j.gf();
        this.j.ef();
    }

    private /* synthetic */ void Ac(List r2, Boolean r3) {
        this.b.hideLoading();
        this.f.clear();
        com.yy.hiyo.channel.base.bean.invite.c r0 = this.i.c();
        if (r3 == null) goto L5;
        boolean r4 = r3.booleanValue();
    L6:
        r0.d(r4);
        this.f.add(r0);
        boolean r5 = uc(r2);
        if (r.f(r2) == true) goto L9;
        if (r5 == false) goto L19;
        this.f.addAll(r2);
    L19:
        s.d(this.g, this.c);
        return;
    L9:
        if (xc() == true) goto L11;
    L16:
        this.b.showNoData();
        goto L19
    L11:
        if (this.n == false) goto L16;
        if (this.j.pf() == true) goto L19;
        if (this.j.qf() == true) goto L19;
    L5:
        r4 = false;
        goto L6
    }

    private /* synthetic */ void Bc(final List r3) {
        this.i.e(new d(this, r3));
    }

    private /* synthetic */ void Cc(Integer r5) {
        com.yy.base.logger.m.l("cpt", "onChanged: 监听回调 " + r5, new Object[0]);
        int r6 = r5.intValue();
        if (r6 == 0) goto L14;
        if (r6 != 1) goto L6;
        wc(true);
        if (this.r == true) goto L19;
        this.r = true;
        return;
    L19:
        return;
    L6:
        if (r6 != 2) goto L8;
    L10:
        Ec(false);
        return;
    L8:
        if (r6 == 4) goto L10;
        return;
    L14:
        wc(false);
        if (this.p == true) goto L21;
        this.p = true;
        return;
    }

    private void Ec(boolean r5) {
        if (this.h != null) goto L5;
        return;
    L5:
        if (r5 == false) goto L8;
        this.b.showLoading();
    L8:
        if (xc() == false) goto L17;
        ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.c().U(com.yy.hiyo.relation.base.a.class)).lC(com.yy.appbase.account.b.n(), null, null);
        this.k = ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.c().U(com.yy.hiyo.relation.base.a.class)).Eq(com.yy.appbase.account.b.n());
        d5 r6 = (d5) UnifyConfig.INSTANCE.fetchConfigData(BssCode.GROUP_INVITE_ENTRANCE_CONFIG, null);
        this.l = r6;
        if (r6 == null) goto L13;
        this.m = r6.a();
    L13:
        if (this.k.getFollowNum() >= this.m) goto L15;
        boolean r7 = true;
    L16:
        this.n = r7;
        goto L17
    L15:
        r7 = false;
    L17:
        this.h.e(new b(this));
    }

    private void Fc() {
        this.g.w(com.yy.hiyo.channel.base.bean.invite.c.class, n.y(this));
        this.g.w(com.yy.hiyo.channel.component.invite.friend.data.m.class, com.yy.hiyo.channel.component.invite.friend.viewholder.c.c.a());
        this.g.w(com.yy.hiyo.channel.component.invite.friend.data.a.class, BindFriendsViewHolder.c.a(this));
        this.g.w(com.yy.appbase.invite.a.class, f.u(this));
    }

    public static /* synthetic */ void gc(e r0, List r1, Boolean r2) {
        r0.Ac(r1, r2);
    }

    public static /* synthetic */ void hc(e r0, List r1) {
        r0.Bc(r1);
    }

    public static /* synthetic */ void jc(e r0, Integer r1) {
        r0.Cc(r1);
    }

    static /* synthetic */ List lc(e r0) {
        return r0.f;
    }

    static /* synthetic */ RecyclerView mc(e r0) {
        return r0.c;
    }

    static /* synthetic */ me.drakeet.multitype.f pc(e r0) {
        return r0.g;
    }

    private void qc() {
        View.inflate(getContext(), R.layout.dialog_invite_list_page_channel, this);
        this.b = (CommonStatusLayout) findViewById(R.id.status_layout);
        this.d = (SmartRefreshLayout) findViewById(R.id.refresh_layout);
        RecyclerView r0 = (RecyclerView) findViewById(R.id.rv_list);
        this.c = r0;
        r0.setLayoutManager(new LinearLayoutManager(getContext()));
        if ((this.c.getItemAnimator() instanceof y) == false) goto L5;
        ((y) this.c.getItemAnimator()).setSupportsChangeAnimations(false);
    L5:
        this.d.L(false);
        this.d.K(false);
    }

    private boolean uc(List<com.yy.appbase.invite.a> r11) {
        ArrayList r0 = new ArrayList();
        ArrayList r1 = new ArrayList();
        if (xc() == false) goto L40;
        if (this.n == true) goto L7;
    L18:
        if (r11 == null) goto L34;
        if (r11.isEmpty() == true) goto L34;
        Iterator<com.yy.appbase.invite.a> r12 = r11.iterator();
    L23:
        if (r12.hasNext() == false) goto L34;
        com.yy.appbase.invite.a r2 = r12.next();
        if (r2.a.j() == 1) goto L26;
        if (r2.a.h() != 1) goto L32;
        if (this.j.pf() == true) goto L23;
    L32:
        r1.add(r2);
        goto L23
    L26:
        r0.add(r2);
    L34:
        if (r0.isEmpty() == true) goto L37;
        this.f.add(new com.yy.hiyo.channel.component.invite.friend.data.m("Contact"));
        this.f.addAll(r0);
    L37:
        if (r1.isEmpty() == true) goto L40;
        this.f.add(new com.yy.hiyo.channel.component.invite.friend.data.m("Suggest Friends"));
        this.f.addAll(r1);
        goto L40
    L7:
        if (this.j.qf() == false) goto L12;
        com.yy.hiyo.channel.component.invite.friend.data.a r3 = new com.yy.hiyo.channel.component.invite.friend.data.a();
        r3.c(0);
        this.f.add(r3);
        if (this.o == true) goto L11;
        this.o = true;
    L11:
        int r4 = 1;
    L14:
        if (this.j.pf() == false) goto L18;
        com.yy.hiyo.channel.component.invite.friend.data.a r5 = new com.yy.hiyo.channel.component.invite.friend.data.a();
        r5.d("phone");
        r5.c(r4);
        this.f.add(r5);
        if (this.q == true) goto L18;
        this.q = true;
        goto L18
    L12:
        r4 = 0;
    L40:
        if (r0.isEmpty() == true) goto L42;
        return false;
    L42:
        if (r1.isEmpty() == false) goto L55;
        return true;
    L55:
        return false;
    }

    private void wc(boolean r7) {
        me.drakeet.multitype.f r0 = this.g;
        if (r0 == null) goto L5;
    L7:
        int r1 = 0;
        int r2 = -1;
        int r3 = -1;
    L9:
        if (r1 >= this.g.s().size()) goto L19;
        Object r4 = this.g.s().get(r1);
        if ((r4 instanceof com.yy.hiyo.channel.component.invite.friend.data.a) == false) goto L18;
        if (r3 != (-1)) goto L14;
        r3 = r1;
    L14:
        if (r7 == false) goto L18;
        if ("phone".equals(((com.yy.hiyo.channel.component.invite.friend.data.a) r4).b()) == false) goto L18;
        r2 = r1;
    L18:
        r1 = r1 + 1;
        goto L9
    L19:
        if (r7 == true) goto L22;
        r2 = r3;
    L22:
        if (r2 == (-1)) goto L30;
        this.g.s().remove(r2);
        this.g.notifyDataSetChanged();
        return;
    L30:
        return;
    L5:
        if (r0.s() != null) goto L7;
    }

    private boolean xc() {
        return true;
    }

    @Override // com.yy.hiyo.channel.component.invite.pvp.f.InterfaceC1319f
    public void T0(com.yy.appbase.invite.a r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.a == null) goto L12;
        PvpInviteBehavior r0 = this.i;
        if (r0 == null) goto L11;
        r0.d(r3, new a(this, r3));
        return;
    L11:
        return;
    }

    @Override // com.yy.hiyo.channel.component.invite.pvp.n.b
    public void a(int r2) {
        PvpInviteBehavior r0 = this.i;
        if (r0 == null) goto L6;
        r0.a(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.component.invite.base.a
    public View getPage() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r2) {
        String r3 = r2.getTag().toString();
        r3.hashCode();
        if (r3.equals("fb") == false) goto L5;
        this.j.lf();
        return;
    L5:
        if (r3.equals("phone") == false) goto L11;
        this.j.kf((Activity) this.a.getContext());
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.onDestroy();
    }

    @Override // com.yy.hiyo.channel.component.invite.base.a
    public void onHide() {
    }

    @Override // com.yy.hiyo.channel.component.invite.base.a
    public void onShow() {
        Ec(true);
        this.j.nf().j(this.a.G2(), this.s);
        this.j.mf().j(this.a.G2(), this.s);
    }

    @Override // com.yy.hiyo.channel.component.invite.pvp.n.b
    public void p() {
    }

    public void setFriendDataProvider(com.yy.hiyo.channel.component.invite.pvp.a r1) {
        this.h = r1;
    }

    public void setFriendInviteBehavior(PvpInviteBehavior r1) {
        this.i = r1;
    }

    @Override // com.yy.hiyo.channel.component.invite.pvp.f.InterfaceC1319f
    public void v0(com.yy.appbase.invite.a r1) {
    }
}
