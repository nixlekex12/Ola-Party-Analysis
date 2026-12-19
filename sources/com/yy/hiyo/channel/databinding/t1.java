package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.hiyo.channel.component.bottombar.virtual.BottomPropContainer;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class t1 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final BottomPropContainer g;

    @NonNull
    public final RecycleImageView h;

    @NonNull
    public final RecycleImageView i;

    @NonNull
    public final RoundImageView j;

    @NonNull
    public final CircleImageView k;

    private t1(@NonNull YYConstraintLayout r1, @NonNull RecycleImageView r2, @NonNull RecycleImageView r3, @NonNull RecycleImageView r4, @NonNull RecycleImageView r5, @NonNull BottomPropContainer r6, @NonNull RecycleImageView r7, @NonNull RecycleImageView r8, @NonNull RoundImageView r9, @NonNull CircleImageView r10) {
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
    }

    @NonNull
    public static t1 a(@NonNull View r13) {
        int r0 = R.id.actionIv;
        RecycleImageView r4 = (RecycleImageView) androidx.viewbinding.b.a(r13, R.id.actionIv);
        if (r4 == null) goto L23;
        r0 = R.id.changeVisionIv;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r13, R.id.changeVisionIv);
        if (r5 == null) goto L23;
        r0 = R.id.down_mic;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r13, R.id.down_mic);
        if (r6 == null) goto L23;
        r0 = R.id.iv_camera_share;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r13, R.id.iv_camera_share);
        if (r7 == null) goto L23;
        r0 = R.id.iv_gift;
        BottomPropContainer r8 = (BottomPropContainer) androidx.viewbinding.b.a(r13, R.id.iv_gift);
        if (r8 == null) goto L23;
        r0 = R.id.iv_input_entrance;
        RecycleImageView r9 = (RecycleImageView) androidx.viewbinding.b.a(r13, R.id.iv_input_entrance);
        if (r9 == null) goto L23;
        r0 = R.id.iv_mic;
        RecycleImageView r10 = (RecycleImageView) androidx.viewbinding.b.a(r13, R.id.iv_mic);
        if (r10 == null) goto L23;
        r0 = R.id.iv_virtual_person;
        RoundImageView r11 = (RoundImageView) androidx.viewbinding.b.a(r13, R.id.iv_virtual_person);
        if (r11 == null) goto L23;
        r0 = R.id.iv_virtual_person_receive_guide;
        CircleImageView r12 = (CircleImageView) androidx.viewbinding.b.a(r13, R.id.iv_virtual_person_receive_guide);
        if (r12 == null) goto L23;
        return new t1((YYConstraintLayout) r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static t1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_channel_bottom_virtual, r3, false);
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
