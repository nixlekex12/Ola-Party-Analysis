package com.yy.hiyo.channel.plugins.radio.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class t implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final YYLinearLayout c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final RecycleImageView f;

    private t(@NonNull YYLinearLayout r1, @NonNull RecycleImageView r2, @NonNull YYLinearLayout r3, @NonNull YYTextView r4, @NonNull RecycleImageView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static t a(@NonNull View r8) {
        int r0 = R.id.rewardIcon;
        RecycleImageView r4 = (RecycleImageView) androidx.viewbinding.b.a(r8, R.id.rewardIcon);
        if (r4 == null) goto L13;
        r0 = R.id.tipsLayout;
        YYLinearLayout r5 = (YYLinearLayout) androidx.viewbinding.b.a(r8, R.id.tipsLayout);
        if (r5 == null) goto L13;
        r0 = R.id.tipsText;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.tipsText);
        if (r6 == null) goto L13;
        r0 = R.id.upgradeIcon;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r8, R.id.upgradeIcon);
        if (r7 == null) goto L13;
        return new t((YYLinearLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static t c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.radio_star_entry, r3, false);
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
