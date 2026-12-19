package com.yy.hiyo.camera.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.YYPlaceHolderView;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYImageView g;

    @NonNull
    public final YYImageView h;

    @NonNull
    public final YYImageView i;

    @NonNull
    public final YYImageView j;

    @NonNull
    public final YYImageView k;

    @NonNull
    public final YYImageView l;

    @NonNull
    public final YYImageView m;

    @NonNull
    public final YYImageView n;

    @NonNull
    public final YYImageView o;

    @NonNull
    public final YYImageView p;

    @NonNull
    public final YYImageView q;

    @NonNull
    public final YYConstraintLayout r;

    @NonNull
    public final YYPlaceHolderView s;

    private c(@NonNull YYConstraintLayout r3, @NonNull YYImageView r4, @NonNull YYImageView r5, @NonNull YYImageView r6, @NonNull YYTextView r7, @NonNull YYImageView r8, @NonNull YYImageView r9, @NonNull YYImageView r10, @NonNull YYImageView r11, @NonNull YYImageView r12, @NonNull YYImageView r13, @NonNull YYImageView r14, @NonNull YYImageView r15, @NonNull YYImageView r16, @NonNull YYImageView r17, @NonNull YYImageView r18, @NonNull YYConstraintLayout r19, @NonNull YYPlaceHolderView r20) {
        this.a = r3;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.f = r7;
        this.g = r8;
        this.h = r9;
        this.i = r10;
        this.j = r11;
        this.k = r12;
        this.l = r13;
        this.m = r14;
        this.n = r15;
        this.o = r16;
        this.p = r17;
        this.q = r18;
        this.r = r19;
        this.s = r20;
    }

    @NonNull
    public static c a(@NonNull View r22) {
        int r1 = R.id.bottom_change_orientation;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r22, R.id.bottom_change_orientation);
        if (r5 == null) goto L39;
        r1 = R.id.bottom_copy;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r22, R.id.bottom_copy);
        if (r6 == null) goto L39;
        r1 = R.id.bottom_delete;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r22, R.id.bottom_delete);
        if (r7 == null) goto L39;
        r1 = R.id.bottom_discover;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r22, R.id.bottom_discover);
        if (r8 == null) goto L39;
        r1 = R.id.bottom_edit;
        YYImageView r9 = (YYImageView) androidx.viewbinding.b.a(r22, R.id.bottom_edit);
        if (r9 == null) goto L39;
        r1 = R.id.bottom_favorite;
        YYImageView r10 = (YYImageView) androidx.viewbinding.b.a(r22, R.id.bottom_favorite);
        if (r10 == null) goto L39;
        r1 = R.id.bottom_move;
        YYImageView r11 = (YYImageView) androidx.viewbinding.b.a(r22, R.id.bottom_move);
        if (r11 == null) goto L39;
        r1 = R.id.bottom_properties;
        YYImageView r12 = (YYImageView) androidx.viewbinding.b.a(r22, R.id.bottom_properties);
        if (r12 == null) goto L39;
        r1 = R.id.bottom_rename;
        YYImageView r13 = (YYImageView) androidx.viewbinding.b.a(r22, R.id.bottom_rename);
        if (r13 == null) goto L39;
        r1 = R.id.bottom_rotate;
        YYImageView r14 = (YYImageView) androidx.viewbinding.b.a(r22, R.id.bottom_rotate);
        if (r14 == null) goto L39;
        r1 = R.id.bottom_set_as;
        YYImageView r15 = (YYImageView) androidx.viewbinding.b.a(r22, R.id.bottom_set_as);
        if (r15 == null) goto L39;
        r1 = R.id.bottom_share;
        YYImageView r16 = (YYImageView) androidx.viewbinding.b.a(r22, R.id.bottom_share);
        if (r16 == null) goto L39;
        r1 = R.id.bottom_show_on_map;
        YYImageView r17 = (YYImageView) androidx.viewbinding.b.a(r22, R.id.bottom_show_on_map);
        if (r17 == null) goto L39;
        r1 = R.id.bottom_slideshow;
        YYImageView r18 = (YYImageView) androidx.viewbinding.b.a(r22, R.id.bottom_slideshow);
        if (r18 == null) goto L39;
        r1 = R.id.bottom_toggle_file_visibility;
        YYImageView r19 = (YYImageView) androidx.viewbinding.b.a(r22, R.id.bottom_toggle_file_visibility);
        if (r19 == null) goto L39;
        r1 = R.id.clBottomTool;
        YYConstraintLayout r20 = (YYConstraintLayout) androidx.viewbinding.b.a(r22, R.id.clBottomTool);
        if (r20 == null) goto L39;
        r1 = R.id.pvBottomOther;
        YYPlaceHolderView r21 = (YYPlaceHolderView) androidx.viewbinding.b.a(r22, R.id.pvBottomOther);
        if (r21 == null) goto L39;
        return new c((YYConstraintLayout) r22, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21);
    L39:
        throw new NullPointerException("Missing required view with ID: ".concat(r22.getResources().getResourceName(r1)));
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
