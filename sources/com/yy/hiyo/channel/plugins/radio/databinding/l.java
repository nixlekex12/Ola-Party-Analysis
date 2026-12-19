package com.yy.hiyo.channel.plugins.radio.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.weight.bubble.BubbleLinearLayout;

/* JADX INFO: loaded from: classes7.dex */
public final class l implements androidx.viewbinding.a {

    @NonNull
    private final BubbleLinearLayout a;

    @NonNull
    public final YYImageView b;

    private l(@NonNull BubbleLinearLayout r1, @NonNull YYImageView r2) {
        this.a = r1;
        this.b = r2;
    }

    @NonNull
    public static l a(@NonNull View r2) {
        YYImageView r1 = (YYImageView) androidx.viewbinding.b.a(r2, R.id.giftLimitSwitchIcon);
        if (r1 == null) goto L7;
        return new l((BubbleLinearLayout) r2, r1);
    L7:
        throw new NullPointerException("Missing required view with ID: ".concat(r2.getResources().getResourceName(R.id.giftLimitSwitchIcon)));
    }

    @NonNull
    public static l c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static l d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_radio_cloud_game_gift_effect_limit_pop_window, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public BubbleLinearLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
