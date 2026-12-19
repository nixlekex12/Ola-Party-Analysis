package com.yy.hiyo.im.session.ui.window.chattab;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.list.KvoListHelper;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.base.bean.create.ChannelCreatorControllerEnter;
import com.yy.hiyo.channel.module.recommend.base.n;
import com.yy.hiyo.im.session.base.data.BaseTab;
import com.yy.hiyo.im.session.base.data.ChatPageModuleData;
import com.yy.hiyo.im.session.ui.window.chattab.guide.GuideHelper;
import com.yy.hiyo.im.session.ui.window.chattab.tab.ChannelTab;
import com.yy.hiyo.im.session.ui.window.chattab.vh.TabItemVH;
import com.yy.hiyo.im.session.ui.window.chattab.view.DiscoveryTabView;
import com.yy.hiyo.im.session.ui.window.chattab.view.RoomTabView;
import com.yy.hiyo.im.session.ui.window.chattab.view.TabView;
import com.yy.hiyo.im.session.ui.window.o;
import com.yy.hiyo.mvp.base.x;
import com.yy.weight.image.NiceImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class ChatTabPage extends YYConstraintLayout implements com.yy.hiyo.im.session.base.interfaces.b, com.yy.appbase.common.event.c {

    @NotNull
    public static final b s = null;

    @NotNull
    private final kotlin.j d;
    private boolean f;

    @NotNull
    private final com.yy.base.event.kvo.helper.a g;

    @NotNull
    private final me.drakeet.multitype.f h;
    private boolean i;
    private boolean j;

    @NotNull
    private GuideHelper k;

    @NotNull
    private final x l;
    public TabView m;
    public DiscoveryTabView n;
    public YYRecyclerView o;
    public RoomTabView p;
    public YYFrameLayout q;
    public NiceImageView r;

    public static final class a implements com.yy.hiyo.im.session.ui.window.chattab.view.a.InterfaceC1973a {
        final /* synthetic */ ChatTabPage a;

        a(ChatTabPage r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.im.session.ui.window.chattab.view.a.InterfaceC1973a
        public void a(int r5, int r6) {
            boolean r1 = false;
            m.l("ChatTabPage", "onItemSwapped fromPos: " + r5 + ", toPos: " + r6, new Object[0]);
            if (r5 >= 0) goto L5;
        L7:
            boolean r2 = false;
        L8:
            if (r2 == false) goto L16;
            if (r6 >= 0) goto L11;
        L13:
            if (r1 == false) goto L17;
            ChatTabPage.y3(this.a).a().getTabList().b(r5, r6);
            ChatTabPage.y3(this.a).Ir();
            o.a.x();
            return;
        L17:
            return;
        L11:
            if (r6 >= ChatTabPage.y3(this.a).a().getTabList().size()) goto L13;
            r1 = true;
            goto L13
        L16:
            return;
        L5:
            if (r5 >= ChatTabPage.y3(this.a).a().getTabList().size()) goto L7;
            r2 = true;
            goto L8
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[KvoListHelper.KvoListChangeType.values().length];
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Insert.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L15:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Replace.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L23:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Remove.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L17:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Reload.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L19:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Move.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L8:
            a = r0;
        }
    }

    public static final class d implements com.yy.appbase.common.event.b {
        final /* synthetic */ ChatTabPage a;

        d(ChatTabPage r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.common.event.b
        public void ne(@NotNull com.yy.appbase.common.event.a r5, @Nullable Map<String, ? extends Object> r6) {
            Intrinsics.checkNotNullParameter(r5, "event");
            boolean r0 = false;
            if ((r5 instanceof com.yy.hiyo.im.session.ui.window.chattab.event.a) == false) goto L11;
            com.yy.hiyo.im.session.ui.window.chattab.event.a r7 = (com.yy.hiyo.im.session.ui.window.chattab.event.a) r5;
            BaseTab r8 = r7.a();
            if ((r8 instanceof ChannelTab) == true) goto L7;
        L9:
            ChatTabPage.y3(this.a).RI(r7.a());
            return;
        L7:
            if (ChatTabPage.w3(this.a) == false) goto L9;
            ChannelTab r9 = (ChannelTab) r8;
            r9.enterChannel(false, 4);
            o.a.g(r9.getChannelItem().cid);
            goto L9
        L11:
            if ((r5 instanceof com.yy.hiyo.im.session.ui.window.chattab.event.b) == false) goto L25;
            com.yy.hiyo.im.session.ui.window.chattab.event.b r10 = (com.yy.hiyo.im.session.ui.window.chattab.event.b) r5;
            ChatTabPage.y3(this.a).RI(r10.a());
            BaseTab r11 = r10.a();
            if ((r11 instanceof ChannelTab) == false) goto L15;
            ChannelTab r12 = (ChannelTab) r11;
        L16:
            if (r12 == null) goto L26;
            o r13 = o.a;
            int r1 = r12.getRedPoint().getRedCount();
            String r2 = r12.getChannelItem().cid;
            ChannelUser r14 = r12.getChannelItem().myRoleData;
            if (r14 != null) goto L20;
        L22:
            r13.f(r1, r2, r0);
            return;
        L20:
            if (r14.roleType != 15) goto L22;
            r0 = true;
            goto L22
        L26:
            return;
        L15:
            r12 = null;
            goto L16
        }
    }

    static {
        s = new b(null);
    }

    @JvmOverloads
    public ChatTabPage(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public ChatTabPage(@NotNull Context r4, @Nullable AttributeSet r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5, r6);
        this.d = kotlin.k.b(ChatTabPage$service$2.INSTANCE);
        this.g = new com.yy.base.event.kvo.helper.a(this);
        me.drakeet.multitype.f r7 = new me.drakeet.multitype.f(getService().a().getTabList());
        this.h = r7;
        x r8 = x.c.a(this);
        this.l = r8;
        View.inflate(r4, R.layout.layout_chat_tab_page, this);
        J3();
        r7.w(BaseTab.class, TabItemVH.f.a(this));
        getRvList().setAdapter(r7);
        getRvList().setLayoutManager(new LinearLayoutManager(r4, 1, false));
        com.yy.hiyo.im.session.ui.window.chattab.view.a r9 = new com.yy.hiyo.im.session.ui.window.chattab.view.a();
        new androidx.recyclerview.widget.l(r9).d(getRvList());
        r9.a(true);
        r9.b(new a(this));
        getChatTab().setData(getService().Lw());
        getChatTab().setOnSelectListener(new AnonymousClass2(this));
        c0 r10 = ServiceManagerProxy.d();
        if (r10 == null) goto L9;
        n r11 = (n) r10.U(n.class);
        if (r11 == null) goto L9;
        LiveData<com.yy.hiyo.channel.module.recommend.base.widget.a> r12 = r11.db();
        if (r12 == null) goto L9;
        r12.j(r8, new j(this));
    L9:
        getRoomTab().setData(getService().sg());
        getRoomTab().setOnSelectListener(new AnonymousClass4(this));
        this.k = new GuideHelper(this);
    }

    public /* synthetic */ ChatTabPage(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private final boolean B3() {
        return true;
    }

    private final void C3() {
        com.yy.hiyo.channel.base.bean.create.a r0 = new com.yy.hiyo.channel.base.bean.create.a.C1206a().h(com.yy.hiyo.channel.base.bean.create.a.b.x).f(27).c();
        Intrinsics.checkNotNullExpressionValue(r0, "params");
        ChannelCreatorControllerEnter.e(r0, false, 2, null);
    }

    private final void D3(BaseTab r3, boolean r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        Context r0 = getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "context");
        com.yy.hiyo.im.session.base.interfaces.g r5 = r3.getPageView(r0);
        if (r4 == false) goto L7;
        getTabPageContainer().removeView(r5.getView());
    L7:
        r5.Q5(r4);
    }

    static /* synthetic */ void H3(ChatTabPage r0, BaseTab r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = true;
    L5:
        r0.D3(r1, r2);
    }

    private static final void K3(ChatTabPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.C3();
    }

    private static final void O3(ChatTabPage r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.f = true;
        r2.getService().onDestroyView();
        r2.k.o();
        if (r2.getParent() != null) goto L5;
        return;
    L5:
        if ((r2.getParent() instanceof ViewGroup) == false) goto L16;
        ViewParent r0 = r2.getParent();     // Catch: Exception -> L8
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
        ((ViewGroup) r0).removeView(r2);     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L18;
        throw e;
    L18:
        return;
    }

    private final void Q3() {
        if (getService().a().getDataFetched() == true) goto L5;
        return;
    L5:
        if (this.i == false) goto L9;
        u.X(new k(this), 3000);
        return;
    }

    private static final void R3(ChatTabPage r6) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        o r0 = o.a;
        r0.k(r6.getService().Lw().getRedPoint().getRedCount());
        r0.n();
        boolean r2 = true;
        if (r6.getRoomTab().getVisibility() != 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L8;
        r0.v();
    L8:
        RecyclerView.m r3 = r6.getRvList().getLayoutManager();
        if ((r3 instanceof LinearLayoutManager) == false) goto L11;
        LinearLayoutManager r4 = (LinearLayoutManager) r3;
    L12:
        if (r4 == null) goto L36;
        int r5 = r4.findFirstVisibleItemPosition();
        int r7 = r4.findLastVisibleItemPosition();
        if (r5 >= 0) goto L16;
    L18:
        boolean r8 = false;
    L19:
        if (r8 == false) goto L38;
        if (r7 >= 0) goto L22;
    L24:
        r2 = false;
    L25:
        if (r2 == false) goto L39;
        if (r5 > r7) goto L40;
        if (r5 > r7) goto L41;
    L28:
        BaseTab r9 = r6.getService().a().getTabList().get(r5);
        if ((r9 instanceof ChannelTab) == false) goto L31;
        ChannelTab r10 = (ChannelTab) r9;
    L32:
        if (r10 == null) goto L34;
        o.a.i(r10.getChannelItem().cid, r10.getRedPoint().getRedCount());
    L34:
        if (r5 == r7) goto L42;
        r5 = r5 + 1;
        goto L28
    L42:
        return;
    L31:
        r10 = null;
        goto L32
    L41:
        return;
    L40:
        return;
    L39:
        return;
    L22:
        if (r7 >= r6.getService().a().getTabList().size()) goto L24;
    L38:
        return;
    L16:
        if (r5 >= r6.getService().a().getTabList().size()) goto L18;
        r8 = true;
        goto L19
    L36:
        return;
    L11:
        r4 = null;
        goto L12
    L5:
        r1 = false;
        goto L6
    }

    private final void S3(BaseTab r5, boolean r6) {
        if (r5 != null) goto L4;
        return;
    L4:
        Context r0 = getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "context");
        com.yy.hiyo.im.session.base.interfaces.g r7 = r5.getPageView(r0);
        if (r7.getView().getParent() != null) goto L7;
        getTabPageContainer().addView(r7.getView(), new FrameLayout.LayoutParams(-1, -1));
    L7:
        r7.y1(r6);
    }

    static /* synthetic */ void T3(ChatTabPage r0, BaseTab r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = true;
    L5:
        r0.S3(r1, r2);
    }

    private final com.yy.hiyo.im.session.base.service.a getService() {
        return (com.yy.hiyo.im.session.base.service.a) this.d.getValue();
    }

    public static /* synthetic */ void r3(ChatTabPage r0, View r1) {
        K3(r0, r1);
    }

    public static /* synthetic */ void s3(ChatTabPage r0, com.yy.hiyo.channel.module.recommend.base.widget.a r1) {
        v3(r0, r1);
    }

    public static /* synthetic */ void t3(ChatTabPage r0) {
        R3(r0);
    }

    public static /* synthetic */ void u3(ChatTabPage r0) {
        O3(r0);
    }

    private static final void v3(ChatTabPage r6, com.yy.hiyo.channel.module.recommend.base.widget.a r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        r6.j = true;
        r6.getDiscoverTab().setData(r6.getService().JM());
        r6.getDiscoverTab().setOnSelectListener(ChatTabPage$3$1.INSTANCE);
        List<com.yy.appbase.recommend.bean.c> r8 = r7.a();
        if (r8 != null) goto L5;
    L34:
        com.yy.weight.extensions.k.Y(r6.getDiscoverTab());
        r6.z3(1000);
        if (r6.i == false) goto L41;
        r6.getDiscoverTab().R3();
        return;
    L41:
        return;
    L5:
        if (r8.size() < 4) goto L7;
        boolean r1 = true;
    L8:
        if (r1 == true) goto L11;
        r8 = null;
    L11:
        if (r8 == null) goto L34;
        List r9 = r.N0(r8, 4);
        if (r9 == null) goto L34;
        ArrayList r2 = new ArrayList(r.w(r9, 10));
        Iterator r10 = r9.iterator();
    L16:
        if (r10.hasNext() == false) goto L33;
        com.yy.appbase.recommend.bean.c r3 = (com.yy.appbase.recommend.bean.c) r10.next();
        if (r3.getChannelAvatar().length() <= 0) goto L20;
        boolean r4 = true;
    L22:
        if (r4 == false) goto L26;
        StringBuilder r5 = new StringBuilder();
        String r11 = r3.getChannelAvatar();
    L24:
        r5.append(r11);
        r5.append(x1.s(75));
        String r12 = r5.toString();
    L32:
        r2.add(r12);
        goto L16
    L26:
        if (r3.getAnchorAvatar().length() <= 0) goto L28;
        boolean r13 = true;
    L29:
        if (r13 == false) goto L31;
        r5 = new StringBuilder();
        r11 = r3.getAnchorAvatar();
        goto L24
    L31:
        r12 = "";
        goto L32
    L28:
        r13 = false;
        goto L29
    L20:
        r4 = false;
        goto L22
    L33:
        r6.getDiscoverTab().setAvatars(r2);
        goto L34
    L7:
        r1 = false;
        goto L8
    }

    public static final /* synthetic */ boolean w3(ChatTabPage r0) {
        return r0.B3();
    }

    public static final /* synthetic */ com.yy.hiyo.im.session.base.service.a y3(ChatTabPage r0) {
        return r0.getService();
    }

    private final void z3(long r2) {
        this.k.h(r2);
    }

    public final void J3() {
        View r0 = findViewById(R.id.chat_tab);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.chat_tab)");
        setChatTab((TabView) r0);
        View r1 = findViewById(R.id.discover_tab);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.discover_tab)");
        setDiscoverTab((DiscoveryTabView) r1);
        View r2 = findViewById(R.id.rv_list);
        Intrinsics.checkNotNullExpressionValue(r2, "findViewById(R.id.rv_list)");
        setRvList((YYRecyclerView) r2);
        View r3 = findViewById(R.id.room_tab);
        Intrinsics.checkNotNullExpressionValue(r3, "findViewById(R.id.room_tab)");
        setRoomTab((RoomTabView) r3);
        View r4 = findViewById(R.id.tab_page_container);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.tab_page_container)");
        setTabPageContainer((YYFrameLayout) r4);
        View r5 = findViewById(R.id.create_channel_tab);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.create_channel_tab)");
        setCreateChannelTab((NiceImageView) r5);
        getCreateChannelTab().setOnClickListener(new l(this));
    }

    public final boolean L3() {
        return this.j;
    }

    public final boolean M3() {
        return this.i;
    }

    public void N3() {
        m.l("ChatTabPage", "onAttach", new Object[0]);
        this.g.d(getService().a());
    }

    public void P3() {
        this.g.a();
    }

    @NotNull
    public final TabView getChatTab() {
        TabView r0 = this.m;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("chatTab");
        return null;
    }

    @NotNull
    public final NiceImageView getCreateChannelTab() {
        NiceImageView r0 = this.r;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("createChannelTab");
        return null;
    }

    public final boolean getDestroyed$im_session_release() {
        return this.f;
    }

    @NotNull
    public final DiscoveryTabView getDiscoverTab() {
        DiscoveryTabView r0 = this.n;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("discoverTab");
        return null;
    }

    @Override // com.yy.appbase.common.event.c
    @NotNull
    public com.yy.appbase.common.event.b getEventHandler() {
        return new d(this);
    }

    @NotNull
    public final RoomTabView getRoomTab() {
        RoomTabView r0 = this.p;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("roomTab");
        return null;
    }

    @NotNull
    public final YYRecyclerView getRvList() {
        YYRecyclerView r0 = this.o;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("rvList");
        return null;
    }

    @NotNull
    public final YYFrameLayout getTabPageContainer() {
        YYFrameLayout r0 = this.q;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("tabPageContainer");
        return null;
    }

    @Override // com.yy.hiyo.im.session.base.interfaces.b
    @NotNull
    public View getView() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        N3();
    }

    @KvoMethodAnnotation(name = "kvo_data_fetched", sourceClass = ChatPageModuleData.class)
    public final void onDataFetched(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "kvoEvent");
        if (this.f == false) goto L5;
        return;
    L5:
        z3(3000);
        Q3();
    }

    @Override // com.yy.hiyo.im.session.base.interfaces.b
    public void onDestroy() {
        Runnable r0 = new i(this);
        if (d1.l("playtabrecycle", 1) != 1) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L8;
        com.yy.appbase.util.u.a.x("ChatTabPage", r0, this, true);
        return;
    L8:
        r0.run();
        return;
    L5:
        r1 = false;
        goto L6
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        P3();
    }

    @KvoMethodAnnotation(name = "kvo_friend_red_point", sourceClass = ChatPageModuleData.class)
    public final void onFriendRedPoint(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "kvoEvent");
        if (r4.i() == false) goto L5;
        return;
    L5:
        Object r5 = r4.n(-1);
        Intrinsics.checkNotNullExpressionValue(r5, "kvoEvent.caseNewValue(-1)");
        int r6 = ((Number) r5).intValue();
        BaseTab r0 = getService().Lw();
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        r0.getPageView(r1).H8(r6);
    }

    @Override // com.yy.hiyo.im.session.base.interfaces.b
    public void onHide() {
        m.l("ChatTabPage", "onHide", new Object[0]);
        this.i = false;
        D3(getService().a().getCurSelectedTab(), false);
        this.k.o();
        getDiscoverTab().S3();
    }

    @Override // com.yy.hiyo.im.session.base.interfaces.b
    public void onLogout() {
        m.l("ChatTabPage", "onLogout", new Object[0]);
        getService().V2();
    }

    @Override // com.yy.hiyo.im.session.base.interfaces.b
    public void onShow() {
        m.l("ChatTabPage", "onShow", new Object[0]);
        this.i = true;
        S3(getService().a().getCurSelectedTab(), false);
        getService().OH();
        getService().wM();
        z3(1000);
        Q3();
        if (this.j == false) goto L6;
        getDiscoverTab().R3();
        return;
    }

    @KvoMethodAnnotation(name = "kvo_cur_selected_tab", sourceClass = ChatPageModuleData.class)
    public final void onTabChange(@NotNull com.yy.base.event.kvo.b r5) {
        Intrinsics.checkNotNullParameter(r5, "kvoEvent");
        if (this.f == false) goto L6;
        return;
    L6:
        if (r5.i() == false) goto L8;
        return;
    L8:
        BaseTab r0 = (BaseTab) r5.o();
        H3(this, (BaseTab) r5.p(), false, 2, null);
        T3(this, r0, false, 2, null);
    }

    @KvoMethodAnnotation(name = "kvo_tab_list", sourceClass = ChatPageModuleData.class)
    public final void onTabListChange(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "kvoEvent");
        if (this.f == false) goto L5;
        return;
    L5:
        boolean r1 = true;
        if (((com.yy.base.event.kvo.list.a) r4.o()) == null) goto L23;
        KvoListHelper.a r0 = KvoListHelper.a(r4);
        KvoListHelper.KvoListChangeType r5 = KvoListHelper.b(r4);
        int r6 = c.a[r5.ordinal()];
        if (r6 != 1) goto L10;
        this.h.notifyItemRangeInserted(r0.a, r0.b);
        goto L23
    L10:
        if (r6 != 2) goto L12;
        this.h.notifyItemRangeChanged(r0.a, r0.b);
        goto L23
    L12:
        if (r6 != 3) goto L14;
        this.h.notifyItemRangeRemoved(r0.a, r0.b);
        goto L23
    L14:
        if (r6 != 4) goto L16;
        this.h.notifyDataSetChanged();
        goto L23
    L16:
        if (r6 != 5) goto L23;
        me.drakeet.multitype.f r7 = this.h;
        int r2 = r0.a;
        r7.notifyItemMoved(r2, r0.b + r2);
    L23:
        DiscoveryTabView r8 = getDiscoverTab();
        if (this.h.getItemCount() == 0) goto L27;
        r1 = false;
    L27:
        r8.O3(r1, this.i);
    }

    public final void setChatTab(@NotNull TabView r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.m = r2;
    }

    public final void setCreateChannelTab(@NotNull NiceImageView r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.r = r2;
    }

    public final void setDestroyed$im_session_release(boolean r1) {
        this.f = r1;
    }

    public final void setDiscoverTab(@NotNull DiscoveryTabView r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.n = r2;
    }

    public final void setRecommendGroupFetched$im_session_release(boolean r1) {
        this.j = r1;
    }

    public final void setRoomTab(@NotNull RoomTabView r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.p = r2;
    }

    public final void setRvList(@NotNull YYRecyclerView r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.o = r2;
    }

    public final void setShowing$im_session_release(boolean r1) {
        this.i = r1;
    }

    public final void setTabPageContainer(@NotNull YYFrameLayout r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.q = r2;
    }
}
