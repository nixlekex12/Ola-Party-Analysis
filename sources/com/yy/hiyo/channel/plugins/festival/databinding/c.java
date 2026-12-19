package com.yy.hiyo.channel.plugins.festival.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements androidx.viewbinding.a {

    @NonNull
    private final ConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    private c(@NonNull ConstraintLayout r1, @NonNull YYTextView r2, @NonNull YYImageView r3, @NonNull YYImageView r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull YYTextView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static c a(@NonNull View r10) {
        int r0 = R.id.btnUnlock;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.btnUnlock);
        if (r4 == null) goto L17;
        r0 = R.id.ivIcon1;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r10, R.id.ivIcon1);
        if (r5 == null) goto L17;
        r0 = R.id.ivIcon2;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r10, R.id.ivIcon2);
        if (r6 == null) goto L17;
        r0 = R.id.tvDesc1;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tvDesc1);
        if (r7 == null) goto L17;
        r0 = R.id.tvDesc2;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tvDesc2);
        if (r8 == null) goto L17;
        r0 = R.id.tvTitle;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tvTitle);
        if (r9 == null) goto L17;
        return new c((ConstraintLayout) r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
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
