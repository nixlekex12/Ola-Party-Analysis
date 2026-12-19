package com.yy.hiyo.channel.base.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.RoundImageViewEx;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final e b;

    @NonNull
    public final Space c;

    @NonNull
    public final YYView d;

    @NonNull
    public final Space f;

    @NonNull
    public final Space g;

    @NonNull
    public final Space h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final RoundImageViewEx j;

    @NonNull
    public final Space k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final YYTextView n;

    @NonNull
    public final YYTextView o;

    @NonNull
    public final YYTextView p;

    @NonNull
    public final YYTextView q;

    private a(@NonNull View r3, @NonNull e r4, @NonNull Space r5, @NonNull YYView r6, @NonNull Space r7, @NonNull Space r8, @NonNull Space r9, @NonNull YYTextView r10, @NonNull RoundImageViewEx r11, @NonNull Space r12, @NonNull YYTextView r13, @NonNull YYTextView r14, @NonNull YYTextView r15, @NonNull YYTextView r16, @NonNull YYTextView r17, @NonNull YYTextView r18) {
        this.a = r3;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.f = r7;
        this.g = r8;
        this.h = r9;
        this.i = r10;
        this.j = r11;
        this.k = r12;
        this.l = r13;
        this.m = r14;
        this.n = r15;
        this.o = r16;
        this.p = r17;
        this.q = r18;
    }

    @NonNull
    public static a a(@NonNull View r18) {
        int r0 = R.id.avatarLayout;
        View r2 = androidx.viewbinding.b.a(r18, R.id.avatarLayout);
        if (r2 == null) goto L35;
        e r3 = e.a(r2);
        r0 = R.id.bottomContentSpace;
        Space r4 = (Space) androidx.viewbinding.b.a(r18, R.id.bottomContentSpace);
        if (r4 == null) goto L35;
        r0 = R.id.bottomLine;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r18, R.id.bottomLine);
        if (r5 == null) goto L35;
        r0 = R.id.bottomMarginSpace;
        Space r6 = (Space) androidx.viewbinding.b.a(r18, R.id.bottomMarginSpace);
        if (r6 == null) goto L35;
        r0 = R.id.bottomTopSpace;
        Space r7 = (Space) androidx.viewbinding.b.a(r18, R.id.bottomTopSpace);
        if (r7 == null) goto L35;
        r0 = R.id.descBottomTopSpace;
        Space r8 = (Space) androidx.viewbinding.b.a(r18, R.id.descBottomTopSpace);
        if (r8 == null) goto L35;
        r0 = R.id.iconTime;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.iconTime);
        if (r9 == null) goto L35;
        r0 = R.id.ivCover;
        RoundImageViewEx r10 = (RoundImageViewEx) androidx.viewbinding.b.a(r18, R.id.ivCover);
        if (r10 == null) goto L35;
        r0 = R.id.titleTopSpace;
        Space r11 = (Space) androidx.viewbinding.b.a(r18, R.id.titleTopSpace);
        if (r11 == null) goto L35;
        r0 = R.id.tvActivityDesc;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.tvActivityDesc);
        if (r12 == null) goto L35;
        r0 = R.id.tvActivityName;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.tvActivityName);
        if (r13 == null) goto L35;
        r0 = R.id.tvJoinBtn;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.tvJoinBtn);
        if (r14 == null) goto L35;
        r0 = R.id.tvStatus;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.tvStatus);
        if (r15 == null) goto L35;
        r0 = R.id.tvTag;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.tvTag);
        if (r16 == null) goto L35;
        r0 = R.id.tvTime;
        YYTextView r17 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.tvTime);
        if (r17 == null) goto L35;
        return new a(r18, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17);
    L35:
        throw new NullPointerException("Missing required view with ID: ".concat(r18.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.channel_party_activity_layout, r2);
        return a(r2);
    L6:
        throw new NullPointerException("parent");
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public View getRoot() {
        return this.a;
    }
}
