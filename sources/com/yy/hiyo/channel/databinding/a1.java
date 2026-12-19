package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.weight.image.RoundConerImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class a1 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RoundConerImageView b;

    @NonNull
    public final View c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final YYSvgaImageView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    private a1(@NonNull YYConstraintLayout r1, @NonNull RoundConerImageView r2, @NonNull View r3, @NonNull RecycleImageView r4, @NonNull YYSvgaImageView r5, @NonNull YYTextView r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull YYTextView r9) {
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
    public static a1 a(@NonNull View r12) {
        int r0 = R.id.civ_avatar;
        RoundConerImageView r4 = (RoundConerImageView) androidx.viewbinding.b.a(r12, R.id.civ_avatar);
        if (r4 == null) goto L21;
        r0 = R.id.divider;
        View r5 = androidx.viewbinding.b.a(r12, R.id.divider);
        if (r5 == null) goto L21;
        r0 = R.id.iv_room_type;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r12, R.id.iv_room_type);
        if (r6 == null) goto L21;
        r0 = R.id.svga_online;
        YYSvgaImageView r7 = (YYSvgaImageView) androidx.viewbinding.b.a(r12, R.id.svga_online);
        if (r7 == null) goto L21;
        r0 = R.id.tv_anchor_name;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tv_anchor_name);
        if (r8 == null) goto L21;
        r0 = R.id.tv_channel_name;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tv_channel_name);
        if (r9 == null) goto L21;
        r0 = R.id.tv_online_count;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tv_online_count);
        if (r10 == null) goto L21;
        r0 = R.id.tv_room_type;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tv_room_type);
        if (r11 == null) goto L21;
        return new a1((YYConstraintLayout) r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_history_room, r3, false);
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
