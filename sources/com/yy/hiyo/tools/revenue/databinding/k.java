package com.yy.hiyo.tools.revenue.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes9.dex */
public final class k implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYConstraintLayout b;

    @NonNull
    public final CircleImageView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    private k(@NonNull View r1, @NonNull YYConstraintLayout r2, @NonNull CircleImageView r3, @NonNull YYTextView r4, @NonNull YYTextView r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static k a(@NonNull View r9) {
        int r0 = R.id.follow_float;
        YYConstraintLayout r4 = (YYConstraintLayout) androidx.viewbinding.b.a(r9, R.id.follow_float);
        if (r4 == null) goto L15;
        r0 = R.id.iconClose;
        CircleImageView r5 = (CircleImageView) androidx.viewbinding.b.a(r9, R.id.iconClose);
        if (r5 == null) goto L15;
        r0 = R.id.tv_btn;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tv_btn);
        if (r6 == null) goto L15;
        r0 = R.id.tv_content;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tv_content);
        if (r7 == null) goto L15;
        r0 = R.id.tv_tittle;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tv_tittle);
        if (r8 == null) goto L15;
        return new k(r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static k b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.float_msg_solo_switch_guide_view, r2);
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
