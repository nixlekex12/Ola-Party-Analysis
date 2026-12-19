package com.yy.hiyo.tools.revenue.cp;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import biz.ESexType;
import biz.UserInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.w0;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.cp.base.bean.e;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.weight.extensions.k;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class CpGiftGuidePanel extends l {

    @NotNull
    private final d a;

    @NotNull
    private final View b;
    private YYTextView c;
    private YYTextView d;
    private YYImageView f;
    private YYImageView g;
    private CircleImageView h;
    private CircleImageView i;
    private YYTextView j;
    private YYTextView k;
    private YYTextView l;
    private YYTextView m;
    private RecycleImageView n;
    private RecycleImageView o;
    private YYImageView p;
    private YYImageView q;
    private RecycleImageView r;
    private RecycleImageView s;

    @Nullable
    private GiftItemInfo t;

    @Nullable
    private e u;

    public CpGiftGuidePanel(@NotNull Context r3, @NotNull d r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "callback");
        super(r3);
        this.a = r4;
        RecycleImageView r0 = null;
        View r5 = View.inflate(r3, R.layout.layout_cp_gift_guide, null);
        Intrinsics.checkNotNullExpressionValue(r5, "inflate(context, R.layou…yout_cp_gift_guide, null)");
        this.b = r5;
        setContent(r5);
        ViewGroup.LayoutParams r6 = r5.getLayoutParams();
        Intrinsics.f(r6, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams r7 = (RelativeLayout.LayoutParams) r6;
        r7.width = -1;
        r7.height = w0.d(360.0f);
        r7.addRule(12);
        r5.setLayoutParams(r7);
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
        setCanHideOutside(false);
        initView();
        YYTextView r8 = this.j;
        if (r8 != null) goto L5;
        Intrinsics.x("leftNickTv");
        r8 = null;
    L5:
        FontUtils.FontType r9 = FontUtils.FontType.ROBOTO_MEDIUM;
        FontUtils.d(r8, FontUtils.b(r9));
        YYTextView r10 = this.k;
        if (r10 != null) goto L8;
        Intrinsics.x("rightNickTv");
        r10 = null;
    L8:
        FontUtils.d(r10, FontUtils.b(r9));
        YYTextView r11 = this.m;
        if (r11 != null) goto L11;
        Intrinsics.x("titleTv");
        r11 = null;
    L11:
        FontUtils.FontType r12 = FontUtils.FontType.ROBOTO_BOLD;
        FontUtils.d(r11, FontUtils.b(r12));
        YYTextView r13 = this.l;
        if (r13 != null) goto L14;
        Intrinsics.x("sendTv");
        r13 = null;
    L14:
        FontUtils.d(r13, FontUtils.b(r12));
        DyResLoader r14 = DyResLoader.a;
        RecycleImageView r15 = this.o;
        if (r15 != null) goto L17;
        Intrinsics.x("bgImg");
    L18:
        com.yy.hiyo.dyres.inner.d r16 = com.yy.hiyo.tools.revenue.a.g;
        Intrinsics.checkNotNullExpressionValue(r16, "icon_cp_guide_bg");
        r14.f(r0, r16);
        return;
    L17:
        r0 = r15;
        goto L18
    }

    public static final /* synthetic */ e U(CpGiftGuidePanel r0) {
        return r0.u;
    }

    public static final /* synthetic */ GiftItemInfo V(CpGiftGuidePanel r0) {
        return r0.t;
    }

    public static final /* synthetic */ void W(CpGiftGuidePanel r0, boolean r1) {
        r0.hide(r1);
    }

    private final void initView() {
        View r0 = findViewById(R.id.content_tv);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.content_tv)");
        this.c = (YYTextView) r0;
        View r1 = findViewById(R.id.right_tv);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.right_tv)");
        this.d = (YYTextView) r1;
        View r2 = findViewById(R.id.left_avatar);
        Intrinsics.checkNotNullExpressionValue(r2, "findViewById(R.id.left_avatar)");
        this.h = (CircleImageView) r2;
        View r3 = findViewById(R.id.right_avatar);
        Intrinsics.checkNotNullExpressionValue(r3, "findViewById(R.id.right_avatar)");
        this.i = (CircleImageView) r3;
        View r4 = findViewById(R.id.send_tv);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.send_tv)");
        this.l = (YYTextView) r4;
        View r5 = findViewById(R.id.title_tv);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.title_tv)");
        this.m = (YYTextView) r5;
        View r6 = findViewById(R.id.left_avatar_bg);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.left_avatar_bg)");
        this.r = (RecycleImageView) r6;
        View r7 = findViewById(R.id.right_avatar_bg);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.right_avatar_bg)");
        this.s = (RecycleImageView) r7;
        View r8 = findViewById(R.id.gift_img);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.gift_img)");
        this.n = (RecycleImageView) r8;
        View r9 = findViewById(R.id.bg_image);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.bg_image)");
        this.o = (RecycleImageView) r9;
        View r10 = findViewById(R.id.btn_bg_img);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.btn_bg_img)");
        this.g = (YYImageView) r10;
        View r11 = findViewById(R.id.close_img);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById(R.id.close_img)");
        this.f = (YYImageView) r11;
        View r12 = findViewById(R.id.left_tag);
        Intrinsics.checkNotNullExpressionValue(r12, "findViewById(R.id.left_tag)");
        this.p = (YYImageView) r12;
        View r13 = findViewById(R.id.right_tag);
        Intrinsics.checkNotNullExpressionValue(r13, "findViewById(R.id.right_tag)");
        this.q = (YYImageView) r13;
        View r14 = findViewById(R.id.left_nick);
        Intrinsics.checkNotNullExpressionValue(r14, "findViewById(R.id.left_nick)");
        this.j = (YYTextView) r14;
        View r15 = findViewById(R.id.right_nick);
        Intrinsics.checkNotNullExpressionValue(r15, "findViewById(R.id.right_nick)");
        this.k = (YYTextView) r15;
        YYImageView r16 = this.g;
        if (r16 != null) goto L5;
        Intrinsics.x("jumpImg");
        YYImageView r17 = null;
    L6:
        k.k(r17, 0, new AnonymousClass1(this), 1, null);
        YYImageView r18 = this.f;
        if (r18 != null) goto L9;
        Intrinsics.x("closeImg");
        YYImageView r19 = null;
    L10:
        k.k(r19, 0, new AnonymousClass2(this), 1, null);
        return;
    L9:
        r19 = r18;
        goto L10
    L5:
        r17 = r16;
        goto L6
    }

    public final void X() {
        if (isShowing() == true) goto L5;
        return;
    L5:
        hide(true);
    }

    public final void Y(@NotNull e r12, @Nullable GiftItemInfo r13) {
        Intrinsics.checkNotNullParameter(r12, RemoteMessageConst.DATA);
        this.u = r12;
        this.t = r13;
        YYTextView r0 = this.c;
        String r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("mContentTv");
        r0 = null;
    L5:
        r0.setText(r12.e());
        long r2 = com.yy.hiyo.wallet.base.revenue.gift.c.o(r13);
        YYTextView r3 = this.d;
        if (r3 != null) goto L8;
        Intrinsics.x("mPriceTv");
        r3 = null;
    L8:
        long r4 = 0;
        if (r2 < 0) goto L11;
        StringBuilder r6 = new StringBuilder();
        r6.append(r2);
        r6.append(65289);
        String r5 = r6.toString();
    L12:
        r3.setText(r5);
        RecycleImageView r7 = this.n;
        if (r7 != null) goto L15;
        Intrinsics.x("giftImg");
        r7 = null;
    L15:
        StringBuilder r8 = new StringBuilder();
        if (r13 == null) goto L18;
        String r14 = r13.getStaticIcon();
    L19:
        r8.append(r14);
        r8.append(x1.s(40));
        g.R(r7, r8.toString(), R.drawable.icon_gift_default);
        YYTextView r15 = this.j;
        if (r15 != null) goto L22;
        Intrinsics.x("leftNickTv");
        r15 = null;
    L22:
        UserInfo r9 = r12.c();
        if (r9 == null) goto L25;
        String r10 = r9.nick;
    L26:
        r15.setText(r10);
        UserInfo r16 = r12.c();
        if (r16 == null) goto L31;
        Long r17 = r16.sex;
        if (r17 == null) goto L31;
        long r11 = r17.longValue();
    L32:
        int r18 = (int) r11;
        ESexType r19 = ESexType.ESTFemale;
        if (r18 != r19.getValue()) goto L41;
        YYImageView r110 = this.p;
        if (r110 != null) goto L37;
        Intrinsics.x("leftSex");
        r110 = null;
    L37:
        r110.setImageResource(R.drawable.icon_cp_female);
        DyResLoader r111 = DyResLoader.a;
        RecycleImageView r20 = this.r;
        if (r20 != null) goto L40;
        Intrinsics.x("leftAvatarBg");
        r20 = null;
    L40:
        com.yy.hiyo.dyres.inner.d r21 = com.yy.hiyo.tools.revenue.a.f;
        Intrinsics.checkNotNullExpressionValue(r21, "icon_cp_female_wave_bg");
    L48:
        r111.f(r20, r21);
        YYTextView r112 = this.k;
        if (r112 != null) goto L51;
        Intrinsics.x("rightNickTv");
        r112 = null;
    L51:
        UserInfo r22 = r12.d();
        if (r22 == null) goto L54;
        String r23 = r22.nick;
    L55:
        r112.setText(r23);
        UserInfo r113 = r12.d();
        if (r113 == null) goto L61;
        Long r114 = r113.sex;
        if (r114 == null) goto L61;
        r4 = r114.longValue();
    L61:
        if (((int) r4) != r19.getValue()) goto L69;
        YYImageView r115 = this.q;
        if (r115 != null) goto L65;
        Intrinsics.x("rightSex");
        r115 = null;
    L65:
        r115.setImageResource(R.drawable.icon_cp_female);
        DyResLoader r116 = DyResLoader.a;
        RecycleImageView r24 = this.s;
        if (r24 != null) goto L68;
        Intrinsics.x("rightAvatarBg");
        r24 = null;
    L68:
        com.yy.hiyo.dyres.inner.d r25 = com.yy.hiyo.tools.revenue.a.f;
        Intrinsics.checkNotNullExpressionValue(r25, "icon_cp_female_wave_bg");
    L76:
        r116.f(r24, r25);
        CircleImageView r117 = this.h;
        if (r117 != null) goto L79;
        Intrinsics.x("leftAvatarIv");
        r117 = null;
    L79:
        StringBuilder r26 = new StringBuilder();
        UserInfo r27 = r12.c();
        if (r27 == null) goto L82;
        String r28 = r27.avatar;
    L83:
        r26.append(r28);
        r26.append(x1.s(80));
        g.R(r117, r26.toString(), R.drawable.icon_avatar_default_male);
        CircleImageView r118 = this.i;
        if (r118 != null) goto L86;
        Intrinsics.x("rightAvatarIv");
        r118 = null;
    L86:
        StringBuilder r29 = new StringBuilder();
        UserInfo r119 = r12.d();
        if (r119 == null) goto L89;
        r1 = r119.avatar;
    L89:
        r29.append(r1);
        r29.append(x1.s(80));
        g.R(r118, r29.toString(), R.drawable.icon_avatar_default_female);
        return;
    L82:
        r28 = null;
        goto L83
    L69:
        YYImageView r120 = this.q;
        if (r120 != null) goto L72;
        Intrinsics.x("rightSex");
        r120 = null;
    L72:
        r120.setImageResource(R.drawable.icon_cp_male);
        r116 = DyResLoader.a;
        r24 = this.s;
        if (r24 != null) goto L75;
        Intrinsics.x("rightAvatarBg");
        r24 = null;
    L75:
        r25 = com.yy.hiyo.tools.revenue.a.h;
        Intrinsics.checkNotNullExpressionValue(r25, "icon_cp_male_wave_bg");
        goto L76
    L54:
        r23 = null;
        goto L55
    L41:
        YYImageView r121 = this.p;
        if (r121 != null) goto L44;
        Intrinsics.x("leftSex");
        r121 = null;
    L44:
        r121.setImageResource(R.drawable.icon_cp_male);
        r111 = DyResLoader.a;
        r20 = this.r;
        if (r20 != null) goto L47;
        Intrinsics.x("leftAvatarBg");
        r20 = null;
    L47:
        r21 = com.yy.hiyo.tools.revenue.a.h;
        Intrinsics.checkNotNullExpressionValue(r21, "icon_cp_male_wave_bg");
    L31:
        r11 = 0;
        goto L32
    L25:
        r10 = null;
        goto L26
    L18:
        r14 = null;
        goto L19
    L11:
        r5 = "）";
        goto L12
    }

    public final void Z(@NotNull e0 r2) {
        Intrinsics.checkNotNullParameter(r2, "layer");
        if (isShowing() == false) goto L5;
        return;
    L5:
        r2.xc(this, true);
    }

    @NotNull
    public final d getCallback() {
        return this.a;
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
