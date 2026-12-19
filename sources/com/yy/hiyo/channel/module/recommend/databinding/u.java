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
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class u implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final CircleImageView b;

    @NonNull
    public final CircleImageView c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final CircleImageView f;

    @NonNull
    public final RecycleImageView g;

    @NonNull
    public final YYLinearLayout h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final YYView l;

    @NonNull
    public final YYView m;

    private u(@NonNull YYConstraintLayout r1, @NonNull CircleImageView r2, @NonNull CircleImageView r3, @NonNull RecycleImageView r4, @NonNull CircleImageView r5, @NonNull RecycleImageView r6, @NonNull YYLinearLayout r7, @NonNull YYTextView r8, @NonNull YYTextView r9, @NonNull YYTextView r10, @NonNull YYView r11, @NonNull YYView r12) {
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
    public static u a(@NonNull View r15) {
        int r0 = R.id.ivAvatar;
        CircleImageView r4 = (CircleImageView) androidx.viewbinding.b.a(r15, R.id.ivAvatar);
        if (r4 == null) goto L27;
        r0 = R.id.ivAvatarShadow;
        CircleImageView r5 = (CircleImageView) androidx.viewbinding.b.a(r15, R.id.ivAvatarShadow);
        if (r5 == null) goto L27;
        r0 = R.id.ivFlag;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r15, R.id.ivFlag);
        if (r6 == null) goto L27;
        r0 = R.id.ivGame;
        CircleImageView r7 = (CircleImageView) androidx.viewbinding.b.a(r15, R.id.ivGame);
        if (r7 == null) goto L27;
        r0 = R.id.ivTag;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r15, R.id.ivTag);
        if (r8 == null) goto L27;
        r0 = R.id.llOnline;
        YYLinearLayout r9 = (YYLinearLayout) androidx.viewbinding.b.a(r15, R.id.llOnline);
        if (r9 == null) goto L27;
        r0 = R.id.tvName;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tvName);
        if (r10 == null) goto L27;
        r0 = R.id.tvOnlineCount;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tvOnlineCount);
        if (r11 == null) goto L27;
        r0 = R.id.tvTopRightExtra;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tvTopRightExtra);
        if (r12 == null) goto L27;
        r0 = R.id.viewBg;
        YYView r13 = (YYView) androidx.viewbinding.b.a(r15, R.id.viewBg);
        if (r13 == null) goto L27;
        r0 = R.id.viewCard;
        YYView r14 = (YYView) androidx.viewbinding.b.a(r15, R.id.viewCard);
        if (r14 == null) goto L27;
        return new u((YYConstraintLayout) r15, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14);
    L27:
        throw new NullPointerException("Missing required view with ID: ".concat(r15.getResources().getResourceName(r0)));
    }

    @NonNull
    public static u c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.channel_list_item_voice_room, r3, false);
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
