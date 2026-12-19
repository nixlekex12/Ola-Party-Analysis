package com.yy.im.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.LoadingView;

/* JADX INFO: loaded from: classes9.dex */
public final class s implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final LoadingView c;

    private s(@NonNull View r1, @NonNull YYTextView r2, @NonNull LoadingView r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static s a(@NonNull View r3) {
        int r0 = R.id.contentTv;
        YYTextView r1 = (YYTextView) androidx.viewbinding.b.a(r3, R.id.contentTv);
        if (r1 == null) goto L9;
        r0 = R.id.loadingSvga;
        LoadingView r2 = (LoadingView) androidx.viewbinding.b.a(r3, R.id.loadingSvga);
        if (r2 == null) goto L9;
        return new s(r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static s b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_fadein_text_view, r2);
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
