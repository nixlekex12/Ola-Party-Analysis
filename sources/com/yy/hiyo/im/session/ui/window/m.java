package com.yy.hiyo.im.session.ui.window;

import android.content.Context;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.databinding.ObservableField;
import androidx.lifecycle.t;
import androidx.lifecycle.u;
import com.live.party.R;
import com.yy.appbase.kvomodule.module.ImModule;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.status.LoadingStatusLayout;
import com.yy.appbase.widget.NetworkUnavailableLayout;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.r;
import com.yy.base.utils.r0;
import com.yy.base.utils.s1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.bean.DiscoveryChannelParams;
import com.yy.hiyo.channel.base.bean.create.ChannelCreatorControllerEnter;
import com.yy.hiyo.im.session.base.RedPoint;
import com.yy.hiyo.im.session.model.ChatSession;
import com.yy.hiyo.im.session.model.e0;
import com.yy.hiyo.im.session.recommend.ChannelGroupRecommendViewModel;
import com.yy.hiyo.im.session.ui.component.BindContactHeaderComponent;
import com.yy.hiyo.im.session.viewmodel.ActiveFriendsViewModel;
import com.yy.hiyo.im.session.viewmodel.ChatSessionViewModel;
import com.yy.weight.bubble.BubbleLinearLayout;
import com.yy.weight.bubble.BubbleStyle;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
public class m extends YYFrameLayout implements com.yy.hiyo.im.session.base.interfaces.b {
    private final Runnable A;
    private final ImModule.a B;
    private final u<ChatSessionViewModel.o> C;
    private final t<Boolean> D;
    private final androidx.databinding.j.a E;
    private View F;
    private final Set<View> G;
    private final ViewGroup a;
    private ViewGroup b;
    private View c;
    private YYLinearLayout d;
    private YYLinearLayout f;
    private YYLinearLayout g;
    private View h;
    private LoadingStatusLayout i;
    private View j;
    private com.yy.hiyo.im.session.interfaces.c k;
    private com.yy.hiyo.im.session.interfaces.c l;
    private com.yy.hiyo.im.session.ui.component.e m;
    private com.yy.hiyo.im.session.interfaces.c n;
    private BindContactHeaderComponent o;
    private final com.yy.hiyo.im.session.interfaces.h p;
    private final com.yy.hiyo.im.session.base.callback.a q;
    private final ChatSessionViewModel r;
    private final ChannelGroupRecommendViewModel s;
    private final ActiveFriendsViewModel t;
    private final com.yy.hiyo.im.session.interfaces.g u;
    private boolean v;
    private final Set<View> w;
    private final com.yy.base.event.kvo.helper.a x;
    private final ImModule y;
    private final Runnable z;

    class a implements Runnable {
        final /* synthetic */ m a;

        a(m r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.base.logger.m.l("ChatSessionPage", "mShowLoadingTask execute", new Object[0]);
            if (m.uc(this.a) != null) goto L5;
            return;
        L5:
            if (m.wc(this.a) == null) goto L9;
            m.wc(this.a).setVisibility(8);
            m.uc(this.a).setVisibility(0);
            return;
        }
    }

    class b implements Runnable {
        final /* synthetic */ m a;

        b(m r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.base.logger.m.l("ChatSessionPage", "mHideLoadingTask execute!", new Object[0]);
            com.yy.base.taskexecutor.u.Y(m.xc(this.a));
            m.Bc(this.a).m0(m.Ac(this.a));
            if (m.uc(this.a) != null) goto L5;
            return;
        L5:
            if (m.wc(this.a) == null) goto L9;
            m.wc(this.a).setVisibility(0);
            m.uc(this.a).setVisibility(8);
            return;
        }
    }

    class c implements u<ChatSessionViewModel.o> {
        final /* synthetic */ m a;

        c(m r1) {
            this.a = r1;
        }

        public void a(@Nullable ChatSessionViewModel.o r4) {
            com.yy.base.logger.m.l("vanda", "onChanged sessionDataState = " + r4, new Object[0]);
            m.Cc(this.a, r4);
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(@Nullable ChatSessionViewModel.o r1) {
            a(r1);
        }
    }

    class d extends androidx.databinding.j.a {
        final /* synthetic */ m a;

        d(m r1) {
            this.a = r1;
        }

        public static /* synthetic */ void e(d r0) {
            r0.f();
        }

        private /* synthetic */ void f() {
            m.Fc(this.a);
        }

