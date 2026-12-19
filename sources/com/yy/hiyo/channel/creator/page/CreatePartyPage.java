package com.yy.hiyo.channel.creator.page;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.d1;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.creator.carouse.CarouselLayoutManager;
import com.yy.hiyo.channel.creator.widget.SharePlatformView;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.widget.SimpleAnimationListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class CreatePartyPage extends AbsCommonControlPage {

    @NotNull
    public static final a m0 = null;
    private static final int n0 = 0;
    private static final int o0 = 0;

    @NotNull
    private final FragmentActivity O;

    @NotNull
    private final com.yy.hiyo.channel.creator.p P;

    @NotNull
    private final com.yy.hiyo.channel.creator.databinding.q Q;

    @Nullable
    private com.yy.hiyo.channel.creator.bean.g R;

    @NotNull
    private final List<com.yy.hiyo.channel.creator.bean.g> S;

    @NotNull
    private me.drakeet.multitype.f T;

    @NotNull
    private final CarouselLayoutManager U;

    @NotNull
    private final com.yy.hiyo.channel.creator.page.partypage.c V;
    private int W;
    private int a0;
    private boolean b0;
    private boolean c0;
    private boolean d0;
    private int e0;
    private long f0;
    private boolean g0;
    private boolean h0;
    private boolean i0;

    @NotNull
    private final kotlin.j j0;

    @NotNull
    private String k0;

    @NotNull
    private final Runnable l0;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements ViewPager.OnPageChangeListener {
        final /* synthetic */ CreatePartyPage a;

        b(CreatePartyPage r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r1) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r1, float r2, int r3) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r2) {
            CreatePartyPage.Ae(this.a).i.smoothScrollToPosition(r2);
            CreatePartyPage.Fe(this.a, r2);
            CreatePartyPage.ue(this.a, r2);
        }
    }

    public static final class c extends BaseItemBinder<com.yy.hiyo.channel.creator.bean.g, com.yy.hiyo.channel.creator.page.partypage.item.a> {
        final /* synthetic */ CreatePartyPage b;

        c(CreatePartyPage r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(CreatePartyPage r0, com.yy.hiyo.channel.creator.bean.g r1, View r2) {
            s(r0, r1, r2);
        }

        private static final void s(CreatePartyPage r0, com.yy.hiyo.channel.creator.bean.g r1, View r2) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            Intrinsics.checkNotNullParameter(r1, "$item");
            int r3 = CreatePartyPage.xe(r0, r1);
            if (r3 != CreatePartyPage.De(r0)) goto L5;
            CreatePartyPage.Le(r0);
            return;
        L5:
            CreatePartyPage.Je(r0, r3);
            CreatePartyPage.Ae(r0).i.smoothScrollToPosition(CreatePartyPage.De(r0));
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            r((com.yy.hiyo.channel.creator.page.partypage.item.a) r1, (com.yy.hiyo.channel.creator.bean.g) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.channel.creator.bean.g r2) {
            r((com.yy.hiyo.channel.creator.page.partypage.item.a) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        protected void r(@NotNull com.yy.hiyo.channel.creator.page.partypage.item.a r3, @NotNull final com.yy.hiyo.channel.creator.bean.g r4) {
            Intrinsics.checkNotNullParameter(r3, "holder");
            Intrinsics.checkNotNullParameter(r4, "item");
            super.l(r3, r4);
            final CreatePartyPage r0 = this.b;
            r3.u(new v(r0, r4));
        }

        @NotNull
        protected com.yy.hiyo.channel.creator.page.partypage.item.a t(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.item_start_party_circle);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,….item_start_party_circle)");
            return new com.yy.hiyo.channel.creator.page.partypage.item.a(r5);
        }
    }

    public static final class d extends RecyclerView.q {
        final /* synthetic */ CreatePartyPage a;

        d(CreatePartyPage r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(@NotNull RecyclerView r8, int r9) {
            Intrinsics.checkNotNullParameter(r8, "recyclerView");
            super.onScrollStateChanged(r8, r9);
            CreatePartyPage.Oe(this.a, r8, r9);
            if (r9 != 0) goto L10;
            this.a.setScrolling(false);
            com.yy.base.logger.m.l("CreatePartyPage", "idle=" + CreatePartyPage.Be(this.a).l(), new Object[0]);
            long r1 = System.currentTimeMillis();
            if (CreatePartyPage.De(this.a) == CreatePartyPage.Be(this.a).l()) goto L7;
        L9:
            com.yy.base.logger.m.l("CreatePartyPage", "select idle=" + CreatePartyPage.Be(this.a).l() + "  duringTIme:" + (r1 - this.a.getLastIdleTime()), new Object[0]);
            this.a.setLastIdleTime(r1);
            CreatePartyPage.Ae(this.a).r.setCurrentItem(CreatePartyPage.Be(this.a).l());
            CreatePartyPage r10 = this.a;
            CreatePartyPage.Je(r10, CreatePartyPage.Be(r10).l());
            CreatePartyPage r11 = this.a;
            CreatePartyPage.Ke(r11, CreatePartyPage.De(r11));
            CreatePartyPage.ze(this.a);
            CreatePartyPage r12 = this.a;
            CreatePartyPage.we(r12, CreatePartyPage.De(r12));
            return;
        L7:
            if ((r1 - this.a.getLastIdleTime()) >= 500) goto L9;
            return;
        L10:
            com.yy.base.logger.m.l("CreatePartyPage", "scrolling=" + CreatePartyPage.Be(this.a).l(), new Object[0]);
            this.a.setScrolling(true);
            CreatePartyPage.Pe(this.a);
        }
    }

    public static final class e extends SimpleAnimationListener {
        final /* synthetic */ CreatePartyPage a;
        final /* synthetic */ View b;

        e(CreatePartyPage r1, View r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(@Nullable Animation r2) {
            CreatePartyPage.se(this.a, this.b);
        }
    }

    public static final class f extends SimpleAnimationListener {
        final /* synthetic */ CreatePartyPage a;
        final /* synthetic */ View b;
        final /* synthetic */ int c;

        f(CreatePartyPage r1, View r2, int r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(@Nullable Animation r3) {
            if (this.a.getScrolling() == false) goto L5;
            return;
        L5:
            CreatePartyPage.Ie(this.a, this.b, this.c);
        }
    }

    public static final class g implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ CreatePartyPage a;

        g(CreatePartyPage r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
            CreatePartyPage.Ee(this.a);
        }
    }

    static {
        m0 = new a(null);
        n0 = 5;
    }

    public CreatePartyPage(@NotNull FragmentActivity r4, @NotNull com.yy.hiyo.channel.creator.p r5) {
        Intrinsics.checkNotNullParameter(r4, "mContext");
        Intrinsics.checkNotNullParameter(r5, "uiCallback");
        super(r4, r5);
        this.O = r4;
        this.P = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.creator.databinding.q r7 = com.yy.hiyo.channel.creator.databinding.q.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…geCreateBinding::inflate)");
        this.Q = r7;
        this.S = new ArrayList();
        this.T = new me.drakeet.multitype.f();
        this.U = new CarouselLayoutManager(0, false);
        this.V = new com.yy.hiyo.channel.creator.page.partypage.c();
        this.a0 = 10;
        this.g0 = true;
        this.j0 = kotlin.k.b(CreatePartyPage$createService$2.INSTANCE);
        this.k0 = "";
        this.c0 = d1.g("key_first_enter_new_party_page", true);
        df();
        gd();
        ad();
        ArrayList<com.yy.hiyo.channel.creator.bean.g> r8 = this.P.pC();
        Intrinsics.checkNotNullExpressionValue(r8, "uiCallback.channelTypeList");
        o5(r8);
        StatusBarManager r9 = StatusBarManager.INSTANCE;
        Context r0 = getContext();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.app.Activity");
        r9.offsetView((Activity) r0, r7.c);
        Context r10 = getContext();
        Intrinsics.f(r10, "null cannot be cast to non-null type android.app.Activity");
        r9.offsetView((Activity) r10, getSecretIv());
        if (getCreateService().w8() == true) goto L10;
        kd();
    L10:
        this.l0 = new r(this);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r11 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r7 = com.yy.hiyo.channel.creator.databinding.q.c(r11, this, true);
        goto L7
    }

    public static final /* synthetic */ com.yy.hiyo.channel.creator.databinding.q Ae(CreatePartyPage r0) {
        return r0.Q;
    }

    public static final /* synthetic */ CarouselLayoutManager Be(CreatePartyPage r0) {
        return r0.U;
    }

    public static final /* synthetic */ int De(CreatePartyPage r0) {
        return r0.W;
    }

    public static final /* synthetic */ void Ee(CreatePartyPage r0) {
        r0.gf();
    }

    public static final /* synthetic */ void Fe(CreatePartyPage r0, int r1) {
        r0.m762if(r1);
    }

    public static final /* synthetic */ void Ie(CreatePartyPage r0, View r1, int r2) {
        r0.jf(r1, r2);
    }

    public static final /* synthetic */ void Je(CreatePartyPage r0, int r1) {
        r0.W = r1;
    }

    public static final /* synthetic */ void Ke(CreatePartyPage r0, int r1) {
        r0.lf(r1);
    }

    public static final /* synthetic */ void Le(CreatePartyPage r0) {
        r0.mf();
    }

    public static final /* synthetic */ void Oe(CreatePartyPage r0, RecyclerView r1, int r2) {
        r0.nf(r1, r2);
    }

    public static final /* synthetic */ void Pe(CreatePartyPage r0) {
        r0.pf();
    }

    private final void Re(View r4) {
        if (this.d0 == true) goto L5;
        this.Q.o.setVisibility(0);
        af(this.U.l());
    L5:
        this.Q.n.setVisibility(8);
        r4.setVisibility(0);
    }

    private final void Se(int r3) {
        boolean r0 = false;
        if (r3 >= 0) goto L5;
    L7:
        if (r0 == false) goto L16;
        View r4 = this.V.b().get(r3);
        if ((r4 instanceof com.yy.hiyo.channel.creator.page.partypage.e) == true) goto L11;
        return;
    L11:
        if (com.yy.hiyo.channel.creator.bean.g.h.a(((com.yy.hiyo.channel.creator.page.partypage.e) r4).getType()) == false) goto L13;
        YYEditText r5 = getInputEt();
        int r1 = R.string.tip_create_room_title_hint;
    L14:
        r5.setHint(com.yy.base.utils.x0.k(r1));
        return;
    L13:
        r5 = getInputEt();
        r1 = R.string.create_channel_room_name_hint;
        goto L14
    L16:
        return;
    L5:
        if (r3 >= this.V.b().size()) goto L7;
        r0 = true;
        goto L7
    }

    private final void Te(int r5) {
        if (r5 >= this.S.size()) goto L9;
        int r6 = this.S.get(r5).f();
        if (this.P.L() != 0) goto L7;
        RoomTrack.INSTANCE.reportNewRoomPgLabelClick("1", "", String.valueOf(r6), this.h0);
        return;
    L7:
        RoomTrack.INSTANCE.reportNewRoomPgLabelClick("2", String.valueOf(this.P.L()), String.valueOf(r6), this.h0);
        return;
    }

    private final int Ue(com.yy.hiyo.channel.creator.bean.g r7) {
        List<?> r0 = this.T.s();
        Intrinsics.checkNotNullExpressionValue(r0, "mAdapter.items");
        Iterator<T> r1 = r0.iterator();
        int r2 = 0;
    L4:
        if (r1.hasNext() == false) goto L20;
        Object r3 = r1.next();
        int r4 = r2 + 1;
        if (r2 >= 0) goto L9;
        kotlin.collections.r.v();
    L9:
        if ((r3 instanceof com.yy.hiyo.channel.creator.bean.g) == false) goto L11;
        com.yy.hiyo.channel.creator.bean.g r5 = (com.yy.hiyo.channel.creator.bean.g) r3;
    L12:
        if (r5 != null) goto L14;
    L16:
        boolean r6 = false;
    L17:
        if (r6 == true) goto L18;
        r2 = r4;
        goto L4
    L18:
        return r2;
    L14:
        if (r5.f() != r7.f()) goto L16;
        r6 = true;
        goto L17
    L11:
        r5 = null;
        goto L12
    L20:
        return 0;
    }

    private final void Ve() {
        com.yy.base.taskexecutor.u.X(new s(this), 1000);
    }

    private static final void Xe(CreatePartyPage r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        int r0 = r2.W;
        if ((r0 - 1) >= 0) goto L6;
        d1.u("key_first_enter_new_party_page", false);
        r2.c0 = false;
        return;
    L6:
        r2.Q.i.smoothScrollToPosition(r0 - 1);
    }

    private final void Ye() {
        if (this.c0 == false) goto L6;
        d1.u("key_first_enter_new_party_page", false);
        this.c0 = false;
        return;
    }

    private final int Ze(int r6) {
        Iterator<T> r0 = this.S.iterator();
        int r2 = 0;
    L4:
        if (r0.hasNext() == false) goto L12;
        Object r3 = r0.next();
        int r4 = r2 + 1;
        if (r2 >= 0) goto L9;
        kotlin.collections.r.v();
    L9:
        if (((com.yy.hiyo.channel.creator.bean.g) r3).f() == r6) goto L10;
        r2 = r4;
        goto L4
    L10:
        return r2;
    L12:
        return 0;
    }

    private final void af(int r2) {
        if (r2 < this.S.size()) goto L6;
        return;
    L6:
        if (com.yy.appbase.util.u.j(this) == false) goto L8;
        return;
    L8:
        rf(r2);
        com.yy.base.taskexecutor.u.Z(this.l0);
        com.yy.base.taskexecutor.u.W(this.l0);
    }

    private final void bf() {
        this.Q.r.q(true);
        ArrayList r0 = new ArrayList();
        Iterator<T> r1 = this.S.iterator();
        int r2 = 0;
    L4:
        if (r1.hasNext() == false) goto L27;
        Object r3 = r1.next();
        int r4 = r2 + 1;
        if (r2 >= 0) goto L8;
        kotlin.collections.r.v();
    L8:
        final com.yy.hiyo.channel.creator.bean.g r5 = (com.yy.hiyo.channel.creator.bean.g) r3;
        if (r5.g() == false) goto L12;
        FragmentActivity r6 = this.O;
        com.yy.hiyo.dyres.inner.d r7 = com.yy.hiyo.channel.creator.n.c;
        Intrinsics.checkNotNullExpressionValue(r7, "bg_channel_party_game");
        com.yy.hiyo.channel.creator.page.partypage.e r8 = new com.yy.hiyo.channel.creator.page.partypage.e(r6, r7);
        r8.setBg(R.drawable.bg_ff9c49_ffd973);
        r8.setTitle(r5.c());
        r8.setType(r5.f());
        List<GameInfo> r9 = this.P.V();
        Intrinsics.checkNotNullExpressionValue(r9, "uiCallback.gameList");
        r8.mc(r9, new t(r5));
        r8.lc();
    L11:
        r0.add(r8);
    L26:
        r2 = r4;
        goto L4
    L12:
        int r10 = r5.f();
        if (r10 != 10) goto L15;
        FragmentActivity r11 = this.O;
        com.yy.hiyo.dyres.inner.d r12 = com.yy.hiyo.channel.creator.n.a;
        Intrinsics.checkNotNullExpressionValue(r12, "bg_channel_party_chat");
        r8 = new com.yy.hiyo.channel.creator.page.partypage.e(r11, r12);
        int r13 = R.drawable.bg_6ce1db_3bd38c;
    L25:
        r8.setBg(r13);
        r8.setTitle(r5.c());
        r8.setType(r5.f());
        goto L11
    L15:
        if (r10 != 11) goto L17;
        FragmentActivity r14 = this.O;
        com.yy.hiyo.dyres.inner.d r15 = com.yy.hiyo.channel.creator.n.d;
        Intrinsics.checkNotNullExpressionValue(r15, "bg_channel_party_ktv");
        r8 = new com.yy.hiyo.channel.creator.page.partypage.e(r14, r15);
        r13 = R.drawable.bg_6895ff_8fe1ff;
        goto L25
    L17:
        if (r10 != 13) goto L19;
        FragmentActivity r16 = this.O;
        com.yy.hiyo.dyres.inner.d r17 = com.yy.hiyo.channel.creator.n.b;
        Intrinsics.checkNotNullExpressionValue(r17, "bg_channel_party_date");
        r8 = new com.yy.hiyo.channel.creator.page.partypage.e(r16, r17);
        r13 = R.drawable.bg_ff9cea_ffb1ba;
        goto L25
    L19:
        if (r10 != 18) goto L26;
        FragmentActivity r18 = this.O;
        com.yy.hiyo.dyres.inner.d r19 = com.yy.hiyo.channel.creator.n.e;
        Intrinsics.checkNotNullExpressionValue(r19, "bg_channel_party_movie");
        r8 = new com.yy.hiyo.channel.creator.page.partypage.e(r18, r19);
        r13 = R.drawable.bg_movie_party;
        goto L25
    L27:
        this.V.c(r0);
        this.Q.r.setAdapter(this.V);
        this.Q.r.setCurrentItem(this.W);
        Se(this.Q.r.getCurrentItem());
        m762if(this.W);
        this.Q.r.setOnPageChangeListener(new b(this));
    }

    private static final void cf(com.yy.hiyo.channel.creator.bean.g r2, GameInfo r3) {
        Intrinsics.checkNotNullParameter(r2, "$roomTypeData");
        if (r3 == null) goto L12;
        r2.j(r3);
        com.yy.yylite.commonbase.hiido.a r4 = com.yy.yylite.commonbase.hiido.a.o().d("20028823");
        if (r4 == null) goto L9;
        com.yy.yylite.commonbase.hiido.a r5 = r4.p("function_id", "new_voice_game_choose");
        if (r5 == null) goto L9;
        com.yy.yylite.commonbase.hiido.a r6 = r5.p("gid", r3.gid);
    L10:
        com.yy.yylite.commonbase.hiido.i.O(r6);
        return;
    L9:
        r6 = null;
        goto L10
    }

    private final void df() {
        this.Q.c.setOnClickListener(new u(this));
    }

    private static final void ef(CreatePartyPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.P.onBack();
    }

    private final void ff() {
        if (this.c0 == true) goto L5;
        af(this.W);
    L5:
        this.T.w(com.yy.hiyo.channel.creator.bean.g.class, new c(this));
        this.U.y(new com.yy.hiyo.channel.creator.carouse.a());
        this.U.x(n0);
        this.U.scrollToPosition(this.W);
        this.Q.i.setLayoutManager(this.U);
        this.Q.i.setHasFixedSize(true);
        this.Q.i.setAdapter(this.T);
        this.Q.i.addOnScrollListener(new d(this));
        this.T.y(this.S);
        this.T.notifyDataSetChanged();
    }

    private final com.yy.hiyo.channel.creator.service.c getCreateService() {
        return (com.yy.hiyo.channel.creator.service.c) this.j0.getValue();
    }

    private final void gf() {
        if (this.W < this.S.size()) goto L6;
        com.yy.base.logger.m.l("CreatePartyPage", "startRoom mCurrentSelect:" + this.W + " type list:" + this.S.size(), new Object[0]);
        return;
    L6:
        com.yy.base.logger.m.l("CreatePartyPage", "startRoom enterChannel", new Object[0]);
        d1.x("key_party_start_day", System.currentTimeMillis());
        com.yy.hiyo.channel.creator.bean.g r0 = getRoomType();
        if (r0 == null) goto L10;
        r0.i(this.k0);
    L10:
        this.P.c4(new com.yy.hiyo.channel.creator.bean.i(getInputContent(), getRoomType(), getEnterMode(), getMLockEnterMode(), getRoomPassword()));
        if (Intrinsics.c(Boolean.valueOf(getEnableSecureScreen()), getInitialEnableSecureScreen()) == true) goto L14;
        ((com.yy.hiyo.channel.base.u) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.u.class)).Z8(getEnableSecureScreen());
        return;
    }

    private final void hf() {
        com.yy.base.taskexecutor.u.Z(this.l0);
        com.yy.base.taskexecutor.u.X(this.l0, 3000);
    }

    public static /* synthetic */ void ie(CreatePartyPage r0) {
        Xe(r0);
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    private final void m762if(int r3) {
        boolean r0 = false;
        if (r3 >= 0) goto L5;
    L7:
        if (r0 == true) goto L9;
        return;
    L9:
        if (com.yy.hiyo.channel.creator.bean.g.h.a(this.S.get(r3).f()) == false) goto L17;
        View r4 = this.V.b().get(r3);
        if ((r4 instanceof com.yy.hiyo.channel.creator.page.partypage.e) == true) goto L13;
        return;
    L13:
        if (((com.yy.hiyo.channel.creator.page.partypage.e) r4).hc() == false) goto L19;
        com.yy.hiyo.channel.cbase.channelhiido.a.a.F();
        return;
    L19:
        return;
    L17:
        return;
    L5:
        if (r3 >= this.S.size()) goto L7;
        r0 = true;
        goto L7
    }

    private final void jf(View r11, int r12) {
        if (com.yy.appbase.util.u.j(this) == false) goto L5;
        return;
    L5:
        ScaleAnimation r0 = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, 1, 0.5f, 1, 0.5f);
        r0.setDuration(250);
        r0.setFillBefore(true);
        r0.setAnimationListener(new e(this, r11));
        rf(r12);
        sf(r12);
        this.e0 = r12;
        r11.setVisibility(4);
        this.Q.n.setVisibility(0);
        this.Q.n.startAnimation(r0);
    }

    private final void kf(View r11, int r12) {
        ScaleAnimation r9 = new ScaleAnimation(1.0f, 0.0f, 1.0f, 0.0f, 1, 0.5f, 1, 0.5f);
        r9.setDuration(250);
        r9.setFillBefore(false);
        r9.setAnimationListener(new f(this, r11, r12));
        r11.startAnimation(r9);
    }

    private final void lf(int r4) {
        View r0 = this.U.findViewByPosition(r4);
        if (r0 != null) goto L5;
        af(r4);
        return;
    L5:
        r0.setVisibility(0);
        this.Q.l.setVisibility(0);
        kf(r0, r4);
    }

    private final void mf() {
        if (Nc() == true) goto L6;
        return;
    L6:
        if (com.yy.appbase.permission.helper.e.z(this.O) == true) goto L8;
        com.yy.base.logger.m.l("CreatePartyPage", "startRoom no permission click", new Object[0]);
        com.yy.appbase.permission.helper.e.J(this.O, new g(this));
        return;
    L8:
        gf();
    }

    private final void nf(RecyclerView r5, int r6) {
        CarouselLayoutManager r0 = this.U;
        if (this.g0 == true) goto L10;
        if (r6 != 0) goto L10;
        int r1 = r0.p();
        if (r0.getOrientation() != 0) goto L8;
        r5.smoothScrollBy(r1, 0);
    L9:
        this.g0 = true;
        goto L10
    L8:
        r5.smoothScrollBy(0, r1);
    L10:
        if (1 != r6) goto L12;
    L13:
        this.g0 = false;
        return;
    L12:
        if (2 == r6) goto L13;
    }

    public static /* synthetic */ void oe(com.yy.hiyo.channel.creator.bean.g r0, GameInfo r1) {
        cf(r0, r1);
    }

    public static /* synthetic */ void pe(CreatePartyPage r0) {
        qf(r0);
    }

    private final void pf() {
        View r0 = this.U.findViewByPosition(this.e0);
        if (r0 == null) goto L6;
        r0.setVisibility(0);
    L6:
        this.Q.q.setVisibility(0);
        this.Q.l.setVisibility(8);
        Animation r1 = this.Q.n.getAnimation();
        if (r1 == null) goto L9;
        r1.cancel();
    L9:
        this.Q.n.setVisibility(8);
        com.yy.base.taskexecutor.u.Z(this.l0);
        this.Q.o.I();
        this.Q.o.setVisibility(8);
    }

    private static final void qf(CreatePartyPage r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r3.d0 == false) goto L5;
        return;
    L5:
        if (r3.i0 == false) goto L7;
        return;
    L7:
        if (com.yy.appbase.util.u.j(r3) == false) goto L10;
        return;
    L10:
        if (com.yy.appbase.util.u.j(r3) == false) goto L12;
        return;
    L12:
        r3.Q.q.setVisibility(8);
        r3.Q.o.setVisibility(0);
        if (r3.Q.o.m() == true) goto L15;
        r3.Q.o.setLoops(1);
        r3.Q.o.setClearsAfterStop(false);
        r3.Q.o.A();
    L15:
        r3.hf();
    }

    public static /* synthetic */ void re(CreatePartyPage r0, View r1) {
        ef(r0, r1);
    }

    private final void rf(int r4) {
        if (r4 < this.S.size()) goto L5;
        return;
    L5:
        com.yy.hiyo.dyres.inner.d r0 = com.yy.hiyo.channel.creator.n.h;
        if (this.S.get(r4).g() == false) goto L8;
        r0 = com.yy.hiyo.channel.creator.n.j;
    L20:
        DyResLoader r5 = DyResLoader.a;
        YYSvgaImageView r1 = this.Q.o;
        Intrinsics.checkNotNullExpressionValue(r0, "source");
        r5.m(r1, r0, true);
        this.Q.o.G(o0, false);
        return;
    L8:
        int r6 = this.S.get(r4).f();
        if (r6 == 10) goto L20;
        if (r6 != 11) goto L13;
        r0 = com.yy.hiyo.channel.creator.n.k;
        goto L20
    L13:
        if (r6 != 13) goto L15;
        r0 = com.yy.hiyo.channel.creator.n.i;
        goto L20
    L15:
        if (r6 != 18) goto L20;
        r0 = com.yy.hiyo.channel.creator.n.l;
        goto L20
    }

    public static final /* synthetic */ void se(CreatePartyPage r0, View r1) {
        r0.Re(r1);
    }

    private final void sf(int r2) {
        if (r2 < this.S.size()) goto L6;
        return;
    L6:
        if (this.S.get(r2).g() == false) goto L9;
        RecycleImageView r3 = this.Q.n;
        int r0 = R.drawable.icon_channel_startgo_btn_game;
    L8:
        com.yy.base.imageloader.g.P(r3, r0);
        return;
    L9:
        int r4 = this.S.get(r2).f();
        if (r4 != 10) goto L12;
        r3 = this.Q.n;
        r0 = R.drawable.icon_channel_startgo_btn_chat;
        goto L8
    L12:
        if (r4 != 11) goto L14;
        r3 = this.Q.n;
        r0 = R.drawable.icon_channel_startgo_btn_sing;
        goto L8
    L14:
        if (r4 != 13) goto L20;
        r3 = this.Q.n;
        r0 = R.drawable.icon_channel_startgo_btn_date;
        goto L8
    }

    public static final /* synthetic */ void ue(CreatePartyPage r0, int r1) {
        r0.Se(r1);
    }

    public static final /* synthetic */ void we(CreatePartyPage r0, int r1) {
        r0.Te(r1);
    }

    public static final /* synthetic */ int xe(CreatePartyPage r0, com.yy.hiyo.channel.creator.bean.g r1) {
        return r0.Ue(r1);
    }

    public static final /* synthetic */ void ze(CreatePartyPage r0) {
        r0.Ye();
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage, com.yy.hiyo.channel.creator.adapter.a
    public void K4() {
        this.i0 = true;
        super.K4();
        com.yy.base.taskexecutor.u.Z(this.l0);
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage, com.yy.hiyo.channel.creator.adapter.a
    public void T5() {
        this.i0 = false;
        super.T5();
        if (this.c0 == true) goto L6;
        af(this.W);
        return;
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    public void Uc() {
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    public void ge(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "status");
        this.k0 = r2;
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    @NotNull
    public YYTextView getChannelItem() {
        View r0 = findViewById(R.id.channelItem);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.channelItem)");
        return (YYTextView) r0;
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    @NotNull
    public String getCurrentInput() {
        return getInput();
    }

    public final boolean getFirstGuide() {
        return this.c0;
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    @NotNull
    public RecycleImageView getGroupCover() {
        View r0 = findViewById(R.id.ivGroupCover);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.ivGroupCover)");
        return (RecycleImageView) r0;
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    @NotNull
    public YYEditText getInputEt() {
        View r0 = findViewById(R.id.input_et_room_create);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.input_et_room_create)");
        return (YYEditText) r0;
    }

    public final long getLastIdleTime() {
        return this.f0;
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    @Nullable
    public RecycleImageView getPermissionIv() {
        return (RecycleImageView) findViewById(R.id.ivLockRoom);
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    @Nullable
    public YYTextView getPermissionTextView() {
        return (YYTextView) findViewById(R.id.tvPermission);
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    @Nullable
    public View getRedDotSecureView() {
        return findViewById(R.id.red_dot_secure_screen);
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    @Nullable
    public com.yy.hiyo.channel.creator.bean.g getRoomType() {
        com.yy.hiyo.channel.creator.bean.g r0 = this.S.get(this.W);
        this.R = r0;
        return r0;
    }

    public final int getScaleItemPosition() {
        return this.e0;
    }

    public final boolean getScrolling() {
        return this.d0;
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    @Nullable
    public YYImageView getSecretIv() {
        return (YYImageView) findViewById(R.id.icon_set_secure_screen);
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    @Nullable
    public SharePlatformView getShareView() {
        return this.Q.m;
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage, com.yy.hiyo.channel.creator.adapter.a
    public int getType() {
        return 1;
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage, com.yy.hiyo.channel.creator.adapter.a
    @NotNull
    public View getView() {
        return this;
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage, com.yy.hiyo.channel.creator.adapter.a
    public void o5(@NotNull ArrayList<com.yy.hiyo.channel.creator.bean.g> r3) {
        Intrinsics.checkNotNullParameter(r3, "list");
        if (this.b0 == false) goto L6;
        return;
    L6:
        if (com.yy.base.utils.r.f(r3) == true) goto L19;
        this.b0 = true;
        this.S.clear();
        this.S.addAll(r3);
        int r4 = this.P.Ay();
        this.a0 = r4;
        int r5 = Ze(r4);
        this.W = r5;
        this.e0 = r5;
        if (this.a0 == 10) goto L11;
        this.c0 = false;
    L11:
        if (this.c0 == true) goto L13;
    L15:
        bf();
        ff();
        if (this.c0 == false) goto L20;
        Ve();
        return;
    L20:
        return;
    L13:
        if (this.S.size() <= 1) goto L15;
        this.W = 1;
        goto L15
    }

    public final void setFirstGuide(boolean r1) {
        this.c0 = r1;
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage, com.yy.hiyo.channel.creator.adapter.a
    public void setHasShowPartyToast(boolean r1) {
        this.h0 = r1;
    }

    public final void setLastIdleTime(long r1) {
        this.f0 = r1;
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    public void setPluginMode(int r1) {
    }

    public final void setScaleItemPosition(int r1) {
        this.e0 = r1;
    }

    public final void setScrolling(boolean r1) {
        this.d0 = r1;
    }
}
