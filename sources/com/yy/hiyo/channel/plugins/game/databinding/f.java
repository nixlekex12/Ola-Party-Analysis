package com.yy.hiyo.channel.plugins.game.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements androidx.viewbinding.a {

    @NonNull
    private final ConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final CircleImageView c;

    @NonNull
    public final CircleImageView d;

    @NonNull
    public final View f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final Guideline h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final RecycleImageView k;

    private f(@NonNull ConstraintLayout r1, @NonNull YYTextView r2, @NonNull CircleImageView r3, @NonNull CircleImageView r4, @NonNull View r5, @NonNull YYTextView r6, @NonNull Guideline r7, @NonNull YYTextView r8, @NonNull YYTextView r9, @NonNull RecycleImageView r10) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
        this.j = r9;
        this.k = r10;
    }

    @NonNull
    public static f a(@NonNull View r13) {
        int r0 = R.id.acceptBtn;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.acceptBtn);
        if (r4 == null) goto L23;
        r0 = R.id.avatarInviter;
        CircleImageView r5 = (CircleImageView) androidx.viewbinding.b.a(r13, R.id.avatarInviter);
        if (r5 == null) goto L23;
        r0 = R.id.avatarMe;
        CircleImageView r6 = (CircleImageView) androidx.viewbinding.b.a(r13, R.id.avatarMe);
        if (r6 == null) goto L23;
        r0 = R.id.backgroundView;
        View r7 = androidx.viewbinding.b.a(r13, R.id.backgroundView);
        if (r7 == null) goto L23;
        r0 = R.id.declineBtn;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.declineBtn);
        if (r8 == null) goto L23;
        r0 = R.id.horizonCenter;
        Guideline r9 = (Guideline) androidx.viewbinding.b.a(r13, R.id.horizonCenter);
        if (r9 == null) goto L23;
        r0 = R.id.inviteText;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.inviteText);
        if (r10 == null) goto L23;
        r0 = R.id.inviterName;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.inviterName);
        if (r11 == null) goto L23;
        r0 = R.id.pk_icon;
        RecycleImageView r12 = (RecycleImageView) androidx.viewbinding.b.a(r13, R.id.pk_icon);
        if (r12 == null) goto L23;
        return new f((ConstraintLayout) r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static f c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_interactive_bottom_receive_invite_panel, r3, false);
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
