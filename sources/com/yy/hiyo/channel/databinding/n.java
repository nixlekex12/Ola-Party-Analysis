package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class n implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final Space c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final RecycleImageView g;

    @NonNull
    public final RecycleImageView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    private n(@NonNull View r1, @NonNull RecycleImageView r2, @NonNull Space r3, @NonNull RecycleImageView r4, @NonNull RecycleImageView r5, @NonNull RecycleImageView r6, @NonNull RecycleImageView r7, @NonNull YYTextView r8, @NonNull YYTextView r9) {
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
    public static n a(@NonNull View r12) {
        int r0 = R.id.arrowRight;
        RecycleImageView r4 = (RecycleImageView) androidx.viewbinding.b.a(r12, R.id.arrowRight);
        if (r4 == null) goto L21;
        r0 = R.id.endLine;
        Space r5 = (Space) androidx.viewbinding.b.a(r12, R.id.endLine);
        if (r5 == null) goto L21;
        r0 = R.id.rewardIconA;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r12, R.id.rewardIconA);
        if (r6 == null) goto L21;
        r0 = R.id.rewardIconB;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r12, R.id.rewardIconB);
        if (r7 == null) goto L21;
        r0 = R.id.rewardIconC;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r12, R.id.rewardIconC);
        if (r8 == null) goto L21;
        r0 = R.id.starIcon;
        RecycleImageView r9 = (RecycleImageView) androidx.viewbinding.b.a(r12, R.id.starIcon);
        if (r9 == null) goto L21;
        r0 = R.id.starLabel;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.starLabel);
        if (r10 == null) goto L21;
        r0 = R.id.starText;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.starText);
        if (r11 == null) goto L21;
        return new n(r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static n b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.channel_reward_info_view, r2);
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
