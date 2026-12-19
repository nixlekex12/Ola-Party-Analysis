package com.yy.hiyo.cactivity.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.cactivity.base.view.ActStatusView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements androidx.viewbinding.a {

    @NonNull
    private final ConstraintLayout a;

    @NonNull
    public final TextView b;

    @NonNull
    public final View c;

    @NonNull
    public final TextView d;

    @NonNull
    public final RoundImageView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final ActStatusView h;

    @NonNull
    public final TextView i;

    private c(@NonNull ConstraintLayout r1, @NonNull TextView r2, @NonNull View r3, @NonNull TextView r4, @NonNull RoundImageView r5, @NonNull YYTextView r6, @NonNull ActStatusView r7, @NonNull TextView r8) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
    }

    @NonNull
    public static c a(@NonNull View r11) {
        int r0 = R.id.awardDiamond;
        TextView r4 = (TextView) androidx.viewbinding.b.a(r11, R.id.awardDiamond);
        if (r4 == null) goto L19;
        r0 = R.id.divider;
        View r5 = androidx.viewbinding.b.a(r11, R.id.divider);
        if (r5 == null) goto L19;
        r0 = R.id.gradeText;
        TextView r6 = (TextView) androidx.viewbinding.b.a(r11, R.id.gradeText);
        if (r6 == null) goto L19;
        r0 = R.id.ivCover;
        RoundImageView r7 = (RoundImageView) androidx.viewbinding.b.a(r11, R.id.ivCover);
        if (r7 == null) goto L19;
        r0 = R.id.receiveBtn;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.receiveBtn);
        if (r8 == null) goto L19;
        r0 = R.id.statusView;
        ActStatusView r9 = (ActStatusView) androidx.viewbinding.b.a(r11, R.id.statusView);
        if (r9 == null) goto L19;
        r0 = R.id.title;
        TextView r10 = (TextView) androidx.viewbinding.b.a(r11, R.id.title);
        if (r10 == null) goto L19;
        return new c((ConstraintLayout) r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static c c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.ca_mine_award_item, r3, false);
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
