package com.yy.hiyo.videoeffect.base.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.viewbinding.b;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.weight.DotProgressBar;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final DotProgressBar b;

    @NonNull
    public final YYRecyclerView c;

    private a(@NonNull View r1, @NonNull DotProgressBar r2, @NonNull YYRecyclerView r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static a a(@NonNull View r3) {
        int r0 = R.id.mMaskLoadingView;
        DotProgressBar r1 = (DotProgressBar) b.a(r3, R.id.mMaskLoadingView);
        if (r1 == null) goto L9;
        r0 = R.id.mMaskRcv;
        YYRecyclerView r2 = (YYRecyclerView) b.a(r3, R.id.mMaskRcv);
        if (r2 == null) goto L9;
        return new a(r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_mask_panel, r2);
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
