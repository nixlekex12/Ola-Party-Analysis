package com.yy.hiyo.login.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class e implements androidx.viewbinding.a {

    @NonNull
    private final ConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final SimpleTitleBar f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final TextView h;

    private e(@NonNull ConstraintLayout r1, @NonNull YYTextView r2, @NonNull YYTextView r3, @NonNull YYTextView r4, @NonNull SimpleTitleBar r5, @NonNull YYTextView r6, @NonNull TextView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static e a(@NonNull View r10) {
        int r0 = R.id.othersBtn;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.othersBtn);
        if (r4 == null) goto L17;
        r0 = R.id.phoneBtn;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.phoneBtn);
        if (r5 == null) goto L17;
        r0 = R.id.searchBtn;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.searchBtn);
        if (r6 == null) goto L17;
        r0 = R.id.titleBar;
        SimpleTitleBar r7 = (SimpleTitleBar) androidx.viewbinding.b.a(r10, R.id.titleBar);
        if (r7 == null) goto L17;
        r0 = R.id.top_tips;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.top_tips);
        if (r8 == null) goto L17;
        r0 = R.id.top_title;
        TextView r9 = (TextView) androidx.viewbinding.b.a(r10, R.id.top_title);
        if (r9 == null) goto L17;
        return new e((ConstraintLayout) r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static e c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.login_change_bind_main, r3, false);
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
