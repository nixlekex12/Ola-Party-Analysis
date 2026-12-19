package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class n0 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final CircleImageView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYImageView h;

    @NonNull
    public final YYTextView i;

    private n0(@NonNull YYConstraintLayout r1, @NonNull YYTextView r2, @NonNull CircleImageView r3, @NonNull YYImageView r4, @NonNull YYImageView r5, @NonNull YYTextView r6, @NonNull YYImageView r7, @NonNull YYTextView r8) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
    }

    @NonNull
    public static n0 a(@NonNull View r11) {
        int r0 = R.id.black_list_age_local_tv;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.black_list_age_local_tv);
        if (r4 == null) goto L19;
        r0 = R.id.black_list_avatar_img;
        CircleImageView r5 = (CircleImageView) androidx.viewbinding.b.a(r11, R.id.black_list_avatar_img);
        if (r5 == null) goto L19;
        r0 = R.id.black_list_gender_img;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r11, R.id.black_list_gender_img);
        if (r6 == null) goto L19;
        r0 = R.id.black_list_identity_img;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r11, R.id.black_list_identity_img);
        if (r7 == null) goto L19;
        r0 = R.id.black_list_invite_btn;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.black_list_invite_btn);
        if (r8 == null) goto L19;
        r0 = R.id.black_list_online_state_img;
        YYImageView r9 = (YYImageView) androidx.viewbinding.b.a(r11, R.id.black_list_online_state_img);
        if (r9 == null) goto L19;
        r0 = R.id.black_list_username_tv;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.black_list_username_tv);
        if (r10 == null) goto L19;
        return new n0((YYConstraintLayout) r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static n0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_black_list, r3, false);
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
