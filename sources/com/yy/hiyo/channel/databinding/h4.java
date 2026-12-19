package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;

/* JADX INFO: loaded from: classes7.dex */
public final class h4 implements androidx.viewbinding.a {

    @NonNull
    private final YYFrameLayout a;

    private h4(@NonNull YYFrameLayout r1) {
        this.a = r1;
    }

    @NonNull
    public static h4 a(@NonNull View r1) {
        if (r1 == null) goto L6;
        return new h4((YYFrameLayout) r1);
    L6:
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static h4 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_room_act_entrace_view, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYFrameLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
