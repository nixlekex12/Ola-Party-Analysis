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
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.bubble.BubbleFrameLayout;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class v1 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final BubbleFrameLayout b;

    @NonNull
    public final CircleImageView c;

    @NonNull
    public final YYLinearLayout d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYView h;

    @NonNull
    public final YYView i;

    @NonNull
    public final YYView j;

    private v1(@NonNull YYConstraintLayout r1, @NonNull BubbleFrameLayout r2, @NonNull CircleImageView r3, @NonNull YYLinearLayout r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull YYView r7, @NonNull YYView r8, @NonNull YYView r9) {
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
    public static v1 a(@NonNull View r12) {
        int r0 = R.id.arrowDown;
        BubbleFrameLayout r4 = (BubbleFrameLayout) androidx.viewbinding.b.a(r12, R.id.arrowDown);
        if (r4 == null) goto L21;
        r0 = R.id.ivAvatar;
        CircleImageView r5 = (CircleImageView) androidx.viewbinding.b.a(r12, R.id.ivAvatar);
        if (r5 == null) goto L21;
        r0 = R.id.llOnline;
        YYLinearLayout r6 = (YYLinearLayout) androidx.viewbinding.b.a(r12, R.id.llOnline);
        if (r6 == null) goto L21;
        r0 = R.id.tvDesc;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tvDesc);
        if (r7 == null) goto L21;
        r0 = R.id.tvOnlineCount;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tvOnlineCount);
        if (r8 == null) goto L21;
        r0 = R.id.viewAvatarShadow1;
        YYView r9 = (YYView) androidx.viewbinding.b.a(r12, R.id.viewAvatarShadow1);
        if (r9 == null) goto L21;
        r0 = R.id.viewAvatarShadow2;
        YYView r10 = (YYView) androidx.viewbinding.b.a(r12, R.id.viewAvatarShadow2);
        if (r10 == null) goto L21;
        r0 = R.id.viewBg;
        YYView r11 = (YYView) androidx.viewbinding.b.a(r12, R.id.viewBg);
        if (r11 == null) goto L21;
        return new v1((YYConstraintLayout) r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static v1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_tag_channel_item, r3, false);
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
