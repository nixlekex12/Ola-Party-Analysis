package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.duowan.hiyo.dress.innner.business.collect.dialog.list.DressCollectWishContentView;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes2.dex */
public final class e0 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final YYLinearLayout c;

    @NonNull
    public final CircleImageView d;

    @NonNull
    public final DressCollectWishContentView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYTextView k;

    private e0(@NonNull YYConstraintLayout r1, @NonNull RecycleImageView r2, @NonNull YYLinearLayout r3, @NonNull CircleImageView r4, @NonNull DressCollectWishContentView r5, @NonNull YYTextView r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull YYTextView r9, @NonNull YYTextView r10) {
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
    }

    @NonNull
    public static e0 a(@NonNull View r13) {
        int r0 = R.id.backIv;
        RecycleImageView r4 = (RecycleImageView) androidx.viewbinding.b.a(r13, R.id.backIv);
        if (r4 == null) goto L23;
        r0 = R.id.ly_mall_commodity;
        YYLinearLayout r5 = (YYLinearLayout) androidx.viewbinding.b.a(r13, R.id.ly_mall_commodity);
        if (r5 == null) goto L23;
        r0 = R.id.riv_avatar;
        CircleImageView r6 = (CircleImageView) androidx.viewbinding.b.a(r13, R.id.riv_avatar);
        if (r6 == null) goto L23;
        r0 = R.id.rv_mall_commodity_list;
        DressCollectWishContentView r7 = (DressCollectWishContentView) androidx.viewbinding.b.a(r13, R.id.rv_mall_commodity_list);
        if (r7 == null) goto L23;
        r0 = R.id.tv_btn_give_away;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tv_btn_give_away);
        if (r8 == null) goto L23;
        r0 = R.id.tv_desc;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tv_desc);
        if (r9 == null) goto L23;
        r0 = R.id.tv_empty_status;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tv_empty_status);
        if (r10 == null) goto L23;
        r0 = R.id.tv_nickname;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tv_nickname);
        if (r11 == null) goto L23;
        r0 = R.id.tv_title;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tv_title);
        if (r12 == null) goto L23;
        return new e0((YYConstraintLayout) r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static e0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_dress_collect_wish_full_dialog, r3, false);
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
