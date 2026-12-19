package com.yy.hiyo.main.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final RoundImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final RoundImageView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final RoundImageView g;

    @NonNull
    public final YYTextView h;

    private c(@NonNull YYRelativeLayout r1, @NonNull RoundImageView r2, @NonNull YYTextView r3, @NonNull RoundImageView r4, @NonNull YYTextView r5, @NonNull RoundImageView r6, @NonNull YYTextView r7) {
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
        int r0 = R.id.vsr_one_logo;
        RoundImageView r4 = (RoundImageView) androidx.viewbinding.b.a(r10, R.id.vsr_one_logo);
        if (r4 == null) goto L17;
        r0 = R.id.vsr_one_text;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.vsr_one_text);
        if (r5 == null) goto L17;
        r0 = R.id.vsr_three_logo;
        RoundImageView r6 = (RoundImageView) androidx.viewbinding.b.a(r10, R.id.vsr_three_logo);
        if (r6 == null) goto L17;
        r0 = R.id.vsr_three_text;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.vsr_three_text);
        if (r7 == null) goto L17;
        r0 = R.id.vsr_two_logo;
        RoundImageView r8 = (RoundImageView) androidx.viewbinding.b.a(r10, R.id.vsr_two_logo);
        if (r8 == null) goto L17;
        r0 = R.id.vsr_two_text;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.vsr_two_text);
        if (r9 == null) goto L17;
        return new c((YYRelativeLayout) r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static c c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.view_splash_rank, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYRelativeLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
