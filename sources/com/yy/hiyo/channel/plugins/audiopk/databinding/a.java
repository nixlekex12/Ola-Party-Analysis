package com.yy.hiyo.channel.plugins.audiopk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYView g;

    @NonNull
    public final YYTextView h;

    private a(@NonNull View r1, @NonNull YYImageView r2, @NonNull YYImageView r3, @NonNull YYView r4, @NonNull YYTextView r5, @NonNull YYView r6, @NonNull YYTextView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static a a(@NonNull View r10) {
        int r0 = R.id.arrowLeft;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r10, R.id.arrowLeft);
        if (r4 == null) goto L17;
        r0 = R.id.arrowUp;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r10, R.id.arrowUp);
        if (r5 == null) goto L17;
        r0 = R.id.contributionArea;
        YYView r6 = (YYView) androidx.viewbinding.b.a(r10, R.id.contributionArea);
        if (r6 == null) goto L17;
        r0 = R.id.contributionLabel;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.contributionLabel);
        if (r7 == null) goto L17;
        r0 = R.id.seatArea;
        YYView r8 = (YYView) androidx.viewbinding.b.a(r10, R.id.seatArea);
        if (r8 == null) goto L17;
        r0 = R.id.seatLabel;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.seatLabel);
        if (r9 == null) goto L17;
        return new a(r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.audio_pk_guide, r2);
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
