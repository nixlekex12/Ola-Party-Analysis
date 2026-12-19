package com.yy.hiyo.gamelist.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class m implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYProgressBar b;

    @NonNull
    public final YYTextView c;

    private m(@NonNull View r1, @NonNull YYProgressBar r2, @NonNull YYTextView r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static m a(@NonNull View r3) {
        int r0 = R.id.mPb;
        YYProgressBar r1 = (YYProgressBar) androidx.viewbinding.b.a(r3, R.id.mPb);
        if (r1 == null) goto L9;
        r0 = R.id.mTvLoading;
        YYTextView r2 = (YYTextView) androidx.viewbinding.b.a(r3, R.id.mTvLoading);
        if (r2 == null) goto L9;
        return new m(r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static m b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.home_new_game_downloading_layout, r2);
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
