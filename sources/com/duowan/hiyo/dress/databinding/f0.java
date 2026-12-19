package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.duowan.hiyo.dress.innner.business.collect.dialog.list.DressCollectWishContentView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes2.dex */
public final class f0 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYLinearLayout b;

    @NonNull
    public final CircleImageView c;

    @NonNull
    public final YYView d;

    @NonNull
    public final Space f;

    @NonNull
    public final DressCollectWishContentView g;

    @NonNull
    public final Space h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYView m;

    private f0(@NonNull YYConstraintLayout r1, @NonNull YYLinearLayout r2, @NonNull CircleImageView r3, @NonNull YYView r4, @NonNull Space r5, @NonNull DressCollectWishContentView r6, @NonNull Space r7, @NonNull YYTextView r8, @NonNull YYTextView r9, @NonNull YYTextView r10, @NonNull YYTextView r11, @NonNull YYView r12) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
        this.j = r9;
        this.k = r10;
        this.l = r11;
        this.m = r12;
    }

    @NonNull
    public static f0 a(@NonNull View r15) {
        int r0 = R.id.ly_mall_commodity;
        YYLinearLayout r4 = (YYLinearLayout) androidx.viewbinding.b.a(r15, R.id.ly_mall_commodity);
        if (r4 == null) goto L27;
        r0 = R.id.riv_avatar;
        CircleImageView r5 = (CircleImageView) androidx.viewbinding.b.a(r15, R.id.riv_avatar);
        if (r5 == null) goto L27;
        r0 = R.id.riv_bg;
        YYView r6 = (YYView) androidx.viewbinding.b.a(r15, R.id.riv_bg);
        if (r6 == null) goto L27;
        r0 = R.id.riv_top_bg_sp;
        Space r7 = (Space) androidx.viewbinding.b.a(r15, R.id.riv_top_bg_sp);
        if (r7 == null) goto L27;
        r0 = R.id.rv_mall_commodity_list;
        DressCollectWishContentView r8 = (DressCollectWishContentView) androidx.viewbinding.b.a(r15, R.id.rv_mall_commodity_list);
        if (r8 == null) goto L27;
        r0 = R.id.sp_bottom_line;
        Space r9 = (Space) androidx.viewbinding.b.a(r15, R.id.sp_bottom_line);
        if (r9 == null) goto L27;
        r0 = R.id.tv_btn_give_away;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tv_btn_give_away);
        if (r10 == null) goto L27;
        r0 = R.id.tv_desc;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tv_desc);
        if (r11 == null) goto L27;
        r0 = R.id.tv_empty_status;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tv_empty_status);
        if (r12 == null) goto L27;
        r0 = R.id.tv_nickname;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tv_nickname);
        if (r13 == null) goto L27;
        r0 = R.id.v_mall_root;
        YYView r14 = (YYView) androidx.viewbinding.b.a(r15, R.id.v_mall_root);
        if (r14 == null) goto L27;
        return new f0((YYConstraintLayout) r15, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14);
    L27:
        throw new NullPointerException("Missing required view with ID: ".concat(r15.getResources().getResourceName(r0)));
    }

    @NonNull
    public static f0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_dress_collect_wish_half_dialog, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYConstraintLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
