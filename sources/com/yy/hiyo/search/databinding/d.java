package com.yy.hiyo.search.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes9.dex */
public final class d implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final YYRecyclerView c;

    @NonNull
    public final YYTextView d;

    private d(@NonNull View r1, @NonNull RecycleImageView r2, @NonNull YYRecyclerView r3, @NonNull YYTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static d a(@NonNull View r4) {
        int r0 = R.id.moreIcon;
        RecycleImageView r1 = (RecycleImageView) androidx.viewbinding.b.a(r4, R.id.moreIcon);
        if (r1 == null) goto L11;
        r0 = R.id.recyclerView;
        YYRecyclerView r2 = (YYRecyclerView) androidx.viewbinding.b.a(r4, R.id.recyclerView);
        if (r2 == null) goto L11;
        r0 = R.id.titleTv;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.titleTv);
        if (r3 == null) goto L11;
        return new d(r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static d b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_search_rec_channel, r2);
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
