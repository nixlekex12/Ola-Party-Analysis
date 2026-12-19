package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class q2 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYConstraintLayout b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    private q2(@NonNull YYConstraintLayout r1, @NonNull YYConstraintLayout r2, @NonNull RecycleImageView r3, @NonNull YYTextView r4, @NonNull YYTextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static q2 a(@NonNull View r6) {
        YYConstraintLayout r2 = (YYConstraintLayout) r6;
        int r0 = R.id.leftIcon;
        RecycleImageView r3 = (RecycleImageView) androidx.viewbinding.b.a(r6, R.id.leftIcon);
        if (r3 == null) goto L11;
        r0 = R.id.leftTv;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r6, R.id.leftTv);
        if (r4 == null) goto L11;
        r0 = R.id.msgTv;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r6, R.id.msgTv);
        if (r5 == null) goto L11;
        return new q2(r2, r2, r3, r4, r5);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r6.getResources().getResourceName(r0)));
    }

    @NonNull
    public static q2 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_contribution_new, r3, false);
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
