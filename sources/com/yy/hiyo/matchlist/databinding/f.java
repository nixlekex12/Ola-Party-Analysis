package com.yy.hiyo.matchlist.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.google.android.flexbox.FlexboxLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class f implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final FlexboxLayout b;

    @NonNull
    public final YYTextView c;

    private f(@NonNull View r1, @NonNull FlexboxLayout r2, @NonNull YYTextView r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static f a(@NonNull View r3) {
        int r0 = R.id.flexboxLayout;
        FlexboxLayout r1 = (FlexboxLayout) androidx.viewbinding.b.a(r3, R.id.flexboxLayout);
        if (r1 == null) goto L9;
        r0 = R.id.title;
        YYTextView r2 = (YYTextView) androidx.viewbinding.b.a(r3, R.id.title);
        if (r2 == null) goto L9;
        return new f(r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static f b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.view_popular_city, r2);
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
