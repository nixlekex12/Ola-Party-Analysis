package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.weight.bubble.BubbleLinearLayout;

/* JADX INFO: loaded from: classes2.dex */
public final class g1 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYRecyclerView b;

    @NonNull
    public final BubbleLinearLayout c;

    private g1(@NonNull View r1, @NonNull YYRecyclerView r2, @NonNull BubbleLinearLayout r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static g1 a(@NonNull View r3) {
        int r0 = R.id.recyclerView;
        YYRecyclerView r1 = (YYRecyclerView) androidx.viewbinding.b.a(r3, R.id.recyclerView);
        if (r1 == null) goto L9;
        r0 = R.id.settingBubble;
        BubbleLinearLayout r2 = (BubbleLinearLayout) androidx.viewbinding.b.a(r3, R.id.settingBubble);
        if (r2 == null) goto L9;
        return new g1(r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static g1 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_dress_menu_layout, r2);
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
