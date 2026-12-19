package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.user.official.HagoOfficialLabel;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.relation.base.follow.view.FollowView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class k1 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final CircleImageView b;

    @NonNull
    public final YYView c;

    @NonNull
    public final HagoOfficialLabel d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final FollowView g;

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

    private k1(@NonNull YYConstraintLayout r1, @NonNull CircleImageView r2, @NonNull YYView r3, @NonNull HagoOfficialLabel r4, @NonNull RecycleImageView r5, @NonNull FollowView r6, @NonNull YYLinearLayout r7, @NonNull YYTextView r8, @NonNull YYTextView r9, @NonNull YYTextView r10, @NonNull YYView r11) {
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
    public static k1 a(@NonNull View r14) {
        int r0 = R.id.avatar;
        CircleImageView r4 = (CircleImageView) androidx.viewbinding.b.a(r14, R.id.avatar);
        if (r4 == null) goto L25;
        r0 = R.id.bottom_line;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r14, R.id.bottom_line);
        if (r5 == null) goto L25;
        r0 = R.id.hagoOfficialIv;
        HagoOfficialLabel r6 = (HagoOfficialLabel) androidx.viewbinding.b.a(r14, R.id.hagoOfficialIv);
        if (r6 == null) goto L25;
        r0 = R.id.ivSex;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r14, R.id.ivSex);
        if (r7 == null) goto L25;
        r0 = R.id.llFollow;
        FollowView r8 = (FollowView) androidx.viewbinding.b.a(r14, R.id.llFollow);
        if (r8 == null) goto L25;
        r0 = R.id.llSexAge;
        YYLinearLayout r9 = (YYLinearLayout) androidx.viewbinding.b.a(r14, R.id.llSexAge);
        if (r9 == null) goto L25;
        r0 = R.id.nickName;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.nickName);
        if (r10 == null) goto L25;
        r0 = R.id.tvAge;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.tvAge);
        if (r11 == null) goto L25;
        r0 = R.id.userMsg;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.userMsg);
        if (r12 == null) goto L25;
        r0 = R.id.viewOnline;
        YYView r13 = (YYView) androidx.viewbinding.b.a(r14, R.id.viewOnline);
        if (r13 == null) goto L25;
        return new k1((YYConstraintLayout) r14, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L25:
        throw new NullPointerException("Missing required view with ID: ".concat(r14.getResources().getResourceName(r0)));
    }

    @NonNull
    public static k1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_post_like_item, r3, false);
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
