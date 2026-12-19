package com.yy.hiyo.gamelist.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;

/* JADX INFO: loaded from: classes8.dex */
public final class t implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final RecycleImageView b;

    private t(@NonNull YYLinearLayout r1, @NonNull RecycleImageView r2) {
        this.a = r1;
        this.b = r2;
    }

    @NonNull
    public static t a(@NonNull View r2) {
        RecycleImageView r1 = (RecycleImageView) androidx.viewbinding.b.a(r2, R.id.iv_refresh);
        if (r1 == null) goto L7;
        return new t((YYLinearLayout) r2, r1);
    L7:
        throw new NullPointerException("Missing required view with ID: ".concat(r2.getResources().getResourceName(R.id.iv_refresh)));
    }

    @NonNull
    public static t c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_party_game_refresh, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYLinearLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
