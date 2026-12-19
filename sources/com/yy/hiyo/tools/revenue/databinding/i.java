package com.yy.hiyo.tools.revenue.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes9.dex */
public final class i implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYConstraintLayout b;

    @NonNull
    public final CircleImageView c;

    @NonNull
    public final RoundImageView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    private i(@NonNull View r1, @NonNull YYConstraintLayout r2, @NonNull CircleImageView r3, @NonNull RoundImageView r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull YYTextView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static i a(@NonNull View r10) {
        int r0 = R.id.follow_float;
        YYConstraintLayout r4 = (YYConstraintLayout) androidx.viewbinding.b.a(r10, R.id.follow_float);
        if (r4 == null) goto L17;
        r0 = R.id.iconClose;
        CircleImageView r5 = (CircleImageView) androidx.viewbinding.b.a(r10, R.id.iconClose);
        if (r5 == null) goto L17;
        r0 = R.id.icon_img;
        RoundImageView r6 = (RoundImageView) androidx.viewbinding.b.a(r10, R.id.icon_img);
        if (r6 == null) goto L17;
        r0 = R.id.tv_btn;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tv_btn);
        if (r7 == null) goto L17;
        r0 = R.id.tv_content;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tv_content);
        if (r8 == null) goto L17;
        r0 = R.id.tv_tittle;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tv_tittle);
        if (r9 == null) goto L17;
        return new i(r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static i b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.float_msg_more_lines_view, r2);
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
