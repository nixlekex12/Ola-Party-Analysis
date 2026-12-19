package com.yy.im.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.game.base.widget.GameDownloadingView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes9.dex */
public final class u implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final GameDownloadingView c;

    @NonNull
    public final RoundImageView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    private u(@NonNull YYLinearLayout r1, @NonNull YYTextView r2, @NonNull GameDownloadingView r3, @NonNull RoundImageView r4, @NonNull YYTextView r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static u a(@NonNull View r9) {
        int r0 = R.id.btnInvite;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.btnInvite);
        if (r4 == null) goto L15;
        r0 = R.id.gameDownloadView;
        GameDownloadingView r5 = (GameDownloadingView) androidx.viewbinding.b.a(r9, R.id.gameDownloadView);
        if (r5 == null) goto L15;
        r0 = R.id.ivGameIcon;
        RoundImageView r6 = (RoundImageView) androidx.viewbinding.b.a(r9, R.id.ivGameIcon);
        if (r6 == null) goto L15;
        r0 = R.id.titleTv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.titleTv);
        if (r7 == null) goto L15;
        r0 = R.id.tvGameName;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tvGameName);
        if (r8 == null) goto L15;
        return new u((YYLinearLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static u c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_game_recommend, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYLinearLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
