package com.yy.hiyo.channel.plugins.radio.fansclub;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYButton;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class g extends com.yy.framework.core.ui.l {

    @Nullable
    private final e0 a;

    @NotNull
    private final GiftItemInfo b;
    private final int c;

    @NotNull
    private final Function2<GiftItemInfo, Integer, Unit> d;

    @NotNull
    private final View f;

    @NotNull
    private final RecycleImageView g;

    @NotNull
    private final YYTextView h;

    @NotNull
    private final RecycleImageView i;

    @NotNull
    private final YYTextView j;

    @NotNull
    private final YYTextView k;

    @NotNull
    private final YYSvgaImageView l;

    /* JADX WARN: Multi-variable type inference failed */
    public g(@NotNull Context r2, @Nullable e0 r3, @NotNull GiftItemInfo r4, int r5, @NotNull Function2<? super GiftItemInfo, ? super Integer, Unit> r6) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r4, "giftInfo");
        Intrinsics.checkNotNullParameter(r6, "listener");
        super(r2);
        this.a = r3;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        View r7 = View.inflate(r2, R.layout.layout_fans_club_send_gift_guide, null);
        Intrinsics.checkNotNullExpressionValue(r7, "inflate(context, R.layou…ub_send_gift_guide, null)");
        this.f = r7;
        setContent(r7);
        ViewGroup.LayoutParams r8 = r7.getLayoutParams();
        Intrinsics.f(r8, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams r9 = (RelativeLayout.LayoutParams) r8;
        r9.width = -1;
        r9.height = w0.d(400.0f);
        r9.addRule(13);
        r7.setLayoutParams(r9);
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
        View r10 = findViewById(R.id.fans_club_guide_avtar_iv);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.fans_club_guide_avtar_iv)");
        this.g = (RecycleImageView) r10;
        View r11 = findViewById(R.id.fans_club_guide_name_tv);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById(R.id.fans_club_guide_name_tv)");
        this.h = (YYTextView) r11;
        View r12 = findViewById(R.id.fans_club_guide_gift_iv);
        Intrinsics.checkNotNullExpressionValue(r12, "findViewById(R.id.fans_club_guide_gift_iv)");
        this.i = (RecycleImageView) r12;
        View r13 = findViewById(R.id.fans_club_guide_gift_name_tv);
        Intrinsics.checkNotNullExpressionValue(r13, "findViewById(R.id.fans_club_guide_gift_name_tv)");
        this.j = (YYTextView) r13;
        View r14 = findViewById(R.id.fans_club_guide_price_tv);
        Intrinsics.checkNotNullExpressionValue(r14, "findViewById(R.id.fans_club_guide_price_tv)");
        this.k = (YYTextView) r14;
        View r15 = findViewById(R.id.fans_club_guide_gift_btn_iv);
        Intrinsics.checkNotNullExpressionValue(r15, "findViewById(R.id.fans_club_guide_gift_btn_iv)");
        this.l = (YYSvgaImageView) r15;
        ((YYImageView) findViewById(R.id.fans_club_guide_close_iv)).setOnClickListener(new e(this));
        ((YYButton) findViewById(R.id.fans_club_guide_gift_btn)).setOnClickListener(new f(this));
        Y();
    }

    public static /* synthetic */ void U(g r0, View r1) {
        W(r0, r1);
    }

    public static /* synthetic */ void V(g r0, View r1) {
        X(r0, r1);
    }

    private static final void W(g r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        e0 r3 = r1.a;
        if (r3 == null) goto L6;
        r3.jc(r1, true);
        return;
    }

    private static final void X(g r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.d.invoke(r2.b, Integer.valueOf(r2.c));
        e0 r4 = r2.a;
        if (r4 == null) goto L6;
        r4.jc(r2, true);
        return;
    }

    private final void Y() {
        DyResLoader r0 = DyResLoader.a;
        YYSvgaImageView r1 = this.l;
        com.yy.hiyo.dyres.inner.d r2 = com.yy.hiyo.channel.plugins.radio.a.f;
        Intrinsics.checkNotNullExpressionValue(r2, "fans_club_guide_anim");
        r0.m(r1, r2, true);
    }

    public final void Z(@NotNull String r2, @NotNull String r3, long r4) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r3, "giftName");
        com.yy.base.imageloader.g.Q(this.i, r2);
        this.j.setText(r3);
        this.k.setText(String.valueOf(r4));
    }

    @NotNull
    public final Function2<GiftItemInfo, Integer, Unit> getListener() {
        return this.d;
    }

    @Nullable
    public final e0 getPanelLayer() {
        return this.a;
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setAvatar(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
        com.yy.base.imageloader.g.Q(this.g, r2);
    }

    public final void setNick(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "nick");
        this.h.setText(r2);
    }
}
