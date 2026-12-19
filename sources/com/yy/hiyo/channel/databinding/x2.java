package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.component.familygroup.views.FamilyNoticeMsgView;
import com.yy.hiyo.channel.component.familygroup.views.MyFlipperView;
import com.yy.hiyo.channel.component.familyluckybag.widget.FamilyLuckyBagCountdownLayout;
import com.yy.hiyo.channel.component.familyluckybag.widget.FamilyLuckyBagFloatLayout;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.RoundConerImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class x2 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYPlaceHolderView b;

    @NonNull
    public final YYPlaceHolderView c;

    @NonNull
    public final YYPlaceHolderView d;

    @NonNull
    public final YYConstraintLayout f;

    @NonNull
    public final YYRelativeLayout g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final RecycleImageView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYFrameLayout k;

    @NonNull
    public final YYLinearLayout l;

    @NonNull
    public final YYRecyclerView m;

    @NonNull
    public final MyFlipperView n;

    @NonNull
    public final RoundConerImageView o;

    @NonNull
    public final YYTextView p;

    @NonNull
    public final FamilyLuckyBagCountdownLayout q;

    @NonNull
    public final FamilyLuckyBagFloatLayout r;

    @NonNull
    public final YYRelativeLayout s;

    @NonNull
    public final RoundConerImageView t;

    @NonNull
    public final RecycleImageView u;

    @NonNull
    public final FamilyNoticeMsgView v;

    @NonNull
    public final YYPlaceHolderView w;

    @NonNull
    public final YYPlaceHolderView x;

    @NonNull
    public final YYPlaceHolderView y;

    private x2(@NonNull View r3, @NonNull YYPlaceHolderView r4, @NonNull YYPlaceHolderView r5, @NonNull YYPlaceHolderView r6, @NonNull YYConstraintLayout r7, @NonNull YYRelativeLayout r8, @NonNull YYTextView r9, @NonNull RecycleImageView r10, @NonNull YYTextView r11, @NonNull YYFrameLayout r12, @NonNull YYLinearLayout r13, @NonNull YYRecyclerView r14, @NonNull MyFlipperView r15, @NonNull RoundConerImageView r16, @NonNull YYTextView r17, @NonNull FamilyLuckyBagCountdownLayout r18, @NonNull FamilyLuckyBagFloatLayout r19, @NonNull YYRelativeLayout r20, @NonNull RoundConerImageView r21, @NonNull RecycleImageView r22, @NonNull FamilyNoticeMsgView r23, @NonNull YYPlaceHolderView r24, @NonNull YYPlaceHolderView r25, @NonNull YYPlaceHolderView r26) {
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
        this.s = r20;
        this.t = r21;
        this.u = r22;
        this.v = r23;
        this.w = r24;
        this.x = r25;
        this.y = r26;
    }

    @NonNull
    public static x2 a(@NonNull View r26) {
        int r0 = R.id.activityHolder;
        YYPlaceHolderView r2 = (YYPlaceHolderView) androidx.viewbinding.b.a(r26, R.id.activityHolder);
        if (r2 == null) goto L51;
        r0 = R.id.familyChatHolder;
        YYPlaceHolderView r3 = (YYPlaceHolderView) androidx.viewbinding.b.a(r26, R.id.familyChatHolder);
        if (r3 == null) goto L51;
        r0 = R.id.family_party_notice_holder;
        YYPlaceHolderView r4 = (YYPlaceHolderView) androidx.viewbinding.b.a(r26, R.id.family_party_notice_holder);
        if (r4 == null) goto L51;
        r0 = R.id.mChatContainer;
        YYConstraintLayout r5 = (YYConstraintLayout) androidx.viewbinding.b.a(r26, R.id.mChatContainer);
        if (r5 == null) goto L51;
        r0 = R.id.mEntryView;
        YYRelativeLayout r6 = (YYRelativeLayout) androidx.viewbinding.b.a(r26, R.id.mEntryView);
        if (r6 == null) goto L51;
        r0 = R.id.mEtInput;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r26, R.id.mEtInput);
        if (r7 == null) goto L51;
        r0 = R.id.mFaceInput;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r26, R.id.mFaceInput);
        if (r8 == null) goto L51;
        r0 = R.id.mFamilyCountTv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r26, R.id.mFamilyCountTv);
        if (r9 == null) goto L51;
        r0 = R.id.mFamilyFloatWindowLayout;
        YYFrameLayout r10 = (YYFrameLayout) androidx.viewbinding.b.a(r26, R.id.mFamilyFloatWindowLayout);
        if (r10 == null) goto L51;
        r0 = R.id.mFamilyOnlineLl;
        YYLinearLayout r11 = (YYLinearLayout) androidx.viewbinding.b.a(r26, R.id.mFamilyOnlineLl);
        if (r11 == null) goto L51;
        r0 = R.id.mFamilyOnlineRv;
        YYRecyclerView r12 = (YYRecyclerView) androidx.viewbinding.b.a(r26, R.id.mFamilyOnlineRv);
        if (r12 == null) goto L51;
        r0 = R.id.mFlipperView;
        MyFlipperView r13 = (MyFlipperView) androidx.viewbinding.b.a(r26, R.id.mFlipperView);
        if (r13 == null) goto L51;
        r0 = R.id.mGroupHead;
        RoundConerImageView r14 = (RoundConerImageView) androidx.viewbinding.b.a(r26, R.id.mGroupHead);
        if (r14 == null) goto L51;
        r0 = R.id.mGroupName;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r26, R.id.mGroupName);
        if (r15 == null) goto L51;
        r0 = R.id.mLuckyBagCountdownLayoutHalf;
        FamilyLuckyBagCountdownLayout r16 = (FamilyLuckyBagCountdownLayout) androidx.viewbinding.b.a(r26, R.id.mLuckyBagCountdownLayoutHalf);
        if (r16 == null) goto L51;
        r0 = R.id.mLuckyBagLayoutHalf;
        FamilyLuckyBagFloatLayout r17 = (FamilyLuckyBagFloatLayout) androidx.viewbinding.b.a(r26, R.id.mLuckyBagLayoutHalf);
        if (r17 == null) goto L51;
        r0 = R.id.mMiniLayout;
        YYRelativeLayout r18 = (YYRelativeLayout) androidx.viewbinding.b.a(r26, R.id.mMiniLayout);
        if (r18 == null) goto L51;
        r0 = R.id.mRedPoint;
        RoundConerImageView r19 = (RoundConerImageView) androidx.viewbinding.b.a(r26, R.id.mRedPoint);
        if (r19 == null) goto L51;
        r0 = R.id.mShareView;
        RecycleImageView r20 = (RecycleImageView) androidx.viewbinding.b.a(r26, R.id.mShareView);
        if (r20 == null) goto L51;
        r0 = R.id.noticeMsgView;
        FamilyNoticeMsgView r21 = (FamilyNoticeMsgView) androidx.viewbinding.b.a(r26, R.id.noticeMsgView);
        if (r21 == null) goto L51;
        r0 = R.id.scrollActHolder;
        YYPlaceHolderView r22 = (YYPlaceHolderView) androidx.viewbinding.b.a(r26, R.id.scrollActHolder);
        if (r22 == null) goto L51;
        r0 = R.id.task_holder;
        YYPlaceHolderView r23 = (YYPlaceHolderView) androidx.viewbinding.b.a(r26, R.id.task_holder);
        if (r23 == null) goto L51;
        r0 = R.id.vault_holder;
        YYPlaceHolderView r24 = (YYPlaceHolderView) androidx.viewbinding.b.a(r26, R.id.vault_holder);
        if (r24 == null) goto L51;
        return new x2(r26, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24);
    L51:
        throw new NullPointerException("Missing required view with ID: ".concat(r26.getResources().getResourceName(r0)));
    }

    @NonNull
    public static x2 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_family_entry, r2);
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
