package com.yy.hiyo.matchlist.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.weight.indexablelist.IndexableListView;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final IndexableListView b;

    private d(@NonNull View r1, @NonNull IndexableListView r2) {
        this.a = r1;
        this.b = r2;
    }

    @NonNull
    public static d a(@NonNull View r2) {
        IndexableListView r1 = (IndexableListView) androidx.viewbinding.b.a(r2, R.id.listView);
        if (r1 == null) goto L7;
        return new d(r2, r1);
    L7:
        throw new NullPointerException("Missing required view with ID: ".concat(r2.getResources().getResourceName(R.id.listView)));
    }

    @NonNull
    public static d b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.view_all_area_city, r2);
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
