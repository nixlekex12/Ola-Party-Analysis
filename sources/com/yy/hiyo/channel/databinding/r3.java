package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRecyclerView;

/* JADX INFO: loaded from: classes7.dex */
public final class r3 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYRecyclerView b;

    private r3(@NonNull View r1, @NonNull YYRecyclerView r2) {
        this.a = r1;
        this.b = r2;
    }

    @NonNull
    public static r3 a(@NonNull View r2) {
        YYRecyclerView r1 = (YYRecyclerView) androidx.viewbinding.b.a(r2, R.id.badgeRecyclerView);
        if (r1 == null) goto L7;
        return new r3(r2, r1);
    L7:
        throw new NullPointerException("Missing required view with ID: ".concat(r2.getResources().getResourceName(R.id.badgeRecyclerView)));
    }

    @NonNull
    public static r3 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_input_fans_badge_container, r2);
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
