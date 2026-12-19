package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes2.dex */
public final class r1 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final CircleImageView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final YYTextView d;

    private r1(@NonNull View r1, @NonNull CircleImageView r2, @NonNull RecycleImageView r3, @NonNull YYTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static r1 a(@NonNull View r4) {
        int r0 = R.id.iconCurColor;
        CircleImageView r1 = (CircleImageView) androidx.viewbinding.b.a(r4, R.id.iconCurColor);
        if (r1 == null) goto L11;
        r0 = R.id.icon_palette;
        RecycleImageView r2 = (RecycleImageView) androidx.viewbinding.b.a(r4, R.id.icon_palette);
        if (r2 == null) goto L11;
        r0 = R.id.icon_palette_text;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.icon_palette_text);
        if (r3 == null) goto L11;
        return new r1(r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static r1 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_paint_enter, r2);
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
