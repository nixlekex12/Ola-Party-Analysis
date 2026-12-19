package com.yy.hiyo.newhome.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.ui.widget.BoringTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.weight.YYPlaceHolderView;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYPlaceHolderView b;

    @NonNull
    public final YYSvgaImageView c;

    @NonNull
    public final BoringTextView d;

    private b(@NonNull View r1, @NonNull YYPlaceHolderView r2, @NonNull YYSvgaImageView r3, @NonNull BoringTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static b a(@NonNull View r4) {
        int r0 = R.id.redDotHolder;
        YYPlaceHolderView r1 = (YYPlaceHolderView) androidx.viewbinding.b.a(r4, R.id.redDotHolder);
        if (r1 == null) goto L11;
        r0 = R.id.svgaView;
        YYSvgaImageView r2 = (YYSvgaImageView) androidx.viewbinding.b.a(r4, R.id.svgaView);
        if (r2 == null) goto L11;
        r0 = R.id.titleText;
        BoringTextView r3 = (BoringTextView) androidx.viewbinding.b.a(r4, R.id.titleText);
        if (r3 == null) goto L11;
        return new b(r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static b b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.navi_bar_item_v5, r2);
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
