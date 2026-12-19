package com.yy.hiyo.channel.base.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.base.widget.NinePatchImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class s implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final NinePatchImageView b;

    @NonNull
    public final YYSvgaImageView c;

    @NonNull
    public final YYTextView d;

    private s(@NonNull View r1, @NonNull NinePatchImageView r2, @NonNull YYSvgaImageView r3, @NonNull YYTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static s a(@NonNull View r4) {
        int r0 = R.id.bgNinePatchImg;
        NinePatchImageView r1 = (NinePatchImageView) androidx.viewbinding.b.a(r4, R.id.bgNinePatchImg);
        if (r1 == null) goto L11;
        r0 = R.id.tagImg;
        YYSvgaImageView r2 = (YYSvgaImageView) androidx.viewbinding.b.a(r4, R.id.tagImg);
        if (r2 == null) goto L11;
        r0 = R.id.tvName;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.tvName);
        if (r3 == null) goto L11;
        return new s(r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static s b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_tag_level_view, r2);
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
