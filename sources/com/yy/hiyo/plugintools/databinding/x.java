package com.yy.hiyo.plugintools.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes9.dex */
public final class x implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final YYConstraintLayout g;

    @NonNull
    public final YYImageView h;

    @NonNull
    public final YYConstraintLayout i;

    @NonNull
    public final YYTextView j;

    private x(@NonNull View r1, @NonNull YYImageView r2, @NonNull YYView r3, @NonNull YYTextView r4, @NonNull YYImageView r5, @NonNull YYConstraintLayout r6, @NonNull YYImageView r7, @NonNull YYConstraintLayout r8, @NonNull YYTextView r9) {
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
    public static x a(@NonNull View r12) {
        int r0 = R.id.modeBackIv;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r12, R.id.modeBackIv);
        if (r4 == null) goto L21;
        r0 = R.id.modeBgBottom;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r12, R.id.modeBgBottom);
        if (r5 == null) goto L21;
        r0 = R.id.modeBottomTv;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.modeBottomTv);
        if (r6 == null) goto L21;
        r0 = R.id.modePeopleIv;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r12, R.id.modePeopleIv);
        if (r7 == null) goto L21;
        r0 = R.id.modePeopleLy;
        YYConstraintLayout r8 = (YYConstraintLayout) androidx.viewbinding.b.a(r12, R.id.modePeopleLy);
        if (r8 == null) goto L21;
        r0 = R.id.modeTextIv;
        YYImageView r9 = (YYImageView) androidx.viewbinding.b.a(r12, R.id.modeTextIv);
        if (r9 == null) goto L21;
        r0 = R.id.modeTextLy;
        YYConstraintLayout r10 = (YYConstraintLayout) androidx.viewbinding.b.a(r12, R.id.modeTextLy);
        if (r10 == null) goto L21;
        r0 = R.id.modeTitleTv;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.modeTitleTv);
        if (r11 == null) goto L21;
        return new x(r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static x b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_vote_intro_mode, r2);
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
