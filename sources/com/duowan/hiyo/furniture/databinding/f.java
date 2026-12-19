package com.duowan.hiyo.furniture.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements androidx.viewbinding.a {

    @NonNull
    private final YYRecyclerView a;

    private f(@NonNull YYRecyclerView r1) {
        this.a = r1;
    }

    @NonNull
    public static f a(@NonNull View r1) {
        if (r1 == null) goto L6;
        return new f((YYRecyclerView) r1);
    L6:
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static f c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.pager_furniture, r3, false);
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
