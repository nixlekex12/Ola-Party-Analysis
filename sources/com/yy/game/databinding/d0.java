package com.yy.game.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.weight.textview.StrokeTextView;

/* JADX INFO: loaded from: classes5.dex */
public final class d0 implements androidx.viewbinding.a {

    @NonNull
    private final FrameLayout a;

    @NonNull
    public final FrameLayout b;

    @NonNull
    public final StrokeTextView c;

    @NonNull
    public final RecycleImageView d;

    private d0(@NonNull FrameLayout r1, @NonNull FrameLayout r2, @NonNull StrokeTextView r3, @NonNull RecycleImageView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static d0 a(@NonNull View r4) {
        FrameLayout r0 = (FrameLayout) r4;
        int r1 = R.id.tool_cool_down_bg;
        StrokeTextView r2 = (StrokeTextView) androidx.viewbinding.b.a(r4, R.id.tool_cool_down_bg);
        if (r2 == null) goto L9;
        r1 = R.id.tool_icon;
        RecycleImageView r3 = (RecycleImageView) androidx.viewbinding.b.a(r4, R.id.tool_icon);
        if (r3 == null) goto L9;
        return new d0(r0, r0, r2, r3);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r1)));
    }

    @NonNull
    public static d0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.pkgame_tool_panel_item, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public FrameLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
