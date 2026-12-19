package com.yy.hiyo.channel.component.invite.friendV2.friend;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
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
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.s;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.component.invite.InvitePanelFrom;
import com.yy.hiyo.channel.component.invite.friend.FriendListPageContext;
import com.yy.hiyo.channel.component.invite.friend.data.j;
import com.yy.hiyo.channel.component.invite.friend.data.k;
import com.yy.hiyo.channel.component.invite.friend.viewholder.BindFriendsViewHolder;
import com.yy.hiyo.channel.component.invite.friend.viewholder.e;
import com.yy.hiyo.channel.component.invite.friend.viewholder.g;
import com.yy.hiyo.channel.component.invite.friend.viewholder.l;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.relation.base.RelationNumInfo;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import me.drakeet.multitype.f;
import net.ihago.room.srv.follow.ECode;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class d extends YYFrameLayout implements com.yy.hiyo.channel.component.invite.friendV2.c, com.yy.hiyo.channel.component.invite.friend.viewholder.b.f, l.b, g.a, View.OnClickListener {
    private h a;
    private CommonStatusLayout b;
    private RecyclerView c;
    private SmartRefreshLayout d;
    private List<Object> f;
    private f g;
    private com.yy.hiyo.channel.component.invite.friend.b h;
    private j i;
    private com.yy.hiyo.channel.component.invite.friend.behavior.g j;
    private com.yy.hiyo.channel.base.service.j k;
    private com.yy.hiyo.channel.component.invite.friend.data.b l;
    private RelationNumInfo m;
    private d5 n;
    private InvitePanelFrom o;
    private int p;
    private boolean q;
    private boolean r;
    private boolean s;
    private boolean t;
    private boolean u;
    private u<Integer> v;

    class a implements com.yy.hiyo.channel.component.invite.callback.b {
        final /* synthetic */ com.yy.appbase.invite.a a;
        final /* synthetic */ d b;

        a(d r1, com.yy.appbase.invite.a r2) {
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
            int r2 = d.lc(this.b).indexOf(this.a);
            if (r2 < 0) goto L14;
            if (r2 >= d.lc(this.b).size()) goto L14;
            if (d.mc(this.b) == null) goto L14;
            s.e(d.pc(this.b), d.mc(this.b), r2);
        L14:
            if (d.qc(this.b) == null) goto L17;
            d.qc(this.b).X(this.a.a.i());
            return;
        L17:
            return;
        L5:
            r1 = 4;
            goto L6
        }
    }

    class b implements com.yy.hiyo.channel.component.invite.callback.a {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ com.yy.hiyo.channel.component.invite.friend.data.l c;
        final /* synthetic */ d d;

        b(d r1, String r2, String r3, com.yy.hiyo.channel.component.invite.friend.data.l r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.yy.hiyo.channel.component.invite.callback.a
        public void onError(int r3) {
            if (r3 != ECode.ErrNotifyExceedOneDayLimit.getValue()) goto L7;
            Context r4 = d.uc(this.d).getContext();
            int r0 = R.string.short_tips_notify_limit_one_day;
        L5:
            ToastUtils.l(r4, r0);
        L9:
            i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "one_invite_but_click_result_back").p("result_type", "2").p("room_model", com.yy.hiyo.channel.cbase.channelhiido.f.a.k()));
            return;
        L7:
            if (r3 != ECode.ErrNotifyTooBusy.getValue()) goto L9;
            r4 = d.uc(this.d).getContext();
            r0 = R.string.short_tips_notify_limit_too_busy;
            goto L5
        }

        @Override // com.yy.hiyo.channel.component.invite.callback.a
        public void onSuccess(@NotNull String r2, @NotNull String r3) {
            if (p1.k(r2, this.a) == true) goto L5;
        L15:
            i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "one_invite_but_click_result_back").p("result_type", "1").p("room_model", com.yy.hiyo.channel.cbase.channelhiido.f.a.k()));
            return;
        L5:
            if (p1.k(r3, this.b) == false) goto L15;
            ToastUtils.l(d.uc(this.d).getContext(), R.string.short_tips_notify_success);
            this.c.b(4);
            if (d.lc(this.d) == null) goto L15;
            if (d.pc(this.d) == null) goto L15;
            int r4 = d.lc(this.d).indexOf(this.c);
            if (r4 < 0) goto L15;
            if (r4 >= d.lc(this.d).size()) goto L15;
            s.e(d.pc(this.d), d.mc(this.d), r4);
            goto L15
        }
    }

    public d(@NotNull Context r1, com.yy.hiyo.channel.base.service.j r2, com.yy.hiyo.channel.component.invite.friend.behavior.g r3, com.yy.hiyo.channel.component.invite.friend.b r4, j r5, InvitePanelFrom r6) {
        super(r1);
        this.f = new ArrayList();
        this.p = 0;
        this.q = false;
        this.r = false;
        this.s = false;
        this.t = false;
        this.u = false;
        this.v = new com.yy.hiyo.channel.component.invite.friendV2.friend.b(this);
        this.a = new FriendListPageContext(this);
        this.k = r2;
        wc();
        f r7 = new f(this.f);
        this.g = r7;
        this.c.setAdapter(r7);
        Ic();
        com.yy.hiyo.channel.component.invite.friend.data.b r8 = (com.yy.hiyo.channel.component.invite.friend.data.b) this.a.getViewModel(com.yy.hiyo.channel.component.invite.friend.data.b.class);
        this.l = r8;
        r8.rf((Activity) getContext());
        this.l.gf();
        this.l.ef();
        this.j = r3;
        this.h = r4;
        this.i = r5;
        this.o = r6;
    }

    private void Ac(boolean r7) {
        f r0 = this.g;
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

    private /* synthetic */ void Bc(List r3) {
        this.b.hideLoading();
        this.f.clear();
        boolean r0 = xc(r3);
        if (r.f(r3) == true) goto L5;
        if (r0 == false) goto L15;
        this.f.addAll(r3);
    L15:
        this.f.add(new k());
        this.g.notifyDataSetChanged();
        return;
    L5:
        if (this.k.R2().yf().mode == 1) goto L7;
    L12:
        this.b.showNoData();
        goto L15
    L7:
        if (this.q == false) goto L12;
        if (this.l.pf() == true) goto L15;
        if (this.l.qf() == true) goto L15;
        goto L12
    }

    private /* synthetic */ void Cc(Integer r10) {
        m.l("cpt", "onChanged: 监听回调 " + r10, new Object[0]);
        int r11 = r10.intValue();
        if (r11 == 0) goto L14;
        if (r11 != 1) goto L6;
        Ac(true);
        if (this.u == true) goto L20;
        this.u = true;
        com.yy.yylite.commonbase.hiido.a r12 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "enable_succ").p("room_id", this.k.e()).p("user_role", String.valueOf(RoomTrack.INSTANCE.getUserRole(this.k.e())));
        String r1 = "2";
    L17:
        i.O(r12.p("enable_type", r1).p("gid", this.k.W2().B6().getGameId()));
        return;
    L20:
        return;
    L6:
        if (r11 != 2) goto L8;
    L10:
        Fc(false);
        return;
    L8:
        if (r11 == 4) goto L10;
        return;
    L14:
        Ac(false);
        if (this.s == true) goto L21;
        this.s = true;
        r12 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "enable_succ").p("room_id", this.k.e()).p("user_role", String.valueOf(RoomTrack.INSTANCE.getUserRole(this.k.e())));
        r1 = "1";
        goto L17
    }

    private /* synthetic */ Unit Ec() {
        this.j.a(18);
        this.h.W(18);
        return Unit.a;
    }

    private void Fc(boolean r7) {
        if (this.i != null) goto L5;
        return;
    L5:
        if (r7 == false) goto L7;
        this.b.showLoading();
    L7:
        boolean r1 = true;
        if (this.k.R2().yf().mode != 1) goto L17;
        ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.c().U(com.yy.hiyo.relation.base.a.class)).lC(com.yy.appbase.account.b.n(), null, null);
        this.m = ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.c().U(com.yy.hiyo.relation.base.a.class)).Eq(com.yy.appbase.account.b.n());
        d5 r8 = (d5) UnifyConfig.INSTANCE.fetchConfigData(BssCode.GROUP_INVITE_ENTRANCE_CONFIG, null);
        this.n = r8;
        if (r8 == null) goto L13;
        this.p = r8.a();
    L13:
        if (this.m.getFollowNum() < this.p) goto L16;
        r1 = false;
    L16:
        this.q = r1;
    L17:
        this.i.d(this.k.R2().yf().mode, new com.yy.hiyo.channel.component.invite.friendV2.friend.a(this));
    }

    private void Ic() {
        this.g.w(com.yy.hiyo.channel.base.bean.invite.c.class, l.y(this, this.k));
        this.g.w(com.yy.hiyo.channel.component.invite.friend.data.m.class, com.yy.hiyo.channel.component.invite.friend.viewholder.c.c.a());
        this.g.w(com.yy.hiyo.channel.component.invite.friend.data.a.class, BindFriendsViewHolder.c.a(this));
        this.g.w(com.yy.appbase.invite.a.class, com.yy.hiyo.channel.component.invite.friend.viewholder.b.v(this, this.k));
        this.g.w(com.yy.hiyo.channel.component.invite.friend.data.l.class, new g(this));
        this.g.w(k.class, e.s(new c(this)));
    }

    public static /* synthetic */ Unit gc(d r0) {
        return r0.Ec();
    }

    public static /* synthetic */ void hc(d r0, List r1) {
        r0.Bc(r1);
    }

    public static /* synthetic */ void jc(d r0, Integer r1) {
        r0.Cc(r1);
    }

    static /* synthetic */ List lc(d r0) {
        return r0.f;
    }

    static /* synthetic */ RecyclerView mc(d r0) {
        return r0.c;
    }

    static /* synthetic */ f pc(d r0) {
        return r0.g;
    }

    static /* synthetic */ com.yy.hiyo.channel.component.invite.friend.b qc(d r0) {
        return r0.h;
    }

    static /* synthetic */ h uc(d r0) {
        return r0.a;
    }

    private void wc() {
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

    private boolean xc(List<com.yy.appbase.invite.a> r15) {
        ArrayList r0 = new ArrayList();
        ArrayList r1 = new ArrayList();
        if (this.k.R2().yf().mode != 1) goto L40;
        if (this.q == true) goto L7;
    L18:
        if (r15 == null) goto L34;
        if (r15.isEmpty() == true) goto L34;
        Iterator<com.yy.appbase.invite.a> r16 = r15.iterator();
    L23:
        if (r16.hasNext() == false) goto L34;
        com.yy.appbase.invite.a r2 = r16.next();
        if (r2.a.j() == 1) goto L26;
        if (r2.a.h() != 1) goto L32;
        if (this.l.pf() == true) goto L23;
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
        if (this.l.qf() == false) goto L12;
        com.yy.hiyo.channel.component.invite.friend.data.a r3 = new com.yy.hiyo.channel.component.invite.friend.data.a();
        r3.c(0);
        this.f.add(r3);
        if (this.r == true) goto L11;
        this.r = true;
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "enable_show").p("room_id", this.k.e()).p("user_role", String.valueOf(RoomTrack.INSTANCE.getUserRole(this.k.e()))).p("enable_type", "1").p("gid", this.k.W2().B6().getGameId()));
    L11:
        int r4 = 1;
    L14:
        if (this.l.pf() == false) goto L18;
        com.yy.hiyo.channel.component.invite.friend.data.a r12 = new com.yy.hiyo.channel.component.invite.friend.data.a();
        r12.d("phone");
        r12.c(r4);
        this.f.add(r12);
        if (this.t == true) goto L18;
        this.t = true;
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "enable_show").p("room_id", this.k.e()).p("user_role", String.valueOf(RoomTrack.INSTANCE.getUserRole(this.k.e()))).p("enable_type", "2").p("gid", this.k.W2().B6().getGameId()));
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

    @Override // com.yy.hiyo.channel.component.invite.friendV2.c
    public void N() {
        if (this.f.isEmpty() == false) goto L5;
        Fc(true);
    L5:
        this.l.nf().j(this.a.G2(), this.v);
        this.l.mf().j(this.a.G2(), this.v);
        com.yy.hiyo.channel.base.service.j r0 = this.k;
        if (r0 != null) goto L9;
        return;
    L9:
        if (r0.t3().S1() == false) goto L11;
    L12:
        RoomTrack.INSTANCE.onVoiceRoomOwnerInviteListShow(this.k.e(), com.yy.hiyo.channel.cbase.channelhiido.f.a.k(), this.o.getStatisticCode());
        return;
    L11:
        if (this.k.t3().N() == true) goto L12;
    }

    @Override // com.yy.hiyo.channel.component.invite.friend.viewholder.b.f
    public void T0(com.yy.appbase.invite.a r11) {
        if (r11 != null) goto L4;
        return;
    L4:
        if (r11.a != null) goto L7;
        return;
    L7:
        if (r11.b != 3) goto L11;
        com.yy.hiyo.channel.base.service.j r0 = this.k;
        if (r0 == null) goto L11;
        RoomTrack.INSTANCE.reportInviteOfflineClick(r0.e(), r11.a.i());
    L11:
        com.yy.hiyo.channel.base.service.j r1 = this.k;
        if (r1 != null) goto L14;
    L40:
        com.yy.hiyo.channel.component.invite.friend.behavior.g r2 = this.j;
        if (r2 == null) goto L45;
        r2.d(r11, new a(this, r11));
        return;
    L45:
        return;
    L14:
        if (r11.a == null) goto L40;
        String r3 = "2";
        String r4 = "1";
        if (r1.T2().Fa(com.yy.appbase.account.b.n()) == true) goto L18;
        String r6 = "3";
    L23:
        RoomTrack r5 = RoomTrack.INSTANCE;
        r5.onInviteFriendClick(this.k.e(), r6, r11.a.i() + "", "8", this.o.getStatisticCode());
        if (this.k.R2() != null) goto L26;
    L28:
        com.yy.yylite.commonbase.hiido.a r7 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "share_btn_click").p("share_channel", "8");
        if (this.k.t3().N() == false) goto L32;
        r3 = "1";
    L35:
        com.yy.yylite.commonbase.hiido.a r8 = r7.p("user_type", r3).p("roomid", this.k.e()).p("gid", this.k.R2().yf().getId());
        if (r11.a.m() == true) goto L39;
        r4 = "0";
    L39:
        i.O(r8.p("is_online", r4).p("other_uid", String.valueOf(r11.a.i())));
        goto L40
    L32:
        if (this.k.T2().W8() == true) goto L35;
        r3 = "3";
        goto L35
    L26:
        if (this.k.R2().yf() == null) goto L28;
        r5.onLatentInviteFriendClick(this.k.R2().yf().getPluginId(), r11);
        goto L28
    L18:
        if (this.k.t3().S1() == false) goto L20;
        String r9 = "1";
    L21:
        r6 = r9;
        goto L23
    L20:
        r9 = "2";
        goto L21
    }

    @Override // com.yy.hiyo.channel.component.invite.friend.viewholder.l.b
    public void a(int r2) {
        com.yy.hiyo.channel.component.invite.friend.behavior.g r0 = this.j;
        if (r0 == null) goto L5;
        r0.a(r2);
    L5:
        com.yy.hiyo.channel.component.invite.friend.b r1 = this.h;
        if (r1 == null) goto L9;
        r1.W(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.component.invite.friend.viewholder.g.a
    public void fa(com.yy.hiyo.channel.component.invite.friend.data.l r5) {
        if (r5.a() != 3) goto L6;
        String r0 = this.k.e();
        String r1 = this.k.R2().yf().getPluginId();
        this.j.i(r0, r1, new b(this, r0, r1, r5));
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "one_invite_but_click").p("gid", r1).p("room_id", r0).p("room_model", com.yy.hiyo.channel.cbase.channelhiido.f.a.k()));
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.channel.component.invite.friendV2.c
    @NonNull
    public CharSequence name() {
        return x0.k(R.string.title_share_to_friends);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r9) {
        String r10 = r9.getTag().toString();
        r10.hashCode();
        if (r10.equals("fb") == false) goto L5;
        this.l.lf();
        com.yy.yylite.commonbase.hiido.a r11 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "enable_click").p("room_id", this.k.e()).p("user_role", String.valueOf(RoomTrack.INSTANCE.getUserRole(this.k.e())));
        String r0 = "1";
    L9:
        i.O(r11.p("enable_type", r0).p("gid", this.k.W2().B6().getGameId()));
        return;
    L5:
        if (r10.equals("phone") == false) goto L11;
        this.l.kf((Activity) this.a.getContext());
        r11 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "enable_click").p("room_id", this.k.e()).p("user_role", String.valueOf(RoomTrack.INSTANCE.getUserRole(this.k.e())));
        r0 = "2";
        goto L9
    }

    @Override // com.yy.hiyo.channel.component.invite.friendV2.c
    public void onDetached() {
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.onDestroy();
    }

    @Override // com.yy.hiyo.channel.component.invite.friend.viewholder.l.b
    public void p() {
        com.yy.hiyo.channel.component.invite.friend.b r0 = this.h;
        if (r0 == null) goto L6;
        r0.V();
        return;
    }

    public void setFriendDataProvider(j r1) {
        this.i = r1;
    }

    public void setFriendInviteBehavior(com.yy.hiyo.channel.component.invite.friend.behavior.g r1) {
        this.j = r1;
    }

    public void setListCallback(com.yy.hiyo.channel.component.invite.friend.b r1) {
        this.h = r1;
    }

    @Override // com.yy.hiyo.channel.component.invite.friendV2.c
    @NonNull
    public View t0() {
        return this;
    }

    @Override // com.yy.hiyo.channel.component.invite.friend.viewholder.b.f
    public void v0(com.yy.appbase.invite.a r4) {
        if (r4 == null) goto L10;
        com.yy.appbase.kvo.a r5 = r4.a;
        if (r5 == null) goto L12;
        com.yy.hiyo.channel.component.invite.friend.b r0 = this.h;
        if (r0 == null) goto L11;
        r0.U(r5.i());
        return;
    L11:
        return;
    L12:
        return;
    }
}
