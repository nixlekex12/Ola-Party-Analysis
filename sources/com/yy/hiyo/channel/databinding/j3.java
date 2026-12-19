package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.relation.base.follow.view.FollowView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class j3 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final YYLinearLayout c;

    @NonNull
    public final CircleImageView d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final FollowView i;

    @NonNull
    public final YYTextView j;

    private j3(@NonNull YYConstraintLayout r1, @NonNull YYView r2, @NonNull YYLinearLayout r3, @NonNull CircleImageView r4, @NonNull YYImageView r5, @NonNull YYTextView r6, @NonNull YYTextView r7, @NonNull FollowView r8, @NonNull YYTextView r9) {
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
    public static j3 a(@NonNull View r12) {
        int r0 = R.id.divider;
        YYView r4 = (YYView) androidx.viewbinding.b.a(r12, R.id.divider);
        if (r4 == null) goto L21;
        r0 = R.id.infoContainer;
        YYLinearLayout r5 = (YYLinearLayout) androidx.viewbinding.b.a(r12, R.id.infoContainer);
        if (r5 == null) goto L21;
        r0 = R.id.ivAvatar;
        CircleImageView r6 = (CircleImageView) androidx.viewbinding.b.a(r12, R.id.ivAvatar);
        if (r6 == null) goto L21;
        r0 = R.id.ivGender;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r12, R.id.ivGender);
        if (r7 == null) goto L21;
        r0 = R.id.tvAge;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tvAge);
        if (r8 == null) goto L21;
        r0 = R.id.tvDescribe;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tvDescribe);
        if (r9 == null) goto L21;
        r0 = R.id.tvFollow;
        FollowView r10 = (FollowView) androidx.viewbinding.b.a(r12, R.id.tvFollow);
        if (r10 == null) goto L21;
        r0 = R.id.tvNick;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tvNick);
        if (r11 == null) goto L21;
        return new j3((YYConstraintLayout) r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static j3 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_follow_recommend_item, r3, false);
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