        @Override // androidx.databinding.j.a
        public void a(androidx.databinding.j r3, int r4) {
            ObservableField<Boolean> r5 = m.Ec(this.a).s;
            if (r5 == null) goto L10;
            Boolean r6 = r5.get();
            if (r6 != null) goto L7;
            return;
        L7:
            if (r6.booleanValue() == false) goto L12;
            this.a.postDelayed(new n(this), 618);
            return;
        L12:
            return;
        }
    }

    class e implements com.yy.hiyo.im.session.ui.component.o.d {
        final /* synthetic */ m a;

        e(m r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.im.session.ui.component.o.d
        public void a() {
            if (m.Ic(this.a) == null) goto L6;
            m.Ic(this.a).setVisibility(0);
            return;
        }

        @Override // com.yy.hiyo.im.session.ui.component.o.d
        public void b() {
            if (m.Ic(this.a) == null) goto L6;
            m.Ic(this.a).setVisibility(4);
            return;
        }
    }

    class f implements Runnable {
        final /* synthetic */ m a;

        f(m r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.base.logger.m.l("ChatSessionPage", "onDestroy", new Object[0]);
            if ((this.a.getParent() instanceof ViewGroup) == false) goto L6;
            ((ViewGroup) this.a.getParent()).removeView(this.a);
            return;
        }
    }

    public m(Context r1, com.yy.hiyo.im.session.base.callback.a r2, ChatSessionViewModel r3, ChannelGroupRecommendViewModel r4, ActiveFriendsViewModel r5, com.yy.hiyo.im.session.interfaces.g r6, com.yy.hiyo.im.session.interfaces.h r7, ViewGroup r8) {
        super(r1);
        this.w = new HashSet();
        this.x = new com.yy.base.event.kvo.helper.a(this);
        this.y = (ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class);
        this.z = new a(this);
        this.A = new b(this);
        this.B = new com.yy.hiyo.im.session.ui.window.e(this);
        this.C = new c(this);
        this.D = new t();
        this.E = new d(this);
        this.G = new HashSet();
        this.a = r8;
        this.q = r2;
        this.r = r3;
        this.s = r4;
        this.t = r5;
        this.u = r6;
        this.p = r7;
        Nc();
    }

    static /* synthetic */ ImModule.a Ac(m r0) {
        return r0.B;
    }

    static /* synthetic */ ImModule Bc(m r0) {
        return r0.y;
    }

    static /* synthetic */ void Cc(m r0, ChatSessionViewModel.o r1) {
        r0.cd(r1);
    }

    static /* synthetic */ ChatSessionViewModel Ec(m r0) {
        return r0.r;
    }

    static /* synthetic */ void Fc(m r0) {
        r0.Mc();
    }

    static /* synthetic */ View Ic(m r0) {
        return r0.F;
    }

    private void Jc(View r2, int r3) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (this.f != null) goto L7;
        return;
    L7:
        if (r2.getParent() != null) goto L9;
        this.f.addView(r2, r3);
        this.G.add(r2);
    L9:
        r2.setVisibility(0);
    }

    private void Kc(View r2, int r3) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (this.f != null) goto L7;
        return;
    L7:
        if (r2.getParent() == null) goto L9;
        this.f.removeView(r2);
    L9:
        this.f.addView(r2, r3);
    }

    private void Mc() {
        ObservableField<Boolean> r0 = this.r.s;
        if (r0 == null) goto L11;
        Boolean r1 = r0.get();
        if (r1 == null) goto L11;
        if (r1.booleanValue() == true) goto L11;
        r0.addOnPropertyChangedCallback(this.E);
        return;
    L11:
        if (r0.a(getContext()) == false) goto L13;
        return;
    L13:
        int r2 = 0;
        List<ChatSession> r3 = this.r.Ff().f();
        if (r.f(r3) == false) goto L16;
        return;
    L16:
        Iterator<ChatSession> r4 = r3.iterator();
    L18:
        if (r4.hasNext() == false) goto L20;
        r2 = r2 + r4.next().E();
        goto L18
    L20:
        if (r2 != 0) goto L22;
        return;
    L22:
        long r5 = d1.n("tip_im_pop_disappear_time", -1);
        if (r5 != (-1)) goto L25;
    L27:
        ed();
        return;
    L25:
        if ((System.currentTimeMillis() - r5) >= s1.a.a(1)) goto L27;
    }

