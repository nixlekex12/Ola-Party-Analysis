package com.yy.im.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.weight.DotProgressBar;

/* JADX INFO: loaded from: classes9.dex */
public final class v implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final DotProgressBar b;

    @NonNull
    public final YYRecyclerView c;

    private v(@NonNull View r1, @NonNull DotProgressBar r2, @NonNull YYRecyclerView r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static v a(@NonNull View r3) {
        int r0 = R.id.mEmojiLoadingView;
        DotProgressBar r1 = (DotProgressBar) androidx.viewbinding.b.a(r3, R.id.mEmojiLoadingView);
        if (r1 == null) goto L9;
        r0 = R.id.mRcv;
        YYRecyclerView r2 = (YYRecyclerView) androidx.viewbinding.b.a(r3, R.id.mRcv);
        if (r2 == null) goto L9;
        return new v(r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static v b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_im_bottom_game_list_panel, r2);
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
