package com.yy.hiyo.tools.revenue.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes9.dex */
public final class h implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYFrameLayout b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYConstraintLayout g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    private h(@NonNull View r1, @NonNull YYFrameLayout r2, @NonNull RecycleImageView r3, @NonNull RecycleImageView r4, @NonNull YYTextView r5, @NonNull YYConstraintLayout r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull YYTextView r9) {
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
    public static h a(@NonNull View r12) {
        int r0 = R.id.btnContainer;
        YYFrameLayout r4 = (YYFrameLayout) androidx.viewbinding.b.a(r12, R.id.btnContainer);
        if (r4 == null) goto L21;
        r0 = R.id.iconClose;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r12, R.id.iconClose);
        if (r5 == null) goto L21;
        r0 = R.id.icon_img;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r12, R.id.icon_img);
        if (r6 == null) goto L21;
        r0 = R.id.img_arrow;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.img_arrow);
        if (r7 == null) goto L21;
        r0 = R.id.ll_float;
        YYConstraintLayout r8 = (YYConstraintLayout) androidx.viewbinding.b.a(r12, R.id.ll_float);
        if (r8 == null) goto L21;
        r0 = R.id.sendBtn;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.sendBtn);
        if (r9 == null) goto L21;
        r0 = R.id.tv_content;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tv_content);
        if (r10 == null) goto L21;
        r0 = R.id.tv_tittle;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tv_tittle);
        if (r11 == null) goto L21;
        return new h(r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static h b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.float_msg_layout, r2);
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
