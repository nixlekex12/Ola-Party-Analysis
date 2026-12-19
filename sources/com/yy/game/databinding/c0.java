package com.yy.game.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;

/* JADX INFO: loaded from: classes5.dex */
public final class c0 implements androidx.viewbinding.a {

    @NonNull
    private final FrameLayout a;

    @NonNull
    public final RecyclerView b;

    @NonNull
    public final FrameLayout c;

    private c0(@NonNull FrameLayout r1, @NonNull RecyclerView r2, @NonNull FrameLayout r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static c0 a(@NonNull View r2) {
        RecyclerView r1 = (RecyclerView) androidx.viewbinding.b.a(r2, R.id.tool_list);
        if (r1 == null) goto L7;
        FrameLayout r3 = (FrameLayout) r2;
        return new c0(r3, r1, r3);
    L7:
        throw new NullPointerException("Missing required view with ID: ".concat(r2.getResources().getResourceName(R.id.tool_list)));
    }

    @NonNull
    public static c0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.pkgame_tool_panel, r3, false);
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
