package com.yy.hiyo.channel.plugins.cloudgame.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.plugins.cloudgame.CloudGameTipsView;
import com.yy.weight.image.RoundConerImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final YYRelativeLayout b;

    @NonNull
    public final CloudGameTipsView c;

    @NonNull
    public final RoundConerImageView d;

    @NonNull
    public final YYRelativeLayout f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYProgressBar h;

    @NonNull
    public final YYTextView i;

    private f(@NonNull YYRelativeLayout r1, @NonNull YYRelativeLayout r2, @NonNull CloudGameTipsView r3, @NonNull RoundConerImageView r4, @NonNull YYRelativeLayout r5, @NonNull YYTextView r6, @NonNull YYProgressBar r7, @NonNull YYTextView r8) {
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
    public static f a(@NonNull View r11) {
        int r0 = R.id.vcgs_failed;
        YYRelativeLayout r4 = (YYRelativeLayout) androidx.viewbinding.b.a(r11, R.id.vcgs_failed);
        if (r4 == null) goto L19;
        r0 = R.id.vcgs_flipper;
        CloudGameTipsView r5 = (CloudGameTipsView) androidx.viewbinding.b.a(r11, R.id.vcgs_flipper);
        if (r5 == null) goto L19;
        r0 = R.id.vcgs_icon;
        RoundConerImageView r6 = (RoundConerImageView) androidx.viewbinding.b.a(r11, R.id.vcgs_icon);
        if (r6 == null) goto L19;
        r0 = R.id.vcgs_loading;
        YYRelativeLayout r7 = (YYRelativeLayout) androidx.viewbinding.b.a(r11, R.id.vcgs_loading);
        if (r7 == null) goto L19;
        r0 = R.id.vcgs_name;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.vcgs_name);
        if (r8 == null) goto L19;
        r0 = R.id.vcgs_percent_progress;
        YYProgressBar r9 = (YYProgressBar) androidx.viewbinding.b.a(r11, R.id.vcgs_percent_progress);
        if (r9 == null) goto L19;
        r0 = R.id.vcgs_percent_text;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.vcgs_percent_text);
        if (r10 == null) goto L19;
        return new f((YYRelativeLayout) r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static f c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.view_cloud_game_status, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYRelativeLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
