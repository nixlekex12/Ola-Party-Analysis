package com.yy.hiyo.plugintools.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes9.dex */
public final class s implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final SVGAImageView b;

    @NonNull
    public final YYView c;

    @NonNull
    public final SVGAImageView d;

    @NonNull
    public final SVGAImageView f;

    @NonNull
    public final Space g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final Space i;

    private s(@NonNull View r1, @NonNull SVGAImageView r2, @NonNull YYView r3, @NonNull SVGAImageView r4, @NonNull SVGAImageView r5, @NonNull Space r6, @NonNull YYTextView r7, @NonNull Space r8) {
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
    public static s a(@NonNull View r11) {
        int r0 = R.id.thunderBurstIv;
        SVGAImageView r4 = (SVGAImageView) androidx.viewbinding.b.a(r11, R.id.thunderBurstIv);
        if (r4 == null) goto L19;
        r0 = R.id.thunderHeader;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r11, R.id.thunderHeader);
        if (r5 == null) goto L19;
        r0 = R.id.thunderLogoBurstIv;
        SVGAImageView r6 = (SVGAImageView) androidx.viewbinding.b.a(r11, R.id.thunderLogoBurstIv);
        if (r6 == null) goto L19;
        r0 = R.id.thunderLogoIv;
        SVGAImageView r7 = (SVGAImageView) androidx.viewbinding.b.a(r11, R.id.thunderLogoIv);
        if (r7 == null) goto L19;
        r0 = R.id.thunderSpace;
        Space r8 = (Space) androidx.viewbinding.b.a(r11, R.id.thunderSpace);
        if (r8 == null) goto L19;
        r0 = R.id.thunderTimeTv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.thunderTimeTv);
        if (r9 == null) goto L19;
        r0 = R.id.thunderTopSpace;
        Space r10 = (Space) androidx.viewbinding.b.a(r11, R.id.thunderTopSpace);
        if (r10 == null) goto L19;
        return new s(r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static s b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_throw_thunder_seat_anim_v, r2);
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
