package com.yy.hiyo.bbs.bussiness.tag.tagdetail;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckedTextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.appbar.AppBarLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.push.tips.PushPermissionTipManager;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.n0;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.bbs.a1;
import com.yy.hiyo.bbs.b1;
import com.yy.hiyo.bbs.base.bean.ActivityBean;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.bussiness.tag.TagPublishPostDialog;
import com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.bean.TagDetailTabId;
import com.yy.hiyo.bbs.bussiness.tag.tagdetail.view.TopContributionView;
import com.yy.hiyo.bbs.bussiness.videolist.RankingListView;
import com.yy.hiyo.bbs.databinding.a2;
import com.yy.hiyo.bbs.h1;
import com.yy.hiyo.channel.base.bean.create.ChannelCreatorControllerEnter;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.bubble.BubbleStyle;
import com.yy.weight.bubble.BubbleTextView;
import com.yy.weight.viewpager.YYViewPager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class TagDetailPage extends YYFrameLayout implements com.yy.appbase.common.event.b, com.yy.hiyo.bbs.base.callback.q, com.yy.framework.core.t {

    @NotNull
    private final AppCompatActivity a;

    @NotNull
    private final com.yy.hiyo.bbs.bussiness.tag.tagdetail.a b;

    @Nullable
    private final String c;

    @NotNull
    private final a2 d;

    @NotNull
    private final com.yy.framework.core.ui.dialog.frame.h f;

    @NotNull
    private String g;

    @NotNull
    private String h;

    @NotNull
    private String i;

    @NotNull
    private String j;

    @NotNull
    private final kotlin.j k;

    @NotNull
    private final kotlin.j l;
    private long m;
    private int n;
    private com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.e o;
    private boolean p;
    private int q;
    private long r;

    @Nullable
    private FollowState s;
    private int t;

    @Nullable
    private TagBean u;

    @Nullable
    private com.yy.hiyo.bbs.bussiness.tag.bean.l v;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[FollowState.values().length];
            r0[FollowState.UNFOLLOW.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[FollowState.FOLLOWING.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[FollowState.LOADING.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            a = r0;
        }
    }

    @SourceDebugExtension
    public static final class b implements ViewPager.OnPageChangeListener {
        final /* synthetic */ TagDetailPage a;
        final /* synthetic */ List<com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.bean.a> b;

        b(TagDetailPage r1, List<com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.bean.a> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r1) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r1, float r2, int r3) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r6) {
            int r1 = 0;
            com.yy.base.logger.m.l("TagDetailPage", "viewpageSelectId " + r6 + ',' + TagDetailPage.Vc(this.a) + ", " + TagDetailPage.Uc(this.a), new Object[0]);
            TagDetailPage.ad(this.a, r6);
            this.a.gd();
            if (this.b.size() <= TagDetailPage.Tc(this.a)) goto L15;
            List<com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.bean.a> r7 = this.b;
            TagDetailPage r0 = this.a;
            Iterator<T> r8 = r7.iterator();
        L6:
            if (r8.hasNext() == false) goto L19;
            Object r2 = r8.next();
            int r3 = r1 + 1;
            if (r1 >= 0) goto L10;
            kotlin.collections.r.v();
        L10:
            com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.bean.a r4 = (com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.bean.a) r2;
            if (r1 != TagDetailPage.Tc(r0)) goto L13;
            r4.c().Sb();
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "tag_detail_tab_pg_show").p("tag_id", TagDetailPage.Yc(r0)));
        L14:
            r1 = r3;
            goto L6
        L13:
            r4.c().Ra();
            goto L14
        L19:
            return;
        }
    }

    public static final class c implements TopContributionView.b {
        final /* synthetic */ TagDetailPage a;

        c(TagDetailPage r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.view.TopContributionView.b
        public void a(long r2) {
            TagDetailPage.Sc(this.a).Aw(r2);
        }

        @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.view.TopContributionView.b
        public void b() {
            com.yy.framework.core.v.r().e(com.yy.hiyo.bbs.base.c.c, TagDetailPage.Yc(this.a));
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "tag_detail_list_enter_click").p("tag_id", TagDetailPage.Yc(this.a)));
        }
    }

    public TagDetailPage(@NotNull AppCompatActivity r3, @NotNull com.yy.hiyo.bbs.bussiness.tag.tagdetail.a r4, @Nullable String r5) {
        Intrinsics.checkNotNullParameter(r3, "mContext");
        Intrinsics.checkNotNullParameter(r4, "callback");
        super(r3);
        this.a = r3;
        this.b = r4;
        this.c = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        a2 r8 = a2.c(r7, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…ailsPageBinding::inflate)");
        this.d = r8;
        this.f = new com.yy.framework.core.ui.dialog.frame.h(this.a);
        this.g = "";
        this.h = "";
        this.i = "";
        this.j = "";
        this.k = kotlin.k.a(LazyThreadSafetyMode.NONE, TagDetailPage$blackNavDrawable$2.INSTANCE);
        this.l = kotlin.k.b(TagDetailPage$whiteNavDrawable$2.INSTANCE);
        this.n = 2;
        this.t = -1;
        rd();
        kd();
        hd();
        r8.j.setRequestCallback(new m(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = a2.c(r9, this, true);
        goto L7
    }

    public static /* synthetic */ void Ac(j0 r0, View r1) {
        de(r0, r1);
    }

    public static /* synthetic */ void Bc(TagDetailPage r0, View r1) {
        Kd(r0, r1);
    }

    private static final void Bd(TagDetailPage r0, Long r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b.Aw(r1.longValue());
    }

    public static /* synthetic */ void Cc(TagDetailPage r0, View r1) {
        Pd(r0, r1);
    }

    public static /* synthetic */ void Ec(TagDetailPage r0, Long r1, View r2) {
        Bd(r0, r1, r2);
    }

    public static /* synthetic */ void Fc(TagDetailPage r0, int r1) {
        Oc(r0, r1);
    }

    public static /* synthetic */ void Ic(TagDetailPage r0, k0 r1, View r2) {
        Ld(r0, r1, r2);
    }

    public static /* synthetic */ void Jc(View r0) {
        id(r0);
    }

    public static /* synthetic */ void Kc(TagDetailPage r0) {
        setUserType$lambda$14(r0);
    }

    private static final void Kd(TagDetailPage r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.f.x(new com.yy.hiyo.bbs.bussiness.tag.tagcreate.j(2));
        b1 r3 = b1.a;
        r3.D(2);
        r3.L1();
    }

    private static final void Ld(final TagDetailPage r20, k0 r21, View r22) {
        Intrinsics.checkNotNullParameter(r20, "this$0");
        Intrinsics.checkNotNullParameter(r21, "$tagUserType");
        if (r20.d.F.isChecked() == false) goto L8;
        com.yy.hiyo.relation.base.a r4 = (com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class);
        if (r4 == null) goto L7;
        k0.b r1 = (k0.b) r21;
        long r5 = r1.e();
        String r7 = x0.l(R.string.tips_profile_card_unfollow_dialog, new Object[]{r1.d()});
        Intrinsics.checkNotNullExpressionValue(r7, "getString(\n             …                        )");
        String r8 = x0.k(R.string.btn_profile_card_dialog_cancel);
        Intrinsics.checkNotNullExpressionValue(r8, "getString(R.string.btn_profile_card_dialog_cancel)");
        String r9 = x0.k(R.string.btn_profile_card_dialog_unfollow);
        Intrinsics.checkNotNullExpressionValue(r9, "getString(R.string.btn_p…ile_card_dialog_unfollow)");
        com.yy.hiyo.relation.base.a.C2277a.g(r4, r5, r7, r8, r9, null, new TagDetailPage$setUserType$3$1(r20), 16, null);
    L7:
        b1.a.W1(r20.m, r20.n, 2, r20.u);
        return;
    L8:
        r20.b.N9(true);
        b1.a.W1(r20.m, r20.n, 1, r20.u);
    }

    public static /* synthetic */ void Mc(j0 r0, com.yy.hiyo.bbs.base.bean.b r1) {
        ee(r0, r1);
    }

    private static final void Md(TagDetailPage r2, List r3, View r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$moreOptions");
        r2.f.v(r3, true, true);
        b1.a.X1(r2.m, r2.n);
    }

    public static /* synthetic */ void Nc(TagDetailPage r0, View r1) {
        od(r0, r1);
    }

    private static final void Oc(TagDetailPage r0, int r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.d.j.showLoading();
        r0.T();
    }

    private static final void Od(TagDetailPage r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.b.gF();
        b1.a.N1(r2.m, r2.n);
    }

    private static final void Pd(TagDetailPage r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.b.Ac();
        b1.a.M1(r2.m, 1);
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.bussiness.tag.tagdetail.a Sc(TagDetailPage r0) {
        return r0.b;
    }

    public static final /* synthetic */ int Tc(TagDetailPage r0) {
        return r0.q;
    }

    public static final /* synthetic */ FollowState Uc(TagDetailPage r0) {
        return r0.s;
    }

    public static final /* synthetic */ long Vc(TagDetailPage r2) {
        return r2.r;
    }

    private final void Vd(com.yy.framework.core.y r4) {
        if (r4 == null) goto L4;
        Object r5 = r4.b;
    L6:
        if ((r5 instanceof h1) == true) goto L8;
        return;
    L8:
        if (((h1) r5).c() != 2) goto L12;
        com.yy.framework.core.ui.dialog.frame.h r0 = new com.yy.framework.core.ui.dialog.frame.h(getContext());
        TagPublishPostDialog r1 = new TagPublishPostDialog();
        r1.k(r5, 3);
        r0.y(r1);
        return;
    L12:
        return;
    L4:
        r5 = null;
        goto L6
    }

    public static final /* synthetic */ String Yc(TagDetailPage r0) {
        return r0.c;
    }

    public static final /* synthetic */ void ad(TagDetailPage r0, int r1) {
        r0.q = r1;
    }

    private final Function1<View, Unit> cd(int r2, BubbleStyle.ArrowDirection r3) {
        CharSequence r4 = getContext().getText(r2);
        Intrinsics.checkNotNullExpressionValue(r4, "context.getText(resId)");
        return dd(r4, r3);
    }

    private final Function1<View, Unit> dd(CharSequence r4, final BubbleStyle.ArrowDirection r5) {
        BubbleTextView r0 = new BubbleTextView(getContext());
        ViewGroup.MarginLayoutParams r1 = new ViewGroup.MarginLayoutParams(-2, -2);
        int r2 = com.yy.appbase.f.B;
        r1.setMarginStart(r2);
        r1.setMarginEnd(r2);
        r0.setLayoutParams(r1);
        r0.setText(r4);
        r0.setTextColor(-1);
        r0.setTextSize(1, 12.0f);
        int r3 = com.yy.appbase.f.a;
        r0.setPaddingRelative(r3, r3, r3, r3);
        r0.setGravity(17);
        r0.setArrowDirection(r5);
        r0.setFillColor(com.yy.base.utils.i.e("#00D672"));
        r0.setCornerRadius(w0.d(3.0f));
        r0.setArrowWidth(r3);
        r0.setArrowHeight(w0.d(6.0f));
        final com.yy.weight.bubble.g r6 = new com.yy.weight.bubble.g(r0, r0);
        r6.l(true);
        r6.m(true);
        return new TagDetailPage$buildBubble$1$1(r6, r5);
    }

    private static final void de(final j0 r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "$tagPageData");
        ((com.yy.hiyo.bbs.base.service.g) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.g.class)).mc(new w(r1), true);
    }

    static /* synthetic */ Function1 ed(TagDetailPage r0, int r1, BubbleStyle.ArrowDirection r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L6;
        r2 = BubbleStyle.ArrowDirection.Up;
    L6:
        return r0.cd(r1, r2);
    }

    private static final void ee(j0 r1, com.yy.hiyo.bbs.base.bean.b r2) {
        Intrinsics.checkNotNullParameter(r1, "$tagPageData");
        com.yy.appbase.service.i0 r0 = (com.yy.appbase.service.i0) ServiceManagerProxy.getService(com.yy.appbase.service.i0.class);
        Map<String, com.yy.hiyo.bbs.base.bean.w> r3 = r2.f();
        if (r3 == null) goto L7;
        com.yy.hiyo.bbs.base.bean.w r4 = r3.get(r1.e().getMGid());
        if (r4 == null) goto L7;
        String r5 = r4.c();
    L8:
        r0.nO(r5);
        return;
    L7:
        r5 = null;
        goto L8
    }

    public static /* synthetic */ void gc(TagDetailPage r0) {
        setUserType$lambda$12(r0);
    }

    private final Drawable getBlackNavDrawable() {
        return (Drawable) this.k.getValue();
    }

    private final Drawable getWhiteNavDrawable() {
        return (Drawable) this.l.getValue();
    }

    public static /* synthetic */ void hc(TagDetailPage r0, View r1) {
        sd(r0, r1);
    }

    private final void hd() {
        this.d.l.setOnClickListener(new y());
    }

    private static final void id(View r3) {
        com.yy.hiyo.channel.base.bean.create.a r4 = com.yy.hiyo.channel.base.bean.create.a.b("", com.yy.hiyo.channel.base.bean.create.a.b.f);
        r4.t = 2;
        Intrinsics.checkNotNullExpressionValue(r4, "params");
        ChannelCreatorControllerEnter.e(r4, false, 2, null);
    }

    public static /* synthetic */ void jc(TagDetailPage r0, View r1) {
        pd(r0, r1);
    }

    private final void kd() {
        this.d.m.setOnClickListener(new t(this));
        this.d.u.setOnClickListener(new u(this));
        this.d.v.setOnClickListener(new v(this));
    }

    public static /* synthetic */ void lc(TagDetailPage r0, List r1, View r2) {
        Md(r0, r1, r2);
    }

    public static /* synthetic */ void mc(TagDetailPage r0, Long r1, View r2) {
        zd(r0, r1, r2);
    }

    private static final void od(TagDetailPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b.G0();
    }

    public static /* synthetic */ void pc(TagDetailPage r0, View r1) {
        qd(r0, r1);
    }

    private static final void pd(TagDetailPage r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (com.yy.base.utils.r.e(r2.g) == true) goto L6;
        r2.b.xu(r2.g);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "tag_detail_activity_enter_click").p("tag_id", r2.c).p("activity_id", r2.h));
        return;
    }

    public static /* synthetic */ void qc(TagDetailPage r0, View r1) {
        Od(r0, r1);
    }

    private static final void qd(TagDetailPage r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (com.yy.base.utils.r.e(r2.j) == true) goto L6;
        r2.b.xu(r2.j);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "tag_activity_click").p("tag_id", r2.c).p("activity_id", r2.i));
        return;
    }

    private final void rd() {
        this.d.N.setNavigationIcon(getBlackNavDrawable());
        this.d.N.setNavigationOnClickListener(new b0(this));
        final Ref$ObjectRef r0 = new Ref$ObjectRef();
        this.d.c.addOnOffsetChangedListener(new c0(r0, this));
        final int r7 = com.yy.base.utils.i.e("#0b0505");
        final ArgbEvaluator r6 = new ArgbEvaluator();
        this.d.M.setPivotX(0.0f);
        final Ref$IntRef r2 = new Ref$IntRef();
        final boolean r4 = com.yy.base.utils.e0.i();
        if (r4 == false) goto L5;
        this.d.M.setGravity(5);
    L5:
        final float r5 = 0.8333333f;
        final int r8 = -1;
        this.d.c.addOnOffsetChangedListener(new d0(r2, this, r4, r5, r6, r7, r8));
    }

    private static final void sd(TagDetailPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b.onBack();
    }

    private final void setTabView(List<com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.bean.a> r6) {
        YYView r0 = this.d.r;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.tabDivider");
        com.yy.weight.extensions.k.Y(r0);
        SlidingTabLayout r1 = this.d.s;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.tabLayout");
        com.yy.weight.extensions.k.Y(r1);
        com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.e r2 = new com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.e();
        this.o = r2;
        r2.b(r6);
        int r3 = 0;
        Iterator<T> r4 = r6.iterator();
    L4:
        if (r4.hasNext() == false) goto L12;
        Object r5 = r4.next();
        int r7 = r3 + 1;
        if (r3 >= 0) goto L9;
        kotlin.collections.r.v();
    L9:
        if (((com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.bean.a) r5).a() != TagDetailTabId.GROUP) goto L11;
        this.t = r3;
    L11:
        r3 = r7;
        goto L4
    L12:
        YYViewPager r8 = this.d.P;
        com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.e r9 = this.o;
        if (r9 != null) goto L15;
        Intrinsics.x("mTagDetailTabAdapter");
        r9 = null;
    L15:
        r8.setAdapter(r9);
        this.d.P.addOnPageChangeListener(new b(this, r6));
        a2 r10 = this.d;
        r10.s.setViewPager(r10.P);
    }

    private final void setTagDrawable(boolean r4) {
        if (r4 == false) goto L4;
        int r5 = R.drawable.icon_tag_detail_tag;
    L5:
        Drawable r6 = x0.e(r5);
        r6.setBounds(0, 0, w0.d(14.0f), w0.d(14.0f));
        if (com.yy.base.utils.e0.i() == false) goto L8;
        this.d.M.setCompoundDrawables(null, null, r6, null);
    L9:
        this.d.M.setCompoundDrawablePadding(w0.d(4.0f));
        return;
    L8:
        this.d.M.setCompoundDrawables(r6, null, null, null);
        goto L9
    L4:
        r5 = R.drawable.icon_tag_detail_tag_blue;
        goto L5
    }

    private static final void setUserType$lambda$12(TagDetailPage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.b.yz();
    }

    private static final void setUserType$lambda$13(TagDetailPage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.b.f9();
    }

    private static final void setUserType$lambda$14(TagDetailPage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.b.tl();
    }

    public static /* synthetic */ void uc(TagDetailPage r0) {
        setUserType$lambda$13(r0);
    }

    /* JADX WARN: Type inference failed for: r5v7, types: [T, java.lang.Boolean] */
    private static final void vd(Ref$ObjectRef r3, TagDetailPage r4, AppBarLayout r5, int r6) {
        Intrinsics.checkNotNullParameter(r3, "$isHalf");
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (Math.abs((r6 * 1.0f) / r5.getTotalScrollRange()) <= 0.5d) goto L5;
        boolean r7 = true;
    L6:
        T r8 = r3.element;
        if (r8 != 0) goto L9;
    L11:
        ?? r9 = Boolean.valueOf(r7);
        r3.element = r9;
        if (com.yy.appbase.extension.a.a(r9) == false) goto L18;
        if (Intrinsics.c(r4.d.N.getNavigationIcon(), r4.getBlackNavDrawable()) == true) goto L16;
        r4.d.N.setNavigationIcon(r4.getBlackNavDrawable());
    L16:
        Drawable r10 = r4.d.E.getDrawable();
        int r11 = -16777216;
    L21:
        androidx.core.graphics.drawable.a.n(r10, r11);
        androidx.core.graphics.drawable.a.n(r4.d.D.getDrawable(), r11);
        androidx.core.graphics.drawable.a.n(r4.d.L.getDrawable(), r11);
        androidx.core.graphics.drawable.a.n(r4.d.I.getDrawable(), r11);
        return;
    L18:
        if (Intrinsics.c(r4.d.N.getNavigationIcon(), r4.getWhiteNavDrawable()) == true) goto L20;
        r4.d.N.setNavigationIcon(r4.getWhiteNavDrawable());
    L20:
        r10 = r4.d.E.getDrawable();
        r11 = -1;
        goto L21
    L9:
        if (Intrinsics.c(r8, Boolean.valueOf(r7)) == false) goto L11;
        return;
    L5:
        r7 = false;
        goto L6
    }

    public static /* synthetic */ void wc(Ref$IntRef r0, TagDetailPage r1, boolean r2, float r3, ArgbEvaluator r4, int r5, int r6, AppBarLayout r7, int r8) {
        wd(r0, r1, r2, r3, r4, r5, r6, r7, r8);
    }

    private static final void wd(Ref$IntRef r6, TagDetailPage r7, boolean r8, float r9, ArgbEvaluator r10, int r11, int r12, AppBarLayout r13, int r14) {
        Intrinsics.checkNotNullParameter(r6, "$appbarPreOffset");
        Intrinsics.checkNotNullParameter(r7, "this$0");
        Intrinsics.checkNotNullParameter(r10, "$colorEvaluator");
        if (r6.element != r14) goto L5;
        return;
    L5:
        float r15 = r14;
        float r0 = 1.0f - (((-1.0f) * r15) / r7.d.c.getTotalScrollRange());
        int r2 = r7.d.c.getWidth();
        float r3 = (r7.d.C.getHeight() - r7.d.M.getHeight()) / 2.0f;
        r7.d.M.setY((((r7.d.M.getTop() - r3) * r0) + r3) - r15);
        float r16 = (((r7.d.c.getWidth() - r7.d.C.getWidth()) - w0.d(85.0f)) * r0) + r7.d.C.getWidth();
        r7.d.M.setWidth((int) r16);
        YYView r4 = r7.d.C;
        if (r8 == false) goto L8;
        int r5 = r2 - r4.getRight();
    L9:
        YYTextView r17 = r7.d.M;
        if (r8 == false) goto L12;
        int r18 = r2 - r17.getRight();
    L13:
        float r19 = ((r18 - r5) * r0) + r5;
        YYTextView r20 = r7.d.M;
        if (r8 == false) goto L16;
        r19 = (r2 - r19) - r16;
    L16:
        r20.setX(r19);
        boolean r21 = true;
        float r110 = ((1 - r9) * r0) + r9;
        r7.d.M.setScaleX(r110);
        r7.d.M.setScaleY(r110);
        r7.d.M.setTextColor(Integer.parseInt(r10.evaluate(r0, Integer.valueOf(r11), Integer.valueOf(r12)).toString()));
        YYView r22 = r7.d.K;
        double r111 = r0;
        if (r111 <= 0.5d) goto L19;
        float r112 = 0.0f;
    L20:
        r22.setAlpha(r112);
        if (r111 > 0.2d) goto L24;
        r21 = false;
    L24:
        r7.setTagDrawable(r21);
        r6.element = r14;
        return;
    L19:
        r112 = 1.0f - (r0 * 2.0f);
        goto L20
    L12:
        r18 = r17.getLeft();
        goto L13
    L8:
        r5 = r4.getLeft();
        goto L9
    }

    public static /* synthetic */ void xc(Ref$ObjectRef r0, TagDetailPage r1, AppBarLayout r2, int r3) {
        vd(r0, r1, r2, r3);
    }

    private static final void zd(TagDetailPage r0, Long r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b.Aw(r1.longValue());
    }

    @Override // com.yy.hiyo.bbs.base.callback.q
    public void C() {
        this.b.C();
    }

    public final void Cd(@NotNull List<? extends com.yy.hiyo.bbs.base.bean.e0> r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "dataList");
    }

    public final void Dd(@NotNull String r5, @Nullable byte[] r6) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.URL);
        StringBuilder r0 = new StringBuilder();
        r0.append("setTagPageBg url: ");
        r0.append(r5);
        r0.append(", blurThumbnail: ");
        if (r6 == null) goto L5;
        Integer r1 = Integer.valueOf(r6.length);
    L6:
        r0.append(r1);
        boolean r2 = false;
        com.yy.base.logger.m.b("TagDetailPage", r0.toString(), new Object[0]);
        int r3 = w0.i();
        if (r6 != null) goto L9;
    L14:
        com.yy.base.imageloader.g.M(this.d.o, r5 + x1.s(r3), R.drawable.tag_detail_default_bg);
    L15:
        com.yy.base.imageloader.g.R(this.d.x, r5 + x1.s(60), R.drawable.icon_default_photo);
        return;
    L9:
        if (r6.length != 0) goto L11;
        r2 = true;
    L11:
        if (r2 == true) goto L14;
        com.yy.base.imageloader.g.O(this.d.o, r5 + x1.s(r3), r6);
        goto L15
    L5:
        r1 = null;
        goto L6
    }

    public final void Fd(long r4, long r6) {
        this.d.f914J.setText(getContext().getString(R.string.title_bbs_tag_square_item_post_follow_new, new Object[]{Long.valueOf(r4), Long.valueOf(r6)}));
    }

    public final void Gd(@NotNull final k0 r9, int r10) {
        Intrinsics.checkNotNullParameter(r9, "tagUserType");
        boolean r0 = r9 instanceof k0.a;
        if (r0 == false) goto L5;
        int r3 = 1;
    L6:
        this.n = r3;
        if (r0 == false) goto L14;
        this.d.I.setVisibility(0);
        this.d.F.setVisibility(8);
        this.d.D.setVisibility(0);
        this.d.E.setVisibility(0);
        this.d.D.setOnClickListener(new e0(this));
        this.d.E.setOnClickListener(new f0(this));
        if (r10 == 8) goto L11;
    L20:
        final ArrayList r11 = new ArrayList();
        if (r9.c() == false) goto L24;
        r11.add(new com.yy.framework.core.ui.dialog.popmenu.a(getContext().getString(R.string.btn_tag_stick_to_bottom), new o(this)));
        r11.add(new com.yy.framework.core.ui.dialog.popmenu.a(getContext().getString(R.string.btn_tag_offline), new p(this)));
    L24:
        if (r9.a() == false) goto L27;
        r11.add(new com.yy.framework.core.ui.dialog.popmenu.a(getContext().getString(R.string.short_tips_report), new q(this)));
    L27:
        if (r11.isEmpty() == false) goto L29;
        this.d.I.setVisibility(8);
    L30:
        YYImageView r12 = this.d.L;
        if (r9.b() == false) goto L37;
        r12.setVisibility(0);
        r12.setOnClickListener(new s(this));
        if ((r9 instanceof k0.a) == true) goto L35;
        return;
    L35:
        if (d1.g("key_tag_is_share_guide_show", false) == true) goto L40;
        d1.u("key_tag_is_share_guide_show", true);
        Function1 r13 = ed(this, R.string.tip_bbs_tag_share_bubble_guide, null, 2, null);
        YYImageView r14 = this.d.L;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.tagShareBtn");
        r13.invoke(r14);
        return;
    L40:
        return;
    L37:
        r12.setVisibility(8);
        return;
    L29:
        this.d.I.setOnClickListener(new r(this, r11));
        goto L30
    L11:
        if (d1.g("key_tag_is_edit_guide_show", false) == true) goto L20;
        d1.u("key_tag_is_edit_guide_show", true);
        Function1 r15 = ed(this, R.string.tip_bbs_tag_edit_guide, null, 2, null);
        YYImageView r1 = this.d.D;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.tagEditBtn");
        r15.invoke(r1);
        goto L20
    L14:
        if ((r9 instanceof k0.b) == false) goto L20;
        this.d.I.setVisibility(0);
        this.d.F.setVisibility(0);
        this.d.D.setVisibility(8);
        this.d.E.setVisibility(8);
        this.d.F.setOnClickListener(new n(this, r9));
        if (((k0.b) r9).f() == false) goto L18;
        FollowState r16 = FollowState.FOLLOWING;
    L19:
        setFollowState(r16);
        goto L20
    L18:
        r16 = FollowState.UNFOLLOW;
        goto L19
    L5:
        r3 = 2;
        goto L6
    }

    public final void Qd(boolean r2) {
        RecycleImageView r0 = this.d.m;
        if (r2 == false) goto L5;
        int r3 = 0;
    L6:
        r0.setVisibility(r3);
        return;
    L5:
        r3 = 8;
        goto L6
    }

    public final void Sd(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "tips");
    }

    @Override // com.yy.hiyo.bbs.base.callback.q
    public void T() {
        this.b.T();
    }

    public final void Ud() {
        CommonStatusLayout r0 = this.d.j;
        if (r0 == null) goto L6;
        com.yy.weight.extensions.k.Y(r0);
        r0.hideAllStatus();
        r0.showError();
        return;
    }

    public final void Wd() {
        n0 r0 = new n0(R.drawable.img_im_report_success);
        this.f.y(r0);
    }

    public final void Xd(@Nullable ActivityBean r6) {
        if (r6 != null) goto L4;
        this.d.u.setVisibility(8);
        return;
    L4:
        this.d.u.setVisibility(0);
        this.d.w.setText(r6.getMActivityName());
        this.d.t.setText(x0.l(R.string.short_tips_activity_count, new Object[]{Integer.valueOf(r6.getMCount())}));
        this.g = r6.getMUrl();
        this.h = r6.getMActivityId();
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "tag_detail_show").p("tag_id", this.c).p("activity_id", r6.getMActivityId()));
    }

    public final void Zd(@NotNull j0 r4) {
        Intrinsics.checkNotNullParameter(r4, "tagData");
        boolean r1 = true;
        if (r4.e().getMActivityJumpUrl().length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
    L14:
        this.d.v.setVisibility(8);
        return;
    L8:
        if (r4.e().getMActivityTemplateName().length() == 0) goto L11;
        r1 = false;
    L11:
        if (r1 == true) goto L14;
        this.d.v.setVisibility(0);
        this.d.b.setText(r4.e().getMActivityTemplateName());
        this.j = r4.e().getMActivityJumpUrl();
        this.i = r4.e().getMActivityId();
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "tag_activity_show").p("tag_id", this.c).p("activity_id", this.i));
        return;
    L5:
        r0 = false;
        goto L6
    }

    public final void bd() {
        YYTextView r0 = this.d.G;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.tagGroup");
        boolean r1 = true;
        if (r0.getVisibility() != 0) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == true) goto L16;
        YYTextView r3 = this.d.z;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.tagCreatorDesc");
        if (r3.getVisibility() == 0) goto L11;
        r1 = false;
    L11:
        if (r1 == true) goto L17;
        ConstraintLayout.LayoutParams r4 = (ConstraintLayout.LayoutParams) this.d.M.getLayoutParams();
        if (r4 == null) goto L18;
        ((ViewGroup.MarginLayoutParams) r4).topMargin = w0.d(9.0f);
        this.d.M.setLayoutParams(r4);
        return;
    L18:
        return;
    L17:
        return;
    L16:
        return;
    L5:
        r2 = false;
        goto L6
    }

    public final void be(@NotNull TagBean r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.TAG);
        if (p1.k(r4.getMGid(), "yuzhoudatiaozhan") == false) goto L5;
    L8:
        this.d.m.setVisibility(8);
        this.p = false;
    L9:
        this.u = r4;
        return;
    L5:
        if (r4.getMType() == 3) goto L8;
        this.d.m.setVisibility(0);
        this.p = true;
        goto L9
    }

    public final void ce(@NotNull final j0 r4) {
        Intrinsics.checkNotNullParameter(r4, "tagPageData");
        if (com.yy.base.utils.r.f(r4.c()) == true) goto L5;
        this.d.u.setVisibility(8);
        this.d.q.setVisibility(0);
        this.d.q.setData(r4.c());
        Qd(false);
        this.d.q.setOnClickListener(new x(r4));
        return;
    L5:
        this.d.q.setVisibility(8);
    }

    public final void fe(@NotNull List<String> r8) {
        Intrinsics.checkNotNullParameter(r8, "dataList");
        if (com.yy.base.utils.r.f(r8) == true) goto L32;
        this.d.O.setVisibility(0);
        this.d.O.setData(r8);
        this.d.O.setTopListCallback(new c(this));
        com.yy.hiyo.bbs.bussiness.tag.bean.l r9 = this.v;
        boolean r0 = true;
        if (r9 == null) goto L11;
        Intrinsics.e(r9);
        if (r9.c() <= 0) goto L11;
        com.yy.hiyo.bbs.bussiness.tag.bean.l r10 = this.v;
        Intrinsics.e(r10);
        if (com.yy.base.utils.r.e(r10.b()) == true) goto L11;
        this.d.O.setContainCreator(true);
        TopContributionView r11 = this.d.O;
        com.yy.hiyo.bbs.bussiness.tag.bean.l r3 = this.v;
        Intrinsics.e(r3);
        long r4 = r3.c();
        com.yy.hiyo.bbs.bussiness.tag.bean.l r5 = this.v;
        Intrinsics.e(r5);
        String r6 = r5.a();
        com.yy.hiyo.bbs.bussiness.tag.bean.l r7 = this.v;
        Intrinsics.e(r7);
        r11.w3(r4, r6, r7.b());
    L12:
        YYRelativeLayout r12 = this.d.u;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.tagActivityLayout");
        if (r12.getVisibility() != 0) goto L15;
        boolean r13 = true;
    L16:
        if (r13 == false) goto L19;
        ViewGroup.LayoutParams r14 = this.d.u.getLayoutParams();
        Intrinsics.f(r14, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r15 = (ConstraintLayout.LayoutParams) r14;
        ((ViewGroup.MarginLayoutParams) r15).topMargin = 0;
        View r16 = this.d.u;
    L18:
        r16.setLayoutParams(r15);
    L25:
        YYRelativeLayout r17 = this.d.v;
        Intrinsics.checkNotNullExpressionValue(r17, "binding.tagActivityLayoutNew");
        if (r17.getVisibility() == 0) goto L29;
        r0 = false;
    L29:
        if (r0 == false) goto L31;
        ViewGroup.LayoutParams r18 = this.d.v.getLayoutParams();
        Intrinsics.f(r18, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r19 = (ConstraintLayout.LayoutParams) r18;
        ((ViewGroup.MarginLayoutParams) r19).topMargin = 0;
        this.d.v.setLayoutParams(r19);
    L31:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "tag_detail_list_enter_show").p("tag_id", this.c));
        return;
    L19:
        RankingListView r20 = this.d.q;
        Intrinsics.checkNotNullExpressionValue(r20, "binding.rlvRanking");
        if (r20.getVisibility() != 0) goto L22;
        boolean r21 = true;
    L23:
        if (r21 == false) goto L25;
        ViewGroup.LayoutParams r22 = this.d.q.getLayoutParams();
        Intrinsics.f(r22, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        r15 = (ConstraintLayout.LayoutParams) r22;
        ((ViewGroup.MarginLayoutParams) r15).topMargin = 0;
        r16 = this.d.q;
        goto L18
    L22:
        r21 = false;
        goto L23
    L15:
        r13 = false;
    L11:
        this.d.O.setContainCreator(false);
        goto L12
    L32:
        this.d.O.setVisibility(8);
        ViewGroup.LayoutParams r23 = this.d.u.getLayoutParams();
        Intrinsics.f(r23, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r24 = (ConstraintLayout.LayoutParams) r23;
        ((ViewGroup.MarginLayoutParams) r24).topMargin = w0.d(15.0f);
        this.d.u.setLayoutParams(r24);
        ViewGroup.LayoutParams r25 = this.d.v.getLayoutParams();
        Intrinsics.f(r25, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r26 = (ConstraintLayout.LayoutParams) r25;
        ((ViewGroup.MarginLayoutParams) r26).topMargin = w0.d(15.0f);
        this.d.v.setLayoutParams(r26);
        ViewGroup.LayoutParams r27 = this.d.q.getLayoutParams();
        Intrinsics.f(r27, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r28 = (ConstraintLayout.LayoutParams) r27;
        ((ViewGroup.MarginLayoutParams) r28).topMargin = w0.d(15.0f);
        this.d.q.setLayoutParams(r28);
    }

    public final void gd() {
        if (this.q == this.t) goto L5;
        YYLinearLayout r0 = this.d.l;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.createGroup");
        com.yy.weight.extensions.k.E(r0);
        if (this.p == false) goto L16;
        RecycleImageView r1 = this.d.m;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.createPostIv");
        com.yy.weight.extensions.k.Y(r1);
        return;
    L16:
        return;
    L5:
        if (com.yy.hiyo.bbs.base.bean.x0.a.a(this.r, 16) == true) goto L7;
    L9:
        YYLinearLayout r2 = this.d.l;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.createGroup");
        com.yy.weight.extensions.k.E(r2);
    L10:
        RecycleImageView r3 = this.d.m;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.createPostIv");
        com.yy.weight.extensions.k.E(r3);
        return;
    L7:
        if (this.s != FollowState.FOLLOWING) goto L9;
        YYLinearLayout r4 = this.d.l;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.createGroup");
        com.yy.weight.extensions.k.Y(r4);
        goto L10
    }

    public final int getCurrentIndex() {
        return this.q;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.bbs.base.callback.q
    public void h() {
        this.b.aK();
    }

    @Override // com.yy.hiyo.bbs.base.callback.q
    public void i() {
        this.b.wu();
    }

    @Override // com.yy.appbase.common.event.b
    public void ne(@NotNull com.yy.appbase.common.event.a r1, @Nullable Map<String, ? extends Object> r2) {
        Intrinsics.checkNotNullParameter(r1, "event");
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable com.yy.framework.core.y r5) {
        boolean r0 = true;
        if (r5 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L10;
        this.b.ij();
        return;
    L10:
        if (r5 != null) goto L12;
    L14:
        r0 = false;
    L15:
        if (r0 == false) goto L19;
        Vd(r5);
        return;
    L19:
        return;
    L12:
        if (r5.a != a1.a.m()) goto L14;
    L5:
        if (r5.a != a1.a.u()) goto L7;
        r2 = true;
        goto L8
    }

    public final void onAttach() {
        com.yy.framework.core.z r0 = com.yy.framework.core.z.i();
        a1 r1 = a1.a;
        r0.p(r1.u(), this);
        com.yy.framework.core.z.i().p(r1.m(), this);
    }

    public final void onDetached() {
        com.yy.framework.core.z r0 = com.yy.framework.core.z.i();
        a1 r1 = a1.a;
        r0.t(r1.u(), this);
        com.yy.framework.core.z.i().t(r1.m(), this);
    }

    public final void onPageHide() {
        com.yy.framework.core.v.r().e(com.yy.appbase.a.C0726a.p, Boolean.FALSE);
    }

    public final void onPageShow() {
        com.yy.framework.core.v.r().e(com.yy.appbase.a.C0726a.p, Boolean.TRUE);
        if (this.d.m.getVisibility() != 0) goto L6;
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.appbase.notify.a.o0, this.d.m));
        return;
    }

    public final void setCreatePostIcon(@Nullable String r3) {
        if (r3 == null) goto L5;
        com.yy.base.imageloader.g.R(this.d.m, r3, R.drawable.icon_create_post);
        return;
    }

    public final void setFollowState(@NotNull FollowState r5) {
        Intrinsics.checkNotNullParameter(r5, "followState");
        this.s = r5;
        CheckedTextView r0 = this.d.F;
        int r6 = a.a[r5.ordinal()];
        if (r6 != 1) goto L5;
        r0.setText(r0.getContext().getText(R.string.btn_profile_card_follow));
        r0.setChecked(false);
        r0.setClickable(true);
    L12:
        gd();
        return;
    L5:
        if (r6 != 2) goto L7;
        r0.setText(r0.getContext().getText(R.string.btn_profile_card_following));
        r0.setChecked(true);
        r0.setClickable(true);
        PushPermissionTipManager.h(PushPermissionTipManager.Source.BBS_TAG, null, 2, null);
        goto L12
    L7:
        if (r6 != 3) goto L12;
        r0.setClickable(false);
        goto L12
    }

    public final void setJoinedCounts(long r3) {
        this.d.p.setText(x0.l(R.string.title_tag_detail_joined_counts, new Object[]{Long.valueOf(r3)}));
    }

    public final void setTabList(@NotNull List<com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.bean.a> r3) {
        Intrinsics.checkNotNullParameter(r3, "tabDataList");
        if (r3.size() != 0) goto L5;
        return;
    L5:
        CommonStatusLayout r0 = this.d.j;
        if (r0 == null) goto L8;
        r0.hideAllStatus();
    L8:
        CommonStatusLayout r1 = this.d.j;
        if (r1 == null) goto L12;
        com.yy.weight.extensions.k.E(r1);
    L12:
        if (r3.size() != 1) goto L15;
        YYView r2 = this.d.r;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.tabDivider");
        com.yy.weight.extensions.k.E(r2);
        SlidingTabLayout r4 = this.d.s;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.tabLayout");
        com.yy.weight.extensions.k.E(r4);
        YYPlaceHolderView r5 = this.d.k;
        Object r6 = r3.get(0).c();
        Intrinsics.f(r6, "null cannot be cast to non-null type android.view.View");
        r5.c((View) r6);
    L17:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "tag_detail_tab_pg_show").p("tag_id", this.c));
        return;
    L15:
        if (r3.size() <= 1) goto L17;
        setTabView(r3);
        goto L17
    }

    public final void setTagDesc(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "desc");
        this.d.B.setText(r2);
    }

    public final void setTagMode(long r4) {
        this.r = r4;
        if (com.yy.hiyo.bbs.base.bean.x0.a.a(r4, 2) == false) goto L5;
        YYTextView r5 = this.d.G;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.tagGroup");
        com.yy.weight.extensions.k.Y(r5);
        return;
    L5:
        YYTextView r6 = this.d.G;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.tagGroup");
        com.yy.weight.extensions.k.E(r6);
    }

    public final void setTagName(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "name");
        this.d.M.setMaxWidth(w0.j(com.yy.base.g.b) - w0.d(85.0f));
        if (r4.length() <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L9;
        this.d.M.setText(r4);
        setTagDrawable(true);
        return;
    L9:
        return;
    L5:
        r0 = false;
        goto L6
    }

    public final void showLoading() {
    }

    public final void showNoData() {
    }

    public final void xd(@NotNull List<? extends com.yy.hiyo.bbs.base.bean.e0> r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "dataList");
    }

    public final void yd(@Nullable final Long r6, @Nullable String r7, @Nullable String r8) {
        if (r6 == null) goto L5;
        long r2 = r6.longValue();
    L6:
        this.m = r2;
        if (r6 != null) goto L9;
    L16:
        this.d.y.setVisibility(8);
        this.d.A.setVisibility(8);
        this.d.z.setVisibility(8);
        return;
    L9:
        if (r6.longValue() == 0) goto L16;
        if (com.yy.hiyo.bbs.base.bean.x0.a.a(this.r, 2) == false) goto L14;
        this.v = new com.yy.hiyo.bbs.bussiness.tag.bean.l(r6.longValue(), r7, r8);
        return;
    L14:
        this.d.y.setVisibility(0);
        this.d.A.setVisibility(0);
        this.d.z.setVisibility(0);
        this.d.A.setOnClickListener(new z(this, r6));
        this.d.y.setOnClickListener(new a0(this, r6));
        com.yy.base.imageloader.g.R(this.d.y, r8, R.drawable.icon_avatar_default_female);
        this.d.A.setText(getContext().getString(R.string.tips_reply_reply_hint, new Object[]{r7}));
        return;
    L5:
        r2 = 0;
        goto L6
    }
}
