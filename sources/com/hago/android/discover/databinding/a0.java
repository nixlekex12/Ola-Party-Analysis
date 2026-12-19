package com.hago.android.discover.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.ui.widget.imagelistview.ImageListView;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class a0 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final ImageListView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final YYTextView d;

    private a0(@NonNull View r1, @NonNull ImageListView r2, @NonNull RecycleImageView r3, @NonNull YYTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static a0 a(@NonNull View r4) {
        int r0 = R.id.avatarListView;
        ImageListView r1 = (ImageListView) androidx.viewbinding.b.a(r4, R.id.avatarListView);
        if (r1 == null) goto L11;
        r0 = R.id.iconIv;
        RecycleImageView r2 = (RecycleImageView) androidx.viewbinding.b.a(r4, R.id.iconIv);
        if (r2 == null) goto L11;
        r0 = R.id.titleTv;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.titleTv);
        if (r3 == null) goto L11;
        return new a0(r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a0 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.view_discover_revenue_item_v2, r2);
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
