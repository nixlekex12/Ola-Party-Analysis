package com.yy.hiyo.bbs.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes6.dex */
public final class y2 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYProgressBar b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYView f;

    private y2(@NonNull YYConstraintLayout r1, @NonNull YYProgressBar r2, @NonNull YYTextView r3, @NonNull YYTextView r4, @NonNull YYView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static y2 a(@NonNull View r8) {
        int r0 = R.id.progress;
        YYProgressBar r4 = (YYProgressBar) androidx.viewbinding.b.a(r8, R.id.progress);
        if (r4 == null) goto L13;
        r0 = R.id.tvProgress;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.tvProgress);
        if (r5 == null) goto L13;
        r0 = R.id.tvTip;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.tvTip);
        if (r6 == null) goto L13;
        r0 = R.id.viewPost;
        YYView r7 = (YYView) androidx.viewbinding.b.a(r8, R.id.viewPost);
        if (r7 == null) goto L13;
        return new y2((YYConstraintLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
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
