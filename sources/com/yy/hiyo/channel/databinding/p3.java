package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.RoundConerImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class p3 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYPlaceHolderView b;

    @NonNull
    public final YYConstraintLayout c;

    @NonNull
    public final YYPlaceHolderView d;

    @NonNull
    public final YYPlaceHolderView f;

    @NonNull
    public final YYImageView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final RecycleImageView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYLinearLayout k;

    @NonNull
    public final YYRecyclerView l;

    @NonNull
    public final RoundConerImageView m;

    @NonNull
    public final YYTextView n;

    @NonNull
    public final RecycleImageView o;

    @NonNull
    public final YYPlaceHolderView p;

    @NonNull
    public final YYConstraintLayout q;

    @NonNull
    public final YYPlaceHolderView r;

    private p3(@NonNull View r3, @NonNull YYPlaceHolderView r4, @NonNull YYConstraintLayout r5, @NonNull YYPlaceHolderView r6, @NonNull YYPlaceHolderView r7, @NonNull YYImageView r8, @NonNull YYTextView r9, @NonNull RecycleImageView r10, @NonNull YYTextView r11, @NonNull YYLinearLayout r12, @NonNull YYRecyclerView r13, @NonNull RoundConerImageView r14, @NonNull YYTextView r15, @NonNull RecycleImageView r16, @NonNull YYPlaceHolderView r17, @NonNull YYConstraintLayout r18, @NonNull YYPlaceHolderView r19) {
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
    public static p3 a(@NonNull View r19) {
        int r0 = R.id.activityHolder;
        YYPlaceHolderView r2 = (YYPlaceHolderView) androidx.viewbinding.b.a(r19, R.id.activityHolder);
        if (r2 == null) goto L37;
        r0 = R.id.bottomLayout;
        YYConstraintLayout r3 = (YYConstraintLayout) androidx.viewbinding.b.a(r19, R.id.bottomLayout);
        if (r3 == null) goto L37;
        r0 = R.id.familyChatHolder;
        YYPlaceHolderView r4 = (YYPlaceHolderView) androidx.viewbinding.b.a(r19, R.id.familyChatHolder);
        if (r4 == null) goto L37;
        r0 = R.id.family_party_notice_holder;
        YYPlaceHolderView r5 = (YYPlaceHolderView) androidx.viewbinding.b.a(r19, R.id.family_party_notice_holder);
        if (r5 == null) goto L37;
        r0 = R.id.ivBack;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r19, R.id.ivBack);
        if (r6 == null) goto L37;
        r0 = R.id.mEtInput;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.mEtInput);
        if (r7 == null) goto L37;
        r0 = R.id.mFaceInput;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r19, R.id.mFaceInput);
        if (r8 == null) goto L37;
        r0 = R.id.mFamilyCountTv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.mFamilyCountTv);
        if (r9 == null) goto L37;
        r0 = R.id.mFamilyOnlineLl;
        YYLinearLayout r10 = (YYLinearLayout) androidx.viewbinding.b.a(r19, R.id.mFamilyOnlineLl);
        if (r10 == null) goto L37;
        r0 = R.id.mFamilyOnlineRv;
        YYRecyclerView r11 = (YYRecyclerView) androidx.viewbinding.b.a(r19, R.id.mFamilyOnlineRv);
        if (r11 == null) goto L37;
        r0 = R.id.mGroupHead;
        RoundConerImageView r12 = (RoundConerImageView) androidx.viewbinding.b.a(r19, R.id.mGroupHead);
        if (r12 == null) goto L37;
        r0 = R.id.mGroupName;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.mGroupName);
        if (r13 == null) goto L37;
        r0 = R.id.mShareView;
        RecycleImageView r14 = (RecycleImageView) androidx.viewbinding.b.a(r19, R.id.mShareView);
        if (r14 == null) goto L37;
        r0 = R.id.task_holder;
        YYPlaceHolderView r15 = (YYPlaceHolderView) androidx.viewbinding.b.a(r19, R.id.task_holder);
        if (r15 == null) goto L37;
        r0 = R.id.titleLayout;
        YYConstraintLayout r16 = (YYConstraintLayout) androidx.viewbinding.b.a(r19, R.id.titleLayout);
        if (r16 == null) goto L37;
        r0 = R.id.vault_holder;
        YYPlaceHolderView r17 = (YYPlaceHolderView) androidx.viewbinding.b.a(r19, R.id.vault_holder);
        if (r17 == null) goto L37;
        return new p3(r19, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17);
    L37:
        throw new NullPointerException("Missing required view with ID: ".concat(r19.getResources().getResourceName(r0)));
    }

    @NonNull
    public static p3 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_im_family_panel, r2);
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
