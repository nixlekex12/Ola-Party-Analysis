package com.yy.hiyo.plugintools.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes9.dex */
public final class w implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYRecyclerView d;

    @NonNull
    public final YYTextView f;

    private w(@NonNull View r1, @NonNull YYView r2, @NonNull YYTextView r3, @NonNull YYRecyclerView r4, @NonNull YYTextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static w a(@NonNull View r8) {
        int r0 = R.id.bgBottom;
        YYView r4 = (YYView) androidx.viewbinding.b.a(r8, R.id.bgBottom);
        if (r4 == null) goto L13;
        r0 = R.id.bottom_tv;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.bottom_tv);
        if (r5 == null) goto L13;
        r0 = R.id.recy;
        YYRecyclerView r6 = (YYRecyclerView) androidx.viewbinding.b.a(r8, R.id.recy);
        if (r6 == null) goto L13;
        r0 = R.id.titleTv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.titleTv);
        if (r7 == null) goto L13;
        return new w(r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static w b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_vote_intro_main, r2);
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
