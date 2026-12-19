package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class m1 implements androidx.viewbinding.a {

    @NonNull
    private final ConstraintLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final YYRecyclerView g;

    @NonNull
    public final YYTextView h;

    private m1(@NonNull ConstraintLayout r1, @NonNull YYImageView r2, @NonNull YYTextView r3, @NonNull YYTextView r4, @NonNull YYImageView r5, @NonNull YYRecyclerView r6, @NonNull YYTextView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static m1 a(@NonNull View r10) {
        int r0 = R.id.btnClose;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r10, R.id.btnClose);
        if (r4 == null) goto L17;
        r0 = R.id.btnNoTips;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.btnNoTips);
        if (r5 == null) goto L17;
        r0 = R.id.btnWear;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.btnWear);
        if (r6 == null) goto L17;
        r0 = R.id.dialogBg;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r10, R.id.dialogBg);
        if (r7 == null) goto L17;
        r0 = R.id.recyclerView;
        YYRecyclerView r8 = (YYRecyclerView) androidx.viewbinding.b.a(r10, R.id.recyclerView);
        if (r8 == null) goto L17;
        r0 = R.id.title;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.title);
        if (r9 == null) goto L17;
        return new m1((ConstraintLayout) r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static m1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_dress_recommend_dialog, r3, false);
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
