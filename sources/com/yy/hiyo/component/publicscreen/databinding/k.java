package com.yy.hiyo.component.publicscreen.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes5.dex */
public final class k implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYProgressBar b;

    @NonNull
    public final YYTextView c;

    private k(@NonNull View r1, @NonNull YYProgressBar r2, @NonNull YYTextView r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static k a(@NonNull View r3) {
        int r0 = R.id.pb_loading;
        YYProgressBar r1 = (YYProgressBar) androidx.viewbinding.b.a(r3, R.id.pb_loading);
        if (r1 == null) goto L9;
        r0 = R.id.tv_translate;
        YYTextView r2 = (YYTextView) androidx.viewbinding.b.a(r3, R.id.tv_translate);
        if (r2 == null) goto L9;
        return new k(r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static k b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_translate_button, r2);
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
