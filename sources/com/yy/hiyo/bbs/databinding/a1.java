package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes6.dex */
public final class a1 implements androidx.viewbinding.a {

    @NonNull
    private final CoordinatorLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final YYConstraintLayout d;

    @NonNull
    public final YYFrameLayout f;

    @NonNull
    public final YYTextView g;

    private a1(@NonNull CoordinatorLayout r1, @NonNull YYView r2, @NonNull RecycleImageView r3, @NonNull YYConstraintLayout r4, @NonNull YYFrameLayout r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static a1 a(@NonNull View r9) {
        int r0 = R.id.inputFrame;
        YYView r4 = (YYView) androidx.viewbinding.b.a(r9, R.id.inputFrame);
        if (r4 == null) goto L15;
        r0 = R.id.iv_at;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r9, R.id.iv_at);
        if (r5 == null) goto L15;
        r0 = R.id.likeAndCommentPanelContainer;
        YYConstraintLayout r6 = (YYConstraintLayout) androidx.viewbinding.b.a(r9, R.id.likeAndCommentPanelContainer);
        if (r6 == null) goto L15;
        r0 = R.id.listPanel;
        YYFrameLayout r7 = (YYFrameLayout) androidx.viewbinding.b.a(r9, R.id.listPanel);
        if (r7 == null) goto L15;
        r0 = R.id.tv_detail_reply;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tv_detail_reply);
        if (r8 == null) goto L15;
        return new a1((CoordinatorLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_like_and_comment_panel, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public CoordinatorLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