    private void Nc() {
        YYLinearLayout r0 = new YYLinearLayout(getContext());
        this.b = r0;
        View r1 = LayoutInflater.from(getContext()).inflate(R.layout.im_chat_session_top_bar, null);
        this.c = r1;
        this.F = r1.findViewById(R.id.title_divider);
        NetworkUnavailableLayout r2 = new NetworkUnavailableLayout(getContext());
        this.d = new YYLinearLayout(getContext());
        this.i = new LoadingStatusLayout(getContext());
        r0.setOrientation(1);
        r0.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        LinearLayout.LayoutParams r3 = new LinearLayout.LayoutParams(-1, x0.d(R.dimen.chatsession_title_bar));
        this.c.setLayoutParams(r3);
        r2.setLayoutParams(new LinearLayout.LayoutParams(-1, w0.d(50.0f)));
        LinearLayout.LayoutParams r4 = new LinearLayout.LayoutParams(-1, -1);
        this.d.setLayoutParams(r4);
        this.d.setOrientation(1);
        LinearLayout.LayoutParams r5 = new LinearLayout.LayoutParams(-1, -1);
        this.i.setLayoutParams(r5);
        this.c.setId(R.id.chat_tb_session);
        this.c.setVisibility(0);
        this.d.setId(R.id.chat_ll_content);
        this.i.setId(R.id.chat_status_layout);
        r0.setBackgroundColor(x0.b(R.color.white));
        r0.addView(this.c);
        r0.addView(r2);
        r0.addView(this.d);
        this.i.setVisibility(8);
        r0.addView(this.i);
        addView(r0);
        FontUtils.d((YYTextView) this.c.findViewById(R.id.red_point_count), FontUtils.b(FontUtils.FontType.HagoNumber));
        this.c.findViewById(R.id.iv_more).setOnClickListener(new com.yy.hiyo.im.session.ui.window.f(this));
        this.c.findViewById(R.id.iv_friend).setOnClickListener(new g());
        getChannelGroupRecommendComponent();
        this.m = new com.yy.hiyo.im.session.ui.component.e(r0.getContext(), this.t);
    }

    private void Oc() {
        d1.x("tip_im_pop_disappear_time", System.currentTimeMillis());
        this.j.setVisibility(8);
        this.w.remove(this.j);
    }

    private static /* synthetic */ void Sc(com.yy.weight.bubble.g r1, View r2) {
        r1.dismiss();
        Message r3 = Message.obtain();
        r3.what = com.yy.hiyo.channel.b.g;
        r3.obj = new DiscoveryChannelParams(DiscoveryChannelParams.From.IM_TOP_BAR);
        v.r().v(r3);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023781").p("function_id", "im_add_morechannel_click"));
    }

    private static /* synthetic */ void Tc(com.yy.weight.bubble.g r1, View r2) {
        r1.dismiss();
        ChannelCreatorControllerEnter.c(new com.yy.hiyo.channel.base.bean.create.a.C1206a().h(com.yy.hiyo.channel.base.bean.create.a.b.j).f(27).c());
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023781").p("function_id", "im_add_createchannel_click"));
    }

    private static /* synthetic */ void Uc(com.yy.weight.bubble.g r1, View r2) {
        r1.dismiss();
        v.r().b(com.yy.hiyo.relation.base.addfriend.a.b, 1);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023781").p("function_id", "im_add_addfriends_click"));
    }

    private /* synthetic */ void Vc(View r5) {
        if (com.yy.hiyo.login.base.utils.a.a(31) == false) goto L5;
        return;
    L5:
        BubbleLinearLayout r0 = (BubbleLinearLayout) LayoutInflater.from(getContext()).inflate(R.layout.im_channel_top_bar_more_popup_window, null, false);
        r0.setFillColor(-1);
        r0.setCornerRadius(w0.d(6.0f));
        r0.setArrowWidth(w0.d(10.0f));
        r0.setArrowHeight(w0.d(2.0f));
        final com.yy.weight.bubble.g r2 = new com.yy.weight.bubble.g(r0, r0);
        r2.l(false);
        r2.m(true);
        r2.o(R.style.AnimationAddPop);
        r2.r(r5, BubbleStyle.ArrowDirection.Up, w0.d(10.0f));
        r0.findViewById(R.id.im_top_bar_discover_channel).setOnClickListener(new j(r2));
        r0.findViewById(R.id.im_top_bar_create_channel).setOnClickListener(new k(r2));
        r0.findViewById(R.id.im_top_bar_add_friend).setOnClickListener(new l(r2));
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023781").p("function_id", "im_add_click"));
    }

