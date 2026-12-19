package com.yy.hiyo.gamelist.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.gamelist.home.ui.widget.NewGameDownloadingLayout;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class k implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RoundImageView b;

    @NonNull
    public final YYConstraintLayout c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final NewGameDownloadingLayout f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    private k(@NonNull YYConstraintLayout r1, @NonNull RoundImageView r2, @NonNull YYConstraintLayout r3, @NonNull RecycleImageView r4, @NonNull NewGameDownloadingLayout r5, @NonNull YYTextView r6, @NonNull YYTextView r7, @NonNull YYTextView r8) {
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
    public static k a(@NonNull View r11) {
        int r0 = R.id.icon_card_bg;
        RoundImageView r4 = (RoundImageView) androidx.viewbinding.b.a(r11, R.id.icon_card_bg);
        if (r4 == null) goto L19;
        r0 = R.id.icon_card_fl;
        YYConstraintLayout r5 = (YYConstraintLayout) androidx.viewbinding.b.a(r11, R.id.icon_card_fl);
        if (r5 == null) goto L19;
        r0 = R.id.iv_coin_logo;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r11, R.id.iv_coin_logo);
        if (r6 == null) goto L19;
        r0 = R.id.layoutGameDownloading;
        NewGameDownloadingLayout r7 = (NewGameDownloadingLayout) androidx.viewbinding.b.a(r11, R.id.layoutGameDownloading);
        if (r7 == null) goto L19;
        r0 = R.id.playBtn;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.playBtn);
        if (r8 == null) goto L19;
        r0 = R.id.tv_desc;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tv_desc);
        if (r9 == null) goto L19;
        r0 = R.id.tv_name;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tv_name);
        if (r10 == null) goto L19;
        return new k((YYConstraintLayout) r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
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
