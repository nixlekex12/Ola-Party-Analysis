package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class e2 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RoundImageView b;

    @NonNull
    public final YYView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYView g;

    private e2(@NonNull YYConstraintLayout r1, @NonNull RoundImageView r2, @NonNull YYView r3, @NonNull YYTextView r4, @NonNull YYTextView r5, @NonNull YYView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static e2 a(@NonNull View r9) {
        int r0 = R.id.ivImageBg;
        RoundImageView r4 = (RoundImageView) androidx.viewbinding.b.a(r9, R.id.ivImageBg);
        if (r4 == null) goto L15;
        r0 = R.id.ivSelectedBg;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r9, R.id.ivSelectedBg);
        if (r5 == null) goto L15;
        r0 = R.id.tvNameSelected;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tvNameSelected);
        if (r6 == null) goto L15;
        r0 = R.id.tvNameUnselected;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tvNameUnselected);
        if (r7 == null) goto L15;
        r0 = R.id.viewUnselectedShadow;
        YYView r8 = (YYView) androidx.viewbinding.b.a(r9, R.id.viewUnselectedShadow);
        if (r8 == null) goto L15;
        return new e2((YYConstraintLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static e2 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_topic_list_item, r3, false);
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
