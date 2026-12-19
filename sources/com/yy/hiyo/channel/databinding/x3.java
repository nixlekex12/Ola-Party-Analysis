package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Guideline;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class x3 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final Guideline d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final RecycleImageView h;

    private x3(@NonNull YYConstraintLayout r1, @NonNull YYTextView r2, @NonNull YYTextView r3, @NonNull Guideline r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull RecycleImageView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static x3 a(@NonNull View r10) {
        int r0 = R.id.btn1;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.btn1);
        if (r4 == null) goto L17;
        r0 = R.id.btn2;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.btn2);
        if (r5 == null) goto L17;
        r0 = R.id.guideline;
        Guideline r6 = (Guideline) androidx.viewbinding.b.a(r10, R.id.guideline);
        if (r6 == null) goto L17;
        r0 = R.id.kickOffContent;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.kickOffContent);
        if (r7 == null) goto L17;
        r0 = R.id.kickOffTittle;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.kickOffTittle);
        if (r8 == null) goto L17;
        r0 = R.id.successIcon;
        RecycleImageView r9 = (RecycleImageView) androidx.viewbinding.b.a(r10, R.id.successIcon);
        if (r9 == null) goto L17;
        return new x3((YYConstraintLayout) r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static x3 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_next_guide_panel, r3, false);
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
