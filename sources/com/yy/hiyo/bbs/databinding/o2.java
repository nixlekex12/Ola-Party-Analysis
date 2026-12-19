package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class o2 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final RoundImageView c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    private o2(@NonNull YYConstraintLayout r1, @NonNull RecycleImageView r2, @NonNull RoundImageView r3, @NonNull RecycleImageView r4, @NonNull YYTextView r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static o2 a(@NonNull View r9) {
        int r0 = R.id.groupIcon;
        RecycleImageView r4 = (RecycleImageView) androidx.viewbinding.b.a(r9, R.id.groupIcon);
        if (r4 == null) goto L15;
        r0 = R.id.iconView;
        RoundImageView r5 = (RoundImageView) androidx.viewbinding.b.a(r9, R.id.iconView);
        if (r5 == null) goto L15;
        r0 = R.id.selectedIcon;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r9, R.id.selectedIcon);
        if (r6 == null) goto L15;
        r0 = R.id.subTitle;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.subTitle);
        if (r7 == null) goto L15;
        r0 = R.id.tagText;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tagText);
        if (r8 == null) goto L15;
        return new o2((YYConstraintLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static o2 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.tag_square_item, r3, false);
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
