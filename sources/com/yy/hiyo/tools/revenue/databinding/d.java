package com.yy.hiyo.tools.revenue.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.plugins.family.base.component.FamilyBadgeView;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes9.dex */
public final class d implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final RoundImageView c;

    @NonNull
    public final FamilyBadgeView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final CircleImageView h;

    @NonNull
    public final YYConstraintLayout i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYPlaceHolderView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYImageView m;

    @NonNull
    public final YYTextView n;

    private d(@NonNull View r1, @NonNull RecycleImageView r2, @NonNull RoundImageView r3, @NonNull FamilyBadgeView r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull CircleImageView r7, @NonNull YYConstraintLayout r8, @NonNull YYTextView r9, @NonNull YYPlaceHolderView r10, @NonNull YYTextView r11, @NonNull YYImageView r12, @NonNull YYTextView r13) {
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
        this.n = r13;
    }

    @NonNull
    public static d a(@NonNull View r15) {
        int r0 = R.id.bg_img;
        RecycleImageView r2 = (RecycleImageView) androidx.viewbinding.b.a(r15, R.id.bg_img);
        if (r2 == null) goto L29;
        r0 = R.id.familyIcon;
        RoundImageView r3 = (RoundImageView) androidx.viewbinding.b.a(r15, R.id.familyIcon);
        if (r3 == null) goto L29;
        r0 = R.id.familyMedal;
        FamilyBadgeView r4 = (FamilyBadgeView) androidx.viewbinding.b.a(r15, R.id.familyMedal);
        if (r4 == null) goto L29;
        r0 = R.id.familyName;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.familyName);
        if (r5 == null) goto L29;
        r0 = R.id.familyTopic;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.familyTopic);
        if (r6 == null) goto L29;
        r0 = R.id.iconClose;
        CircleImageView r7 = (CircleImageView) androidx.viewbinding.b.a(r15, R.id.iconClose);
        if (r7 == null) goto L29;
        r0 = R.id.ll_float;
        YYConstraintLayout r8 = (YYConstraintLayout) androidx.viewbinding.b.a(r15, R.id.ll_float);
        if (r8 == null) goto L29;
        r0 = R.id.okBtn;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.okBtn);
        if (r9 == null) goto L29;
        r0 = R.id.placeHolder;
        YYPlaceHolderView r10 = (YYPlaceHolderView) androidx.viewbinding.b.a(r15, R.id.placeHolder);
        if (r10 == null) goto L29;
        r0 = R.id.tv_tittle;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tv_tittle);
        if (r11 == null) goto L29;
        r0 = R.id.userIcon;
        YYImageView r12 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.userIcon);
        if (r12 == null) goto L29;
        r0 = R.id.userNum;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.userNum);
        if (r13 == null) goto L29;
        return new d(r15, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L29:
        throw new NullPointerException("Missing required view with ID: ".concat(r15.getResources().getResourceName(r0)));
    }

    @NonNull
    public static d b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.float_msg_family_view, r2);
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
