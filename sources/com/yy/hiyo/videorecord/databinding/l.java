package com.yy.hiyo.videorecord.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.DotProgressBar;

/* JADX INFO: loaded from: classes9.dex */
public final class l implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYRecyclerView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final DotProgressBar d;

    private l(@NonNull View r1, @NonNull YYRecyclerView r2, @NonNull YYTextView r3, @NonNull DotProgressBar r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static l a(@NonNull View r4) {
        int r0 = R.id.expressionRecyclerView;
        YYRecyclerView r1 = (YYRecyclerView) androidx.viewbinding.b.a(r4, R.id.expressionRecyclerView);
        if (r1 == null) goto L11;
        r0 = R.id.loadFailedTextView;
        YYTextView r2 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.loadFailedTextView);
        if (r2 == null) goto L11;
        r0 = R.id.loadingView;
        DotProgressBar r3 = (DotProgressBar) androidx.viewbinding.b.a(r4, R.id.loadingView);
        if (r3 == null) goto L11;
        return new l(r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static l b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_record_expression_panel, r2);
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
