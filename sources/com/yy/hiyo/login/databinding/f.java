package com.yy.hiyo.login.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class f implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final SimpleTitleBar g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    private f(@NonNull YYLinearLayout r1, @NonNull YYTextView r2, @NonNull RecycleImageView r3, @NonNull RecycleImageView r4, @NonNull RecycleImageView r5, @NonNull SimpleTitleBar r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull YYTextView r9) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
        this.j = r9;
    }

    @NonNull
    public static f a(@NonNull View r12) {
        int r0 = R.id.description;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.description);
        if (r4 == null) goto L21;
        r0 = R.id.google_snapshot;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r12, R.id.google_snapshot);
        if (r5 == null) goto L21;
        r0 = R.id.in_app_snapshot;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r12, R.id.in_app_snapshot);
        if (r6 == null) goto L21;
        r0 = R.id.other_snapshot;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r12, R.id.other_snapshot);
        if (r7 == null) goto L21;
        r0 = R.id.titleBar;
        SimpleTitleBar r8 = (SimpleTitleBar) androidx.viewbinding.b.a(r12, R.id.titleBar);
        if (r8 == null) goto L21;
        r0 = R.id.title_google_order;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.title_google_order);
        if (r9 == null) goto L21;
        r0 = R.id.title_in_app_order;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.title_in_app_order);
        if (r10 == null) goto L21;
        r0 = R.id.title_other_order;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.title_other_order);
        if (r11 == null) goto L21;
        return new f((YYLinearLayout) r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static f c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.login_change_bind_order_demo, r3, false);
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
