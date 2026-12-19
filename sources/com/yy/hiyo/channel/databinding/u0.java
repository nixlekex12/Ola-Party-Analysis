package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;

/* JADX INFO: loaded from: classes7.dex */
public final class u0 implements androidx.viewbinding.a {

    @NonNull
    private final CommonStatusLayout a;

    private u0(@NonNull CommonStatusLayout r1) {
        this.a = r1;
    }

    @NonNull
    public static u0 a(@NonNull View r1) {
        if (r1 == null) goto L6;
        return new u0((CommonStatusLayout) r1);
    L6:
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static u0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_empty_status, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public CommonStatusLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
