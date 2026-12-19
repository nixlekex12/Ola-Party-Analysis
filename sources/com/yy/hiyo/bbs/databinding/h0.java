package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class h0 implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    private h0(@NonNull YYLinearLayout r1) {
        this.a = r1;
    }

    @NonNull
    public static h0 a(@NonNull View r1) {
        if (r1 == null) goto L6;
        return new h0((YYLinearLayout) r1);
    L6:
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static h0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_bbs_follow_header, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYLinearLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
