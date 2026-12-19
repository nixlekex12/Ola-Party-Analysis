package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.duowan.hiyo.dress.innner.business.face.DressFaceOperateLayout;
import com.duowan.hiyo.dress.innner.business.mall.widget.FixBuyBtn;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public final class r0 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYConstraintLayout b;

    @NonNull
    public final YYConstraintLayout c;

    @NonNull
    public final YYRecyclerView d;

    @NonNull
    public final FixBuyBtn f;

    @NonNull
    public final YYImageView g;

    @NonNull
    public final YYImageView h;

    @NonNull
    public final YYImageView i;

    @NonNull
    public final DressFaceOperateLayout j;

    private r0(@NonNull View r1, @NonNull YYConstraintLayout r2, @NonNull YYConstraintLayout r3, @NonNull YYRecyclerView r4, @NonNull FixBuyBtn r5, @NonNull YYImageView r6, @NonNull YYImageView r7, @NonNull YYImageView r8, @NonNull DressFaceOperateLayout r9) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
        this.j = r9;
    }

    @NonNull
    public static r0 a(@NonNull View r12) {
        int r0 = R.id.dressFaceBottomContainer;
        YYConstraintLayout r4 = (YYConstraintLayout) androidx.viewbinding.b.a(r12, R.id.dressFaceBottomContainer);
        if (r4 == null) goto L21;
        r0 = R.id.dressFaceTopContainer;
        YYConstraintLayout r5 = (YYConstraintLayout) androidx.viewbinding.b.a(r12, R.id.dressFaceTopContainer);
        if (r5 == null) goto L21;
        r0 = R.id.facePageApparatusList;
        YYRecyclerView r6 = (YYRecyclerView) androidx.viewbinding.b.a(r12, R.id.facePageApparatusList);
        if (r6 == null) goto L21;
        r0 = R.id.facePageBtnSave;
        FixBuyBtn r7 = (FixBuyBtn) androidx.viewbinding.b.a(r12, R.id.facePageBtnSave);
        if (r7 == null) goto L21;
        r0 = R.id.facePageForwardAngleIv;
        YYImageView r8 = (YYImageView) androidx.viewbinding.b.a(r12, R.id.facePageForwardAngleIv);
        if (r8 == null) goto L21;
        r0 = R.id.facePageForwardSideIv;
        YYImageView r9 = (YYImageView) androidx.viewbinding.b.a(r12, R.id.facePageForwardSideIv);
        if (r9 == null) goto L21;
        r0 = R.id.facePageIconBack;
        YYImageView r10 = (YYImageView) androidx.viewbinding.b.a(r12, R.id.facePageIconBack);
        if (r10 == null) goto L21;
        r0 = R.id.facePageOperateLayout;
        DressFaceOperateLayout r11 = (DressFaceOperateLayout) androidx.viewbinding.b.a(r12, R.id.facePageOperateLayout);
        if (r11 == null) goto L21;
        return new r0(r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static r0 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_dress_edit_face_page, r2);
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
