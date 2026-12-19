package com.yy.hiyo.channel.base.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.base.widget.NinePatchImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class t implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYSvgaImageView b;

    @NonNull
    public final NinePatchImageView c;

    @NonNull
    public final YYView d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final YYTextView g;

    private t(@NonNull View r1, @NonNull YYSvgaImageView r2, @NonNull NinePatchImageView r3, @NonNull YYView r4, @NonNull RecycleImageView r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static t a(@NonNull View r9) {
        int r0 = R.id.bg_id_svga;
        YYSvgaImageView r4 = (YYSvgaImageView) androidx.viewbinding.b.a(r9, R.id.bg_id_svga);
        if (r4 == null) goto L15;
        r0 = R.id.bgNinePatchImg;
        NinePatchImageView r5 = (NinePatchImageView) androidx.viewbinding.b.a(r9, R.id.bgNinePatchImg);
        if (r5 == null) goto L15;
        r0 = R.id.devide;
        YYView r6 = (YYView) androidx.viewbinding.b.a(r9, R.id.devide);
        if (r6 == null) goto L15;
        r0 = R.id.tagImg;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r9, R.id.tagImg);
        if (r7 == null) goto L15;
        r0 = R.id.tvName;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tvName);
        if (r8 == null) goto L15;
        return new t(r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static t b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_tag_view, r2);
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
