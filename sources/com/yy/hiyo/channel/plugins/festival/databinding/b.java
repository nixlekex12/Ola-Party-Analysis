package com.yy.hiyo.channel.plugins.festival.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.NiceImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final NiceImageView b;

    @NonNull
    public final NiceImageView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final YYConstraintLayout g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final YYConstraintLayout l;

    private b(@NonNull View r1, @NonNull NiceImageView r2, @NonNull NiceImageView r3, @NonNull YYImageView r4, @NonNull YYImageView r5, @NonNull YYConstraintLayout r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull YYTextView r9, @NonNull YYTextView r10, @NonNull YYConstraintLayout r11) {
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
    public static b a(@NonNull View r14) {
        int r0 = R.id.ivImg;
        NiceImageView r4 = (NiceImageView) androidx.viewbinding.b.a(r14, R.id.ivImg);
        if (r4 == null) goto L25;
        r0 = R.id.ivMask;
        NiceImageView r5 = (NiceImageView) androidx.viewbinding.b.a(r14, R.id.ivMask);
        if (r5 == null) goto L25;
        r0 = R.id.ivSelected;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r14, R.id.ivSelected);
        if (r6 == null) goto L25;
        r0 = R.id.ivUpload;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r14, R.id.ivUpload);
        if (r7 == null) goto L25;
        r0 = R.id.notUploadLayout;
        YYConstraintLayout r8 = (YYConstraintLayout) androidx.viewbinding.b.a(r14, R.id.notUploadLayout);
        if (r8 == null) goto L25;
        r0 = R.id.tvDelete;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.tvDelete);
        if (r9 == null) goto L25;
        r0 = R.id.tvReUpload;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.tvReUpload);
        if (r10 == null) goto L25;
        r0 = R.id.tvStatus;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.tvStatus);
        if (r11 == null) goto L25;
        r0 = R.id.tvUpload;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.tvUpload);
        if (r12 == null) goto L25;
        r0 = R.id.uploadedLayout;
        YYConstraintLayout r13 = (YYConstraintLayout) androidx.viewbinding.b.a(r14, R.id.uploadedLayout);
        if (r13 == null) goto L25;
        return new b(r14, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L25:
        throw new NullPointerException("Missing required view with ID: ".concat(r14.getResources().getResourceName(r0)));
    }

    @NonNull
    public static b b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_screen_custom_bg_item_view, r2);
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
