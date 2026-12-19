package com.yy.hiyo.cactivity.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements androidx.viewbinding.a {

    @NonNull
    private final ConstraintLayout a;

    @NonNull
    public final View b;

    @NonNull
    public final View c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final TextView f;

    @NonNull
    public final TextView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final RecycleImageView i;

    @NonNull
    public final TextView j;

    private e(@NonNull ConstraintLayout r1, @NonNull View r2, @NonNull View r3, @NonNull RecycleImageView r4, @NonNull TextView r5, @NonNull TextView r6, @NonNull YYTextView r7, @NonNull RecycleImageView r8, @NonNull TextView r9) {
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
    public static e a(@NonNull View r11) {
        int r0 = R.id.aDot;
        View r3 = androidx.viewbinding.b.a(r11, R.id.aDot);
        if (r3 == null) goto L21;
        r0 = R.id.bDot;
        View r4 = androidx.viewbinding.b.a(r11, R.id.bDot);
        if (r4 == null) goto L21;
        r0 = R.id.closeIcon;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r11, R.id.closeIcon);
        if (r5 == null) goto L21;
        r0 = R.id.contentA;
        TextView r6 = (TextView) androidx.viewbinding.b.a(r11, R.id.contentA);
        if (r6 == null) goto L21;
        r0 = R.id.contentB;
        TextView r7 = (TextView) androidx.viewbinding.b.a(r11, R.id.contentB);
        if (r7 == null) goto L21;
        r0 = R.id.okBtn;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.okBtn);
        if (r8 == null) goto L21;
        r0 = R.id.successIcon;
        RecycleImageView r9 = (RecycleImageView) androidx.viewbinding.b.a(r11, R.id.successIcon);
        if (r9 == null) goto L21;
        r0 = R.id.title;
        TextView r10 = (TextView) androidx.viewbinding.b.a(r11, R.id.title);
        if (r10 == null) goto L21;
        return new e((ConstraintLayout) r11, r3, r4, r5, r6, r7, r8, r9, r10);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static e c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.ca_pay_success, r3, false);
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
