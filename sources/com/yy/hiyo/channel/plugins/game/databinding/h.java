package com.yy.hiyo.channel.plugins.game.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;

/* JADX INFO: loaded from: classes7.dex */
public final class h implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYEditText d;

    @NonNull
    public final YYRecyclerView f;

    private h(@NonNull YYLinearLayout r1, @NonNull YYImageView r2, @NonNull YYImageView r3, @NonNull YYEditText r4, @NonNull YYRecyclerView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static h a(@NonNull View r8) {
        int r0 = R.id.vips_clear;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r8, R.id.vips_clear);
        if (r4 == null) goto L13;
        r0 = R.id.vips_search_icon;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r8, R.id.vips_search_icon);
        if (r5 == null) goto L13;
        r0 = R.id.vips_search_input;
        YYEditText r6 = (YYEditText) androidx.viewbinding.b.a(r8, R.id.vips_search_input);
        if (r6 == null) goto L13;
        r0 = R.id.vips_search_list;
        YYRecyclerView r7 = (YYRecyclerView) androidx.viewbinding.b.a(r8, R.id.vips_search_list);
        if (r7 == null) goto L13;
        return new h((YYLinearLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static h c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.view_interactive_pk_search, r3, false);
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
