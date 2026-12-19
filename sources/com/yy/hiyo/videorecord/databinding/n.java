package com.yy.hiyo.videorecord.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.LoadingStatusLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;

/* JADX INFO: loaded from: classes9.dex */
public final class n implements androidx.viewbinding.a {

    @NonNull
    private final YYFrameLayout a;

    @NonNull
    public final com.yy.appbase.databinding.d b;

    @NonNull
    public final LoadingStatusLayout c;

    @NonNull
    public final YYRecyclerView d;

    private n(@NonNull YYFrameLayout r1, @NonNull com.yy.appbase.databinding.d r2, @NonNull LoadingStatusLayout r3, @NonNull YYRecyclerView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static n a(@NonNull View r4) {
        int r0 = R.id.layoutError;
        View r1 = androidx.viewbinding.b.a(r4, R.id.layoutError);
        if (r1 == null) goto L13;
        com.yy.appbase.databinding.d r2 = com.yy.appbase.databinding.d.a(r1);
        LoadingStatusLayout r3 = (LoadingStatusLayout) androidx.viewbinding.b.a(r4, R.id.layoutSt);
        if (r3 == null) goto L11;
        YYRecyclerView r5 = (YYRecyclerView) androidx.viewbinding.b.a(r4, R.id.rv);
        if (r5 != null) goto L9;
        r0 = R.id.rv;
        goto L13
    L9:
        return new n((YYFrameLayout) r4, r2, r3, r5);
    L11:
        r0 = R.id.layoutSt;
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static n c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_record_sticker, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYFrameLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
