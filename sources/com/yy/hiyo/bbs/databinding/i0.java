package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.StarBarView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class i0 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RoundImageView b;

    @NonNull
    public final YYConstraintLayout c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final StarBarView f;

    @NonNull
    public final RoundImageView g;

    @NonNull
    public final RoundImageView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    private i0(@NonNull YYConstraintLayout r1, @NonNull RoundImageView r2, @NonNull YYConstraintLayout r3, @NonNull YYTextView r4, @NonNull StarBarView r5, @NonNull RoundImageView r6, @NonNull RoundImageView r7, @NonNull YYTextView r8, @NonNull YYTextView r9) {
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
    public static i0 a(@NonNull View r12) {
        int r0 = R.id.gameBottomRv;
        RoundImageView r4 = (RoundImageView) androidx.viewbinding.b.a(r12, R.id.gameBottomRv);
        if (r4 == null) goto L19;
        YYConstraintLayout r5 = (YYConstraintLayout) r12;
        r0 = R.id.gamePkNumTv;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.gamePkNumTv);
        if (r6 == null) goto L19;
        r0 = R.id.gameUseStarBar;
        StarBarView r7 = (StarBarView) androidx.viewbinding.b.a(r12, R.id.gameUseStarBar);
        if (r7 == null) goto L19;
        r0 = R.id.gameUserFrameRv;
        RoundImageView r8 = (RoundImageView) androidx.viewbinding.b.a(r12, R.id.gameUserFrameRv);
        if (r8 == null) goto L19;
        r0 = R.id.gameUserRv;
        RoundImageView r9 = (RoundImageView) androidx.viewbinding.b.a(r12, R.id.gameUserRv);
        if (r9 == null) goto L19;
        r0 = R.id.gameUserScoreTv;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.gameUserScoreTv);
        if (r10 == null) goto L19;
        r0 = R.id.gameUserTv;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.gameUserTv);
        if (r11 == null) goto L19;
        return new i0(r5, r4, r5, r6, r7, r8, r9, r10, r11);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static i0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_bbs_item_card_ar_game, r3, false);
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
