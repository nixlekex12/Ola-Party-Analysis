package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRecyclerView;

/* JADX INFO: loaded from: classes7.dex */
public final class a1 implements androidx.viewbinding.a {

    @NonNull
    private final YYRecyclerView a;

    @NonNull
    public final YYRecyclerView b;

    private a1(@NonNull YYRecyclerView r1, @NonNull YYRecyclerView r2) {
        this.a = r1;
        this.b = r2;
    }

    @NonNull
    public static a1 a(@NonNull View r1) {
        if (r1 == null) goto L6;
        YYRecyclerView r2 = (YYRecyclerView) r1;
        return new a1(r2, r2);
    L6:
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static a1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_channel_list_nation_list, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYRecyclerView b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
