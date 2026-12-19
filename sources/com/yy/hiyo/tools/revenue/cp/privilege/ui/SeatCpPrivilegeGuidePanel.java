package com.yy.hiyo.tools.revenue.cp.privilege.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import biz.UserInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.weight.extensions.k;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class SeatCpPrivilegeGuidePanel extends l {

    @NotNull
    private final com.yy.hiyo.tools.revenue.cp.privilege.callback.a a;

    @NotNull
    private final View b;
    private YYTextView c;
    private YYTextView d;
    private YYImageView f;
    private CircleImageView g;
    private CircleImageView h;
    private RecycleImageView i;
    private YYTextView j;
    private YYTextView k;
    private RecycleImageView l;
    private CpMicEffectPreview m;

    @Nullable
    private GiftItemInfo n;

    @Nullable
    private com.yy.hiyo.cp.base.bean.cpmicprivilege.b o;

    public static final class a extends l.f {
        final /* synthetic */ SeatCpPrivilegeGuidePanel a;

        a(SeatCpPrivilegeGuidePanel r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void o9(@Nullable l r1) {
            super.o9(r1);
            this.a.getCallback().onHide();
        }
    }

    public SeatCpPrivilegeGuidePanel(@NotNull Context r4, @NotNull com.yy.hiyo.tools.revenue.cp.privilege.callback.a r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "callback");
        super(r4);
        this.a = r5;
        RecycleImageView r0 = null;
        View r6 = View.inflate(r4, R.layout.layout_seat_privilege_guide_panel, null);
        Intrinsics.checkNotNullExpressionValue(r6, "inflate(context, R.layou…vilege_guide_panel, null)");
        this.b = r6;
        setContent(r6);
        ViewGroup.LayoutParams r7 = r6.getLayoutParams();
        Intrinsics.f(r7, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams r8 = (RelativeLayout.LayoutParams) r7;
        r8.width = -1;
        r8.height = -2;
        r8.addRule(12);
        r6.setLayoutParams(r8);
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
        setCanHideOutside(false);
        initView();
        YYTextView r9 = this.k;
        if (r9 != null) goto L5;
        Intrinsics.x("titleTv");
        r9 = null;
    L5:
        FontUtils.FontType r1 = FontUtils.FontType.ROBOTO_BOLD;
        FontUtils.d(r9, FontUtils.b(r1));
        YYTextView r10 = this.j;
        if (r10 != null) goto L8;
        Intrinsics.x("sendTv");
        r10 = null;
    L8:
        FontUtils.d(r10, FontUtils.b(r1));
        YYTextView r11 = this.d;
        if (r11 != null) goto L11;
        Intrinsics.x("mPriceTv");
        r11 = null;
    L11:
        FontUtils.d(r11, FontUtils.b(FontUtils.FontType.HagoNumber));
        DyResLoader r12 = DyResLoader.a;
        RecycleImageView r2 = this.l;
        if (r2 != null) goto L14;
        Intrinsics.x("bgImg");
    L15:
        com.yy.hiyo.dyres.inner.d r3 = com.yy.hiyo.tools.revenue.a.k;
        Intrinsics.checkNotNullExpressionValue(r3, "icon_cp_mic_effect_panel_bg");
        r12.f(r0, r3);
        r6.setOnClickListener(new d());
        setListener(new a(this));
        return;
    L14:
        r0 = r2;
        goto L15
    }

    public static /* synthetic */ void U(View r0) {
        V(r0);
    }

    private static final void V(View r0) {
    }

    public static final /* synthetic */ com.yy.hiyo.cp.base.bean.cpmicprivilege.b W(SeatCpPrivilegeGuidePanel r0) {
        return r0.o;
    }

    public static final /* synthetic */ GiftItemInfo X(SeatCpPrivilegeGuidePanel r0) {
        return r0.n;
    }

    public static final /* synthetic */ void Y(SeatCpPrivilegeGuidePanel r0, boolean r1) {
        r0.hide(r1);
    }

    private final void initView() {
        View r0 = findViewById(R.id.content_tv);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.content_tv)");
        this.c = (YYTextView) r0;
        View r1 = findViewById(R.id.right_tv);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.right_tv)");
        this.d = (YYTextView) r1;
        View r2 = findViewById(R.id.cp_invite_my_avatar_iv);
        Intrinsics.checkNotNullExpressionValue(r2, "findViewById(R.id.cp_invite_my_avatar_iv)");
        this.g = (CircleImageView) r2;
        View r3 = findViewById(R.id.cp_inviter_avatar_iv);
        Intrinsics.checkNotNullExpressionValue(r3, "findViewById(R.id.cp_inviter_avatar_iv)");
        this.h = (CircleImageView) r3;
        View r4 = findViewById(R.id.send_tv);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.send_tv)");
        this.j = (YYTextView) r4;
        View r5 = findViewById(R.id.gift_img);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.gift_img)");
        this.i = (RecycleImageView) r5;
        View r6 = findViewById(R.id.title_tv);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.title_tv)");
        this.k = (YYTextView) r6;
        View r7 = findViewById(R.id.cpMicEffectPreview);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.cpMicEffectPreview)");
        this.m = (CpMicEffectPreview) r7;
        View r8 = findViewById(R.id.bg_image);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.bg_image)");
        this.l = (RecycleImageView) r8;
        View r9 = findViewById(R.id.btn_bg_img);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.btn_bg_img)");
        this.f = (YYImageView) r9;
        DyResLoader r10 = DyResLoader.a;
        RecycleImageView r11 = this.l;
        if (r11 != null) goto L5;
        Intrinsics.x("bgImg");
        r11 = null;
    L5:
        com.yy.hiyo.dyres.inner.d r12 = com.yy.hiyo.tools.revenue.a.k;
        Intrinsics.checkNotNullExpressionValue(r12, "icon_cp_mic_effect_panel_bg");
        r10.f(r11, r12);
        YYImageView r13 = this.f;
        if (r13 != null) goto L8;
        Intrinsics.x("jumpImg");
        YYImageView r14 = null;
    L9:
        k.k(r14, 0, new AnonymousClass1(this), 1, null);
        return;
    L8:
        r14 = r13;
        goto L9
    }

    public final void Z(@NotNull com.yy.hiyo.cp.base.bean.cpmicprivilege.b r8, @Nullable GiftItemInfo r9, @NotNull com.yy.hiyo.tools.revenue.cp.privilege.data.a r10) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r10, "res");
        this.o = r8;
        this.n = r9;
        long r0 = com.yy.hiyo.wallet.base.revenue.gift.c.o(r9);
        YYTextView r2 = this.d;
        YYTextView r3 = null;
        if (r2 != null) goto L5;
        Intrinsics.x("mPriceTv");
        r2 = null;
    L5:
        r2.setText(String.valueOf(r0));
        CircleImageView r1 = this.g;
        if (r1 != null) goto L8;
        Intrinsics.x("leftAvatarIv");
        r1 = null;
    L8:
        UserInfo r4 = r8.d();
        if (r4 == null) goto L11;
        String r5 = r4.avatar;
    L12:
        float r6 = 72;
        g.D(r1, r5, w0.d(r6), w0.d(r6), R.drawable.icon_avatar_default_male);
        CircleImageView r7 = this.h;
        if (r7 != null) goto L15;
        Intrinsics.x("rightAvatarIv");
        r7 = null;
    L15:
        UserInfo r11 = r8.c();
        if (r11 == null) goto L18;
        String r12 = r11.avatar;
    L19:
        g.D(r7, r12, w0.d(r6), w0.d(r6), R.drawable.icon_avatar_default_male);
        RecycleImageView r13 = this.i;
        if (r13 != null) goto L22;
        Intrinsics.x("giftImg");
        r13 = null;
    L22:
        if (r9 == null) goto L24;
        String r14 = r9.getStaticIcon();
    L25:
        float r15 = 32;
        g.C(r13, r14, w0.d(r15), w0.d(r15));
        CpMicEffectPreview r16 = this.m;
        if (r16 != null) goto L28;
        Intrinsics.x("cpMicEffectPreview");
        r16 = null;
    L28:
        r16.setData(r10);
        YYTextView r17 = this.k;
        if (r17 != null) goto L31;
        Intrinsics.x("titleTv");
        r17 = null;
    L31:
        Object[] r18 = new Object[1];
        if (r9 == null) goto L34;
        String r19 = r9.getName();
    L35:
        r18[0] = r19;
        r17.setText(x0.l(R.string.tips_cp_mic_effect_guide_title, r18));
        YYTextView r20 = this.c;
        if (r20 != null) goto L38;
        Intrinsics.x("mContentTv");
    L39:
        r3.setText(x0.l(R.string.tips_cp_mic_effect_guide, new Object[]{Integer.valueOf((int) (r8.a() / ((long) 60)))}));
        return;
    L38:
        r3 = r20;
        goto L39
    L34:
        r19 = null;
        goto L35
    L24:
        r14 = null;
        goto L25
    L18:
        r12 = null;
        goto L19
    L11:
        r5 = null;
        goto L12
    }

    public final void b0(@NotNull e0 r2) {
        Intrinsics.checkNotNullParameter(r2, "layer");
        if (isShowing() == false) goto L5;
        return;
    L5:
        r2.xc(this, true);
    }

    @NotNull
    public final com.yy.hiyo.tools.revenue.cp.privilege.callback.a getCallback() {
        return this.a;
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
