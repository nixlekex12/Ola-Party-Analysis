package com.yy.hiyo.newhome.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.weight.bubble.BubbleLinearLayout;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements androidx.viewbinding.a {

    @NonNull
    private final BubbleLinearLayout a;

    private d(@NonNull BubbleLinearLayout r1) {
        this.a = r1;
    }

    @NonNull
    public static d a(@NonNull View r1) {
        if (r1 == null) goto L6;
        return new d((BubbleLinearLayout) r1);
    L6:
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static d c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static d d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.popup_rank_online_tips, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public BubbleLinearLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
