package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.cactivity.base.view.ActStatusView;
import com.yy.hiyo.cactivity.base.view.BookStatusView;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class g1 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final BookStatusView b;

    @NonNull
    public final CircleImageView c;

    @NonNull
    public final RoundImageView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final ActStatusView g;

    @NonNull
    public final YYLinearLayout h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    private g1(@NonNull YYConstraintLayout r1, @NonNull BookStatusView r2, @NonNull CircleImageView r3, @NonNull RoundImageView r4, @NonNull YYTextView r5, @NonNull ActStatusView r6, @NonNull YYLinearLayout r7, @NonNull YYTextView r8, @NonNull YYTextView r9) {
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
    public static g1 a(@NonNull View r12) {
        int r0 = R.id.btnBook;
        BookStatusView r4 = (BookStatusView) androidx.viewbinding.b.a(r12, R.id.btnBook);
        if (r4 == null) goto L21;
        r0 = R.id.ivAvatar;
        CircleImageView r5 = (CircleImageView) androidx.viewbinding.b.a(r12, R.id.ivAvatar);
        if (r5 == null) goto L21;
        r0 = R.id.ivCover;
        RoundImageView r6 = (RoundImageView) androidx.viewbinding.b.a(r12, R.id.ivCover);
        if (r6 == null) goto L21;
        r0 = R.id.statusFinished;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.statusFinished);
        if (r7 == null) goto L21;
        r0 = R.id.statusView;
        ActStatusView r8 = (ActStatusView) androidx.viewbinding.b.a(r12, R.id.statusView);
        if (r8 == null) goto L21;
        r0 = R.id.titleLayout;
        YYLinearLayout r9 = (YYLinearLayout) androidx.viewbinding.b.a(r12, R.id.titleLayout);
        if (r9 == null) goto L21;
        r0 = R.id.tvName;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tvName);
        if (r10 == null) goto L21;
        r0 = R.id.tvTitle;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tvTitle);
        if (r11 == null) goto L21;
        return new g1((YYConstraintLayout) r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static g1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_act_notify_view, r3, false);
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
