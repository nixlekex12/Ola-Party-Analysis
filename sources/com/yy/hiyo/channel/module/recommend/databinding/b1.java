package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Guideline;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class b1 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RoundImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final Guideline f;

    private b1(@NonNull YYConstraintLayout r1, @NonNull RoundImageView r2, @NonNull YYTextView r3, @NonNull YYTextView r4, @NonNull Guideline r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static b1 a(@NonNull View r8) {
        int r0 = R.id.ivBackground;
        RoundImageView r4 = (RoundImageView) androidx.viewbinding.b.a(r8, R.id.ivBackground);
        if (r4 == null) goto L13;
        r0 = R.id.tvSubTitle;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.tvSubTitle);
        if (r5 == null) goto L13;
        r0 = R.id.tvTitle;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.tvTitle);
        if (r6 == null) goto L13;
        r0 = R.id.vertical_guide_line;
        Guideline r7 = (Guideline) androidx.viewbinding.b.a(r8, R.id.vertical_guide_line);
        if (r7 == null) goto L13;
        return new b1((YYConstraintLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static b1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_channel_list_quick_join_v2, r3, false);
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
