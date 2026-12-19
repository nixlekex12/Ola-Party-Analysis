package com.duowan.hago.virtualscene.list.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.RoundConerImageView;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements androidx.viewbinding.a {

    @NonNull
    private final ConstraintLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYView c;

    @NonNull
    public final RoundConerImageView d;

    @NonNull
    public final RoundConerImageView f;

    @NonNull
    public final YYRecyclerView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYTextView k;

    private a(@NonNull ConstraintLayout r1, @NonNull YYImageView r2, @NonNull YYView r3, @NonNull RoundConerImageView r4, @NonNull RoundConerImageView r5, @NonNull YYRecyclerView r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull YYTextView r9, @NonNull YYTextView r10) {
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
    public static a a(@NonNull View r13) {
        int r0 = R.id.icon_select_status;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r13, R.id.icon_select_status);
        if (r4 == null) goto L23;
        r0 = R.id.item_bg_select;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r13, R.id.item_bg_select);
        if (r5 == null) goto L23;
        r0 = R.id.iv_scene;
        RoundConerImageView r6 = (RoundConerImageView) androidx.viewbinding.b.a(r13, R.id.iv_scene);
        if (r6 == null) goto L23;
        r0 = R.id.iv_scene_cover;
        RoundConerImageView r7 = (RoundConerImageView) androidx.viewbinding.b.a(r13, R.id.iv_scene_cover);
        if (r7 == null) goto L23;
        r0 = R.id.rv_scene_labels;
        YYRecyclerView r8 = (YYRecyclerView) androidx.viewbinding.b.a(r13, R.id.rv_scene_labels);
        if (r8 == null) goto L23;
        r0 = R.id.tv_preview;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tv_preview);
        if (r9 == null) goto L23;
        r0 = R.id.tv_price;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tv_price);
        if (r10 == null) goto L23;
        r0 = R.id.tv_scene;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tv_scene);
        if (r11 == null) goto L23;
        r0 = R.id.tv_scene_status;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tv_scene_status);
        if (r12 == null) goto L23;
        return new a((ConstraintLayout) r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_virtual_scene, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
