package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYButton;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class g2 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYLinearLayout b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYButton d;

    @NonNull
    public final YYTextView f;

    private g2(@NonNull YYConstraintLayout r1, @NonNull YYLinearLayout r2, @NonNull YYTextView r3, @NonNull YYButton r4, @NonNull YYTextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static g2 a(@NonNull View r8) {
        int r0 = R.id.contentLl;
        YYLinearLayout r4 = (YYLinearLayout) androidx.viewbinding.b.a(r8, R.id.contentLl);
        if (r4 == null) goto L13;
        r0 = R.id.contentTv;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.contentTv);
        if (r5 == null) goto L13;
        r0 = R.id.okBtn;
        YYButton r6 = (YYButton) androidx.viewbinding.b.a(r8, R.id.okBtn);
        if (r6 == null) goto L13;
        r0 = R.id.titleTv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.titleTv);
        if (r7 == null) goto L13;
        return new g2((YYConstraintLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static g2 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_unlock_post_permission, r3, false);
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
