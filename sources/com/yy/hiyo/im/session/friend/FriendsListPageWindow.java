package com.yy.hiyo.im.session.friend;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.lifecycle.u;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.logger.m;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.MsgView;
import com.yy.framework.core.ui.g0;
import com.yy.framework.core.v;
import com.yy.hiyo.im.session.cp.CpListPresenter;
import com.yy.hiyo.im.session.databinding.j0;
import com.yy.hiyo.im.session.friend.base.j;
import com.yy.hiyo.im.session.friend.base.k;
import com.yy.hiyo.im.session.friend.bean.TabId;
import com.yy.hiyo.im.session.friend.fans.FansPresenter;
import com.yy.hiyo.im.session.friend.follow.FollowPresenter;
import com.yy.hiyo.im.session.mychannel.MyChannelListPage;
import com.yy.hiyo.im.session.ui.component.EmptySessionComponent;
import com.yy.hiyo.im.session.ui.component.p;
import com.yy.hiyo.im.session.viewmodel.ChatSessionViewModel;
import com.yy.hiyo.im.session.viewmodel.FriendListViewModel;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.viewpager.YYViewPager;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class FriendsListPageWindow extends DefaultWindow {
    private static String w = "FriendsListPageWindow";
    private ViewGroup a;
    private com.yy.hiyo.im.base.f b;
    private com.yy.hiyo.im.session.interfaces.c c;
    private EmptySessionComponent d;
    private j0 f;
    private ChatSessionViewModel g;
    private FriendListViewModel h;
    private k i;
    private k j;
    private CpListPresenter k;
    private List<com.yy.hiyo.im.session.friend.bean.b> l;
    private com.yy.hiyo.im.session.friend.adapter.a m;
    private SlidingTabLayout n;
    private YYViewPager o;
    private long p;
    private boolean q;
    private int r;
    private SimpleTitleBar s;
    private View t;
    private YYPlaceHolderView u;
    private u<List<com.yy.hiyo.im.session.ui.adapter.d>> v;

    class a implements u<List<com.yy.hiyo.im.session.ui.adapter.d>> {
        final /* synthetic */ FriendsListPageWindow a;

        a(FriendsListPageWindow r1) {
            this.a = r1;
        }

        public void a(@Nullable List<com.yy.hiyo.im.session.ui.adapter.d> r2) {
            if (r2 != null) goto L4;
        L7:
            FriendsListPageWindow r3 = this.a;
            FriendsListPageWindow.Fc(r3, FriendsListPageWindow.Ec(r3));
            FriendsListPageWindow.Uc(this.a).removeAllViews();
            FriendsListPageWindow.Uc(this.a).addView(FriendsListPageWindow.Vc(this.a).getRoot());
            j0 r4 = FriendsListPageWindow.Yc(this.a);
            boolean r0 = true;
        L8:
            r4.M(r0);
            return;
        L4:
            if (r2.isEmpty() == true) goto L7;
            FriendsListPageWindow r5 = this.a;
            FriendsListPageWindow.bd(r5, FriendsListPageWindow.ad(r5));
            FriendsListPageWindow.Uc(this.a).removeAllViews();
            FriendsListPageWindow.Uc(this.a).addView(FriendsListPageWindow.cd(this.a).getRoot());
            r4 = FriendsListPageWindow.Yc(this.a);
            r0 = false;
            goto L8
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(@Nullable List<com.yy.hiyo.im.session.ui.adapter.d> r1) {
            a(r1);
        }
    }

    class b implements com.yy.weight.tablayout.c {
        final /* synthetic */ FriendsListPageWindow a;

        b(FriendsListPageWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.weight.tablayout.c
        public void a(int r6) {
            if (FriendsListPageWindow.dd(this.a).size() > r6) goto L6;
            m.d(FriendsListPageWindow.ed(), "IndexOutOfBoundsException", new Object[0]);
            return;
        L6:
            TabId r7 = ((com.yy.hiyo.im.session.friend.bean.b) FriendsListPageWindow.dd(this.a).get(r6)).a();
            if (FriendsListPageWindow.Ic(this.a) == true) goto L9;
        L11:
            boolean r0 = false;
        L13:
            if (r7 != TabId.FRIEND) goto L17;
            FriendsListPageWindow.Mc(this.a, r0);
            com.yy.yylite.commonbase.hiido.a r8 = com.yy.yylite.commonbase.hiido.a.o().d("20023781");
            String r1 = "add_book_pg_show";
        L15:
            i.O(r8.p("function_id", r1));
            return;
        L17:
            if (r7 != TabId.CHANNEL) goto L19;
            i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023781").p("function_id", "add_book_channel_tab_click"));
            r8 = com.yy.yylite.commonbase.hiido.a.o().d("20023781");
            r1 = "add_book_channel_pg_show";
            goto L15
        L19:
            TabId r2 = TabId.FANS;
            if (r7 != r2) goto L23;
            FriendsListPageWindow.Nc(this.a).c(r0);
            FriendsListPageWindow.Oc(this.a, r2, 0);
            return;
        L23:
            if (r7 != TabId.FOLLOW) goto L26;
        L24:
            FriendsListPageWindow.Sc(this.a).c(r0);
            return;
        L26:
            if (r7 == TabId.CP) goto L24;
            return;
        L9:
            if (r7.getId() != FriendsListPageWindow.Kc(this.a)) goto L11;
            r0 = true;
            FriendsListPageWindow.Jc(this.a, false);
            goto L13
        }
    }

    class c implements Runnable {
        final /* synthetic */ FriendsListPageWindow a;

        c(FriendsListPageWindow r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a.isAttachToWindow() == true) goto L5;
            return;
        L5:
            if (FriendsListPageWindow.Tc(this.a) == null) goto L9;
            FriendsListPageWindow.Tc(this.a).setVisibility(8);
            return;
        }
    }

    static {
    }

    public FriendsListPageWindow(Context r2, g0 r3, com.yy.hiyo.im.base.f r4, ChatSessionViewModel r5, FriendListViewModel r6, int r7) {
        super(r2, r3, "FriendsListPage");
        this.l = new ArrayList();
        this.q = true;
        this.r = TabId.FRIEND.getId();
        this.v = new a(this);
        this.b = r4;
        this.g = r5;
        this.h = r6;
        this.r = r7;
        j r8 = new com.yy.hiyo.im.session.friend.b(this);
        FansPresenter r9 = new FansPresenter();
        this.i = r9;
        r9.g(r8);
        FollowPresenter r10 = new FollowPresenter();
        this.j = r10;
        r10.g(r8);
        hd();
        setEnableSwipeGesture(true);
    }

    public static /* synthetic */ void Ac(FriendsListPageWindow r0, int r1) {
        r0.rd(r1);
    }

    public static /* synthetic */ void Bc(View r0) {
        pd(r0);
    }

    private void Bd() {
        if (r.f(this.l) == false) goto L5;
        return;
    L5:
        int r0 = ((com.yy.hiyo.relation.base.friend.a) ServiceManagerProxy.c().U(com.yy.hiyo.relation.base.friend.a.class)).Sz(com.yy.appbase.account.b.n()).b().getCp();
        if (r0 <= 0) goto L9;
        Fd(TabId.CP, r0);
        return;
    }

    public static /* synthetic */ void Cc(FriendsListPageWindow r0) {
        r0.yd();
    }

    private void Cd() {
        if (r.f(this.l) == true) goto L13;
        k r0 = this.i;
        if (r0 != null) goto L7;
        return;
    L7:
        if (r0.b(false) == true) goto L9;
        return;
    L9:
        if (this.i.f() <= 0) goto L16;
        Fd(TabId.FANS, this.i.f());
        return;
    L16:
        return;
    }

    private void Dd() {
        if (r.f(this.l) == false) goto L5;
        return;
    L5:
        int r0 = ((com.yy.hiyo.relation.base.friend.a) ServiceManagerProxy.c().U(com.yy.hiyo.relation.base.friend.a.class)).Sz(com.yy.appbase.account.b.n()).b().getFriend();
        if (r0 <= 0) goto L9;
        Fd(TabId.FRIEND, r0);
        return;
    }

    static /* synthetic */ ChatSessionViewModel Ec(FriendsListPageWindow r0) {
        return r0.g;
    }

    static /* synthetic */ void Fc(FriendsListPageWindow r0, ChatSessionViewModel r1) {
        r0.id(r1);
    }

    private void Fd(TabId r4, int r5) {
        int r0 = this.l.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L15;
        if (this.l.get(r1).a() == r4) goto L6;
        r1 = r1 + 1;
        goto L3
    L6:
        SlidingTabLayout r6 = this.n;
        if (r5 > 0) goto L9;
        r6.n(r1);
        return;
    L9:
        r6.z(r1, r5);
        xd(this.n.j(r1), r5);
        return;
    }

    static /* synthetic */ boolean Ic(FriendsListPageWindow r0) {
        return r0.q;
    }

    static /* synthetic */ boolean Jc(FriendsListPageWindow r0, boolean r1) {
        r0.q = r1;
        return r1;
    }

    static /* synthetic */ int Kc(FriendsListPageWindow r0) {
        return r0.r;
    }

    static /* synthetic */ void Mc(FriendsListPageWindow r0, boolean r1) {
        r0.wd(r1);
    }

    static /* synthetic */ k Nc(FriendsListPageWindow r0) {
        return r0.i;
    }

    static /* synthetic */ void Oc(FriendsListPageWindow r0, TabId r1, int r2) {
        r0.Fd(r1, r2);
    }

    static /* synthetic */ k Sc(FriendsListPageWindow r0) {
        return r0.j;
    }

    static /* synthetic */ View Tc(FriendsListPageWindow r0) {
        return r0.t;
    }

    static /* synthetic */ ViewGroup Uc(FriendsListPageWindow r0) {
        return r0.a;
    }

    static /* synthetic */ EmptySessionComponent Vc(FriendsListPageWindow r0) {
        return r0.d;
    }

    static /* synthetic */ j0 Yc(FriendsListPageWindow r0) {
        return r0.f;
    }

    static /* synthetic */ FriendListViewModel ad(FriendsListPageWindow r0) {
        return r0.h;
    }

    static /* synthetic */ void bd(FriendsListPageWindow r0, FriendListViewModel r1) {
        r0.kd(r1);
    }

    static /* synthetic */ com.yy.hiyo.im.session.interfaces.c cd(FriendsListPageWindow r0) {
        return r0.c;
    }

    static /* synthetic */ List dd(FriendsListPageWindow r0) {
        return r0.l;
    }

    static /* synthetic */ String ed() {
        return w;
    }

    private boolean gd(int r4) {
        if (r.f(this.l) == false) goto L5;
        return false;
    L5:
        Iterator<com.yy.hiyo.im.session.friend.bean.b> r0 = this.l.iterator();
    L7:
        if (r0.hasNext() == false) goto L12;
        if (r0.next().a().getId() != r4) goto L7;
        return true;
    L12:
        return false;
    }

    private void hd() {
        View r1 = LayoutInflater.from(getContext()).inflate(R.layout.layout_new_contact_b, getBarLayer(), true);
        j0 r2 = (j0) androidx.databinding.g.e(LayoutInflater.from(getContext()), R.layout.im_friend_list_page, null, false);
        this.f = r2;
        this.a = r2.B;
        MyChannelListPage r3 = new MyChannelListPage(getContext());
        this.n = (SlidingTabLayout) r1.findViewById(R.id.tab_layout);
        this.l.add(new com.yy.hiyo.im.session.friend.bean.b(this.a, x0.k(R.string.friends), TabId.FRIEND));
        if (this.j.b(true) == false) goto L6;
        this.l.add(new com.yy.hiyo.im.session.friend.bean.b(this.j.e(getContext(), true), x0.k(R.string.short_title_follow_list_title), TabId.FOLLOW));
    L6:
        if (this.i.b(true) == false) goto L8;
        this.l.add(new com.yy.hiyo.im.session.friend.bean.b(this.i.e(getContext(), false), x0.k(R.string.title_fans_tab), TabId.FANS));
    L8:
        this.l.add(new com.yy.hiyo.im.session.friend.bean.b(r3, x0.k(R.string.title_search_channel_group_chat), TabId.CHANNEL));
        if (ServiceManagerProxy.getService(com.yy.hiyo.cp.base.a.class) != null) goto L11;
    L13:
        this.o = (YYViewPager) r1.findViewById(R.id.viewpager);
        com.yy.hiyo.im.session.friend.adapter.a r0 = new com.yy.hiyo.im.session.friend.adapter.a();
        this.m = r0;
        r0.b(this.l);
        this.o.setAdapter(this.m);
        r3.getView();
        this.n.setViewPager(this.o);
        this.n.setOnTabPositionChangedListener(new b(this));
        SimpleTitleBar r4 = (SimpleTitleBar) r1.findViewById(R.id.stb_title);
        this.s = r4;
        r4.C3(R.drawable.icon_nav_back, new d(this));
        this.s.setLeftTitle(x0.k(R.string.title_contacts));
        this.s.D3(R.drawable.icon_new_add_friend, new e());
        Dd();
        Cd();
        Bd();
        zd(r1);
        ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.c().U(com.yy.hiyo.relation.base.a.class)).Eq(com.yy.appbase.account.b.n());
        return;
    L11:
        if (((com.yy.hiyo.cp.base.a) ServiceManagerProxy.getService(com.yy.hiyo.cp.base.a.class)).Iq().isOverAge() == false) goto L13;
        CpListPresenter r5 = new CpListPresenter(getContext());
        this.k = r5;
        this.l.add(new com.yy.hiyo.im.session.friend.bean.b(r5.f(), x0.k(R.string.title_cp_contact), TabId.CP));
        goto L13
    }

    private void id(ChatSessionViewModel r4) {
        if (this.d != null) goto L6;
        EmptySessionComponent r0 = new EmptySessionComponent(getContext(), this.a, r4);
        this.d = r0;
        r0.c(w0.d(80.0f)).d(true).e(w0.d(20.0f)).f(w0.d(14.0f)).g(x0.k(R.string.friends_tips1)).h(x0.k(R.string.friends_tips2)).a(0);
        return;
    }

    private void kd(FriendListViewModel r4) {
        if (this.c != null) goto L6;
        this.c = new p(getContext(), this.a, r4);
        return;
    }

    private /* synthetic */ void od(View r2) {
        com.yy.hiyo.im.base.f r0 = this.b;
        if (r0 == null) goto L6;
        r0.Cu(r2);
        return;
    }

    private static /* synthetic */ void pd(View r2) {
        v.r().b(com.yy.hiyo.relation.base.addfriend.a.b, 1);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60086380").p("function_id", "upper_right_corner_click"));
    }

    private /* synthetic */ void qd(int r1) {
        vd(r1);
    }

    private /* synthetic */ void rd(final int r6) {
        long r0 = System.currentTimeMillis() - this.p;
        this.p = System.currentTimeMillis();
        if (r0 > 0) goto L5;
    L7:
        vd(r6);
        return;
    L5:
        if (r0 >= 500) goto L7;
        com.yy.base.taskexecutor.u.X(new com.yy.hiyo.im.session.friend.c(this, r6), 500 - r0);
    }

    private /* synthetic */ void sd(View r2) {
        this.t.setVisibility(8);
    }

    public static /* synthetic */ void uc(FriendsListPageWindow r0, View r1) {
        r0.od(r1);
    }

    private void vd(int r6) {
        if (gd(r6) == false) goto L5;
        return;
    L5:
        int r0 = 2;
        if (r6 == 2) goto L8;
        if (r6 != 1) goto L15;
        this.l.add(1, new com.yy.hiyo.im.session.friend.bean.b(this.j.e(getContext(), false), x0.k(R.string.title_follow_tab), TabId.FOLLOW));
        this.m.b(this.l);
        this.o.setAdapter(this.m);
        this.n.setViewPager(this.o);
        return;
    L15:
        return;
    L8:
        if (this.j.b(false) == true) goto L10;
        r0 = 1;
    L10:
        this.l.add(r0, new com.yy.hiyo.im.session.friend.bean.b(this.i.e(getContext(), false), x0.k(R.string.title_fans_tab), TabId.FANS));
        this.m.b(this.l);
        this.o.setAdapter(this.m);
        this.n.setViewPager(this.o);
        Cd();
    }

    public static /* synthetic */ void wc(FriendsListPageWindow r0, int r1) {
        r0.qd(r1);
    }

    private void wd(boolean r3) {
        Fd(TabId.FRIEND, 0);
        if (r3 == false) goto L5;
        long r0 = 2000;
    L6:
        com.yy.base.taskexecutor.u.X(new g(this), r0);
        return;
    L5:
        r0 = 0;
        goto L6
    }

    public static /* synthetic */ void xc(FriendsListPageWindow r0, View r1) {
        r0.sd(r1);
    }

    private void xd(MsgView r5, int r6) {
        r5.setBackgroundColor(com.yy.base.utils.i.e("#FF4A6D"));
        ViewGroup.LayoutParams r0 = r5.getLayoutParams();
        FontUtils.d(r5, FontUtils.b(FontUtils.FontType.HagoNumber));
        r5.setText("" + r6);
        if (r6 != 0) goto L7;
        r0.width = w0.d(9.0f);
        r0.height = w0.d(9.0f);
        r5.setPadding(0, 0, 0, 0);
    L5:
        r5.requestLayout();
        return;
    L7:
        if (r6 >= 10) goto L9;
        r0.width = w0.d(12.0f);
        r0.height = w0.d(12.0f);
        r5.setPadding(0 - w0.d(0.5f), w0.d(0.5f) + 0, 0, 0);
        goto L5
    L9:
        r0.width = -2;
        r0.height = -2;
        int r7 = w0.d(2.0f);
        r5.setPadding(r7 - w0.d(0.5f), w0.d(0.5f), r7, 0);
        goto L5
    }

    private void yd() {
        com.yy.hiyo.relation.base.friend.b r1 = ((com.yy.hiyo.relation.base.friend.a) ServiceManagerProxy.c().U(com.yy.hiyo.relation.base.friend.a.class)).Sz(com.yy.appbase.account.b.n());
        r1.a();
        r1.b().setFriend(0);
        ((com.yy.hiyo.relation.base.friend.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.friend.a.class)).bL();
    }

    private void zd(View r5) {
        com.yy.hiyo.im.session.utils.c r0 = com.yy.hiyo.im.session.utils.c.a;
        if (r0.c() == false) goto L6;
        this.t = LayoutInflater.from(getContext()).inflate(R.layout.layout_add_friend_guide, null);
        YYPlaceHolderView r6 = (YYPlaceHolderView) r5.findViewById(R.id.guideHolderView);
        this.u = r6;
        r6.c(this.t);
        this.t.setOnClickListener(new f(this));
        com.yy.base.taskexecutor.u.X(new c(this), 3000);
        r0.b();
        return;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @Nullable
    public View getNeedOffsetView() {
        return this.s;
    }

    public int getSize() {
        return this.l.size();
    }

    public SlidingTabLayout getSlidingTabLayout() {
        return this.n;
    }

    public com.yy.hiyo.im.session.friend.adapter.a getTabAdapter() {
        return this.m;
    }

    public YYViewPager getViewPager() {
        return this.o;
    }

    public void i3() {
        this.h.sf().k(this.v);
        k r0 = this.i;
        if (r0 == null) goto L5;
        r0.G();
    L5:
        k r1 = this.j;
        if (r1 == null) goto L8;
        r1.G();
    L8:
        CpListPresenter r2 = this.k;
        if (r2 == null) goto L12;
        r2.g();
        return;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r
    public void onAttach() {
        super.onAttach();
        com.yy.hiyo.im.session.interfaces.c r0 = this.c;
        if (r0 == null) goto L5;
        r0.i3();
    L5:
        i3();
        this.i.h();
        this.j.h();
        CpListPresenter r1 = this.k;
        if (r1 == null) goto L9;
        r1.d();
        return;
    }

    @Override // com.yy.framework.core.ui.r
    public void onDetached() {
        super.onDetached();
        this.h.sf().o(this.v);
        com.yy.hiyo.im.session.interfaces.c r0 = this.c;
        if (r0 == null) goto L5;
        r0.i1();
    L5:
        this.i.a();
        this.j.a();
        CpListPresenter r1 = this.k;
        if (r1 == null) goto L9;
        r1.e();
        return;
    }
}
