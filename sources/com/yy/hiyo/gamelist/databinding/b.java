package com.yy.hiyo.gamelist.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.hiyo.gamelist.main.h5tab.WebTabPage;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements androidx.viewbinding.a {

    @NonNull
    private final WebTabPage a;

    @NonNull
    public final WebTabPage b;

    private b(@NonNull WebTabPage r1, @NonNull WebTabPage r2) {
        this.a = r1;
        this.b = r2;
    }

    @NonNull
    public static b a(@NonNull View r1) {
        if (r1 == null) goto L6;
        WebTabPage r2 = (WebTabPage) r1;
        return new b(r2, r2);
    L6:
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static b c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.game_list_h5_tab, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public WebTabPage b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
