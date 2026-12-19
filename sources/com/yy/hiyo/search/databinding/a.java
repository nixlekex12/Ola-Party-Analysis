package com.yy.hiyo.search.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.flexbox.FlexboxLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final RoundImageView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final FlexboxLayout g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYLinearLayout k;

    @NonNull
    public final YYImageView l;

    @NonNull
    public final YYTextView m;

    private a(@NonNull YYConstraintLayout r1, @NonNull YYTextView r2, @NonNull RoundImageView r3, @NonNull YYTextView r4, @NonNull YYTextView r5, @NonNull FlexboxLayout r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull YYTextView r9, @NonNull YYLinearLayout r10, @NonNull YYImageView r11, @NonNull YYTextView r12) {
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
    public static a a(@NonNull View r15) {
        int r0 = R.id.channel_search_categoryTv;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.channel_search_categoryTv);
        if (r4 == null) goto L27;
        r0 = R.id.channel_search_channelAvatarIv;
        RoundImageView r5 = (RoundImageView) androidx.viewbinding.b.a(r15, R.id.channel_search_channelAvatarIv);
        if (r5 == null) goto L27;
        r0 = R.id.channel_search_channelNameTv;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.channel_search_channelNameTv);
        if (r6 == null) goto L27;
        r0 = R.id.channel_search_distanceTv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.channel_search_distanceTv);
        if (r7 == null) goto L27;
        r0 = R.id.channel_search_extraInfoContainer;
        FlexboxLayout r8 = (FlexboxLayout) androidx.viewbinding.b.a(r15, R.id.channel_search_extraInfoContainer);
        if (r8 == null) goto L27;
        r0 = R.id.channel_search_hotActiveTv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.channel_search_hotActiveTv);
        if (r9 == null) goto L27;
        r0 = R.id.channel_search_joinChannelBtn;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.channel_search_joinChannelBtn);
        if (r10 == null) goto L27;
        r0 = R.id.channel_search_newTagTv;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.channel_search_newTagTv);
        if (r11 == null) goto L27;
        r0 = R.id.channel_search_totalPeople;
        YYLinearLayout r12 = (YYLinearLayout) androidx.viewbinding.b.a(r15, R.id.channel_search_totalPeople);
        if (r12 == null) goto L27;
        r0 = R.id.channel_search_totalPeopleStartDrawable;
        YYImageView r13 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.channel_search_totalPeopleStartDrawable);
        if (r13 == null) goto L27;
        r0 = R.id.channel_search_totalPeopleTv;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.channel_search_totalPeopleTv);
        if (r14 == null) goto L27;
        return new a((YYConstraintLayout) r15, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14);
    L27:
        throw new NullPointerException("Missing required view with ID: ".concat(r15.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_channel_result_new, r3, false);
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
