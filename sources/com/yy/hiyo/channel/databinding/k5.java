package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.NiceImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class k5 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYConstraintLayout b;

    @NonNull
    public final YYView c;

    @NonNull
    public final YYView d;

    @NonNull
    public final NiceImageView f;

    @NonNull
    public final YYImageView g;

    @NonNull
    public final YYImageView h;

    @NonNull
    public final YYImageView i;

    @NonNull
    public final YYImageView j;

    @NonNull
    public final YYConstraintLayout k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final YYTextView n;

    private k5(@NonNull View r1, @NonNull YYConstraintLayout r2, @NonNull YYView r3, @NonNull YYView r4, @NonNull NiceImageView r5, @NonNull YYImageView r6, @NonNull YYImageView r7, @NonNull YYImageView r8, @NonNull YYImageView r9, @NonNull YYConstraintLayout r10, @NonNull YYTextView r11, @NonNull YYTextView r12, @NonNull YYTextView r13) {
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
    public static k5 a(@NonNull View r15) {
        int r0 = R.id.channel_container;
        YYConstraintLayout r2 = (YYConstraintLayout) androidx.viewbinding.b.a(r15, R.id.channel_container);
        if (r2 == null) goto L29;
        r0 = R.id.divide_line;
        YYView r3 = (YYView) androidx.viewbinding.b.a(r15, R.id.divide_line);
        if (r3 == null) goto L29;
        r0 = R.id.guide_anchor;
        YYView r4 = (YYView) androidx.viewbinding.b.a(r15, R.id.guide_anchor);
        if (r4 == null) goto L29;
        r0 = R.id.iv_cover;
        NiceImageView r5 = (NiceImageView) androidx.viewbinding.b.a(r15, R.id.iv_cover);
        if (r5 == null) goto L29;
        r0 = R.id.iv_family;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.iv_family);
        if (r6 == null) goto L29;
        r0 = R.id.iv_more;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.iv_more);
        if (r7 == null) goto L29;
        r0 = R.id.iv_more1;
        YYImageView r8 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.iv_more1);
        if (r8 == null) goto L29;
        r0 = R.id.iv_party;
        YYImageView r9 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.iv_party);
        if (r9 == null) goto L29;
        r0 = R.id.party_container;
        YYConstraintLayout r10 = (YYConstraintLayout) androidx.viewbinding.b.a(r15, R.id.party_container);
        if (r10 == null) goto L29;
        r0 = R.id.tv_goto_party;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tv_goto_party);
        if (r11 == null) goto L29;
        r0 = R.id.tv_member_count;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tv_member_count);
        if (r12 == null) goto L29;
        r0 = R.id.tv_name;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tv_name);
        if (r13 == null) goto L29;
        return new k5(r15, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L29:
        throw new NullPointerException("Missing required view with ID: ".concat(r15.getResources().getResourceName(r0)));
    }

    @NonNull
    public static k5 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.tab_party_channel, r2);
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
