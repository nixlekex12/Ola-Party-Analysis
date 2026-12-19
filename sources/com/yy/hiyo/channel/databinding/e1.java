package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class e1 implements androidx.viewbinding.a {

    @NonNull
    private final YYFrameLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final CircleImageView c;

    @NonNull
    public final YYRecyclerView d;

    @NonNull
    public final YYConstraintLayout f;

    @NonNull
    public final YYTextView g;

    private e1(@NonNull YYFrameLayout r1, @NonNull YYImageView r2, @NonNull CircleImageView r3, @NonNull YYRecyclerView r4, @NonNull YYConstraintLayout r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static e1 a(@NonNull View r9) {
        int r0 = R.id.ivClose;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r9, R.id.ivClose);
        if (r4 == null) goto L15;
        r0 = R.id.ivCover;
        CircleImageView r5 = (CircleImageView) androidx.viewbinding.b.a(r9, R.id.ivCover);
        if (r5 == null) goto L15;
        r0 = R.id.rvList;
        YYRecyclerView r6 = (YYRecyclerView) androidx.viewbinding.b.a(r9, R.id.rvList);
        if (r6 == null) goto L15;
        r0 = R.id.titleLayout;
        YYConstraintLayout r7 = (YYConstraintLayout) androidx.viewbinding.b.a(r9, R.id.titleLayout);
        if (r7 == null) goto L15;
        r0 = R.id.tvTitle;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tvTitle);
        if (r8 == null) goto L15;
        return new e1((YYFrameLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static e1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_act_feedback_dialog, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYFrameLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
