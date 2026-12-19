package com.yy.hiyo.channel.plugins.radio.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.DotProgressBar;

/* JADX INFO: loaded from: classes7.dex */
public final class j implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final DotProgressBar b;

    @NonNull
    public final YYRecyclerView c;

    @NonNull
    public final YYTextView d;

    private j(@NonNull YYConstraintLayout r1, @NonNull DotProgressBar r2, @NonNull YYRecyclerView r3, @NonNull YYTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static j a(@NonNull View r4) {
        int r0 = R.id.loadingView;
        DotProgressBar r1 = (DotProgressBar) androidx.viewbinding.b.a(r4, R.id.loadingView);
        if (r1 == null) goto L11;
        r0 = R.id.rvStickerList;
        YYRecyclerView r2 = (YYRecyclerView) androidx.viewbinding.b.a(r4, R.id.rvStickerList);
        if (r2 == null) goto L11;
        r0 = R.id.tvLimitTips;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.tvLimitTips);
        if (r3 == null) goto L11;
        return new j((YYConstraintLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static j c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_panel_sticker, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYConstraintLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
