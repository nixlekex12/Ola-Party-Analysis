package com.yy.hiyo.bbs.bussiness.discovery.holder;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.util.i0;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.w0;
import com.yy.framework.core.v;
import com.yy.hiyo.bbs.base.bean.c;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseDiscoverHolder<T extends com.yy.hiyo.bbs.base.bean.c> extends BaseItemBinder.a<T> {
    private final int b;
    private final boolean c;

    @NotNull
    private final YYTextView d;

    @NotNull
    private final YYTextView f;
    private final YYTextView g;

    @NotNull
    private final YYImageView h;
    private final YYPlaceHolderView i;

    @NotNull
    private final YYPlaceHolderView j;

    @NotNull
    private final RoundImageView k;

    @NotNull
    private final RoundImageView l;

    @NotNull
    private final YYImageView m;

    @NotNull
    private final YYView n;

    @NotNull
    private final SVGAImageView o;

    @NotNull
    private final RecycleImageView p;

    @NotNull
    private final View q;

    @NotNull
    private final TextView r;

    @NotNull
    private final TextView s;

    @NotNull
    private final TextView t;

    @NotNull
    private final TextView u;

    @NotNull
    private final View v;

    @NotNull
    private final View w;

    @NotNull
    private final RecycleImageView x;

    public BaseDiscoverHolder(@NotNull ViewGroup r11, int r12, boolean r13) {
        Intrinsics.checkNotNullParameter(r11, "parent");
        LayoutInflater r0 = LayoutInflater.from(com.yy.base.g.b);
        if (r13 == false) goto L5;
        int r1 = R.layout.item_discover_people_new_layout;
    L6:
        super(r0.inflate(r1, r11, false));
        this.b = r12;
        this.c = r13;
        View r14 = this.itemView.findViewById(R.id.ageDistanceConstellationTv);
        Intrinsics.checkNotNullExpressionValue(r14, "itemView.findViewById(R.…eDistanceConstellationTv)");
        this.d = (YYTextView) r14;
        View r15 = this.itemView.findViewById(R.id.userNickNameTv);
        Intrinsics.checkNotNullExpressionValue(r15, "itemView.findViewById(R.id.userNickNameTv)");
        this.f = (YYTextView) r15;
        this.g = (YYTextView) this.itemView.findViewById(R.id.recommendReasonTv);
        View r16 = this.itemView.findViewById(R.id.ivSex);
        Intrinsics.checkNotNullExpressionValue(r16, "itemView.findViewById(R.id.ivSex)");
        this.h = (YYImageView) r16;
        this.i = (YYPlaceHolderView) this.itemView.findViewById(R.id.actionHolderView);
        View r17 = this.itemView.findViewById(R.id.contentHolderView);
        Intrinsics.checkNotNullExpressionValue(r17, "itemView.findViewById(R.id.contentHolderView)");
        YYPlaceHolderView r18 = (YYPlaceHolderView) r17;
        this.j = r18;
        View r19 = this.itemView.findViewById(R.id.userAvatarIv);
        Intrinsics.checkNotNullExpressionValue(r19, "itemView.findViewById(R.id.userAvatarIv)");
        RoundImageView r3 = (RoundImageView) r19;
        this.k = r3;
        View r110 = this.itemView.findViewById(R.id.bgContent_stroke);
        Intrinsics.checkNotNullExpressionValue(r110, "itemView.findViewById(R.id.bgContent_stroke)");
        this.l = (RoundImageView) r110;
        View r111 = this.itemView.findViewById(R.id.stateIv);
        Intrinsics.checkNotNullExpressionValue(r111, "itemView.findViewById(R.id.stateIv)");
        this.m = (YYImageView) r111;
        View r112 = this.itemView.findViewById(R.id.placeView);
        Intrinsics.checkNotNullExpressionValue(r112, "itemView.findViewById(R.id.placeView)");
        this.n = (YYView) r112;
        View r113 = this.itemView.findViewById(R.id.svgaPeopleWave);
        Intrinsics.checkNotNullExpressionValue(r113, "itemView.findViewById(R.id.svgaPeopleWave)");
        this.o = (SVGAImageView) r113;
        View r114 = this.itemView.findViewById(R.id.titleRightIcon);
        Intrinsics.checkNotNullExpressionValue(r114, "itemView.findViewById(R.id.titleRightIcon)");
        this.p = (RecycleImageView) r114;
        View r115 = this.itemView.findViewById(R.id.idpl_new_online_layout);
        Intrinsics.checkNotNullExpressionValue(r115, "itemView.findViewById(R.id.idpl_new_online_layout)");
        this.q = r115;
        View r116 = this.itemView.findViewById(R.id.idpl_age);
        Intrinsics.checkNotNullExpressionValue(r116, "itemView.findViewById(R.id.idpl_age)");
        this.r = (TextView) r116;
        View r117 = this.itemView.findViewById(R.id.idpl_dist);
        Intrinsics.checkNotNullExpressionValue(r117, "itemView.findViewById(R.id.idpl_dist)");
        this.s = (TextView) r117;
        View r118 = this.itemView.findViewById(R.id.idpl_offline_time);
        Intrinsics.checkNotNullExpressionValue(r118, "itemView.findViewById(R.id.idpl_offline_time)");
        this.t = (TextView) r118;
        View r119 = this.itemView.findViewById(R.id.idpl_zodiac);
        Intrinsics.checkNotNullExpressionValue(r119, "itemView.findViewById(R.id.idpl_zodiac)");
        this.u = (TextView) r119;
        View r120 = this.itemView.findViewById(R.id.ldpl_d2);
        Intrinsics.checkNotNullExpressionValue(r120, "itemView.findViewById(R.id.ldpl_d2)");
        this.v = r120;
        View r121 = this.itemView.findViewById(R.id.ldpl_d1);
        Intrinsics.checkNotNullExpressionValue(r121, "itemView.findViewById(R.id.ldpl_d1)");
        this.w = r121;
        View r122 = this.itemView.findViewById(R.id.tagIv);
        Intrinsics.checkNotNullExpressionValue(r122, "itemView.findViewById(R.id.tagIv)");
        this.x = (RecycleImageView) r122;
        View r123 = LayoutInflater.from(com.yy.base.g.b).inflate(z(), null, false);
        Intrinsics.checkNotNullExpressionValue(r123, "contentView");
        r18.c(r123);
        if (r18.getLayoutParams().height <= 0) goto L9;
        ViewGroup.LayoutParams r124 = r18.getLayoutParams();
        Intrinsics.f(r124, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        int r125 = w0.d(15.0f);
        ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) r124)).topMargin = r125;
    L9:
        com.yy.weight.extensions.k.k(this.itemView, 0, new AnonymousClass1(this), 1, null);
        com.yy.weight.extensions.k.k(r3, 0, new AnonymousClass2(this), 1, null);
        return;
    L5:
        r1 = R.layout.item_discover_people_layout;
        goto L6
    }

    private final void L(boolean r10) {
        if (this.b != 2) goto L5;
        int r0 = ProfileReportBean.ShowSource.b();
    L9:
        P(r0);
        if (this.b != 6) goto L12;
        int r8 = 29;
    L13:
        com.yy.hiyo.bbs.bussiness.discovery.hiido.b r1 = com.yy.hiyo.bbs.bussiness.discovery.hiido.b.a;
        if (r10 == false) goto L16;
        int r2 = r8;
        r1.e(r2, getData().g(), getData().h().uid, getData().f(), this.b);
        return;
    L16:
        r1.f(getData().f(), getData().h().uid, getData().g(), this.b, r8);
        return;
    L12:
        r8 = 23;
        goto L13
    L5:
        ProfileReportBean.a r3 = ProfileReportBean.ShowSource;
        if (r10 == false) goto L8;
        r0 = r3.p();
        goto L9
    L8:
        r0 = r3.r();
        goto L9
    }

    static /* synthetic */ void M(BaseDiscoverHolder r0, boolean r1, int r2, Object r3) {
        if (r3 != null) goto L9;
        if ((r2 & 1) == 0) goto L6;
        r1 = false;
    L6:
        r0.L(r1);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleClickEvent");
    }

    public static final /* synthetic */ void v(BaseDiscoverHolder r0, boolean r1) {
        r0.L(r1);
    }

    @NotNull
    protected final YYPlaceHolderView A() {
        return this.j;
    }

    @NotNull
    protected final YYImageView B() {
        return this.h;
    }

    @NotNull
    protected final View C() {
        return this.q;
    }

    @NotNull
    protected String D() {
        String r0 = getData().h().nick;
        Intrinsics.checkNotNullExpressionValue(r0, "data.userInfo.nick");
        return r0;
    }

    @NotNull
    protected final YYView E() {
        return this.n;
    }

    @NotNull
    protected final YYImageView F() {
        return this.m;
    }

    @NotNull
    protected final SVGAImageView G() {
        return this.o;
    }

    @NotNull
    protected final RecycleImageView H() {
        return this.x;
    }

    @NotNull
    protected final RecycleImageView I() {
        return this.p;
    }

    public final boolean J() {
        return this.c;
    }

    @NotNull
    protected final RoundImageView K() {
        return this.k;
    }

    protected final void N(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "actionView");
        if (this.i.f() == false) goto L5;
        return;
    L5:
        this.i.c(r2);
    }

    public void O(@NotNull T r12) {
        Intrinsics.checkNotNullParameter(r12, RemoteMessageConst.DATA);
        super.setData(r12);
        com.yy.base.imageloader.g.R(this.k, CommonExtensionsKt.C(r12.h().avatar, 80, 0, false, 6, null), R.drawable.icon_avatar_default_male);
        this.f.setText(D());
        boolean r1 = true;
        if (r12.h().sex != 1) goto L5;
        YYImageView r0 = this.h;
        int r2 = R.drawable.icon_male_round;
    L6:
        r0.setImageResource(r2);
        String r3 = r12.a();
        int r4 = com.yy.base.utils.m.e(r12.h().birthday);
        String r5 = i0.a.a(r12.h().birthday);
        this.d.setVisibility(8);
        this.q.setVisibility(0);
        this.r.setText(String.valueOf(r4));
        boolean r6 = !TextUtils.isEmpty(r3);
        if (r6 == true) goto L9;
        this.s.setText("");
    L11:
        if (r12.d() == false) goto L13;
    L15:
        boolean r7 = false;
    L16:
        TextView r8 = this.t;
        if (r7 == true) goto L19;
        r8.setText("");
    L20:
        if (r7 == true) goto L23;
        if (r6 == true) goto L23;
    L24:
        if (r1 == false) goto L26;
        this.u.setVisibility(0);
        this.u.setText(r5);
    L27:
        if (r6 == false) goto L33;
        this.w.setVisibility(0);
        if (r7 == false) goto L31;
        View r9 = this.v;
    L36:
        r9.setVisibility(0);
    L40:
        String r10 = r12.e();
        if (TextUtils.isEmpty(r10) == false) goto L43;
        YYTextView r11 = this.g;
        Intrinsics.checkNotNullExpressionValue(r11, "recommendReasonTv");
        com.yy.weight.extensions.k.E(r11);
    L45:
        if (r12.d() == false) goto L47;
        this.m.setImageResource(R.drawable.bbs_icon_online);
        com.yy.weight.extensions.k.Y(this.m);
        return;
    L47:
        com.yy.weight.extensions.k.E(this.m);
        return;
    L43:
        this.g.setText(r10);
        YYTextView r13 = this.g;
        Intrinsics.checkNotNullExpressionValue(r13, "recommendReasonTv");
        com.yy.weight.extensions.k.Y(r13);
        goto L45
    L31:
        View r14 = this.v;
    L32:
        r14.setVisibility(8);
        goto L40
    L33:
        this.v.setVisibility(8);
        if (r7 == false) goto L37;
    L35:
        r9 = this.w;
        goto L36
    L37:
        if (r1 == true) goto L35;
        r14 = this.w;
        goto L32
    L26:
        this.u.setVisibility(8);
        this.u.setText("");
    L23:
        r1 = false;
        goto L24
    L19:
        r8.setText(com.yy.hiyo.bbs.base.f.a.c(Long.valueOf(r12.c())));
        goto L20
    L13:
        if (r12.c() <= 0) goto L15;
        r7 = true;
        goto L16
    L9:
        this.s.setText(r3);
        goto L11
    L5:
        r0 = this.h;
        r2 = R.drawable.icon_female_round;
        goto L6
    }

    protected final void P(int r5) {
        ProfileReportBean r0 = new ProfileReportBean();
        r0.setUid(Long.valueOf(getData().h().uid));
        r0.setShowSource(Integer.valueOf(r5));
        r0.setSource(17);
        r0.setPostInfo(null);
        v.r().d(com.yy.framework.core.d.MSG_OPEN_PROFILE_NEW_WINDOW, 1, -1, r0);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        O((com.yy.hiyo.bbs.base.bean.c) r1);
    }

    @Nullable
    protected final View w() {
        return this.i.getContentView();
    }

    @NotNull
    protected final YYTextView x() {
        return this.d;
    }

    @NotNull
    protected final RoundImageView y() {
        return this.l;
    }

    public abstract int z();
}
