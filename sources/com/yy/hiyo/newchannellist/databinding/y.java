package com.yy.hiyo.newchannellist.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class y implements androidx.viewbinding.a {

    @NonNull
    private final SVGAImageView a;

    @NonNull
    public final SVGAImageView b;

    private y(@NonNull SVGAImageView r1, @NonNull SVGAImageView r2) {
        this.a = r1;
        this.b = r2;
    }

    @NonNull
    public static y a(@NonNull View r1) {
        if (r1 == null) goto L6;
        SVGAImageView r2 = (SVGAImageView) r1;
        return new y(r2, r2);
    L6:
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static y c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.party_frame_view, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public SVGAImageView b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
