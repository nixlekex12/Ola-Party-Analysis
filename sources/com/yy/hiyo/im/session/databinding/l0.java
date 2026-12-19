package com.yy.hiyo.im.session.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class l0 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final CircleImageView d;

    @NonNull
    public final Space f;

    @NonNull
    public final YYSvgaImageView g;

    @NonNull
    public final YYSvgaImageView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final YYTextView l;

    private l0(@NonNull YYConstraintLayout r1, @NonNull YYView r2, @NonNull RecycleImageView r3, @NonNull CircleImageView r4, @NonNull Space r5, @NonNull YYSvgaImageView r6, @NonNull YYSvgaImageView r7, @NonNull YYTextView r8, @NonNull YYTextView r9, @NonNull YYTextView r10, @NonNull YYTextView r11) {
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
    public static l0 a(@NonNull View r14) {
        int r0 = R.id.divideLine;
        YYView r4 = (YYView) androidx.viewbinding.b.a(r14, R.id.divideLine);
        if (r4 == null) goto L25;
        r0 = R.id.imgPlugin;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r14, R.id.imgPlugin);
        if (r5 == null) goto L25;
        r0 = R.id.ivAvatar;
        CircleImageView r6 = (CircleImageView) androidx.viewbinding.b.a(r14, R.id.ivAvatar);
        if (r6 == null) goto L25;
        r0 = R.id.ivAvatarEndMargin;
        Space r7 = (Space) androidx.viewbinding.b.a(r14, R.id.ivAvatarEndMargin);
        if (r7 == null) goto L25;
        r0 = R.id.memberSvga;
        YYSvgaImageView r8 = (YYSvgaImageView) androidx.viewbinding.b.a(r14, R.id.memberSvga);
        if (r8 == null) goto L25;
        r0 = R.id.onlineSvga;
        YYSvgaImageView r9 = (YYSvgaImageView) androidx.viewbinding.b.a(r14, R.id.onlineSvga);
        if (r9 == null) goto L25;
        r0 = R.id.tvName;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.tvName);
        if (r10 == null) goto L25;
        r0 = R.id.tvPlugin;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.tvPlugin);
        if (r11 == null) goto L25;
        r0 = R.id.tvRoomCount;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.tvRoomCount);
        if (r12 == null) goto L25;
        r0 = R.id.tvRoomName;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.tvRoomName);
        if (r13 == null) goto L25;
        return new l0((YYConstraintLayout) r14, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L25:
        throw new NullPointerException("Missing required view with ID: ".concat(r14.getResources().getResourceName(r0)));
    }

    @NonNull
    public static l0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.im_layout_active_list_item_vertical, r3, false);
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
