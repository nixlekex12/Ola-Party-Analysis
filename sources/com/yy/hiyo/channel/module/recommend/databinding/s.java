package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.bubble.BubbleFrameLayout;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class s implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final CircleImageView b;

    @NonNull
    public final CircleImageView c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final YYLinearLayout g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYView k;

    @NonNull
    public final YYView l;

    @NonNull
    public final YYView m;

    @NonNull
    public final YYView n;

    @NonNull
    public final YYView o;

    @NonNull
    public final BubbleFrameLayout p;

    private s(@NonNull YYConstraintLayout r1, @NonNull CircleImageView r2, @NonNull CircleImageView r3, @NonNull RecycleImageView r4, @NonNull RecycleImageView r5, @NonNull YYLinearLayout r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull YYTextView r9, @NonNull YYView r10, @NonNull YYView r11, @NonNull YYView r12, @NonNull YYView r13, @NonNull YYView r14, @NonNull BubbleFrameLayout r15) {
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
        this.o = r14;
        this.p = r15;
    }

    @NonNull
    public static s a(@NonNull View r19) {
        int r1 = R.id.ivAvatar;
        CircleImageView r5 = (CircleImageView) androidx.viewbinding.b.a(r19, R.id.ivAvatar);
        if (r5 == null) goto L33;
        r1 = R.id.ivAvatarShadow;
        CircleImageView r6 = (CircleImageView) androidx.viewbinding.b.a(r19, R.id.ivAvatarShadow);
        if (r6 == null) goto L33;
        r1 = R.id.ivFlag;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r19, R.id.ivFlag);
        if (r7 == null) goto L33;
        r1 = R.id.ivTag;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r19, R.id.ivTag);
        if (r8 == null) goto L33;
        r1 = R.id.llOnline;
        YYLinearLayout r9 = (YYLinearLayout) androidx.viewbinding.b.a(r19, R.id.llOnline);
        if (r9 == null) goto L33;
        r1 = R.id.tvName;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.tvName);
        if (r10 == null) goto L33;
        r1 = R.id.tvOnlineCount;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.tvOnlineCount);
        if (r11 == null) goto L33;
        r1 = R.id.tvTopRightExtra;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.tvTopRightExtra);
        if (r12 == null) goto L33;
        r1 = R.id.viewAvatarShadow1;
        YYView r13 = (YYView) androidx.viewbinding.b.a(r19, R.id.viewAvatarShadow1);
        if (r13 == null) goto L33;
        r1 = R.id.viewAvatarShadow2;
        YYView r14 = (YYView) androidx.viewbinding.b.a(r19, R.id.viewAvatarShadow2);
        if (r14 == null) goto L33;
        r1 = R.id.viewBg;
        YYView r15 = (YYView) androidx.viewbinding.b.a(r19, R.id.viewBg);
        if (r15 == null) goto L33;
        r1 = R.id.viewBg1;
        YYView r16 = (YYView) androidx.viewbinding.b.a(r19, R.id.viewBg1);
        if (r16 == null) goto L33;
        r1 = R.id.viewBg2;
        YYView r17 = (YYView) androidx.viewbinding.b.a(r19, R.id.viewBg2);
        if (r17 == null) goto L33;
        r1 = R.id.viewCard;
        BubbleFrameLayout r18 = (BubbleFrameLayout) androidx.viewbinding.b.a(r19, R.id.viewCard);
        if (r18 == null) goto L33;
        return new s((YYConstraintLayout) r19, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18);
    L33:
        throw new NullPointerException("Missing required view with ID: ".concat(r19.getResources().getResourceName(r1)));
    }

    @NonNull
    public static s c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.channel_list_item_channel, r3, false);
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
