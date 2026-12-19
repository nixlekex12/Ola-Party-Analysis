package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class t1 implements androidx.viewbinding.a {

    @NonNull
    private final CardView a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final CircleImageView c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final YYSvgaImageView g;

    @NonNull
    public final YYLinearLayout h;

    @NonNull
    public final YYConstraintLayout i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final YYTextView l;

    private t1(@NonNull CardView r1, @NonNull YYTextView r2, @NonNull CircleImageView r3, @NonNull RecycleImageView r4, @NonNull RecycleImageView r5, @NonNull YYSvgaImageView r6, @NonNull YYLinearLayout r7, @NonNull YYConstraintLayout r8, @NonNull YYTextView r9, @NonNull YYTextView r10, @NonNull YYTextView r11) {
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
    public static t1 a(@NonNull View r14) {
        int r0 = R.id.btnJoin;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.btnJoin);
        if (r4 == null) goto L25;
        r0 = R.id.ivAvatar;
        CircleImageView r5 = (CircleImageView) androidx.viewbinding.b.a(r14, R.id.ivAvatar);
        if (r5 == null) goto L25;
        r0 = R.id.ivGender;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r14, R.id.ivGender);
        if (r6 == null) goto L25;
        r0 = R.id.ivPlugin;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r14, R.id.ivPlugin);
        if (r7 == null) goto L25;
        r0 = R.id.liveSvga;
        YYSvgaImageView r8 = (YYSvgaImageView) androidx.viewbinding.b.a(r14, R.id.liveSvga);
        if (r8 == null) goto L25;
        r0 = R.id.llJoin;
        YYLinearLayout r9 = (YYLinearLayout) androidx.viewbinding.b.a(r14, R.id.llJoin);
        if (r9 == null) goto L25;
        r0 = R.id.rootBg;
        YYConstraintLayout r10 = (YYConstraintLayout) androidx.viewbinding.b.a(r14, R.id.rootBg);
        if (r10 == null) goto L25;
        r0 = R.id.tvAgeZodiac;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.tvAgeZodiac);
        if (r11 == null) goto L25;
        r0 = R.id.tvContent;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.tvContent);
        if (r12 == null) goto L25;
        r0 = R.id.tvName;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.tvName);
        if (r13 == null) goto L25;
        return new t1((CardView) r14, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L25:
        throw new NullPointerException("Missing required view with ID: ".concat(r14.getResources().getResourceName(r0)));
    }

    @NonNull
    public static t1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_more_list_friend_broadcast, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public CardView b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
