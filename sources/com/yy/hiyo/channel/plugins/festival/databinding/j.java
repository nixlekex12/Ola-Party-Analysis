package com.yy.hiyo.channel.plugins.festival.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class j implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYRecyclerView b;

    @NonNull
    public final YYTextView c;

    private j(@NonNull View r1, @NonNull YYRecyclerView r2, @NonNull YYTextView r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static j a(@NonNull View r3) {
        int r0 = R.id.rvList;
        YYRecyclerView r1 = (YYRecyclerView) androidx.viewbinding.b.a(r3, R.id.rvList);
        if (r1 == null) goto L9;
        r0 = R.id.tvColorTitle;
        YYTextView r2 = (YYTextView) androidx.viewbinding.b.a(r3, R.id.tvColorTitle);
        if (r2 == null) goto L9;
        return new j(r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static j b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_screen_text_color_selector_view, r2);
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
