package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.duowan.hiyo.dress.innner.business.mall.panels.DressMallLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes2.dex */
public final class d1 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYLinearLayout b;

    @NonNull
    public final YYLinearLayout c;

    @NonNull
    public final CircleImageView d;

    @NonNull
    public final YYView f;

    @NonNull
    public final Space g;

    @NonNull
    public final DressMallLayout h;

    @NonNull
    public final Space i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final YYView l;

    private d1(@NonNull YYConstraintLayout r1, @NonNull YYLinearLayout r2, @NonNull YYLinearLayout r3, @NonNull CircleImageView r4, @NonNull YYView r5, @NonNull Space r6, @NonNull DressMallLayout r7, @NonNull Space r8, @NonNull YYTextView r9, @NonNull YYTextView r10, @NonNull YYView r11) {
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
    }

    @NonNull
    public static d1 a(@NonNull View r14) {
        int r0 = R.id.ly_mall_commodity;
        YYLinearLayout r4 = (YYLinearLayout) androidx.viewbinding.b.a(r14, R.id.ly_mall_commodity);
        if (r4 == null) goto L25;
        r0 = R.id.ly_mall_top_tab;
        YYLinearLayout r5 = (YYLinearLayout) androidx.viewbinding.b.a(r14, R.id.ly_mall_top_tab);
        if (r5 == null) goto L25;
        r0 = R.id.riv_avatar;
        CircleImageView r6 = (CircleImageView) androidx.viewbinding.b.a(r14, R.id.riv_avatar);
        if (r6 == null) goto L25;
        r0 = R.id.riv_bg;
        YYView r7 = (YYView) androidx.viewbinding.b.a(r14, R.id.riv_bg);
        if (r7 == null) goto L25;
        r0 = R.id.riv_top_bg_sp;
        Space r8 = (Space) androidx.viewbinding.b.a(r14, R.id.riv_top_bg_sp);
        if (r8 == null) goto L25;
        r0 = R.id.rv_mall_commodity_list;
        DressMallLayout r9 = (DressMallLayout) androidx.viewbinding.b.a(r14, R.id.rv_mall_commodity_list);
        if (r9 == null) goto L25;
        r0 = R.id.sp_bottom_line;
        Space r10 = (Space) androidx.viewbinding.b.a(r14, R.id.sp_bottom_line);
        if (r10 == null) goto L25;
        r0 = R.id.tv_btn_give_away;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.tv_btn_give_away);
        if (r11 == null) goto L25;
        r0 = R.id.tv_nickname;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.tv_nickname);
        if (r12 == null) goto L25;
        r0 = R.id.v_mall_root;
        YYView r13 = (YYView) androidx.viewbinding.b.a(r14, R.id.v_mall_root);
        if (r13 == null) goto L25;
        return new d1((YYConstraintLayout) r14, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L25:
        throw new NullPointerException("Missing required view with ID: ".concat(r14.getResources().getResourceName(r0)));
    }

    @NonNull
    public static d1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_dress_mall_select_commodity, r3, false);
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
