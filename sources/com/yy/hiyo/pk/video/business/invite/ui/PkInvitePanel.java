package com.yy.hiyo.pk.video.business.invite.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.dialog.CommonPickerListView;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.dd;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.base.alphaplayer.CommonEffectsPlayer;
import com.yy.hiyo.pk.databinding.m;
import com.yy.hiyo.pk.video.business.VideoPkMvpContext;
import com.yy.hiyo.pk.video.business.invite.IInviteCallback;
import com.yy.hiyo.pk.video.business.invite.ui.view.PkLevelExtView;
import com.yy.hiyo.pk.video.business.invite.vh.PkInviteListUserItem;
import com.yy.hiyo.pk.video.business.invite.vh.PkLevelInfoItem;
import com.yy.hiyo.pk.video.business.search.PkSearchPresenter;
import com.yy.hiyo.pk.video.data.entity.PkUserData;
import com.yy.hiyo.pk.video.data.entity.p;
import com.yy.hiyo.pk.video.report.PkReportTrack;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.e0;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class PkInvitePanel extends l implements a {

    @NotNull
    private final com.yy.hiyo.channel.pk.f A;
    private int B;

    @NotNull
    private final List<WeakReference<CommonEffectsPlayer>> C;

    @NotNull
    private final kotlin.j D;

    @Nullable
    private final IInviteCallback a;
    private CommonPickerListView b;
    private View c;
    private View d;
    private View f;
    private SmartRefreshLayout g;
    private YYRecyclerView h;
    private SmartRefreshLayout i;
    private YYRecyclerView j;
    private YYTextView k;
    private View l;
    private YYImageView m;
    private YYView n;

    @NotNull
    private final m o;

    @NotNull
    private final View p;

    @NotNull
    private final List<com.yy.hiyo.pk.video.data.entity.a> q;

    @NotNull
    private final kotlin.j r;

    @NotNull
    private final kotlin.j s;

    @NotNull
    private final kotlin.j t;

    @Nullable
    private com.yy.hiyo.pk.video.data.entity.h u;

    @Nullable
    private b v;

    @NotNull
    private String w;
    private long x;

    @Nullable
    private Boolean y;

    @NotNull
    private final List<Integer> z;

    public PkInvitePanel(@NotNull final Context r6, @Nullable IInviteCallback r7) {
        Intrinsics.checkNotNullParameter(r6, "context");
        super(r6);
        this.a = r7;
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r3 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");     // Catch: Exception -> L5
        m r9 = m.d(r3, null, false);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(null, Lay…itePanelBinding::inflate)");
        this.o = r9;
        View r10 = r9.b();
        Intrinsics.checkNotNullExpressionValue(r10, "binding.root");
        this.p = r10;
        this.q = new ArrayList();
        this.r = k.b(PkInvitePanel$mConfigAdapter$2.INSTANCE);
        this.s = k.b(PkInvitePanel$mUserAdapter$2.INSTANCE);
        this.t = k.b(PkInvitePanel$mRoomAdapter$2.INSTANCE);
        this.w = "";
        ArrayList r0 = new ArrayList();
        this.z = r0;
        this.A = new com.yy.hiyo.channel.pk.f(r6, r0);
        this.B = CommonExtensionsKt.d(296).intValue();
        this.C = new ArrayList();
        this.D = k.b(new PkInvitePanel$mPkLevelExtView$2(r6, this));
        setContent(r10);
        ViewGroup.LayoutParams r11 = r10.getLayoutParams();
        Intrinsics.f(r11, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams r12 = (RelativeLayout.LayoutParams) r11;
        r12.width = -1;
        r12.height = this.B;
        r12.addRule(12);
        r10.setLayoutParams(r12);
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
        initView();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r13 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r13, "from(context)");
        r9 = m.d(r13, null, false);
        goto L7
    }

    private final void A0(com.yy.hiyo.pk.video.data.entity.h r2, boolean r3) {
        if (r2.e() == false) goto L26;
        boolean r4 = true;
        if (r3 == false) goto L15;
        IInviteCallback r5 = this.a;
        if (r5 != null) goto L9;
    L11:
        r4 = false;
    L12:
        if (r4 == false) goto L14;
        int r6 = 585;
    L23:
        Number r7 = Integer.valueOf(r6);
    L28:
        u0(CommonExtensionsKt.d(r7).intValue());
        return;
    L14:
        float r8 = 535.0f;
    L25:
        r7 = Float.valueOf(r8);
        goto L28
    L9:
        if (r5.isCarousel() != true) goto L11;
    L15:
        IInviteCallback r9 = this.a;
        if (r9 != null) goto L18;
    L20:
        r4 = false;
    L21:
        if (r4 == false) goto L24;
        r6 = 391;
        goto L23
    L24:
        r8 = 328.0f;
        goto L25
    L18:
        if (r9.isCarousel() != true) goto L20;
    L26:
        if (r3 == false) goto L30;
        r7 = 480;
        goto L28
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void B0(com.yy.hiyo.pk.video.data.entity.h r8, me.drakeet.multitype.f r9, SmartRefreshLayout r10) {
        if (r8.h() == true) goto L11;
        ArrayList r0 = new ArrayList();
        List<PkUserData> r11 = r8.f();
        if (r11 != null) goto L7;
    L10:
        r9.y(r0);
        r9.notifyDataSetChanged();
        return;
    L7:
        if ((!r11.isEmpty()) == false) goto L9;
        r0.addAll(r11);
        goto L10
    L9:
        r0.add(new p(true));
        r10.K(false);
        goto L10
    L11:
        r10.r();
        List<PkUserData> r1 = r8.f();
        if (r1 == null) goto L43;
        List<PkUserData> r12 = r8.f();
        Intrinsics.e(r12);
        if ((!r12.isEmpty()) == false) goto L35;
        List<?> r13 = r9.s();
        if (e0.n(r13) == true) goto L19;
        r13 = null;
    L19:
        if (r13 == null) goto L21;
        int r3 = r13.size();
    L22:
        if (r3 < 0) goto L34;
        if ((!r1.isEmpty()) == false) goto L34;
        Iterator<T> r4 = r1.iterator();
    L27:
        if (r4.hasNext() == false) goto L34;
        PkUserData r5 = (PkUserData) r4.next();
        if (r0(r13, r5) == true) goto L27;
        if (r13 == null) goto L32;
        r13.add(r5);
    L32:
        r3 = r3 + 1;
        r9.notifyItemInserted(r3);
    L34:
        if (r1.size() < 10) goto L35;
        return;
    L21:
        r3 = -1;
    L35:
        r10.K(false);
        r10.Q(true);
        return;
    }

    public static /* synthetic */ void U(PkInvitePanel r0, SmartRefreshLayout r1, com.scwang.smartrefresh.layout.api.i r2) {
        j0(r0, r1, r2);
    }

    public static /* synthetic */ void V(PkInvitePanel r0, View r1) {
        p0(r0, r1);
    }

    public static /* synthetic */ void W(PkInvitePanel r0, View r1) {
        m0(r0, r1);
    }

    public static /* synthetic */ void X(PkInvitePanel r0, View r1) {
        q0(r0, r1);
    }

    public static /* synthetic */ void Y(PkInvitePanel r0, View r1) {
        n0(r0, r1);
    }

    public static final /* synthetic */ m Z(PkInvitePanel r0) {
        return r0.o;
    }

    public static final /* synthetic */ List b0(PkInvitePanel r0) {
        return r0.C;
    }

    public static final /* synthetic */ IInviteCallback c0(PkInvitePanel r0) {
        return r0.a;
    }

    public static final /* synthetic */ void d0(PkInvitePanel r0, boolean r1) {
        r0.setTimePickerVisible(r1);
    }

    private final void f0() {
        IInviteCallback r0 = this.a;
        if (r0 == null) goto L5;
        PkReportTrack.a.r(r0.getRoomId(), com.yy.appbase.account.b.n(), this.a.isCarousel());
    L5:
        IInviteCallback r1 = this.a;
        if (r1 == null) goto L13;
        VideoPkMvpContext r2 = r1.mvpContext();
        if (r2 == null) goto L14;
        PkSearchPresenter r3 = (PkSearchPresenter) r2.getPresenter(PkSearchPresenter.class);
        if (r3 == null) goto L15;
        r3.showPkSearchPanel(this.w, this.x);
        return;
    L15:
        return;
    L14:
        return;
    }

    private final void g0() {
        YYRecyclerView r0 = this.o.b;
        boolean r4 = false;
        r0.setLayoutManager(new LinearLayoutManager(r0.getContext(), 1, false));
        me.drakeet.multitype.f r1 = getMConfigAdapter();
        com.yy.hiyo.pk.video.business.invite.vh.p.a r2 = com.yy.hiyo.pk.video.business.invite.vh.p.u;
        IInviteCallback r3 = this.a;
        if (r3 == null) goto L5;
        r4 = r3.isCarousel();
    L5:
        r1.w(com.yy.hiyo.pk.video.data.entity.h.class, r2.b(this, r4));
        getMConfigAdapter().w(com.yy.hiyo.pk.video.data.entity.d.class, PkLevelInfoItem.h.a(this, this.C));
        this.o.b.setAdapter(getMConfigAdapter());
    }

    private final me.drakeet.multitype.f getMConfigAdapter() {
        return (me.drakeet.multitype.f) this.r.getValue();
    }

    private final PkLevelExtView getMPkLevelExtView() {
        return (PkLevelExtView) this.D.getValue();
    }

    private final me.drakeet.multitype.f getMRoomAdapter() {
        return (me.drakeet.multitype.f) this.t.getValue();
    }

    private final me.drakeet.multitype.f getMUserAdapter() {
        return (me.drakeet.multitype.f) this.s.getValue();
    }

    private final int getPkPreviewConfigPosition() {
        List<?> r0 = getMConfigAdapter().s();
        Intrinsics.checkNotNullExpressionValue(r0, "mConfigAdapter.items");
        Iterator<T> r1 = r0.iterator();
        int r2 = 0;
    L4:
        if (r1.hasNext() == false) goto L12;
        Object r3 = r1.next();
        int r4 = r2 + 1;
        if (r2 >= 0) goto L9;
        r.v();
    L9:
        if ((r3 instanceof com.yy.hiyo.pk.video.data.entity.h) == true) goto L10;
        r2 = r4;
        goto L4
    L10:
        return r2;
    L12:
        return -1;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    private final void h0(com.yy.hiyo.pk.video.data.entity.h r5, com.yy.hiyo.pk.video.data.entity.d r6) {
        boolean r1 = true;
        if (this.o.b.getVisibility() == 0) goto L13;
        List<?> r0 = getMConfigAdapter().s();
        if (r0 != null) goto L7;
    L10:
        boolean r2 = true;
    L11:
        if (r2 == false) goto L13;
        z0(this, false, false, 2, null);
        goto L13
    L7:
        if (r0.isEmpty() == true) goto L10;
        r2 = false;
    L13:
        this.o.c.hideAllStatus();
        this.u = r5;
        if (r5.e() == false) goto L18;
        Boolean r3 = this.y;
        if (r3 == null) goto L18;
        Intrinsics.e(r3);
        r5.m(r3.booleanValue());
    L18:
        if (r6 == null) goto L20;
        boolean r4 = true;
    L21:
        A0(r5, r4);
        if (TextUtils.isEmpty(this.w) == false) goto L31;
        List<String> r7 = r5.d();
        if (r7 != null) goto L26;
    L29:
        if (r1 == true) goto L31;
        this.w = r5.d().get(0);
        goto L31
    L26:
        if (r7.isEmpty() == true) goto L29;
        r1 = false;
    L31:
        this.q.clear();
        if (r6 == null) goto L34;
        this.q.add(r6);
    L34:
        getMPkLevelExtView().y(r6);
        this.q.add(r5);
        getMConfigAdapter().y(this.q);
        getMConfigAdapter().notifyDataSetChanged();
        return;
    L20:
        r4 = false;
        goto L21
    }

    private final void i0(me.drakeet.multitype.f r5, RecyclerView r6, final SmartRefreshLayout r7) {
        r6.setLayoutManager(new LinearLayoutManager(this.o.b.getContext(), 1, false));
        r5.w(PkUserData.class, PkInviteListUserItem.f.a(this));
        r5.w(p.class, com.yy.hiyo.pk.video.business.invite.vh.f.b.a());
        r6.setAdapter(r5);
        r7.R(new d(this, r7));
    }

    private final void initView() {
        View r0 = findViewById(R.id.timeListView);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.timeListView)");
        this.b = (CommonPickerListView) r0;
        View r1 = findViewById(R.id.timePickCancelTv);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.timePickCancelTv)");
        this.c = r1;
        View r2 = findViewById(R.id.timePickOkTv);
        Intrinsics.checkNotNullExpressionValue(r2, "findViewById(R.id.timePickOkTv)");
        this.d = r2;
        View r3 = findViewById(R.id.timePickTitleTv);
        Intrinsics.checkNotNullExpressionValue(r3, "findViewById(R.id.timePickTitleTv)");
        this.f = r3;
        View r4 = findViewById(R.id.inviteListSRL);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.inviteListSRL)");
        this.g = (SmartRefreshLayout) r4;
        View r5 = findViewById(R.id.inviteList);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.inviteList)");
        this.h = (YYRecyclerView) r5;
        View r6 = findViewById(R.id.inviteRoomListSRL);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.inviteRoomListSRL)");
        this.i = (SmartRefreshLayout) r6;
        View r7 = findViewById(R.id.inviteRoomList);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.inviteRoomList)");
        this.j = (YYRecyclerView) r7;
        View r8 = findViewById(R.id.navUserListTitleTv);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.navUserListTitleTv)");
        this.k = (YYTextView) r8;
        View r9 = findViewById(R.id.navUserListBackIv);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.navUserListBackIv)");
        this.l = r9;
        View r10 = findViewById(R.id.navUserListSearchIv);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.navUserListSearchIv)");
        this.m = (YYImageView) r10;
        View r11 = findViewById(R.id.navUserListLine);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById(R.id.navUserListLine)");
        this.n = (YYView) r11;
        YYTextView r12 = this.k;
        SmartRefreshLayout r13 = null;
        if (r12 != null) goto L5;
        Intrinsics.x("navUserListBackTitle");
        r12 = null;
    L5:
        r12.setText(R.string.title_select_pk_user);
        YYImageView r14 = this.m;
        if (r14 != null) goto L8;
        Intrinsics.x("navUserListSearchIv");
        r14 = null;
    L8:
        r14.setImageResource(R.drawable.icon_pk_search);
        CommonPickerListView r15 = this.b;
        if (r15 != null) goto L11;
        Intrinsics.x("timeListView");
        r15 = null;
    L11:
        ViewGroup.LayoutParams r16 = r15.getLayoutParams();
        if ((r16 instanceof FrameLayout.LayoutParams) == false) goto L14;
        FrameLayout.LayoutParams r17 = (FrameLayout.LayoutParams) r16;
    L15:
        if (r17 == null) goto L20;
        r17.topMargin = CommonExtensionsKt.d(10).intValue();
        CommonPickerListView r18 = this.b;
        if (r18 != null) goto L19;
        Intrinsics.x("timeListView");
        r18 = null;
    L19:
        r18.setLayoutParams(r17);
    L20:
        g0();
        me.drakeet.multitype.f r19 = getMUserAdapter();
        YYRecyclerView r20 = this.h;
        if (r20 != null) goto L23;
        Intrinsics.x("inviteList");
        r20 = null;
    L23:
        SmartRefreshLayout r21 = this.g;
        if (r21 != null) goto L26;
        Intrinsics.x("inviteListSRL");
        r21 = null;
    L26:
        i0(r19, r20, r21);
        me.drakeet.multitype.f r22 = getMRoomAdapter();
        YYRecyclerView r23 = this.j;
        if (r23 != null) goto L29;
        Intrinsics.x("inviteRoomList");
        r23 = null;
    L29:
        SmartRefreshLayout r24 = this.i;
        if (r24 != null) goto L32;
        Intrinsics.x("inviteRoomListSRL");
    L33:
        i0(r22, r23, r13);
        o0();
        k0();
        this.o.c.showLoading();
        return;
    L32:
        r13 = r24;
        goto L33
    L14:
        r17 = null;
        goto L15
    }

    private static final void j0(PkInvitePanel r1, SmartRefreshLayout r2, com.scwang.smartrefresh.layout.api.i r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$refreshLayout");
        Intrinsics.checkNotNullParameter(r3, "it");
        if (com.yy.base.utils.network.g.N(r1.getContext()) == true) goto L6;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.network_error), 0);
        r2.r();
        return;
    L6:
        r1.h();
    }

    private final void k0() {
        View r0 = this.c;
        CommonPickerListView r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("timePickCancelTv");
        r0 = null;
    L5:
        r0.setOnClickListener(new g(this));
        View r2 = this.d;
        if (r2 != null) goto L8;
        Intrinsics.x("timePickOkTv");
        r2 = null;
    L8:
        r2.setOnClickListener(new h(this));
        CommonPickerListView r3 = this.b;
        if (r3 != null) goto L11;
        Intrinsics.x("timeListView");
        r3 = null;
    L11:
        r3.setAdapter(this.A);
        CommonPickerListView r4 = this.b;
        if (r4 != null) goto L14;
        Intrinsics.x("timeListView");
    L15:
        r1.setClickable(false);
        return;
    L14:
        r1 = r4;
        goto L15
    }

    private static final void m0(PkInvitePanel r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.setTimePickerVisible(false);
    }

    private static final void n0(PkInvitePanel r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.setTimePickerVisible(false);
        r0.t0();
    }

    private final void o0() {
        View r0 = this.l;
        YYImageView r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("navUserListBackIv");
        r0 = null;
    L5:
        r0.setOnClickListener(new e(this));
        YYImageView r2 = this.m;
        if (r2 != null) goto L8;
        Intrinsics.x("navUserListSearchIv");
    L9:
        r1.setOnClickListener(new f(this));
        return;
    L8:
        r1 = r2;
        goto L9
    }

    private static final void p0(PkInvitePanel r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        z0(r2, false, false, 2, null);
    }

    private static final void q0(PkInvitePanel r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.f0();
    }

    private final boolean r0(List<com.yy.hiyo.pk.video.data.entity.a> r6, com.yy.hiyo.pk.video.data.entity.a r7) {
        if (r6 == null) goto L14;
        Iterator<T> r8 = r6.iterator();
    L5:
        if (r8.hasNext() == false) goto L24;
        com.yy.hiyo.pk.video.data.entity.a r0 = (com.yy.hiyo.pk.video.data.entity.a) r8.next();
        if ((r0 instanceof PkUserData) == false) goto L5;
        if ((r7 instanceof PkUserData) == false) goto L5;
        if (((PkUserData) r0).getUid() != ((PkUserData) r7).getUid()) goto L5;
        return true;
    L24:
        return false;
    L14:
        return false;
    }

    private final void setTimePickerVisible(boolean r8) {
        View r6 = null;
        if (r8 == false) goto L18;
        CommonPickerListView r9 = this.b;
        if (r9 != null) goto L7;
        Intrinsics.x("timeListView");
        r9 = null;
    L7:
        r9.setVisibility(0);
        View r10 = this.c;
        if (r10 != null) goto L10;
        Intrinsics.x("timePickCancelTv");
        r10 = null;
    L10:
        r10.setVisibility(0);
        View r11 = this.d;
        if (r11 != null) goto L13;
        Intrinsics.x("timePickOkTv");
        r11 = null;
    L13:
        r11.setVisibility(0);
        View r12 = this.f;
        if (r12 != null) goto L16;
        Intrinsics.x("timePickTitleTv");
    L17:
        r6.setVisibility(0);
        this.o.b.setVisibility(8);
        return;
    L16:
        r6 = r12;
        goto L17
    L18:
        CommonPickerListView r13 = this.b;
        if (r13 != null) goto L21;
        Intrinsics.x("timeListView");
        r13 = null;
    L21:
        r13.setVisibility(8);
        View r14 = this.c;
        if (r14 != null) goto L24;
        Intrinsics.x("timePickCancelTv");
        r14 = null;
    L24:
        r14.setVisibility(8);
        View r15 = this.d;
        if (r15 != null) goto L27;
        Intrinsics.x("timePickOkTv");
        r15 = null;
    L27:
        r15.setVisibility(8);
        View r16 = this.f;
        if (r16 != null) goto L30;
        Intrinsics.x("timePickTitleTv");
    L31:
        r6.setVisibility(8);
        this.o.b.setVisibility(0);
        return;
    L30:
        r6 = r16;
        goto L31
    }

    private final void t0() {
        CommonPickerListView r0 = this.b;
        com.yy.hiyo.pk.video.data.entity.h r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("timeListView");
        r0 = null;
    L5:
        int r2 = r0.b(this.z.size());
        if (this.z.size() <= r2) goto L28;
        long r3 = this.z.get(r2).intValue();
        this.x = r3;
        b r4 = this.v;
        boolean r5 = false;
        if (r4 == null) goto L10;
        r4.Q(this.w, false, r3);
    L10:
        List<?> r6 = getMConfigAdapter().s();
        if (r6 != null) goto L13;
    L14:
        r5 = true;
    L15:
        if (r5 == true) goto L24;
        int r7 = getPkPreviewConfigPosition();
        if (r7 < 0) goto L24;
        Object r8 = getMConfigAdapter().s().get(r7);
        if ((r8 instanceof com.yy.hiyo.pk.video.data.entity.h) == false) goto L21;
        r1 = (com.yy.hiyo.pk.video.data.entity.h) r8;
    L21:
        if (r1 == null) goto L23;
        r1.l(this.x);
        r1.k(this.w);
    L23:
        getMConfigAdapter().notifyItemChanged(r7);
    L24:
        IInviteCallback r9 = this.a;
        if (r9 == null) goto L29;
        PkReportTrack.a.u(r9.getRoomId(), com.yy.appbase.account.b.n(), this.x);
        return;
    L29:
        return;
    L13:
        if (r6.isEmpty() == false) goto L15;
    }

    private final void u0(int r3) {
        if (this.B != r3) goto L5;
        return;
    L5:
        this.B = r3;
        ViewGroup.LayoutParams r0 = this.p.getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams r1 = (RelativeLayout.LayoutParams) r0;
        r1.width = -1;
        r1.height = r3;
        r1.addRule(12);
        this.p.setLayoutParams(r1);
    }

    private final void w0() {
        this.z.clear();
        dd r0 = (dd) UnifyConfig.INSTANCE.getConfigData(BssCode.VIDEO_PK_CONFIG);
        if (r0 == null) goto L5;
        this.z.addAll(r0.f());
    L5:
        this.A.notifyDataSetChanged();
        if (this.z.size() <= 1) goto L12;
        CommonPickerListView r1 = this.b;
        if (r1 != null) goto L10;
        Intrinsics.x("timeListView");
        r1 = null;
    L10:
        r1.e(1L, this.z.size());
        return;
    }

    private final void x0(boolean r12, boolean r13) {
        YYView r10 = null;
        if (r12 == false) goto L52;
        this.o.b.setVisibility(8);
        if (r13 == false) goto L22;
        YYRecyclerView r14 = this.j;
        if (r14 != null) goto L9;
        Intrinsics.x("inviteRoomList");
        r14 = null;
    L9:
        r14.setVisibility(0);
        SmartRefreshLayout r15 = this.i;
        if (r15 != null) goto L12;
        Intrinsics.x("inviteRoomListSRL");
        r15 = null;
    L12:
        r15.setVisibility(0);
        SmartRefreshLayout r16 = this.g;
        if (r16 != null) goto L15;
        Intrinsics.x("inviteListSRL");
        r16 = null;
    L15:
        r16.setVisibility(8);
        YYRecyclerView r17 = this.h;
        if (r17 != null) goto L18;
        Intrinsics.x("inviteList");
        r17 = null;
    L18:
        r17.setVisibility(8);
        YYTextView r18 = this.k;
        if (r18 != null) goto L21;
        Intrinsics.x("navUserListBackTitle");
        r18 = null;
    L21:
        int r19 = R.string.title_select_pk_room;
    L38:
        r18.setText(x0.k(r19));
        YYTextView r110 = this.k;
        if (r110 != null) goto L41;
        Intrinsics.x("navUserListBackTitle");
        r110 = null;
    L41:
        r110.setVisibility(0);
        View r111 = this.l;
        if (r111 != null) goto L44;
        Intrinsics.x("navUserListBackIv");
        r111 = null;
    L44:
        r111.setVisibility(0);
        YYImageView r112 = this.m;
        if (r112 != null) goto L47;
        Intrinsics.x("navUserListSearchIv");
        r112 = null;
    L47:
        r112.setVisibility(0);
        YYView r113 = this.n;
        if (r113 != null) goto L50;
        Intrinsics.x("navUserListLineTv");
    L51:
        r10.setVisibility(0);
        return;
    L50:
        r10 = r113;
        goto L51
    L22:
        SmartRefreshLayout r114 = this.g;
        if (r114 != null) goto L25;
        Intrinsics.x("inviteListSRL");
        r114 = null;
    L25:
        r114.setVisibility(0);
        YYRecyclerView r115 = this.h;
        if (r115 != null) goto L28;
        Intrinsics.x("inviteList");
        r115 = null;
    L28:
        r115.setVisibility(0);
        YYRecyclerView r116 = this.j;
        if (r116 != null) goto L31;
        Intrinsics.x("inviteRoomList");
        r116 = null;
    L31:
        r116.setVisibility(8);
        SmartRefreshLayout r117 = this.i;
        if (r117 != null) goto L34;
        Intrinsics.x("inviteRoomListSRL");
        r117 = null;
    L34:
        r117.setVisibility(8);
        r18 = this.k;
        if (r18 != null) goto L37;
        Intrinsics.x("navUserListBackTitle");
        r18 = null;
    L37:
        r19 = R.string.title_select_pk_user;
        goto L38
    L52:
        this.o.b.setVisibility(0);
        SmartRefreshLayout r118 = this.g;
        if (r118 != null) goto L55;
        Intrinsics.x("inviteListSRL");
        r118 = null;
    L55:
        r118.setVisibility(8);
        YYRecyclerView r119 = this.h;
        if (r119 != null) goto L58;
        Intrinsics.x("inviteList");
        r119 = null;
    L58:
        r119.setVisibility(8);
        YYRecyclerView r120 = this.j;
        if (r120 != null) goto L61;
        Intrinsics.x("inviteRoomList");
        r120 = null;
    L61:
        r120.setVisibility(8);
        SmartRefreshLayout r121 = this.i;
        if (r121 != null) goto L64;
        Intrinsics.x("inviteRoomListSRL");
        r121 = null;
    L64:
        r121.setVisibility(8);
        YYTextView r122 = this.k;
        if (r122 != null) goto L67;
        Intrinsics.x("navUserListBackTitle");
        r122 = null;
    L67:
        r122.setVisibility(8);
        View r123 = this.l;
        if (r123 != null) goto L70;
        Intrinsics.x("navUserListBackIv");
        r123 = null;
    L70:
        r123.setVisibility(8);
        YYImageView r124 = this.m;
        if (r124 != null) goto L73;
        Intrinsics.x("navUserListSearchIv");
        r124 = null;
    L73:
        r124.setVisibility(8);
        YYView r125 = this.n;
        if (r125 != null) goto L76;
        Intrinsics.x("navUserListLineTv");
    L77:
        r10.setVisibility(8);
        return;
    L76:
        r10 = r125;
        goto L77
    }

    static /* synthetic */ void z0(PkInvitePanel r0, boolean r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = false;
    L5:
        r0.x0(r1, r2);
    }

    @Override // com.yy.hiyo.pk.video.business.invite.ui.b
    public void A(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "activityId");
        if (TextUtils.isEmpty(this.w) == true) goto L7;
        IInviteCallback r0 = this.a;
        if (r0 == null) goto L9;
        r0.matchReq(this.w, r4);
        PkReportTrack.a.p(r0.getRoomId(), com.yy.appbase.account.b.n());
        return;
    L9:
        return;
    L7:
        ToastUtils.q(com.yy.base.g.b, x0.k(R.string.tip_invite_punish_empty), 0);
    }

    public final void E0(@Nullable com.yy.hiyo.pk.video.data.entity.d r5) {
        getMPkLevelExtView().y(r5);
        if (r5 == null) goto L17;
        if ((!this.q.isEmpty()) == false) goto L25;
        com.yy.hiyo.pk.video.data.entity.a r2 = this.q.get(0);
        if (Intrinsics.c(r2, r5) == false) goto L10;
        return;
    L10:
        if ((r2 instanceof com.yy.hiyo.pk.video.data.entity.d) == false) goto L12;
        this.q.set(0, r5);
        getMConfigAdapter().notifyItemChanged(0);
    L13:
        com.yy.hiyo.pk.video.data.entity.h r6 = this.u;
        if (r6 == null) goto L26;
        A0(r6, true);
        return;
    L26:
        return;
    L12:
        this.q.add(0, r5);
        getMConfigAdapter().notifyItemInserted(0);
        goto L13
    L25:
        return;
    L17:
        if ((!this.q.isEmpty()) == false) goto L28;
        com.yy.hiyo.pk.video.data.entity.a r7 = this.q.get(0);
        if ((r7 instanceof com.yy.hiyo.pk.video.data.entity.d) == true) goto L21;
        return;
    L21:
        this.q.remove(r7);
        getMConfigAdapter().notifyItemRemoved(0);
        com.yy.hiyo.pk.video.data.entity.h r8 = this.u;
        if (r8 == null) goto L29;
        A0(r8, false);
        return;
    L29:
        return;
    }

    @Override // com.yy.hiyo.pk.video.business.invite.ui.b
    public void J() {
        IInviteCallback r0 = this.a;
        if (r0 == null) goto L6;
        r0.jumpToVideoPkRankListPage();
        return;
    }

    @Override // com.yy.hiyo.pk.video.business.invite.ui.c
    public void M(boolean r2) {
        getMPkLevelExtView().M(r2);
    }

    @Override // com.yy.hiyo.pk.video.business.invite.ui.b
    public void O() {
        b r0 = this.v;
        if (r0 == null) goto L6;
        r0.O();
        return;
    }

    @Override // com.yy.hiyo.pk.video.business.invite.ui.b
    public void Q(@NotNull String r4, boolean r5, long r6) {
        Intrinsics.checkNotNullParameter(r4, "text");
        this.w = r4;
        if (r6 <= 0) goto L5;
        this.x = r6;
    L5:
        if (r5 == true) goto L10;
        b r7 = this.v;
        if (r7 == null) goto L11;
        r7.Q(r4, false, this.x);
        return;
    L11:
        return;
    }

    @Override // com.yy.hiyo.pk.video.business.invite.ui.b
    public void T0(boolean r2) {
        this.y = Boolean.valueOf(!r2);
        IInviteCallback r0 = this.a;
        if (r0 == null) goto L6;
        r0.switchMatchInviteReq(!r2);
        return;
    }

    @Override // com.yy.hiyo.pk.video.business.invite.ui.a
    public void b(@Nullable PkUserData r1) {
    }

    @Override // com.yy.hiyo.pk.video.business.invite.ui.a
    public void d(@Nullable PkUserData r5) {
        if (r5 == null) goto L7;
        IInviteCallback r0 = this.a;
        if (r0 == null) goto L8;
        r0.invite(r5, this.w, this.x);
        return;
    L8:
        return;
    }

    public final void destroy() {
        Iterator<T> r0 = this.C.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        CommonEffectsPlayer r1 = (CommonEffectsPlayer) ((WeakReference) r0.next()).get();
        if (r1 == null) goto L4;
        r1.destroy();
        goto L4
    L8:
        this.C.clear();
    }

    @Override // com.yy.hiyo.pk.video.business.invite.ui.c
    public void g() {
        getMPkLevelExtView().g();
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.pk.video.business.invite.ui.b
    public void h() {
        b r0 = this.v;
        if (r0 == null) goto L6;
        r0.h();
        return;
    }

    @Override // com.yy.hiyo.pk.video.business.invite.ui.b
    public void h1() {
        setTimePickerVisible(true);
        w0();
        IInviteCallback r0 = this.a;
        if (r0 == null) goto L6;
        PkReportTrack.a.v(r0.getRoomId(), com.yy.appbase.account.b.n());
        return;
    }

    @Override // com.yy.hiyo.pk.video.business.invite.ui.b
    public void i1() {
        z0(this, true, false, 2, null);
        IInviteCallback r0 = this.a;
        if (r0 == null) goto L5;
        r0.showInvitePanel(0);
    L5:
        IInviteCallback r1 = this.a;
        if (r1 == null) goto L9;
        PkReportTrack.a.n(r1.getRoomId(), com.yy.appbase.account.b.n());
        return;
    }

    @Override // com.yy.hiyo.pk.video.business.invite.ui.b
    public void j() {
        x0(true, true);
        IInviteCallback r1 = this.a;
        if (r1 == null) goto L5;
        r1.showInvitePanel(1);
    L5:
        IInviteCallback r0 = this.a;
        if (r0 == null) goto L9;
        PkReportTrack.a.q(r0.getRoomId(), com.yy.appbase.account.b.n());
        return;
    }

    @Override // com.yy.framework.core.ui.l
    protected void onShow() {
        super.onShow();
        getMPkLevelExtView().q();
    }

    public final void setFooterViewEnable(boolean r5) {
        SmartRefreshLayout r0 = this.g;
        SmartRefreshLayout r2 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("inviteListSRL");
        r0 = null;
    L5:
        r0.Q(!r5);
        SmartRefreshLayout r1 = this.g;
        if (r1 != null) goto L8;
        Intrinsics.x("inviteListSRL");
        r1 = null;
    L8:
        r1.K(r5);
        SmartRefreshLayout r3 = this.i;
        if (r3 != null) goto L11;
        Intrinsics.x("inviteRoomListSRL");
        r3 = null;
    L11:
        r3.Q(!r5);
        SmartRefreshLayout r4 = this.i;
        if (r4 != null) goto L14;
        Intrinsics.x("inviteRoomListSRL");
    L15:
        r2.K(r5);
        return;
    L14:
        r2 = r4;
        goto L15
    }

    public final void setOnPunishTextChangeListener(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.v = r2;
    }

    public final void v0(@NotNull com.yy.hiyo.pk.video.data.entity.h r3, @Nullable com.yy.hiyo.pk.video.data.entity.d r4) {
        Intrinsics.checkNotNullParameter(r3, "config");
        if (r3.h() == true) goto L5;
        h0(r3, r4);
    L9:
        SmartRefreshLayout r0 = null;
        if (r3.g() == false) goto L14;
        me.drakeet.multitype.f r5 = getMRoomAdapter();
        SmartRefreshLayout r1 = this.i;
        if (r1 != null) goto L18;
        String r2 = "inviteRoomListSRL";
    L17:
        Intrinsics.x(r2);
    L19:
        B0(r3, r5, r0);
        return;
    L18:
        r0 = r1;
        goto L19
    L14:
        r5 = getMUserAdapter();
        r1 = this.g;
        if (r1 != null) goto L18;
        r2 = "inviteListSRL";
        goto L17
    L5:
        if (r4 == null) goto L7;
        boolean r6 = true;
    L8:
        A0(r3, r6);
        goto L9
    L7:
        r6 = false;
        goto L8
    }

    @Override // com.yy.hiyo.pk.video.business.invite.ui.c
    public void x() {
        getMPkLevelExtView().x();
    }
}
