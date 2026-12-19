package com.yy.hiyo.home.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.rclayout.RCLinearLayout;

/* JADX INFO: loaded from: classes8.dex */
public final class e implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final RCLinearLayout b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final CircleImageView d;

    @NonNull
    public final CircleImageView f;

    @NonNull
    public final CircleImageView g;

    @NonNull
    public final RecycleImageView h;

    @NonNull
    public final RecycleImageView i;

    @NonNull
    public final CircleImageView j;

    @NonNull
    public final CircleImageView k;

    @NonNull
    public final YYTextView l;

    private e(@NonNull View r1, @NonNull RCLinearLayout r2, @NonNull YYTextView r3, @NonNull CircleImageView r4, @NonNull CircleImageView r5, @NonNull CircleImageView r6, @NonNull RecycleImageView r7, @NonNull RecycleImageView r8, @NonNull CircleImageView r9, @NonNull CircleImageView r10, @NonNull YYTextView r11) {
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
    public static e a(@NonNull View r14) {
        int r0 = R.id.bg_layout;
        RCLinearLayout r4 = (RCLinearLayout) androidx.viewbinding.b.a(r14, R.id.bg_layout);
        if (r4 == null) goto L25;
        r0 = R.id.btnView;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.btnView);
        if (r5 == null) goto L25;
        r0 = R.id.iv_avatar_one;
        CircleImageView r6 = (CircleImageView) androidx.viewbinding.b.a(r14, R.id.iv_avatar_one);
        if (r6 == null) goto L25;
        r0 = R.id.iv_avatar_three;
        CircleImageView r7 = (CircleImageView) androidx.viewbinding.b.a(r14, R.id.iv_avatar_three);
        if (r7 == null) goto L25;
        r0 = R.id.iv_avatar_two;
        CircleImageView r8 = (CircleImageView) androidx.viewbinding.b.a(r14, R.id.iv_avatar_two);
        if (r8 == null) goto L25;
        r0 = R.id.ivBg;
        RecycleImageView r9 = (RecycleImageView) androidx.viewbinding.b.a(r14, R.id.ivBg);
        if (r9 == null) goto L25;
        r0 = R.id.ivClose;
        RecycleImageView r10 = (RecycleImageView) androidx.viewbinding.b.a(r14, R.id.ivClose);
        if (r10 == null) goto L25;
        r0 = R.id.iv_mask_three;
        CircleImageView r11 = (CircleImageView) androidx.viewbinding.b.a(r14, R.id.iv_mask_three);
        if (r11 == null) goto L25;
        r0 = R.id.iv_mask_two;
        CircleImageView r12 = (CircleImageView) androidx.viewbinding.b.a(r14, R.id.iv_mask_two);
        if (r12 == null) goto L25;
        r0 = R.id.tv_desc;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.tv_desc);
        if (r13 == null) goto L25;
        return new e(r14, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L25:
        throw new NullPointerException("Missing required view with ID: ".concat(r14.getResources().getResourceName(r0)));
    }

    @NonNull
    public static e b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_no_action_user_active_voice_room, r2);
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
