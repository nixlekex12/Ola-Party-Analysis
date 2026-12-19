package com.yy.hiyo.emotion.base.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.weight.DotProgressBar;

/* JADX INFO: loaded from: classes5.dex */
public final class d implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYRecyclerView b;

    @NonNull
    public final DotProgressBar c;

    private d(@NonNull View r1, @NonNull YYRecyclerView r2, @NonNull DotProgressBar r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static d a(@NonNull View r3) {
        int r0 = R.id.mCustomEmijoRcv;
        YYRecyclerView r1 = (YYRecyclerView) androidx.viewbinding.b.a(r3, R.id.mCustomEmijoRcv);
        if (r1 == null) goto L9;
        r0 = R.id.mEmojiLoadingView;
        DotProgressBar r2 = (DotProgressBar) androidx.viewbinding.b.a(r3, R.id.mEmojiLoadingView);
        if (r2 == null) goto L9;
        return new d(r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static d b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_hot_emoji_page, r2);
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
