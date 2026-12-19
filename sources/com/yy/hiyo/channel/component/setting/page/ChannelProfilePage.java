package com.yy.hiyo.channel.component.setting.page;

import android.content.Context;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.load.DataSource;
import com.google.android.material.appbar.AppBarLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.unifyconfig.config.GroupChatClassificationData;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYToolBar;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.FontUtils;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.base.bean.ThemeItemBean;
import com.yy.hiyo.channel.base.widget.NinePatchImageView;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.module.main.enter.upgard.UpgardPresenter;
import com.yy.hiyo.mvp.base.PageMvpContext;
import com.yy.weight.YYPlaceHolderView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import moneycom.yy.hiyo.proto.User;
import net.ihago.channel.srv.mgr.FamilyTheme;
import net.ihago.channel.srv.mgr.FamilyThemeInfo;
import net.ihago.money.api.family.FamilyLvConf;
import net.ihago.money.api.family.GetDisbandInfoReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ChannelProfilePage extends YYFrameLayout {

    @NotNull
    private final AppCompatActivity a;

    @NotNull
    private final com.yy.hiyo.channel.component.setting.callback.k b;

    @NotNull
    private final com.yy.framework.core.ui.e0 c;

    @NotNull
    private final com.yy.hiyo.channel.databinding.f2 d;

    @NotNull
    private final kotlin.j f;

    @NotNull
    private final kotlin.j g;

    @NotNull
    private final kotlin.j h;

    @NotNull
    private final kotlin.j i;

    @NotNull
    private final PageMvpContext j;
    private boolean k;
    private me.drakeet.multitype.f l;

    @Nullable
    private com.yy.hiyo.channel.component.setting.manager.d m;

    @NotNull
    private List<com.yy.hiyo.channel.module.main.enter.upgard.bean.a> n;

    @Nullable
    private ChannelDetailInfo o;
    private int p;

    @Nullable
    private com.yy.hiyo.channel.component.setting.widget.c q;

    @Nullable
    private com.yy.hiyo.channel.component.setting.callback.g r;
    private long s;
    private boolean t;

    public static final class a implements com.yy.hiyo.channel.component.setting.manager.d.b {
        final /* synthetic */ ChannelDetailInfo a;

        a(ChannelDetailInfo r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.setting.manager.d.b
        public void a() {
            this.a.dynamicInfo.newPostCount.q(0);
        }
    }

    public static final class b extends BaseItemBinder<com.yy.hiyo.channel.component.setting.data.i, com.yy.hiyo.channel.component.setting.adapter.viewholder.c> {
        final /* synthetic */ ChannelProfilePage b;

        b(ChannelProfilePage r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(com.yy.hiyo.channel.component.setting.data.i r0, ChannelProfilePage r1, View r2) {
            s(r0, r1, r2);
        }

        private static final void s(com.yy.hiyo.channel.component.setting.data.i r2, ChannelProfilePage r3, View r4) {
            Intrinsics.checkNotNullParameter(r2, "$item");
            Intrinsics.checkNotNullParameter(r3, "this$0");
            if (r2.d() != 2) goto L5;
            ChannelProfilePage.qd(r3).dw();
            return;
        L5:
            UserInfoKS r5 = r2.c().c();
            if (r5 == null) goto L10;
            long r0 = Long.valueOf(r5.uid).longValue();
            ChannelProfilePage.qd(r3).AK(r0);
            return;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            r((com.yy.hiyo.channel.component.setting.adapter.viewholder.c) r1, (com.yy.hiyo.channel.component.setting.data.i) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.channel.component.setting.data.i r2) {
            r((com.yy.hiyo.channel.component.setting.adapter.viewholder.c) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        protected void r(@NotNull com.yy.hiyo.channel.component.setting.adapter.viewholder.c r3, @NotNull final com.yy.hiyo.channel.component.setting.data.i r4) {
            Intrinsics.checkNotNullParameter(r3, "holder");
            Intrinsics.checkNotNullParameter(r4, "item");
            super.l(r3, r4);
            if (r4.d() != 2) goto L5;
            ChannelProfilePage.qd(this.b).Eg();
        L5:
            final ChannelProfilePage r0 = this.b;
            r3.u(new l1(r4, r0));
        }

        @NotNull
        protected com.yy.hiyo.channel.component.setting.adapter.viewholder.c t(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.layout_item_channel_setting_member);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(\n        …                        )");
            return new com.yy.hiyo.channel.component.setting.adapter.viewholder.c(r5);
        }
    }

    public static final class c implements com.hiyo.hgimage.api.g {
        final /* synthetic */ ChannelProfilePage a;

        c(ChannelProfilePage r1) {
            this.a = r1;
        }

        public void a(@Nullable Drawable r1, boolean r2, @Nullable DataSource r3) {
            ChannelProfilePage.pd(this.a).H0.setBackground(r1);
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
            YYTextView r3 = ChannelProfilePage.pd(this.a).H0;
            Intrinsics.checkNotNullExpressionValue(r3, "binding.tvActiveCer");
            com.yy.weight.extensions.k.E(r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Object r1, boolean r2, DataSource r3) {
            a((Drawable) r1, r2, r3);
        }
    }

    @SourceDebugExtension
    public static final class d implements com.yy.appbase.callback.b<List<? extends FamilyTheme>> {
        final /* synthetic */ ChannelDetailInfo a;
        final /* synthetic */ ChannelProfilePage b;

        d(ChannelDetailInfo r1, ChannelProfilePage r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(List<? extends FamilyTheme> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@NotNull List<FamilyTheme> r8, @NotNull Object... r9) {
            Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r9, "ext");
            ChannelDetailInfo r10 = this.a;
            Iterator<T> r11 = r8.iterator();
        L3:
            boolean r1 = true;
            String r2 = null;
            if (r11.hasNext() == false) goto L14;
            Object r0 = r11.next();
            Integer r4 = ((FamilyTheme) r0).first_type.type;
            int r5 = r10.baseInfo.firstType;
            if (r4 != null) goto L9;
        L11:
            boolean r6 = false;
        L12:
            if (r6 == false) goto L3;
        L15:
            FamilyTheme r3 = (FamilyTheme) r0;
            if (r3 == null) goto L35;
            List<FamilyThemeInfo> r12 = r3.second_types;
            if (r12 == null) goto L35;
            ChannelDetailInfo r13 = this.a;
            Iterator<T> r14 = r12.iterator();
        L21:
            if (r14.hasNext() == false) goto L31;
            Object r7 = r14.next();
            Integer r15 = ((FamilyThemeInfo) r7).type;
            int r16 = r13.baseInfo.secondType;
            if (r15 != null) goto L26;
        L28:
            boolean r17 = false;
        L29:
            if (r17 == false) goto L21;
        L32:
            FamilyThemeInfo r18 = (FamilyThemeInfo) r7;
            if (r18 == null) goto L35;
            String r19 = r18.name;
        L36:
            String r20 = "";
            if (r19 != null) goto L40;
            r19 = "";
        L40:
            if (r19.length() != 0) goto L42;
            boolean r21 = true;
        L43:
            if (r21 == false) goto L52;
            if (r3 == null) goto L48;
            FamilyThemeInfo r22 = r3.first_type;
            if (r22 == null) goto L48;
            r2 = r22.name;
        L48:
            if (r2 == null) goto L51;
            r20 = r2;
        L51:
            r19 = r20;
        L52:
            com.yy.base.logger.m.l("ChannelProfilePage", "updateFamilySetting firstType " + this.a.baseInfo.firstType + ", secondType " + this.a.baseInfo.secondType + ", familyName=" + r19, new Object[0]);
            if (r19.length() > 0) goto L56;
            r1 = false;
        L56:
            if (r1 == false) goto L69;
            ChannelProfilePage.pd(this.b).u.setText(r19);
            return;
        L69:
            return;
        L42:
            r21 = false;
            goto L43
        L26:
            if (r15.intValue() != r16) goto L28;
            r17 = true;
            goto L29
        L31:
            r7 = null;
        L35:
            r19 = null;
            goto L36
        L9:
            if (r4.intValue() != r5) goto L11;
            r6 = true;
            goto L12
        L14:
            r0 = null;
            goto L15
        }
    }

    public ChannelProfilePage(@NotNull AppCompatActivity r3, @NotNull com.yy.hiyo.channel.component.setting.callback.k r4, @NotNull com.yy.framework.core.ui.e0 r5) {
        Intrinsics.checkNotNullParameter(r3, "mContext");
        Intrinsics.checkNotNullParameter(r4, "uiCallback");
        Intrinsics.checkNotNullParameter(r5, "panelLayer");
        super(r3);
        this.a = r3;
        this.b = r4;
        this.c = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.databinding.f2 r8 = com.yy.hiyo.channel.databinding.f2.c(r7, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…filePageBinding::inflate)");
        this.d = r8;
        LazyThreadSafetyMode r9 = LazyThreadSafetyMode.NONE;
        this.f = kotlin.k.a(r9, ChannelProfilePage$blackBackDrawable$2.INSTANCE);
        this.g = kotlin.k.a(r9, ChannelProfilePage$whiteBackDrawable$2.INSTANCE);
        this.h = kotlin.k.a(r9, ChannelProfilePage$blackShareDrawable$2.INSTANCE);
        this.i = kotlin.k.a(r9, ChannelProfilePage$whiteShareDrawable$2.INSTANCE);
        this.j = PageMvpContext.k.c(this);
        this.n = new ArrayList();
        this.p = -1;
        Cd();
        initView();
        yd();
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "set_pg_post_model_show"));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r10 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r8 = com.yy.hiyo.channel.databinding.f2.c(r10, this, true);
        goto L7
    }

    public static /* synthetic */ void Ac(ChannelProfilePage r0, View r1) {
        pf(r0, r1);
    }

    private final void Ae() {
        if (this.b.ql() < 10) goto L6;
        YYRelativeLayout r0 = this.d.R;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.levelDashboardRl");
        com.yy.weight.extensions.k.Y(r0);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "data_board_show").p("room_id", this.b.e()).p("user_role", String.valueOf(this.b.ql())));
        return;
    }

    public static /* synthetic */ void Bc(ChannelProfilePage r0, View r1) {
        Vd(r0, r1);
    }

    private final void Be() {
        if (this.b.ql() < 10) goto L6;
        YYRelativeLayout r0 = this.d.U;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.levelRl");
        com.yy.weight.extensions.k.Y(r0);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "channel_level_set_show").p("room_id", this.b.e()).p("channel_level", String.valueOf(this.s)).p("user_role", String.valueOf(this.b.ql())));
        return;
    }

    public static /* synthetic */ void Cc(ChannelProfilePage r0, View r1) {
        ie(r0, r1);
    }

    private final void Cd() {
        this.d.b.addOnOffsetChangedListener(new y0(this));
        this.d.A.setContentScrimColor(com.yy.base.utils.x0.b(R.color.white));
        this.d.A.setTitle("");
        this.d.D0.setTitle("");
        this.d.c.setOnClickListener(new z0(this));
        this.d.C0.setOnClickListener(new a1(this));
    }

    private static final void Dd(ChannelProfilePage r3, AppBarLayout r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r4 == null) goto L10;
        float r6 = Math.abs(r5 * 1.0f) / r4.getTotalScrollRange();
        float r0 = 1 - r6;
        r3.d.G.setAlpha(r0);
        r3.d.w.setAlpha(r0);
        r3.d.O.setAlpha(r0);
        r3.d.E0.setAlpha(r6);
        double r7 = r6;
        RecycleImageView r8 = r3.d.c;
        if (r7 <= 0.5d) goto L7;
        r8.setImageDrawable(r3.getBlackBackDrawable());
        RecycleImageView r9 = r3.d.C0;
        Drawable r10 = r3.getBlackShareDrawable();
    L8:
        r9.setImageDrawable(r10);
        return;
    L7:
        r8.setImageDrawable(r3.getWhiteBackDrawable());
        r9 = r3.d.C0;
        r10 = r3.getWhiteShareDrawable();
        goto L8
    }

    public static /* synthetic */ void Ec(ChannelProfilePage r0, View r1) {
        Gd(r0, r1);
    }

    public static /* synthetic */ void Fc(ChannelProfilePage r0, ChannelDetailInfo r1, View r2) {
        cf(r0, r1, r2);
    }

    private static final void Fd(ChannelProfilePage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b.onBack();
    }

    private static final void Gd(ChannelProfilePage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b.Or();
    }

    public static /* synthetic */ void Ic(ChannelProfilePage r0, View r1) {
        Kd(r0, r1);
    }

    public static /* synthetic */ void Jc(ChannelProfilePage r0, View r1) {
        Zd(r0, r1);
    }

    private static final void Je(ChannelProfilePage r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "channel_certification_icon_click\n").p("room_id", r2.b.e()).p("user_role", String.valueOf(r2.b.ql())));
    }

    public static /* synthetic */ void Kc(ChannelProfilePage r0, long r1, int r3, View r4) {
        ze(r0, r1, r3, r4);
    }

    private static final void Kd(ChannelProfilePage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b.qf();
    }

    private static final void Ld(ChannelProfilePage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Xe(!r0.k);
        r0.b.Sc(r0.k);
    }

    public static /* synthetic */ void Mc(ChannelProfilePage r0, View r1) {
        re(r0, r1);
    }

    private static final void Md(ChannelProfilePage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Cf();
        r0.b.ZI();
    }

    public static /* synthetic */ void Nc(ChannelProfilePage r0, View r1) {
        oe(r0, r1);
    }

    public static /* synthetic */ void Oc(ChannelProfilePage r0, View r1) {
        de(r0, r1);
    }

    private static final void Od(ChannelProfilePage r0, int r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.d.X.hideAllStatus();
        r0.b.UB();
    }

    private static final void Pd(final ChannelProfilePage r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.b.FH(new ChannelProfilePage$initView$11$1(r1));
        com.yy.hiyo.channel.cbase.channelhiido.a.a.x();
    }

    private static final void Qd(ChannelProfilePage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b.du();
    }

    public static /* synthetic */ void Sc(ChannelProfilePage r0, View r1) {
        be(r0, r1);
    }

    private static final void Sd(ChannelProfilePage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b.Jd();
    }

    public static /* synthetic */ void Tc(ChannelProfilePage r0, View r1) {
        fe(r0, r1);
    }

    public static /* synthetic */ void Uc(ChannelProfilePage r0, View r1) {
        ce(r0, r1);
    }

    private static final void Ud(ChannelProfilePage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b.Qe();
    }

    public static /* synthetic */ void Vc(ChannelProfilePage r0, int r1) {
        Od(r0, r1);
    }

    private static final void Vd(ChannelProfilePage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b.G8();
    }

    private static final void Ve(UpgardPresenter r2, ChannelProfilePage r3, View r4) {
        Intrinsics.checkNotNullParameter(r2, "$upgardPresenter");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        RoomTrack.INSTANCE.reportMoveEnterClick();
        r2.wf(r3.a, r3.n, r3.c, r3.o);
    }

    private static final void Wd(ChannelProfilePage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b.VM();
    }

    private static final void Xd(ChannelProfilePage r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        RecycleImageView r3 = r1.d.F;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.editNameIv");
        if (r3.getVisibility() != 0) goto L5;
        boolean r4 = true;
    L6:
        if (r4 == false) goto L9;
        r1.b.VM();
        return;
    L9:
        return;
    L5:
        r4 = false;
        goto L6
    }

    public static /* synthetic */ void Yc(UpgardPresenter r0, ChannelProfilePage r1, View r2) {
        Ve(r0, r1, r2);
    }

    private static final void Zd(ChannelProfilePage r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.yylite.commonbase.hiido.a r4 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "disband_group_click");
        ChannelDetailInfo r0 = r2.o;
        if (r0 == null) goto L7;
        ChannelInfo r1 = r0.baseInfo;
        if (r1 == null) goto L7;
        String r5 = r1.getChannelId();
    L8:
        com.yy.yylite.commonbase.hiido.i.O(r4.p("room_id", r5));
        r2.b.Wg();
        return;
    L7:
        r5 = null;
        goto L8
    }

    public static /* synthetic */ void ad(ChannelProfilePage r0, View r1) {
        Qd(r0, r1);
    }

    public static /* synthetic */ void bd(ChannelProfilePage r0, View r1) {
        Md(r0, r1);
    }

    private static final void be(ChannelProfilePage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b.Na();
    }

    private final void bf(final ChannelDetailInfo r5) {
        this.d.E0.setText(r5.baseInfo.name);
        this.d.H.setText(r5.baseInfo.name);
        this.d.B.setOnClickListener(new l0(this, r5));
        String r0 = r5.baseInfo.cvid;
        Intrinsics.checkNotNullExpressionValue(r0, "detailInfo.baseInfo.cvid");
        if (r0.length() <= 0) goto L5;
        boolean r1 = true;
    L7:
        if (r1 == false) goto L15;
        YYTextView r2 = this.d.x;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.channelIdTv");
        if (r2.getVisibility() == 0) goto L11;
        r2.setVisibility(0);
    L11:
        RecycleImageView r3 = this.d.B;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.copyIdIv");
        if (r3.getVisibility() == 0) goto L14;
        r3.setVisibility(0);
    L14:
        this.d.x.setText("ID: " + r5.baseInfo.cvid);
        return;
    L15:
        YYTextView r6 = this.d.x;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.channelIdTv");
        if (r6.getVisibility() == 8) goto L18;
        r6.setVisibility(8);
    L18:
        RecycleImageView r7 = this.d.B;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.copyIdIv");
        if (r7.getVisibility() == 8) goto L23;
        r7.setVisibility(8);
        return;
    L23:
        return;
    L5:
        r1 = false;
        goto L7
    }

    public static /* synthetic */ void cd(ChannelProfilePage r0, View r1) {
        ge(r0, r1);
    }

    private static final void ce(ChannelProfilePage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b.d6();
    }

    private static final void cf(ChannelProfilePage r0, ChannelDetailInfo r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$detailInfo");
        com.yy.hiyo.channel.component.setting.callback.k r3 = r0.b;
        String r4 = r1.baseInfo.cvid;
        Intrinsics.checkNotNullExpressionValue(r4, "detailInfo.baseInfo.cvid");
        r3.Vq(r4);
    }

    public static /* synthetic */ void dd(ChannelProfilePage r0, View r1) {
        sf(r0, r1);
    }

    private static final void de(ChannelProfilePage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b.yb();
    }

    public static /* synthetic */ void ed(ChannelProfilePage r0, View r1) {
        kf(r0, r1);
    }

    private static final void ee(ChannelProfilePage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b.KJ();
    }

    private static final void fe(ChannelProfilePage r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.b.Fb();
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "data_board_click").p("room_id", r2.b.e()).p("user_role", String.valueOf(r2.b.ql())));
    }

    public static /* synthetic */ void gc(ChannelProfilePage r0, AppBarLayout r1, int r2) {
        Dd(r0, r1, r2);
    }

    public static /* synthetic */ void gd(ChannelProfilePage r0, View r1) {
        Xd(r0, r1);
    }

    private static final void ge(ChannelProfilePage r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.b.If();
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "channel_level_set_click").p("room_id", r2.b.e()).p("channel_level", String.valueOf(r2.s)).p("user_role", String.valueOf(r2.b.ql())));
    }

    private final YYPlaceHolderView getBbsHolderView() {
        YYPlaceHolderView r0 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.bbsHolderView");
        return r0;
    }

    private final Drawable getBlackBackDrawable() {
        return (Drawable) this.f.getValue();
    }

    private final Drawable getBlackShareDrawable() {
        return (Drawable) this.h.getValue();
    }

    private final Drawable getWhiteBackDrawable() {
        return (Drawable) this.g.getValue();
    }

    private final Drawable getWhiteShareDrawable() {
        return (Drawable) this.i.getValue();
    }

    private final void gf(int r3) {
        com.yy.hiyo.channel.component.setting.widget.c r0 = this.q;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r3 < 5) goto L7;
        boolean r4 = true;
    L8:
        r0.w3(r4);
        return;
    L7:
        r4 = false;
        goto L8
    }

    public static /* synthetic */ void hc(ChannelProfilePage r0, View r1) {
        se(r0, r1);
    }

    public static /* synthetic */ void hd(ChannelProfilePage r0, View r1) {
        rf(r0, r1);
    }

    private static final void he(ChannelProfilePage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b.j9();
    }

    public static /* synthetic */ void id(ChannelProfilePage r0, View r1) {
        he(r0, r1);
    }

    private static final void ie(ChannelProfilePage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b.UE();
    }

    private final void initView() {
        this.d.p0.setOnClickListener(new w0(this));
        this.d.n.setOnClickListener(new e0(this));
        this.d.h0.setOnClickListener(new j0(this));
        this.d.e0.setOnClickListener(new k0(this));
        this.d.y.setOnClickListener(new m0(this));
        this.d.x0.setOnClickListener(new n0(this));
        this.d.v0.setOnClickListener(new o0(this));
        this.d.k0.setOnClickListener(new p0(this));
        this.d.m0.setOnClickListener(new q0(this));
        this.d.X.setRequestCallback(new r0(this));
        this.d.G0.setOnClickListener(new e1(this));
        this.d.s.setOnClickListener(new f1(this));
        this.d.t0.setOnClickListener(new g1(this));
        this.d.O.setOnClickListener(new h1(this));
        this.d.C.setOnClickListener(new i1(this));
        this.d.F.setOnClickListener(new j1(this));
        this.d.G.setOnClickListener(new k1(this));
        this.d.D.setOnClickListener(new b0(this));
        this.d.j.setOnClickListener(new c0(this));
        this.d.f.setOnClickListener(new d0(this));
        this.d.a0.setOnClickListener(new f0(this));
        this.d.L0.setOnClickListener(new g0(this));
        this.d.R.setOnClickListener(new h0(this));
        this.d.U.setOnClickListener(new i0(this));
        com.yy.hiyo.channel.cbase.channelhiido.a.a.E4(String.valueOf(this.b.ql()));
    }

    public static /* synthetic */ void jc(ChannelProfilePage r0, View r1) {
        Wd(r0, r1);
    }

    public static /* synthetic */ void kd(ChannelProfilePage r0, View r1) {
        Je(r0, r1);
    }

    private static final void kf(ChannelProfilePage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b.Du();
    }

    public static /* synthetic */ void lc(ChannelProfilePage r0, View r1) {
        Fd(r0, r1);
    }

    private final void lf(View r3, List<String> r4, float r5, float r6) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r7 = r4.iterator();
    L4:
        if (r7.hasNext() == false) goto L6;
        r0.add(Integer.valueOf(com.yy.base.utils.i.e((String) r7.next())));
        goto L4
    L6:
        GradientDrawable r8 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, kotlin.collections.r.T0(r0));
        r8.setCornerRadii(new float[]{r5, r5, r5, r5, r6, r6, r6, r6});
        r3.setBackground(r8);
    }

    public static /* synthetic */ void mc(ChannelProfilePage r0, View r1) {
        ee(r0, r1);
    }

    private final void mf(List<User> r6) {
        int r0 = r6.size();
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L15;
        if (r2 != 0) goto L6;
        com.yy.base.imageloader.g.Q(this.d.I.g.b.b.getCircleImageView(), r6.get(r2).avatar);
        this.d.I.g.b.b().setVisibility(0);
        RecycleImageView r3 = this.d.I.g.b.c;
        int r4 = R.drawable.icon_crown_1;
    L13:
        r3.setImageDrawable(com.yy.base.utils.x0.e(r4));
    L14:
        r2 = r2 + 1;
        goto L3
    L6:
        if (r2 != 1) goto L8;
        com.yy.base.imageloader.g.Q(this.d.I.g.c.b.getCircleImageView(), r6.get(r2).avatar);
        this.d.I.g.c.b().setVisibility(0);
        r3 = this.d.I.g.c.c;
        r4 = R.drawable.icon_crown_2;
        goto L13
    L8:
        if (r2 != 2) goto L14;
        com.yy.base.imageloader.g.Q(this.d.I.g.d.b.getCircleImageView(), r6.get(r2).avatar);
        this.d.I.g.d.b().setVisibility(0);
        r3 = this.d.I.g.d.c;
        r4 = R.drawable.icon_crown_3;
        goto L13
    }

    public static /* synthetic */ void od(ChannelProfilePage r0, View r1) {
        Ud(r0, r1);
    }

    private static final void oe(ChannelProfilePage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b.C7();
    }

    public static /* synthetic */ void pc(ChannelProfilePage r0, View r1) {
        Ld(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.databinding.f2 pd(ChannelProfilePage r0) {
        return r0.d;
    }

    private static final void pe(ChannelProfilePage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b.Bs();
    }

    private static final void pf(ChannelProfilePage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b.Xb();
    }

    public static /* synthetic */ void qc(ChannelProfilePage r0, View r1) {
        Sd(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.component.setting.callback.k qd(ChannelProfilePage r0) {
        return r0.b;
    }

    private static final void qf(ChannelProfilePage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b.W8();
    }

    private final void rd() {
        ChannelDetailInfo r0 = this.o;
        boolean r1 = true;
        if (r0 == null) goto L9;
        ChannelInfo r2 = r0.baseInfo;
        if (r2 == null) goto L9;
        if (r2.isCrawler() != true) goto L9;
    L10:
        if (r1 == false) goto L13;
        this.d.p0.setVisibility(8);
        this.d.s.setVisibility(8);
        this.d.x0.setVisibility(8);
        this.d.f.setVisibility(8);
        this.d.L0.setVisibility(8);
        this.d.e0.setVisibility(8);
        this.d.G0.setVisibility(8);
        this.d.y.setVisibility(8);
        this.d.a0.setVisibility(8);
        YYPlaceHolderView r3 = this.d.A0;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.settingNickMemberPlaceHolder");
        zd(r3);
        return;
    L13:
        return;
    L9:
        r1 = false;
        goto L10
    }

    private static final void re(ChannelProfilePage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b.Pg();
    }

    private static final void rf(ChannelProfilePage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b.Mi();
    }

    private static final void se(ChannelProfilePage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b.t7();
    }

    private static final void sf(ChannelProfilePage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b.yg();
    }

    public static /* synthetic */ void uc(ChannelProfilePage r0, View r1) {
        Pd(r0, r1);
    }

    private final SpannableStringBuilder vd(String r9, String r10, String r11) {
        SpannableStringBuilder r0 = new SpannableStringBuilder(r9);
        r0.setSpan(new ForegroundColorSpan(com.yy.base.utils.i.e(r10)), kotlin.text.h.h0(r9, r11, 0, false, 6, null), kotlin.text.h.h0(r9, r11, 0, false, 6, null) + r11.length(), 18);
        return r0;
    }

    public static /* synthetic */ void wc(ChannelProfilePage r0, View r1) {
        pe(r0, r1);
    }

    public static /* synthetic */ void xc(ChannelProfilePage r0, View r1) {
        qf(r0, r1);
    }

    private final void xd(ChannelDetailInfo r5) {
        if (this.t == false) goto L5;
        return;
    L5:
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        com.yy.hiyo.channel.component.setting.manager.d r0 = new com.yy.hiyo.channel.component.setting.manager.d(r1, this.p, r5, getBbsHolderView());
        this.m = r0;
        r0.l(new a(r5));
        this.d.G0.setVisibility(8);
        xf(this.b.ql(), true);
        androidx.lifecycle.t<Integer> r6 = r5.dynamicInfo.newPostCount;
        Intrinsics.checkNotNullExpressionValue(r6, "info.dynamicInfo.newPostCount");
        r6.j(com.yy.hiyo.mvp.base.x.c.a(this), new com.yy.hiyo.mvp.base.a.o(new ChannelProfilePage$initBbs$$inlined$observe$1(this)));
    }

    private final void xe(final long r6, final int r8, String r9) {
        if (r6 <= 0) goto L9;
        YYTextView r0 = this.d.I0;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.tvLevel");
        com.yy.weight.extensions.k.Y(r0);
        this.d.I0.setText(com.yy.base.utils.x0.l(R.string.level, new Object[]{String.valueOf(r6)}));
        if (r8 < 10) goto L7;
        this.d.I0.setOnClickListener(new b1(this, r6, r8));
    L7:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "channel_level_icon_show").p("room_id", this.b.e()).p("channel_level", String.valueOf(r6)).p("user_role", String.valueOf(r8)));
        NinePatchImageView r7 = this.d.o0;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.ninePatchIv");
        NinePatchImageView.r(r7, r9, 0, 2, null);
        return;
    }

    private final void xf(int r2, boolean r3) {
        if (r2 != 15) goto L6;
        if (r3 == false) goto L6;
        YYRelativeLayout r4 = this.d.t0;
        int r5 = 0;
    L7:
        r4.setVisibility(r5);
        return;
    L6:
        r4 = this.d.t0;
        r5 = 8;
        goto L7
    }

    private final void yd() {
        me.drakeet.multitype.f r0 = new me.drakeet.multitype.f();
        this.l = r0;
        r0.w(com.yy.hiyo.channel.component.setting.data.i.class, new b(this));
        YYRecyclerView r1 = this.d.Y;
        me.drakeet.multitype.f r2 = this.l;
        if (r2 != null) goto L5;
        Intrinsics.x("mMumberAdapter");
        r2 = null;
    L5:
        r1.setAdapter(r2);
        GridLayoutManager r3 = new GridLayoutManager(getContext(), 1, 0, false);
        this.d.Y.setLayoutManager(r3);
    }

    private final void yf(long r6, long r8, String r10) {
        YYTextView r0 = this.d.I.m;
        String r9 = com.yy.base.utils.p1.o(com.yy.base.utils.x0.k(R.string.family_lv_percent), new Object[]{Long.valueOf(r6), Long.valueOf(r8)});
        Intrinsics.checkNotNullExpressionValue(r9, "format(\n                …targetScore\n            )");
        r0.setText(vd(r9, r10, String.valueOf(r6)));
    }

    private final void zd(YYPlaceHolderView r4) {
        if (this.q != null) goto L5;
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        this.q = new com.yy.hiyo.channel.component.setting.widget.c(r1);
    L5:
        com.yy.hiyo.channel.component.setting.widget.c r0 = this.q;
        Intrinsics.e(r0);
        r4.c(r0);
    }

    private static final void ze(ChannelProfilePage r2, long r3, int r5, View r6) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.b.If();
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "channel_level_icon_click").p("room_id", r2.b.e()).p("channel_level", String.valueOf(r3)).p("user_role", String.valueOf(r5)));
    }

    public final void Af(int r3) {
        YYTextView r0 = this.d.c0;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.mRobotListNum");
        if (r0.getVisibility() != 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L11;
        if (r3 <= 0) goto L9;
        this.d.c0.setText(String.valueOf(r3));
        return;
    L9:
        this.d.c0.setText("");
        return;
    L11:
        return;
    L5:
        r1 = false;
        goto L6
    }

    public final void Bd(@NotNull ChannelDetailInfo r7) {
        Intrinsics.checkNotNullParameter(r7, "info");
        this.o = r7;
        if (TextUtils.isEmpty(r7.baseInfo.announcement) == true) goto L9;
        this.d.q0.setVisibility(0);
        if (r7.baseInfo.announcement.length() <= 40) goto L7;
        YYTextView r0 = this.d.q0;
        StringBuilder r3 = new StringBuilder();
        String r4 = r7.baseInfo.announcement;
        Intrinsics.checkNotNullExpressionValue(r4, "info.baseInfo.announcement");
        String r1 = r4.substring(0, 40);
        Intrinsics.checkNotNullExpressionValue(r1, "this as java.lang.String…ing(startIndex, endIndex)");
        r3.append(r1);
        r3.append("...");
        String r2 = r3.toString();
    L8:
        r0.setText(r2);
        goto L9
    L7:
        r0 = this.d.q0;
        r2 = r7.baseInfo.announcement;
    L9:
        ChannelInfo r5 = r7.baseInfo;
        if (r5 == null) goto L12;
        m759if(r5.isPrivate);
    L12:
        bf(r7);
        hf(r7);
        r7.baseInfo.tag.inflate(new ChannelProfilePage$initSettingPage$2(this));
        xd(r7);
        rd();
        Ye(r7.baseInfo.chatBg);
        Bf();
    }

    public final void Bf() {
        if (com.yy.base.utils.g.e() == false) goto L5;
        YYRelativeLayout r0 = this.d.l0;
        int r1 = 0;
    L6:
        r0.setVisibility(r1);
        return;
    L5:
        r0 = this.d.l0;
        r1 = 8;
        goto L6
    }

    public final void Cf() {
        boolean r0 = com.yy.base.utils.d1.g("key_channel_show_debug_info_view", false);
        YYImageView r1 = this.d.m0;
        if (r0 == false) goto L5;
        int r2 = R.drawable.icon_on;
    L6:
        r1.setImageDrawable(com.yy.base.utils.x0.e(r2));
        return;
    L5:
        r2 = R.drawable.icon_off;
        goto L6
    }

    public final void De() {
        this.t = true;
        YYConstraintLayout r0 = this.d.h0;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.memberContainer");
        com.yy.weight.extensions.k.E(r0);
        com.yy.weight.extensions.k.E(getBbsHolderView());
        com.yy.hiyo.proto.p0.a r1 = com.yy.hiyo.proto.p0.a;
        Object r2 = net.ihago.money.api.family.c.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r2, "T::class.java.newInstance()");
        GetDisbandInfoReq r3 = new GetDisbandInfoReq.Builder().fid(this.b.e()).build();
        Intrinsics.checkNotNullExpressionValue(r3, "Builder().fid(uiCallback.getChannelId()).build()");
        ((net.ihago.money.api.family.c) ((com.yy.hiyo.proto.l) r2)).a(r3).a().a(new ChannelProfilePage$setNewFamily$1(this));
    }

    public final void Df(boolean r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "tagName");
        YYTextView r0 = this.d.F0;
        if (r0 == null) goto L6;
        r0.setText((CharSequence) CommonExtensionsKt.y(r4, '#' + r5, com.yy.base.utils.x0.k(R.string.short_tips_bbs_topic_not_connect)));
    L6:
        com.yy.hiyo.channel.cbase.channelhiido.a.a.y();
    }

    public final void Ee() {
        this.d.j.setVisibility(0);
    }

    public final void Ef(int r6, int r7) {
        this.p = r6;
        if (r6 != 5) goto L5;
        this.d.j0.setVisibility(0);
        RecycleImageView r8 = this.d.F;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.editNameIv");
        if (r8.getVisibility() == 8) goto L19;
        r8.setVisibility(8);
    L19:
        this.d.v0.setVisibility(0);
        YYPlaceHolderView r9 = this.d.A0;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.settingNickMemberPlaceHolder");
        zd(r9);
        sd(false);
    L20:
        com.yy.hiyo.channel.component.setting.callback.g r10 = this.r;
        if (r10 == null) goto L25;
        com.yy.hiyo.channel.component.setting.widget.c r0 = this.q;
        if (r0 == null) goto L25;
        Intrinsics.e(r10);
        r0.setCallback(r10);
    L25:
        xf(r6, true);
        com.yy.base.logger.m.l("ChannelProfilePage", "updateChannelNickSettingStatus roleType:%s", new Object[]{Integer.valueOf(r6)});
        gf(r6);
        rd();
        return;
    L5:
        if (r6 != 10) goto L7;
        this.d.e0.setVisibility(0);
        this.d.x0.setVisibility(0);
        this.d.j0.setVisibility(0);
        this.d.f.setVisibility(8);
        RecycleImageView r11 = this.d.F;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.editNameIv");
        if (r11.getVisibility() == 8) goto L15;
        r11.setVisibility(8);
    L15:
        this.d.v0.setVisibility(0);
        YYPlaceHolderView r12 = this.d.A0;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.settingNickMemberPlaceHolder");
        zd(r12);
        sd(true);
        goto L20
    L7:
        if (r6 == 15) goto L9;
        YYPlaceHolderView r13 = this.d.A0;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.settingNickMemberPlaceHolder");
        zd(r13);
        setJoinVisible(true);
        goto L20
    L9:
        this.d.e0.setVisibility(0);
        this.d.x0.setVisibility(8);
        this.d.j0.setVisibility(0);
        this.d.f.setVisibility(8);
        YYPlaceHolderView r14 = this.d.B0;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.settingNickOwnerPlaceHolder");
        zd(r14);
        this.d.y.setVisibility(0);
        RecycleImageView r15 = this.d.F;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.editNameIv");
        if (r15.getVisibility() == 0) goto L20;
        r15.setVisibility(0);
        goto L20
    }

    public final void Fe(boolean r2) {
        if (r2 == false) goto L4;
        RecycleImageView r3 = this.d.r;
        int r0 = 0;
    L5:
        r3.setVisibility(r0);
        return;
    L4:
        r3 = this.d.r;
        r0 = 8;
        goto L5
    }

    public final void Ff(boolean r2) {
        RecycleImageView r0 = this.d.C0;
        if (r2 == false) goto L5;
        int r3 = 0;
    L6:
        r0.setVisibility(r3);
        return;
    L5:
        r3 = 8;
        goto L6
    }

    public final void Ie(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "medalIcon");
        YYTextView r0 = this.d.H0;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.tvActiveCer");
        com.yy.weight.extensions.k.Y(r0);
        this.d.H0.setText(com.yy.base.utils.x0.k(R.string.tip_active_certification));
        com.yy.base.imageloader.g.a0(getContext(), r3, new c(this));
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "channel_certification_icon_show").p("room_id", this.b.e()).p("user_role", String.valueOf(this.b.ql())));
        this.d.H0.setOnClickListener(new s0(this));
    }

    public final void Ke(boolean r2) {
        if (r2 == false) goto L5;
        YYTextView r3 = this.d.I.k;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.familyContiner.tvFamilyVault");
        com.yy.weight.extensions.k.Y(r3);
        return;
    L5:
        YYTextView r4 = this.d.I.k;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.familyContiner.tvFamilyVault");
        com.yy.weight.extensions.k.E(r4);
    }

    public final void Le(boolean r3) {
        YYRelativeLayout r0 = this.d.a0;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.mRobotLayout");
        if (r3 == false) goto L8;
        if (r0.getVisibility() == 0) goto L10;
        r0.setVisibility(0);
    L10:
        rd();
        return;
    L8:
        if (r0.getVisibility() == 8) goto L10;
        r0.setVisibility(8);
        goto L10
    }

    public final void Oe(boolean r3) {
        RecycleImageView r0 = this.d.m;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.briefPointIv");
        if (r3 == false) goto L5;
        int r4 = 0;
    L6:
        r0.setVisibility(r4);
        return;
    L5:
        r4 = 8;
        goto L6
    }

    public final void Pe(boolean r3) {
        RecycleImageView r0 = this.d.Q;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.levelDashboardPointIv");
        if (r3 == false) goto L5;
        int r4 = 0;
    L6:
        r0.setVisibility(r4);
        return;
    L5:
        r4 = 8;
        goto L6
    }

    public final void Re(boolean r3) {
        RecycleImageView r0 = this.d.T;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.levelPointIv");
        if (r3 == false) goto L5;
        int r4 = 0;
    L6:
        r0.setVisibility(r4);
        return;
    L5:
        r4 = 8;
        goto L6
    }

    public final void Se() {
        this.d.X.showError();
    }

    public final void Te(int r2) {
        com.yy.hiyo.channel.component.setting.manager.d r0 = this.m;
        if (r0 == null) goto L6;
        r0.m(r2);
        return;
    }

    public final void Ue(@Nullable ChannelDetailInfo r2, @NotNull List<com.yy.hiyo.channel.module.main.enter.upgard.bean.a> r3) {
        Intrinsics.checkNotNullParameter(r3, "mutableList");
        this.o = r2;
        this.n = r3;
        YYLinearLayout r4 = this.d.J0;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.upgardLayout");
        com.yy.weight.extensions.k.Y(r4);
        com.yy.hiyo.channel.utils.g.a(this.d.J0, com.yy.base.utils.w0.d(20.0f));
        final UpgardPresenter r5 = (UpgardPresenter) this.j.getPresenter(UpgardPresenter.class);
        this.d.K0.setOnClickListener(new c1(r5, this));
        r5.uf(new d1(this));
    }

    public final void Xe(boolean r2) {
        this.k = r2;
        YYImageView r0 = this.d.k0;
        if (r2 == false) goto L5;
        int r3 = R.drawable.icon_on;
    L6:
        r0.setImageDrawable(com.yy.base.utils.x0.e(r3));
        return;
    L5:
        r3 = R.drawable.icon_off;
        goto L6
    }

    public final void Ye(@Nullable String r2) {
        com.yy.base.imageloader.g.Q(this.d.i, r2);
    }

    public final void Ze(@Nullable GroupChatClassificationData r2) {
        if (r2 == null) goto L5;
        this.d.u.setText(r2.getName());
        return;
    }

    public final void af(@NotNull ChannelDetailInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "info");
        this.o = r2;
        com.yy.hiyo.channel.component.setting.manager.d r0 = this.m;
        if (r0 == null) goto L6;
        r0.o(r2);
        return;
    }

    public final void df(long r2, @NotNull String r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.ICON);
        this.s = r2;
        xe(r2, r5, r4);
        this.d.W.setText(com.yy.base.utils.x0.l(R.string.level, new Object[]{String.valueOf(r2)}));
        Be();
        Ae();
    }

    public final void ef(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "name");
        this.d.E0.setText(r2);
        this.d.H.setText(r2);
    }

    public final void ff(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "channelNick");
        com.yy.hiyo.channel.component.setting.widget.c r0 = this.q;
        if (r0 == null) goto L6;
        r0.v3(r2);
        return;
    }

    public final boolean getCategoryRedPointVisible() {
        if (this.d.r.getVisibility() != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @NotNull
    public final RecycleImageView getChannelCoverView() {
        RecycleImageView r0 = this.d.C;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.coverIv");
        return r0;
    }

    @NotNull
    public final View getOffsetView() {
        YYToolBar r0 = this.d.D0;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.toolBar");
        return r0;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void hf(@NotNull ChannelDetailInfo r3) {
        Intrinsics.checkNotNullParameter(r3, "info");
        int r4 = this.b.ql();
        if (r4 != 10) goto L5;
    L9:
        YYRelativeLayout r5 = this.d.L0;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.voiceRoomPermissionRl");
        if (r5.getVisibility() == 0) goto L12;
        r5.setVisibility(0);
    L12:
        rd();
        return;
    L5:
        if (r4 == 15) goto L9;
        YYRelativeLayout r6 = this.d.L0;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.voiceRoomPermissionRl");
        if (r6.getVisibility() == 8) goto L12;
        r6.setVisibility(8);
        goto L12
    }

    public final void hideLoading() {
        this.d.X.hideLoading();
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    public final void m759if(boolean r2) {
        if (r2 == false) goto L4;
        YYTextView r3 = this.d.z;
        int r0 = R.string.title_channel_type_private;
    L5:
        r3.setText(com.yy.base.utils.x0.k(r0));
        return;
    L4:
        r3 = this.d.z;
        r0 = R.string.title_channel_type_public;
        goto L5
    }

    public final void jf() {
        this.d.v.setVisibility(0);
        this.d.v.setOnClickListener(new a0(this));
        sd(false);
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        List<GroupChatClassificationData> r1 = r0.Z5();
        String r2 = null;
        if (r1 == null) goto L14;
        Iterator<T> r3 = r1.iterator();
    L6:
        if (r3.hasNext() == false) goto L10;
        Object r4 = r3.next();
        if (((GroupChatClassificationData) r4).isFamily() == false) goto L6;
    L11:
        GroupChatClassificationData r5 = (GroupChatClassificationData) r4;
        if (r5 == null) goto L14;
        r2 = r5.getName();
        goto L14
    L10:
        r4 = null;
    L14:
        this.d.u.setText(r2);
        ChannelDetailInfo r6 = this.o;
        if (r6 == null) goto L17;
        r0.tJ(new d(r6, this));
    L17:
        this.d.G0.setVisibility(8);
    }

    public final void nf(@NotNull com.yy.hiyo.channel.base.bean.a0 r11, @NotNull List<FamilyLvConf> r12) {
        Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r12, "config");
        Iterator<FamilyLvConf> r13 = r12.iterator();
        FamilyLvConf r0 = null;
        FamilyLvConf r3 = null;
    L3:
        boolean r4 = false;
    L5:
        if (r13.hasNext() == false) goto L11;
        FamilyLvConf r5 = r13.next();
        if (Intrinsics.c(r5.lv, r11.a().lv) == false) goto L9;
        r0 = r5;
        r4 = true;
        goto L5
    L9:
        if (r4 == false) goto L3;
        r3 = r5;
        goto L3
    L11:
        Integer r14 = r11.a().rank;
        if (r14 != null) goto L15;
    L17:
        YYTextView r15 = this.d.I.n;
        String r6 = com.yy.base.utils.p1.o(com.yy.base.utils.x0.k(R.string.family_rank_month), new Object[]{r11.a().rank});
    L18:
        r15.setText(r6);
        if (r0 == null) goto L24;
        com.yy.base.imageloader.g.Q(this.d.I.d, r0.icon);
        this.d.I.i.setText(r0.name);
        FontUtils.d(this.d.I.m, FontUtils.a(getContext(), FontUtils.FontType.HagoNumber));
        GradientDrawable r16 = new GradientDrawable();
        r16.setCornerRadius(com.yy.base.utils.w0.d(5.0f));
        r16.setColor(com.yy.base.utils.i.e(r0.base_color));
        Drawable r7 = this.d.I.h.getProgressDrawable();
        Intrinsics.f(r7, "null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
        ((LayerDrawable) r7).setDrawableByLayerId(android.R.id.progress, new ClipDrawable(r16, 8388611, 1));
        YYView r17 = this.d.I.b;
        Intrinsics.checkNotNullExpressionValue(r17, "binding.familyContiner.bgBig");
        List<String> r1 = r0.big_bg_colors;
        Intrinsics.checkNotNullExpressionValue(r1, "curLvConfig.big_bg_colors");
        lf(r17, r1, com.yy.base.utils.w0.d(10.0f), com.yy.base.utils.w0.d(10.0f));
        if (r3 == null) goto L23;
        Long r2 = r11.a().score;
        Intrinsics.checkNotNullExpressionValue(r2, "data.familyInfo.score");
        long r8 = r2.longValue();
        Long r9 = r3.score;
        Intrinsics.checkNotNullExpressionValue(r9, "nextLvConfig.score");
        long r10 = r9.longValue();
        String r18 = r0.base_color;
        Intrinsics.checkNotNullExpressionValue(r18, "curLvConfig.base_color");
        yf(r8, r10, r18);
        this.d.I.h.setProgress((int) ((r11.a().score.longValue() / r3.score.longValue()) * 100));
        goto L24
    L23:
        Long r19 = r11.a().score;
        Intrinsics.checkNotNullExpressionValue(r19, "data.familyInfo.score");
        long r20 = r19.longValue();
        Long r21 = r0.score;
        Intrinsics.checkNotNullExpressionValue(r21, "curLvConfig.score");
        long r22 = r21.longValue();
        String r23 = r0.base_color;
        Intrinsics.checkNotNullExpressionValue(r23, "curLvConfig.base_color");
        yf(r20, r22, r23);
        this.d.I.h.setVisibility(8);
        this.d.I.l.setVisibility(0);
    L24:
        mf(r11.b());
        this.d.I.b.setOnClickListener(new t0(this));
        this.d.I.j.setOnClickListener(new u0(this));
        this.d.I.k.setOnClickListener(new v0(this));
        this.d.I.c.setOnClickListener(new x0(this));
        return;
    L15:
        if (r14.intValue() != 0) goto L17;
        r15 = this.d.I.n;
        r6 = com.yy.base.utils.p1.o(com.yy.base.utils.x0.k(R.string.family_rank_month), new Object[]{com.yy.base.utils.x0.k(R.string.family_not_in_rank)});
        goto L18
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.setSupportActionBar(null);
    }

    public final void sd(boolean r2) {
        this.d.s.setEnabled(r2);
        YYImageView r0 = this.d.q;
        if (r2 == false) goto L5;
        int r3 = 0;
    L6:
        r0.setVisibility(r3);
        return;
    L5:
        r3 = 4;
        goto L6
    }

    public final void setAllChannelMemberCount(long r2) {
        this.d.Z.setText(String.valueOf(r2));
    }

    public final void setFamilyViewVisible(boolean r2) {
        YYConstraintLayout r0 = this.d.I.b();
        if (r2 == false) goto L5;
        int r3 = 0;
    L6:
        r0.setVisibility(r3);
        return;
    L5:
        r3 = 8;
        goto L6
    }

    public final void setJoinVisible(boolean r2) {
        YYTextView r0 = this.d.O;
        if (r2 == false) goto L5;
        int r3 = 0;
    L6:
        r0.setVisibility(r3);
        return;
    L5:
        r3 = 8;
        goto L6
    }

    public final void setManagementPointVisibility(int r2) {
        this.d.f0.setVisibility(r2);
    }

    public final void setMemberMigrateVisible(boolean r2) {
        YYTextView r0 = this.d.i0;
        if (r2 == false) goto L5;
        int r3 = 0;
    L6:
        r0.setVisibility(r3);
        return;
    L5:
        r3 = 8;
        goto L6
    }

    public final void setMembersListVisibility(int r2) {
        this.d.Y.setVisibility(r2);
        this.d.Z.setVisibility(r2);
        this.d.d0.setVisibility(r2);
    }

    public final void setNickSettingViewCallback(@NotNull com.yy.hiyo.channel.component.setting.callback.g r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.r = r2;
    }

    public final void showLoading() {
        this.d.X.showLoading();
    }

    public final void tf(@NotNull List<com.yy.hiyo.channel.component.setting.data.i> r4) {
        Intrinsics.checkNotNullParameter(r4, "memberList");
        me.drakeet.multitype.f r0 = this.l;
        me.drakeet.multitype.f r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("mMumberAdapter");
        r0 = null;
    L5:
        r0.y(r4);
        me.drakeet.multitype.f r5 = this.l;
        if (r5 != null) goto L8;
        Intrinsics.x("mMumberAdapter");
    L9:
        r1.notifyDataSetChanged();
        return;
    L8:
        r1 = r5;
        goto L9
    }

    public final boolean ue() {
        RecycleImageView r0 = this.d.Q;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.levelDashboardPointIv");
        if (r0.getVisibility() != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final void uf(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.CONTENT);
        if (r5.length() <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        this.d.q0.setVisibility(0);
    L10:
        if (r5.length() <= 40) goto L12;
        YYTextView r1 = this.d.q0;
        StringBuilder r3 = new StringBuilder();
        String r6 = r5.substring(0, 40);
        Intrinsics.checkNotNullExpressionValue(r6, "this as java.lang.String…ing(startIndex, endIndex)");
        r3.append(r6);
        r3.append("...");
        r5 = r3.toString();
    L13:
        r1.setText(r5);
        return;
    L12:
        r1 = this.d.q0;
        goto L13
    L8:
        this.d.q0.setVisibility(8);
        goto L10
    L5:
        r0 = false;
        goto L6
    }

    public final void vf(boolean r6) {
        com.yy.hiyo.channel.component.setting.widget.c r0 = this.q;
        if (r0 == null) goto L5;
        r0.y3(r6);
    L5:
        me.drakeet.multitype.f r1 = this.l;
        me.drakeet.multitype.f r2 = null;
        if (r1 != null) goto L8;
        Intrinsics.x("mMumberAdapter");
        r1 = null;
    L8:
        List<?> r3 = r1.s();
        Intrinsics.checkNotNullExpressionValue(r3, "mMumberAdapter.items");
        Iterator<T> r4 = r3.iterator();
    L10:
        if (r4.hasNext() == false) goto L17;
        Object r5 = r4.next();
        if ((r5 instanceof com.yy.hiyo.channel.component.setting.data.i) == false) goto L10;
        ChannelUser r7 = ((com.yy.hiyo.channel.component.setting.data.i) r5).c().a();
        if (r7 == null) goto L10;
        r7.isShowChannelNick = r6;
        goto L10
    L17:
        me.drakeet.multitype.f r8 = this.l;
        if (r8 != null) goto L20;
        Intrinsics.x("mMumberAdapter");
    L21:
        r2.notifyDataSetChanged();
        return;
    L20:
        r2 = r8;
        goto L21
    }

    public final void wd() {
        com.yy.hiyo.channel.component.setting.manager.d r0 = this.m;
        if (r0 == null) goto L6;
        r0.j();
        return;
    }

    public final boolean we() {
        RecycleImageView r0 = this.d.T;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.levelPointIv");
        if (r0.getVisibility() != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final void wf(@Nullable ThemeItemBean r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.getThemeId() == (-1)) goto L8;
        com.yy.base.imageloader.g.R(this.d.d, r3.getUrl(), R.drawable.icon_default_photo);
        return;
    }

    public final void zf(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "tips");
        if (r4.length() != 0) goto L5;
        boolean r0 = true;
    L7:
        if (r0 == false) goto L9;
        YYLinearLayout r5 = this.d.z0;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.riskTipsLayout");
        com.yy.weight.extensions.k.E(r5);
        return;
    L9:
        YYLinearLayout r1 = this.d.z0;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.riskTipsLayout");
        com.yy.weight.extensions.k.Y(r1);
        YYTextView r2 = this.d.y0;
        r2.setMarqueeRepeatLimit(-1);
        r2.setSingleLine(true);
        r2.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        r2.setText(r4);
        r2.setSelected(true);
        return;
    L5:
        r0 = false;
        goto L7
    }
}
