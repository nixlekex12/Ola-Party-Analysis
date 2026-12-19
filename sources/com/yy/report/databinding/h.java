package com.yy.report.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes10.dex */
public final class h implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    private h(@NonNull YYLinearLayout r1, @NonNull YYImageView r2, @NonNull YYTextView r3, @NonNull YYTextView r4, @NonNull YYTextView r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static h a(@NonNull View r9) {
        int r0 = R.id.punish_img;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r9, R.id.punish_img);
        if (r4 == null) goto L15;
        r0 = R.id.tv_banned_content;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tv_banned_content);
        if (r5 == null) goto L15;
        r0 = R.id.tv_banned_tittle;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tv_banned_tittle);
        if (r6 == null) goto L15;
        r0 = R.id.tvCancel;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tvCancel);
        if (r7 == null) goto L15;
        r0 = R.id.tvUnbanned;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tvUnbanned);
        if (r8 == null) goto L15;
        return new h((YYLinearLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static h c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_vip_unbanned_dialog, r3, false);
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
