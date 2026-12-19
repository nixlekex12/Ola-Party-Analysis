package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.base.widget.UserTagsLayout;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class t2 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final CircleImageView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final YYSvgaImageView d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final UserTagsLayout g;

    @NonNull
    public final YYTextView h;

    private t2(@NonNull View r1, @NonNull CircleImageView r2, @NonNull RecycleImageView r3, @NonNull YYSvgaImageView r4, @NonNull RecycleImageView r5, @NonNull UserTagsLayout r6, @NonNull YYTextView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static t2 a(@NonNull View r10) {
        int r0 = R.id.avatarImg;
        CircleImageView r4 = (CircleImageView) androidx.viewbinding.b.a(r10, R.id.avatarImg);
        if (r4 == null) goto L17;
        r0 = R.id.bgImg;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r10, R.id.bgImg);
        if (r5 == null) goto L17;
        r0 = R.id.bgSvga;
        YYSvgaImageView r6 = (YYSvgaImageView) androidx.viewbinding.b.a(r10, R.id.bgSvga);
        if (r6 == null) goto L17;
        r0 = R.id.medalImg;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r10, R.id.medalImg);
        if (r7 == null) goto L17;
        r0 = R.id.userTagLayout;
        UserTagsLayout r8 = (UserTagsLayout) androidx.viewbinding.b.a(r10, R.id.userTagLayout);
        if (r8 == null) goto L17;
        r0 = R.id.username;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.username);
        if (r9 == null) goto L17;
        return new t2(r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static t2 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_entrance_show_video_flash, r2);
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
