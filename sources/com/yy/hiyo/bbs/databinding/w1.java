package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class w1 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final CircleImageView b;

    @NonNull
    public final CircleImageView c;

    @NonNull
    public final CircleImageView d;

    @NonNull
    public final RoundImageView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYLinearLayout h;

    @NonNull
    public final YYTextView i;

    private w1(@NonNull YYConstraintLayout r1, @NonNull CircleImageView r2, @NonNull CircleImageView r3, @NonNull CircleImageView r4, @NonNull RoundImageView r5, @NonNull YYTextView r6, @NonNull YYLinearLayout r7, @NonNull YYTextView r8) {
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
    public static w1 a(@NonNull View r11) {
        int r0 = R.id.avatarIv1;
        CircleImageView r4 = (CircleImageView) androidx.viewbinding.b.a(r11, R.id.avatarIv1);
        if (r4 == null) goto L19;
        r0 = R.id.avatarIv2;
        CircleImageView r5 = (CircleImageView) androidx.viewbinding.b.a(r11, R.id.avatarIv2);
        if (r5 == null) goto L19;
        r0 = R.id.avatarIv3;
        CircleImageView r6 = (CircleImageView) androidx.viewbinding.b.a(r11, R.id.avatarIv3);
        if (r6 == null) goto L19;
        r0 = R.id.channelAvatarIv;
        RoundImageView r7 = (RoundImageView) androidx.viewbinding.b.a(r11, R.id.channelAvatarIv);
        if (r7 == null) goto L19;
        r0 = R.id.channelNameTv;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.channelNameTv);
        if (r8 == null) goto L19;
        r0 = R.id.onlineContainer;
        YYLinearLayout r9 = (YYLinearLayout) androidx.viewbinding.b.a(r11, R.id.onlineContainer);
        if (r9 == null) goto L19;
        r0 = R.id.onlineTv;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.onlineTv);
        if (r10 == null) goto L19;
        return new w1((YYConstraintLayout) r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static w1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_tag_channel_new_item, r3, false);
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
