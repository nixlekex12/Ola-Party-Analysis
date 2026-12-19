package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYConstraintLayout c;

    @NonNull
    public final CircleImageView d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYView j;

    private a(@NonNull YYConstraintLayout r1, @NonNull YYTextView r2, @NonNull YYConstraintLayout r3, @NonNull CircleImageView r4, @NonNull YYImageView r5, @NonNull YYTextView r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull YYView r9) {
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
    public static a a(@NonNull View r12) {
        int r0 = R.id.btn_send;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.btn_send);
        if (r4 == null) goto L19;
        YYConstraintLayout r5 = (YYConstraintLayout) r12;
        r0 = R.id.iv_avatar;
        CircleImageView r6 = (CircleImageView) androidx.viewbinding.b.a(r12, R.id.iv_avatar);
        if (r6 == null) goto L19;
        r0 = R.id.iv_icon_gender;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r12, R.id.iv_icon_gender);
        if (r7 == null) goto L19;
        r0 = R.id.tv_age;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tv_age);
        if (r8 == null) goto L19;
        r0 = R.id.tv_location;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tv_location);
        if (r9 == null) goto L19;
        r0 = R.id.tv_nickname;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tv_nickname);
        if (r10 == null) goto L19;
        r0 = R.id.v_divider;
        YYView r11 = (YYView) androidx.viewbinding.b.a(r12, R.id.v_divider);
        if (r11 == null) goto L19;
        return new a(r5, r4, r5, r6, r7, r8, r9, r10, r11);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.adapter_dress_mall_friend_list_item, r3, false);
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
