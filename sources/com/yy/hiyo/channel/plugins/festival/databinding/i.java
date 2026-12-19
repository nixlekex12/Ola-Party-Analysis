package com.yy.hiyo.channel.plugins.festival.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.weight.image.NiceImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class i implements androidx.viewbinding.a {

    @NonNull
    private final YYFrameLayout a;

    @NonNull
    public final NiceImageView b;

    @NonNull
    public final NiceImageView c;

    @NonNull
    public final YYImageView d;

    private i(@NonNull YYFrameLayout r1, @NonNull NiceImageView r2, @NonNull NiceImageView r3, @NonNull YYImageView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static i a(@NonNull View r4) {
        int r0 = R.id.ivIcon;
        NiceImageView r1 = (NiceImageView) androidx.viewbinding.b.a(r4, R.id.ivIcon);
        if (r1 == null) goto L11;
        r0 = R.id.ivIconMask;
        NiceImageView r2 = (NiceImageView) androidx.viewbinding.b.a(r4, R.id.ivIconMask);
        if (r2 == null) goto L11;
        r0 = R.id.ivLocked;
        YYImageView r3 = (YYImageView) androidx.viewbinding.b.a(r4, R.id.ivLocked);
        if (r3 == null) goto L11;
        return new i((YYFrameLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static i c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_screen_text_color_item_vh, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYFrameLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
