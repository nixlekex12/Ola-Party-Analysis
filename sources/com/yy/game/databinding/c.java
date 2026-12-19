package com.yy.game.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRecyclerView;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements androidx.viewbinding.a {

    @NonNull
    private final YYRecyclerView a;

    @NonNull
    public final YYRecyclerView b;

    private c(@NonNull YYRecyclerView r1, @NonNull YYRecyclerView r2) {
        this.a = r1;
        this.b = r2;
    }

    @NonNull
    public static c a(@NonNull View r1) {
        if (r1 == null) goto L6;
        YYRecyclerView r2 = (YYRecyclerView) r1;
        return new c(r2, r2);
    L6:
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static c c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static c d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.dialog_share_platform, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYRecyclerView b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
