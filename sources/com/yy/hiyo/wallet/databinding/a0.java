package com.yy.hiyo.wallet.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.ui.widget.banner.Banner;
import com.yy.appbase.ui.widget.status.LoadingStatusLayout;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.wallet.prop.common.pannel.expiration.ui.UserGiftExpirationView;
import com.yy.hiyo.wallet.prop.common.pannel.ui.bottom.NewGiftBottomContainer;
import com.yy.hiyo.wallet.prop.common.pannel.ui.decs.NewGiftDecsContainer;
import com.yy.hiyo.wallet.prop.common.pannel.ui.pagecontainer.NewGiftViewPageContainer;
import com.yy.hiyo.wallet.prop.common.pannel.ui.receiver.InnerPKGiftReceiverHeaderView;
import com.yy.hiyo.wallet.prop.common.pannel.ui.receiver.NewGiftReceiverHeaderView;

/* JADX INFO: loaded from: classes9.dex */
public final class a0 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final Banner b;

    @NonNull
    public final YYConstraintLayout c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final NewGiftDecsContainer f;

    @NonNull
    public final NewGiftBottomContainer g;

    @NonNull
    public final YYFrameLayout h;

    @NonNull
    public final NewGiftViewPageContainer i;

    @NonNull
    public final InnerPKGiftReceiverHeaderView j;

    @NonNull
    public final NewGiftReceiverHeaderView k;

    @NonNull
    public final YYLinearLayout l;

    @NonNull
    public final LoadingStatusLayout m;

    @NonNull
    public final YYTextView n;

    @NonNull
    public final YYLinearLayout o;

    @NonNull
    public final YYView p;

    @NonNull
    public final YYTextView q;

    @NonNull
    public final UserGiftExpirationView r;

    private a0(@NonNull View r3, @NonNull Banner r4, @NonNull YYConstraintLayout r5, @NonNull YYTextView r6, @NonNull NewGiftDecsContainer r7, @NonNull NewGiftBottomContainer r8, @NonNull YYFrameLayout r9, @NonNull NewGiftViewPageContainer r10, @NonNull InnerPKGiftReceiverHeaderView r11, @NonNull NewGiftReceiverHeaderView r12, @NonNull YYLinearLayout r13, @NonNull LoadingStatusLayout r14, @NonNull YYTextView r15, @NonNull YYLinearLayout r16, @NonNull YYView r17, @NonNull YYTextView r18, @NonNull UserGiftExpirationView r19) {
        this.a = r3;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.f = r7;
        this.g = r8;
        this.h = r9;
        this.i = r10;
        this.j = r11;
        this.k = r12;
        this.l = r13;
        this.m = r14;
        this.n = r15;
        this.o = r16;
        this.p = r17;
        this.q = r18;
        this.r = r19;
    }

    @NonNull
    public static a0 a(@NonNull View r19) {
        int r0 = R.id.activity_container;
        Banner r2 = (Banner) androidx.viewbinding.b.a(r19, R.id.activity_container);
        if (r2 == null) goto L37;
        r0 = R.id.cl_panel;
        YYConstraintLayout r3 = (YYConstraintLayout) androidx.viewbinding.b.a(r19, R.id.cl_panel);
        if (r3 == null) goto L37;
        r0 = R.id.errorTv;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.errorTv);
        if (r4 == null) goto L37;
        r0 = R.id.gift_decs_view;
        NewGiftDecsContainer r5 = (NewGiftDecsContainer) androidx.viewbinding.b.a(r19, R.id.gift_decs_view);
        if (r5 == null) goto L37;
        r0 = R.id.gift_panel_bottom_buttons;
        NewGiftBottomContainer r6 = (NewGiftBottomContainer) androidx.viewbinding.b.a(r19, R.id.gift_panel_bottom_buttons);
        if (r6 == null) goto L37;
        r0 = R.id.gift_panel_bottom_buttons_ly;
        YYFrameLayout r7 = (YYFrameLayout) androidx.viewbinding.b.a(r19, R.id.gift_panel_bottom_buttons_ly);
        if (r7 == null) goto L37;
        r0 = R.id.gift_panel_container;
        NewGiftViewPageContainer r8 = (NewGiftViewPageContainer) androidx.viewbinding.b.a(r19, R.id.gift_panel_container);
        if (r8 == null) goto L37;
        r0 = R.id.gift_pk_receiver_header_view;
        InnerPKGiftReceiverHeaderView r9 = (InnerPKGiftReceiverHeaderView) androidx.viewbinding.b.a(r19, R.id.gift_pk_receiver_header_view);
        if (r9 == null) goto L37;
        r0 = R.id.gift_receiver_header_view;
        NewGiftReceiverHeaderView r10 = (NewGiftReceiverHeaderView) androidx.viewbinding.b.a(r19, R.id.gift_receiver_header_view);
        if (r10 == null) goto L37;
        r0 = R.id.ll_above_panel_container;
        YYLinearLayout r11 = (YYLinearLayout) androidx.viewbinding.b.a(r19, R.id.ll_above_panel_container);
        if (r11 == null) goto L37;
        r0 = R.id.lsl_loading;
        LoadingStatusLayout r12 = (LoadingStatusLayout) androidx.viewbinding.b.a(r19, R.id.lsl_loading);
        if (r12 == null) goto L37;
        r0 = R.id.refreshTv;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.refreshTv);
        if (r13 == null) goto L37;
        r0 = R.id.refreshView;
        YYLinearLayout r14 = (YYLinearLayout) androidx.viewbinding.b.a(r19, R.id.refreshView);
        if (r14 == null) goto L37;
        r0 = R.id.tv_click_cancel;
        YYView r15 = (YYView) androidx.viewbinding.b.a(r19, R.id.tv_click_cancel);
        if (r15 == null) goto L37;
        r0 = R.id.tv_hide_panel;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.tv_hide_panel);
        if (r16 == null) goto L37;
        r0 = R.id.user_gift_expiration;
        UserGiftExpirationView r17 = (UserGiftExpirationView) androidx.viewbinding.b.a(r19, R.id.user_gift_expiration);
        if (r17 == null) goto L37;
        return new a0(r19, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17);
    L37:
        throw new NullPointerException("Missing required view with ID: ".concat(r19.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a0 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_gift_new_panel, r2);
        return a(r2);
    L6:
        throw new NullPointerException("parent");
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public View getRoot() {
        return this.a;
    }
}
