package com.yy.hiyo.search.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;

/* JADX INFO: loaded from: classes9.dex */
public final class c implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYEditText b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYRelativeLayout f;

    private c(@NonNull View r1, @NonNull YYEditText r2, @NonNull YYImageView r3, @NonNull YYImageView r4, @NonNull YYRelativeLayout r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static c a(@NonNull View r8) {
        int r0 = R.id.et_input;
        YYEditText r4 = (YYEditText) androidx.viewbinding.b.a(r8, R.id.et_input);
        if (r4 == null) goto L13;
        r0 = R.id.iv_back;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r8, R.id.iv_back);
        if (r5 == null) goto L13;
        r0 = R.id.iv_clear;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r8, R.id.iv_clear);
        if (r6 == null) goto L13;
        r0 = R.id.rl_search;
        YYRelativeLayout r7 = (YYRelativeLayout) androidx.viewbinding.b.a(r8, R.id.rl_search);
        if (r7 == null) goto L13;
        return new c(r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public View getRoot() {
        return this.a;
    }
}
