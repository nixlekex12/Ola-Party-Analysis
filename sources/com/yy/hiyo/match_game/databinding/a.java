package com.yy.hiyo.match_game.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYRecyclerView b;

    @NonNull
    public final YYLinearLayout c;

    @NonNull
    public final YYTextView d;

    private a(@NonNull YYLinearLayout r1, @NonNull YYRecyclerView r2, @NonNull YYLinearLayout r3, @NonNull YYTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static a a(@NonNull View r4) {
        int r0 = R.id.rv_game_list;
        YYRecyclerView r1 = (YYRecyclerView) androidx.viewbinding.b.a(r4, R.id.rv_game_list);
        if (r1 == null) goto L11;
        r0 = R.id.tv_game_selection_label;
        YYLinearLayout r2 = (YYLinearLayout) androidx.viewbinding.b.a(r4, R.id.tv_game_selection_label);
        if (r2 == null) goto L11;
        r0 = R.id.tv_selected_game;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.tv_selected_game);
        if (r3 == null) goto L11;
        return new a((YYLinearLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_match_game, r3, false);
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
