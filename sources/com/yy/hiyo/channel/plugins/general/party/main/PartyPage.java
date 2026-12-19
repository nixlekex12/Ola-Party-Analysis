package com.yy.hiyo.channel.plugins.general.party.main;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.load.DecodeFormat;
import com.google.android.material.appbar.AppBarLayout;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.callback.a0;
import com.yy.appbase.service.callback.z;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.framework.core.ui.e0;
import com.yy.hiyo.channel.base.bean.f1;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.component.invite.online.onlinewithinvite.style1.OnlineView;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.rclayout.RoundedRelativeLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class PartyPage extends YYConstraintLayout implements View.OnClickListener {

    @NotNull
    public static final a p = null;

    @Nullable
    private final AbsChannelWindow d;

    @Nullable
    private final PartyPresenter f;

    @NotNull
    private final com.yy.hiyo.channel.plugins.general.databinding.n g;

    @Nullable
    private com.yy.framework.core.ui.l h;

    @Nullable
    private e0 i;

    @Nullable
    private q j;

    @NotNull
    private List<f1> k;
    private boolean l;
    private boolean m;

    @NotNull
    private final com.yy.framework.core.ui.dialog.frame.h n;

    @NotNull
    private final c o;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements q.k {
        final /* synthetic */ PartyPage a;

        b(PartyPage r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.general.party.main.q.k
        public void K() {
            PartyPresenter r0 = this.a.getMPresenter();
            if (r0 == null) goto L6;
            r0.wf();
            return;
        }

        @Override // com.yy.hiyo.channel.plugins.general.party.main.q.k
        public void a(@NotNull f1 r2) {
            Intrinsics.checkNotNullParameter(r2, "bean");
            PartyPage.B3(this.a, r2);
        }

        @Override // com.yy.hiyo.channel.plugins.general.party.main.q.k
        public void b(@NotNull f1 r2) {
            Intrinsics.checkNotNullParameter(r2, "bean");
            PartyPresenter r0 = this.a.getMPresenter();
            if (r0 == null) goto L6;
            r0.Lf(r2);
            return;
        }
    }

    public static final class c implements OnlineView.b {
        final /* synthetic */ PartyPage a;

        c(PartyPage r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.invite.online.onlinewithinvite.style1.OnlineView.b
        public void a() {
            PartyPresenter r0 = this.a.getMPresenter();
            if (r0 == null) goto L6;
            r0.vf();
            return;
        }

        @Override // com.yy.hiyo.channel.component.invite.online.onlinewithinvite.style1.OnlineView.b
        public void b() {
            PartyPresenter r0 = this.a.getMPresenter();
            if (r0 == null) goto L6;
            r0.uf();
            return;
        }

        @Override // com.yy.hiyo.channel.component.invite.online.onlinewithinvite.style1.OnlineView.b
        public void c(long r2) {
            PartyPresenter r0 = this.a.getMPresenter();
            if (r0 == null) goto L6;
            r0.sf(r2);
            return;
        }
    }

    public static final class d implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ PartyPage a;

        d(PartyPage r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable Boolean r1, @NotNull Object... r2) {
            Intrinsics.checkNotNullParameter(r2, "ext");
            PartyPresenter r3 = this.a.getMPresenter();
            if (r3 == null) goto L6;
            r3.Mf();
            return;
        }
    }

    public static final class e implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ PartyPage a;

        e(PartyPage r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable Boolean r1, @NotNull Object... r2) {
            Intrinsics.checkNotNullParameter(r2, "ext");
            PartyPresenter r3 = this.a.getMPresenter();
            if (r3 == null) goto L6;
            r3.Mf();
            return;
        }
    }

    public static final class f extends com.yy.framework.core.ui.l.f {
        final /* synthetic */ PartyPage a;

        f(PartyPage r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void o9(@Nullable com.yy.framework.core.ui.l r2) {
            super.o9(r2);
            PartyPresenter r0 = this.a.getMPresenter();
            if (r0 == null) goto L6;
            r0.Jf(r2);
            return;
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void t3(@Nullable com.yy.framework.core.ui.l r2) {
            super.t3(r2);
            PartyPresenter r0 = this.a.getMPresenter();
            if (r0 == null) goto L6;
            r0.Kf(r2);
            return;
        }
    }

    @SourceDebugExtension
    public static final class g implements a0 {
        final /* synthetic */ PartyPage a;

        g(PartyPage r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r1, @Nullable String r2, @Nullable String r3) {
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r6, @Nullable List<UserInfoKS> r7) {
            if (PartyPage.z3(this.a).j != null) goto L5;
            return;
        L5:
            CircleImageView r8 = PartyPage.z3(this.a).j;
            Intrinsics.checkNotNullExpressionValue(r8, "binding.ivAvatar1");
            com.yy.weight.extensions.k.E(r8);
            CircleImageView r9 = PartyPage.z3(this.a).k;
            Intrinsics.checkNotNullExpressionValue(r9, "binding.ivAvatar2");
            com.yy.weight.extensions.k.E(r9);
            CircleImageView r10 = PartyPage.z3(this.a).l;
            Intrinsics.checkNotNullExpressionValue(r10, "binding.ivAvatar3");
            com.yy.weight.extensions.k.E(r10);
            if (r7 == null) goto L26;
            PartyPage r11 = this.a;
            Iterator<T> r12 = r7.iterator();
            int r1 = 0;
        L9:
            if (r12.hasNext() == false) goto L30;
            Object r2 = r12.next();
            int r3 = r1 + 1;
            if (r1 >= 0) goto L13;
            kotlin.collections.r.v();
        L13:
            UserInfoKS r4 = (UserInfoKS) r2;
            if (r1 != 0) goto L16;
            CircleImageView r5 = PartyPage.z3(r11).j;
        L23:
            if (r5 == null) goto L25;
            r5.setVisibility(0);
            com.yy.base.imageloader.g.Q(r5, r4.avatar);
            Unit r13 = Unit.a;
        L25:
            r1 = r3;
            goto L9
        L16:
            if (r1 != 1) goto L18;
            r5 = PartyPage.z3(r11).k;
            goto L23
        L18:
            if (r1 == 2) goto L20;
            r5 = null;
            goto L23
        L20:
            r5 = PartyPage.z3(r11).l;
            goto L23
        L30:
            return;
        }

        @Override // com.yy.appbase.service.callback.a0
        public /* synthetic */ int id() {
            return z.a(this);
        }
    }

    static {
        p = new a(null);
    }

    public PartyPage(@NotNull Context r3, @Nullable AbsChannelWindow r4, @Nullable PartyPresenter r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3);
        this.d = r4;
        this.f = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.general.databinding.n r8 = com.yy.hiyo.channel.plugins.general.databinding.n.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, LayoutPartyBinding::inflate)");
        this.g = r8;
        this.k = new ArrayList();
        this.n = new com.yy.framework.core.ui.dialog.frame.h(r3);
        this.o = new c(this);
        H3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = com.yy.hiyo.channel.plugins.general.databinding.n.b(r9, this);
        goto L7
    }

    public static final /* synthetic */ void B3(PartyPage r0, f1 r1) {
        r0.P3(r1);
    }

    private final void C3(boolean r4) {
        StatusBarManager r0 = StatusBarManager.INSTANCE;
        if (r0.isTranslucent(this.d) == false) goto L10;
        ViewGroup.LayoutParams r1 = this.g.q.getLayoutParams();
        Intrinsics.f(r1, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r2 = (ConstraintLayout.LayoutParams) r1;
        int r3 = r0.getStatusBarHeight(getContext());
        if (r4 == false) goto L7;
        ((ViewGroup.MarginLayoutParams) r2).topMargin = r3 + com.scwang.smartrefresh.layout.util.b.b(15.0f);
    L8:
        this.g.q.setLayoutParams(r2);
        return;
    L7:
        ((ViewGroup.MarginLayoutParams) r2).topMargin = com.scwang.smartrefresh.layout.util.b.b(15.0f);
        goto L8
    }

    private final void D3() {
        boolean r0 = d1.g("key_boolean_show_party_front_guide", true);
        PartyPresenter r2 = this.f;
        if (r2 == null) goto L5;
        Boolean r3 = Boolean.valueOf(r2.C8());
    L7:
        if (com.yy.appbase.extension.a.a(r3) == true) goto L17;
        PartyPresenter r4 = this.f;
        if (r4 != null) goto L11;
    L13:
        boolean r5 = false;
    L14:
        if (r5 == true) goto L17;
        boolean r6 = false;
    L18:
        if (r0 == false) goto L24;
        if (r6 == false) goto L25;
        RecyclerView.m r1 = this.g.o.getLayoutManager();
        Intrinsics.f(r1, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        View r7 = ((LinearLayoutManager) r1).findViewByPosition(0);
        if (r7 == null) goto L26;
        com.yy.hiyo.highlight.a.C1941a r8 = com.yy.hiyo.highlight.a.b;
        Context r9 = getContext();
        Intrinsics.f(r9, "null cannot be cast to non-null type android.app.Activity");
        com.yy.hiyo.highlight.a r10 = r8.a((Activity) r9, true);
        ArrayList r11 = new ArrayList();
        r11.add(new com.yy.hiyo.highlight.parameter.b.a().e(r7).i(R.layout.layout_party_item_front_guide).c(new com.yy.hiyo.highlight.shape.c(com.yy.hiyo.highlight.util.a.b(6.0f), com.yy.hiyo.highlight.util.a.b(6.0f), 0.0f, 4, null)).f(new com.yy.hiyo.highlight.parameter.c(0, 0, CommonExtensionsKt.d(30).intValue(), CommonExtensionsKt.d(39).intValue(), 3, null)).b(kotlin.collections.r.p(new com.yy.hiyo.highlight.parameter.a[]{com.yy.hiyo.highlight.parameter.a.C1942a.a, com.yy.hiyo.highlight.parameter.a.c.a})).a());
        r10.e(r11).b(true).f(PartyPage$checkShowGuide$1.INSTANCE).g(PartyPage$checkShowGuide$2.INSTANCE).h();
        return;
    L26:
        return;
    L25:
        return;
    L24:
        return;
    L11:
        if (r4.Gf() != 10) goto L13;
        r5 = true;
    L17:
        r6 = true;
        goto L18
    L5:
        r3 = null;
        goto L7
    }

    private final void H3() {
        setBackgroundColor(-1);
        this.g.o.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        this.g.o.addItemDecoration(new r());
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        q r0 = new q(r1, this.k);
        this.j = r0;
        this.g.o.setAdapter(r0);
        q r2 = this.j;
        if (r2 == null) goto L5;
        r2.L(new b(this));
    L5:
        YYTextView r3 = this.g.q;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.titltTv");
        com.yy.weight.extensions.k.I(r3);
        this.g.m.setPresenter(this.o);
        this.g.d.setOnClickListener(this);
        this.g.c.addOnOffsetChangedListener(new com.yy.hiyo.channel.plugins.general.party.main.b(this));
        FontUtils.d(this.g.b, FontUtils.b(FontUtils.FontType.HagoTitle));
        this.g.g.setOnClickListener(new com.yy.hiyo.channel.plugins.general.party.main.c(this));
        this.g.n.setOnClickListener(new com.yy.hiyo.channel.plugins.general.party.main.d(this));
    }

    private static final void J3(PartyPage r0, AppBarLayout r1, int r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        if (r0.g.r != null) goto L5;
        return;
    L5:
        if (Math.abs(r2) > (r0.g.r.getHeight() / 4)) goto L7;
        YYTextView r3 = r0.g.p;
        if (r3 == null) goto L16;
        String r4 = "#333333";
    L15:
        r3.setTextColor(com.yy.base.utils.i.e(r4));
    L16:
        r0.C3(r0.l);
        return;
    L7:
        if (r0.l == true) goto L9;
        RelativeLayout.LayoutParams r5 = new RelativeLayout.LayoutParams(-1, -1);
        com.yy.framework.core.ui.l r6 = r0.h;
        Intrinsics.e(r6);
        r6.setContent(r0, r5);
        r0.l = true;
    L9:
        r3 = r0.g.p;
        if (r3 == null) goto L16;
        r4 = "#ffffff";
        goto L15
    }

    private static final void K3(PartyPage r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        PartyPresenter r3 = r1.f;
        if (r3 == null) goto L5;
        r3.tf();
    L5:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20043981").p("function_id", "family_archor_broadcasting_entry_click"));
    }

    private static final void L3(final PartyPage r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.m == true) goto L7;
        PartyPresenter r4 = r2.f;
        if (r4 == null) goto L9;
        r4.wf();
        return;
    L9:
        return;
    L7:
        r2.n.x(com.yy.appbase.ui.dialog.l.c().l(true).r(false).m(x0.k(R.string.tips_general_info_page_join_group_confirm)).p(x0.k(R.string.tips_party_room_max_limit)).n(new com.yy.hiyo.channel.plugins.general.party.main.e(r2)).j());
    }

    private static final void M3(PartyPage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.n.a();
    }

    private final void N3() {
        this.g.n.setVisibility(8);
        this.g.i.setVisibility(8);
    }

    private final void P3(final f1 r6) {
        PartyPresenter r0 = this.f;
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(r0.C8());
    L7:
        if (com.yy.appbase.extension.a.a(r1) == true) goto L14;
        PartyPresenter r2 = this.f;
        boolean r3 = false;
        if (r2 != null) goto L11;
    L13:
        if (r3 == true) goto L14;
        return;
    L11:
        if (r2.Gf() != 10) goto L13;
        r3 = true;
    L14:
        ArrayList r4 = new ArrayList();
        if (r6.j() == false) goto L17;
        com.yy.framework.core.ui.dialog.popmenu.a r5 = new com.yy.framework.core.ui.dialog.popmenu.a(x0.k(R.string.title_team_up_cancel_front), new com.yy.hiyo.channel.plugins.general.party.main.f(r6, this));
    L18:
        r4.add(r5);
        this.n.t(com.yy.framework.core.ui.dialog.frame.g.c1, r4, true, true);
        return;
    L17:
        r5 = new com.yy.framework.core.ui.dialog.popmenu.a(x0.k(R.string.title_team_up_to_front), new com.yy.hiyo.channel.plugins.general.party.main.g(r6, this));
        goto L18
    L5:
        r1 = null;
        goto L7
    }

    private static final void Q3(f1 r2, PartyPage r3) {
        Intrinsics.checkNotNullParameter(r2, "$bean");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        PartyModel r0 = PartyModel.a;
        String r4 = r2.a().getChannelId();
        Intrinsics.checkNotNullExpressionValue(r4, "bean.channelInfo.channelId");
        r0.e(r4, new d(r3));
    }

    private static final void R3(f1 r2, PartyPage r3) {
        Intrinsics.checkNotNullParameter(r2, "$bean");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        PartyModel r0 = PartyModel.a;
        String r4 = r2.a().getChannelId();
        Intrinsics.checkNotNullExpressionValue(r4, "bean.channelInfo.channelId");
        r0.f(r4, new e(r3));
    }

    private static final void V3(PartyPage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.D3();
    }

    private final void W3() {
        ViewGroup.LayoutParams r0 = this.g.c.getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
        CoordinatorLayout.Behavior r1 = ((CoordinatorLayout.d) r0).f();
        if ((r1 instanceof AppBarLayout.Behavior) == false) goto L6;
        ((AppBarLayout.Behavior) r1).setTopAndBottomOffset(0);
        return;
    }

    public static /* synthetic */ void r3(f1 r0, PartyPage r1) {
        Q3(r0, r1);
    }

    public static /* synthetic */ void s3(f1 r0, PartyPage r1) {
        R3(r0, r1);
    }

    private final void setAppBarScroll(boolean r5) {
        View r0 = this.g.c.getChildAt(0);
        ViewGroup.LayoutParams r2 = r0.getLayoutParams();
        Intrinsics.f(r2, "null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.LayoutParams");
        AppBarLayout.LayoutParams r3 = (AppBarLayout.LayoutParams) r2;
        if (r5 == false) goto L5;
        r3.setScrollFlags(3);
        r0.setLayoutParams(r3);
        return;
    L5:
        r3.setScrollFlags(0);
    }

    public static /* synthetic */ void t3(PartyPage r0, View r1) {
        L3(r0, r1);
    }

    public static /* synthetic */ void u3(PartyPage r0, AppBarLayout r1, int r2) {
        J3(r0, r1, r2);
    }

    public static /* synthetic */ void v3(PartyPage r0) {
        V3(r0);
    }

    public static /* synthetic */ void w3(PartyPage r0) {
        M3(r0);
    }

    public static /* synthetic */ void y3(PartyPage r0, View r1) {
        K3(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.general.databinding.n z3(PartyPage r0) {
        return r0.g;
    }

    public final void O3(boolean r3) {
        e0 r0 = getPanelLayer();
        if (r0 == null) goto L6;
        r0.jc(this.h, r3);
        return;
    }

    public final void S3(@Nullable com.yy.hiyo.channel.component.invite.online.data.h r2) {
        OnlineView r0 = this.g.m;
        if (r0 == null) goto L6;
        r0.y3(r2);
        return;
    }

    public final void T3(@NotNull List<f1> r7) {
        Intrinsics.checkNotNullParameter(r7, "roomList");
        if (r7.isEmpty() == false) goto L5;
        this.g.p.setText(x0.k(R.string.short_title_party_room));
        N3();
    L7:
        if (this.f == null) goto L32;
        com.yy.base.logger.m.l("PartyPage", "role: " + this.f.Gf() + ", permit: " + this.f.rf() + ", roomSize: " + r7.size() + ", maxNum: " + this.f.Cf(), new Object[0]);
        int r0 = this.f.rf();
        if (this.f.C8() == true) goto L21;
        if (this.f.Gf() == 10) goto L21;
        if (this.f.Gf() != 5) goto L16;
        if (r0 == 1) goto L21;
    L16:
        q r1 = this.j;
        if (r1 == null) goto L19;
        r1.N(false);
    L19:
        N3();
    L35:
        this.k.clear();
        this.k.addAll(r7);
        q r2 = this.j;
        if (r2 == null) goto L39;
        r2.notifyDataSetChanged();
    L39:
        if ((!r7.isEmpty()) == false) goto L42;
        u.X(new com.yy.hiyo.channel.plugins.general.party.main.a(this), 500);
        return;
    L42:
        return;
    L21:
        if (r7.size() >= this.f.Cf()) goto L26;
        q r3 = this.j;
        if (r3 == null) goto L25;
        r3.N(true);
    L25:
        this.m = false;
    L30:
        if ((!r7.isEmpty()) == false) goto L35;
        this.g.n.setVisibility(0);
        this.g.i.setVisibility(0);
        goto L35
    L26:
        this.m = true;
        q r4 = this.j;
        if (r4 == null) goto L30;
        r4.N(false);
        goto L30
    L32:
        q r5 = this.j;
        if (r5 == null) goto L35;
        r5.N(false);
        goto L35
    L5:
        this.g.p.setText(x0.l(R.string.short_title_party_room_num, new Object[]{Integer.valueOf(r7.size())}));
        goto L7
    }

    public final void X3(boolean r4, boolean r5, boolean r6) {
        this.l = false;
        W3();
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, (a1.f().e() * 6) / 7);
        r0.addRule(12);
        if (this.h != null) goto L5;
        com.yy.appbase.ui.panel.a r1 = new com.yy.appbase.ui.panel.a(getContext());
        this.h = r1;
        Intrinsics.e(r1);
        com.yy.framework.core.ui.l r2 = this.h;
        Intrinsics.e(r2);
        r1.setShowAnim(r2.createBottomShowAnimation());
        com.yy.framework.core.ui.l r3 = this.h;
        Intrinsics.e(r3);
        com.yy.framework.core.ui.l r7 = this.h;
        Intrinsics.e(r7);
        r3.setHideAnim(r7.createBottomHideAnimation());
        com.yy.framework.core.ui.l r8 = this.h;
        Intrinsics.e(r8);
        r8.setListener(new f(this));
    L5:
        if (r5 == false) goto L15;
        PartyPresenter r9 = this.f;
        if (r9 == null) goto L9;
        View r10 = r9.Bf();
    L10:
        if (r10 != null) goto L12;
    L16:
        this.g.m.v3(r6);
        com.yy.framework.core.ui.l r11 = this.h;
        Intrinsics.e(r11);
        r11.setContent(this, r0);
        e0 r12 = getPanelLayer();
        if (r12 == null) goto L19;
        r12.xc(this.h, r4);
    L19:
        com.yy.hiyo.channel.cbase.channelhiido.a.a.Q4();
        return;
    L12:
        if ((r10.getParent() instanceof ViewGroup) == false) goto L14;
        ViewParent r13 = r10.getParent();
        Intrinsics.f(r13, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) r13).removeView(r10);
    L14:
        this.g.h.addView(r10);
        goto L16
    L9:
        r10 = null;
        goto L10
    L15:
        this.g.h.setVisibility(8);
        goto L16
    }

    public final void Y3(@Nullable String r2) {
        if (com.yy.base.utils.r.e(r2) == true) goto L6;
        com.yy.base.imageloader.g.s0(this.g.r, r2).q(x0.e(R.drawable.bg_party)).u(DecodeFormat.PREFER_ARGB_8888).m();
        return;
    }

    public final void a4(boolean r2, @Nullable List<Long> r3) {
        if (r2 == false) goto L5;
        RoundedRelativeLayout r4 = this.g.g;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.familyEntry");
        com.yy.weight.extensions.k.Y(r4);
        this.g.g.setBackgroundResource(R.drawable.icon_bg_channnel_member_live);
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).z(r3, new g(this));
        return;
    L5:
        RoundedRelativeLayout r5 = this.g.g;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.familyEntry");
        com.yy.weight.extensions.k.E(r5);
    }

    public final void c4() {
        T3(new ArrayList(this.k));
    }

    @Nullable
    public final PartyPresenter getMPresenter() {
        return this.f;
    }

    @Nullable
    public final AbsChannelWindow getMWindow() {
        return this.d;
    }

    @Nullable
    public final e0 getPanelLayer() {
        if (this.i != null) goto L10;
        this.i = new e0(getContext());
        AbsChannelWindow r0 = this.d;
        if (r0 == null) goto L10;
        RelativeLayout r1 = r0.getExtLayer();
        if (r1 == null) goto L10;
        r1.addView(this.i, new ViewGroup.LayoutParams(-1, -1));
    L10:
        return this.i;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final boolean isShowing() {
        com.yy.framework.core.ui.l r0 = this.h;
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(r0.isShowing());
    L7:
        return com.yy.appbase.extension.a.a(r1);
    L5:
        r1 = null;
        goto L7
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View r3) {
        if (r3 == null) goto L4;
        Integer r4 = Integer.valueOf(r3.getId());
    L6:
        if (r4 == null) goto L12;
        if (r4.intValue() != R.id.closeIv) goto L12;
        O3(true);
        return;
    L12:
        if (r4 != null) goto L15;
        return;
    L15:
        if (r4.intValue() != R.id.createLayout) goto L21;
        PartyPresenter r5 = this.f;
        if (r5 == null) goto L22;
        r5.wf();
        return;
    L22:
        return;
    L21:
        return;
    L4:
        r4 = null;
        goto L6
    }
}
