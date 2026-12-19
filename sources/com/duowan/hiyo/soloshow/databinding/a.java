package com.duowan.hiyo.soloshow.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements androidx.viewbinding.a {

    @NonNull
    private final ConstraintLayout a;

    @NonNull
    public final YYLinearLayout b;

    @NonNull
    public final RoundImageView c;

    private a(@NonNull ConstraintLayout r1, @NonNull YYLinearLayout r2, @NonNull RoundImageView r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static a a(@NonNull View r3) {
        int r0 = R.id.dressBtn;
        YYLinearLayout r1 = (YYLinearLayout) androidx.viewbinding.b.a(r3, R.id.dressBtn);
        if (r1 == null) goto L9;
        r0 = R.id.dressItemBg;
        RoundImageView r2 = (RoundImageView) androidx.viewbinding.b.a(r3, R.id.dressItemBg);
        if (r2 == null) goto L9;
        return new a((ConstraintLayout) r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_solo_show_dress_recommend_item, r3, false);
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
