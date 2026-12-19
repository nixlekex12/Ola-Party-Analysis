package com.yy.report.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes10.dex */
public final class e implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    private e(@NonNull YYLinearLayout r1, @NonNull YYTextView r2, @NonNull YYTextView r3, @NonNull YYTextView r4, @NonNull YYTextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static e a(@NonNull View r8) {
        int r0 = R.id.tv_banned_content;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.tv_banned_content);
        if (r4 == null) goto L13;
        r0 = R.id.tv_banned_tittle;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.tv_banned_tittle);
        if (r5 == null) goto L13;
        r0 = R.id.tvCancel;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.tvCancel);
        if (r6 == null) goto L13;
        r0 = R.id.tvUnbanned;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.tvUnbanned);
        if (r7 == null) goto L13;
        return new e((YYLinearLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static e c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_sit_down_banned_dialog, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYLinearLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