    private static /* synthetic */ void Yc(View r2) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023781").p("function_id", "message_pg_add_book_click"));
        if (com.yy.hiyo.login.base.utils.a.a(32) == false) goto L5;
        return;
    L5:
        v.r().a(com.yy.hiyo.im.m.h);
    }

    private /* synthetic */ void ad(View r3) {
        r0.b(getContext());
        Oc();
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20025571").p("function_id", "notification_pr_dialog_click").p("location", String.valueOf(5)));
    }

    private /* synthetic */ void bd(View r3) {
        Oc();
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20025571").p("function_id", "notification_pr_dialog_close").p("location", String.valueOf(5)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void cd(@Nullable ChatSessionViewModel.o r6) {
        com.yy.base.logger.m.l("ChatSessionPage", "onDataChanged state:%s, friendSize:%d", new Object[]{r6});
        if (r6 != null) goto L5;
        return;
    L5:
        com.yy.base.logger.m.o();
        if (this.f != null) goto L8;
        YYLinearLayout r1 = new YYLinearLayout(this.b.getContext());
        this.f = r1;
        r1.setOrientation(1);
    L8:
        this.w.clear();
        if (1 != r6.b) goto L17;
        if (2 != r6.c) goto L13;
        BindContactHeaderComponent r7 = getBindContactHeaderComponent().a(1).b(x0.k(R.string.play_with_friends));
        int r2 = R.string.chat_tips3;
    L14:
        r7.c(x0.k(r2));
        Jc(getBindContactHeaderComponent().getRoot(), -1);
        Set<View> r8 = this.w;
        View r3 = getBindContactHeaderComponent().getRoot();
    L15:
        r8.add(r3);
        Mc();
        View r9 = getChannelGroupRecommendComponent().getRoot();
        Kc(this.m, -1);
        Kc(r9, -1);
        gd();
        ListView r10 = (ListView) ((com.yy.hiyo.im.session.ui.component.o) getChatSessionView()).q().getRefreshableView();
        r10.removeHeaderView(this.f);
        r10.addHeaderView(this.f);
        if (this.g != null) goto L35;
        YYLinearLayout r4 = new YYLinearLayout(this.b.getContext());
        this.g = r4;
        r4.setOrientation(1);
    L35:
        r10.removeFooterView(this.g);
        r10.addFooterView(this.g);
        if (getChatSessionView().getRoot().getParent() != null) goto L39;
        this.d.addView(getChatSessionView().getRoot());
        return;
    L39:
        return;
    L13:
        r7 = getBindContactHeaderComponent().a(0).b(x0.k(R.string.chat_contact_tips1));
        r2 = R.string.chat_contact_tips2;
        goto L14
    L17:
        if (1 != r6.c) goto L29;
        ObservableField<Boolean> r11 = this.r.s;
        if (r11 != null) goto L21;
    L25:
        boolean r12 = false;
    L26:
        if (r12 == true) goto L29;
        Jc(getBindContactView().getRoot(), 0);
        this.w.add(getBindContactView().getRoot());
        goto L29
    L21:
        if (r11.get() == null) goto L25;
        if (this.r.s.get().booleanValue() == false) goto L25;
        r12 = true;
    L29:
        if (this.h != null) goto L31;
        this.h = LayoutInflater.from(this.b.getContext()).inflate(R.layout.layout_chat_lv_divider, null);
    L31:
        Jc(this.h, -1);
        r8 = this.w;
        r3 = this.h;
        goto L15
    }

    private void dd() {
        List<ChatSession> r0 = this.r.Ff().f();
        com.yy.hiyo.im.session.interfaces.c r1 = this.n;
        int r2 = 0;
        if (r1 != null) goto L5;
    L7:
        int r3 = 0;
    L8:
        if (r0 == null) goto L18;
        r3 = r3 + r0.size();
        Iterator<ChatSession> r4 = r0.iterator();
        int r5 = 0;
    L11:
        if (r4.hasNext() == false) goto L19;
        ChatSession r6 = r4.next();
        if ((r6 instanceof e0) == false) goto L16;
        r2 = r2 + 1;
    L16:
        if (r6.Q() == false) goto L11;
        r5 = r5 + 1;
    L19:
        o.a.t(r3, r2, r5);
        return;
    L18:
        r5 = 0;
        goto L19
    L5:
        if (r1.getRoot().getVisibility() != 0) goto L7;
        r3 = 1;
        goto L8
    }

    private void ed() {
        if (this.j != null) goto L5;
        this.j = LayoutInflater.from(getContext()).inflate(R.layout.im_notification_permission_tip_layout, this.d, false);
    L5:
        TextView r0 = (TextView) this.j.findViewById(R.id.tv_desc);
        Object r2 = v.r().i(com.yy.hiyo.im.m.A);
        if ((r2 instanceof String) == false) goto L9;
        r0.setText((String) r2);
    L9:
        if (this.j.getParent() == null) goto L11;
        ((ViewGroup) this.j.getParent()).removeView(this.j);
    L11:
        Jc(this.j, 0);
        this.j.setVisibility(0);
        this.w.add(this.j);
        this.j.findViewById(R.id.iv_open).setOnClickListener(new h(this));
        this.j.findViewById(R.id.iv_close).setOnClickListener(new i(this));
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20025571").p("function_id", "notification_pr_dialog_show").p("location", String.valueOf(5)));
    }

    public static /* synthetic */ void gc(m r0, View r1) {
        r0.ad(r1);
    }

    private void gd() {
        Iterator<View> r0 = this.G.iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        View r1 = r0.next();
        if (r1 == null) goto L4;
        if (this.w.contains(r1) == true) goto L4;
        r1.setVisibility(8);
        goto L4
    }

    private BindContactHeaderComponent getBindContactHeaderComponent() {
        if (this.o != null) goto L6;
        this.o = new BindContactHeaderComponent(getContext(), this.b, this.r);
    L6:
        return this.o;
    }

    private com.yy.hiyo.im.session.interfaces.c getBindContactView() {
        if (this.k != null) goto L6;
        this.k = new com.yy.hiyo.im.session.ui.component.f(getContext(), this.b, this.r);
    L6:
        return this.k;
    }

    private com.yy.hiyo.im.session.interfaces.c getChannelGroupRecommendComponent() {
        if (this.n != null) goto L6;
        this.n = new com.yy.hiyo.im.session.ui.component.k(getContext(), this.s);
    L6:
        return this.n;
    }

    private com.yy.hiyo.im.session.interfaces.c getChatSessionView() {
        if (this.l != null) goto L6;
        com.yy.hiyo.im.session.ui.component.o r0 = new com.yy.hiyo.im.session.ui.component.o(getContext(), this.b, this.u, this.r.Ff(), this.p, this.y.M(1), 1, this.a);
        this.l = r0;
        r0.setPageCallback(this.D);
        ((com.yy.hiyo.im.session.ui.component.o) this.l).y(new e(this));
    L6:
        return this.l;
    }

    public static /* synthetic */ void hc(com.yy.weight.bubble.g r0, View r1) {
        Tc(r0, r1);
    }

    private void hd() {
        RedPoint r0 = ((com.yy.hiyo.im.session.base.b) ServiceManagerProxy.getService(com.yy.hiyo.im.session.base.b.class)).M().getFriendRedPoint();
        View r1 = this.c;
        if (r1 == null) goto L16;
        TextView r2 = (TextView) r1.findViewById(R.id.red_point_count);
        View r3 = this.c.findViewById(R.id.red_point);
        int r4 = r0.getRedCount();
        boolean r5 = r0.getShowRedPoint();
        if (r4 > 0) goto L7;
        r2.setVisibility(8);
        if (r5 == false) goto L14;
        r3.setVisibility(0);
        return;
    L14:
        r3.setVisibility(8);
        return;
    L7:
        if (r4 <= 99) goto L9;
        String r6 = "99+";
    L10:
        r2.setText(r6);
        r2.setVisibility(0);
        goto L14
    L9:
        r6 = String.valueOf(r4);
        goto L10
    }

    public static /* synthetic */ void jc(View r0) {
        Yc(r0);
    }

    public static /* synthetic */ void lc(com.yy.weight.bubble.g r0, View r1) {
        Uc(r0, r1);
    }

    public static /* synthetic */ void mc(m r0, View r1) {
        r0.bd(r1);
    }

    public static /* synthetic */ void pc(com.yy.weight.bubble.g r0, View r1) {
        Sc(r0, r1);
    }

    public static /* synthetic */ void qc(m r0, View r1) {
        r0.Vc(r1);
    }

    static /* synthetic */ LoadingStatusLayout uc(m r0) {
        return r0.i;
    }

    static /* synthetic */ YYLinearLayout wc(m r0) {
        return r0.d;
    }

    static /* synthetic */ Runnable xc(m r0) {
        return r0.A;
    }

    @Override // com.yy.hiyo.im.session.base.interfaces.b
    public View getView() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void hideLoading() {
        com.yy.base.logger.m.l("ChatSessionPage", "hideLoading", new Object[0]);
        com.yy.base.taskexecutor.u.W(this.A);
    }

    public void onAttach() {
        com.yy.hiyo.im.session.base.callback.a r0 = this.q;
        if (r0 == null) goto L5;
        r0.N();
    L5:
        ChatSessionViewModel r1 = this.r;
        if (r1 == null) goto L8;
        r1.Jf().k(this.C);
    L8:
        com.yy.hiyo.im.session.interfaces.c r2 = this.l;
        if (r2 == null) goto L11;
        r2.i3();
    L11:
        com.yy.hiyo.im.session.interfaces.c r3 = this.n;
        if (r3 == null) goto L14;
        r3.i3();
    L14:
        this.x.d(((com.yy.hiyo.im.session.base.b) ServiceManagerProxy.getService(com.yy.hiyo.im.session.base.b.class)).M().getFriendRedPoint());
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        onAttach();
    }

    @Override // com.yy.hiyo.im.session.base.interfaces.b
    public void onDestroy() {
        f r0 = new f(this);
        if (d1.l("playtabrecycle", 1) != 1) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L8;
        com.yy.appbase.util.u.a.x("ChatSessionPage", r0, this, true);
        return;
    L8:
        r0.run();
        return;
    L5:
        r1 = false;
        goto L6
    }

    public void onDetached() {
        com.yy.base.logger.m.l("ChatSessionPage", "onDetached", new Object[0]);
        com.yy.hiyo.im.session.base.callback.a r0 = this.q;
        if (r0 == null) goto L5;
        r0.onDetached();
    L5:
        ChatSessionViewModel r1 = this.r;
        if (r1 == null) goto L8;
        r1.s.removeOnPropertyChangedCallback(this.E);
        this.r.Jf().o(this.C);
    L8:
        com.yy.hiyo.im.session.interfaces.c r2 = this.l;
        if (r2 == null) goto L11;
        r2.i1();
    L11:
        com.yy.hiyo.im.session.interfaces.c r3 = this.n;
        if (r3 == null) goto L14;
        r3.i1();
    L14:
        this.x.a();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        onDetached();
    }

    @KvoMethodAnnotation(name = "kvo_red_point_count", sourceClass = RedPoint.class)
    public void onFriendRedPointCount(com.yy.base.event.kvo.b r1) {
        hd();
    }

    @KvoMethodAnnotation(name = "kvo_show_red_point", sourceClass = RedPoint.class)
    public void onFriendShowRedPoint(com.yy.base.event.kvo.b r1) {
        hd();
    }

    @Override // com.yy.hiyo.im.session.base.interfaces.b
    public void onHide() {
        this.y.b();
        this.D.q(Boolean.FALSE);
        com.yy.hiyo.im.session.interfaces.c r0 = this.n;
        if (r0 == null) goto L5;
        ((com.yy.hiyo.im.session.ui.component.k) r0).wc();
    L5:
        this.m.onPageHide();
    }

    @Override // com.yy.hiyo.im.session.base.interfaces.b
    public void onLogout() {
        this.v = false;
    }

    @Override // com.yy.hiyo.im.session.base.interfaces.b
    public void onShow() {
        this.D.q(Boolean.TRUE);
        showLoading();
        com.yy.hiyo.im.session.interfaces.c r0 = this.n;
        if (r0 == null) goto L5;
        ((com.yy.hiyo.im.session.ui.component.k) r0).xc();
    L5:
        this.m.onPageShow();
        this.y.a();
        o.a.p();
        dd();
    }

    public void showLoading() {
        if (this.v == false) goto L5;
        return;
    L5:
        if (this.y.K() == true) goto L9;
        com.yy.base.logger.m.l("ChatSessionPage", "showLoading", new Object[0]);
        this.v = true;
        this.z.run();
        this.y.H(this.B);
        com.yy.base.taskexecutor.u.X(this.A, 2000);
        return;
    }
}
