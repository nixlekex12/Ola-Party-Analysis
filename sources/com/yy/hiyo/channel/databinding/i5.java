package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;

/* JADX INFO: loaded from: classes7.dex */
public final class i5 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYFrameLayout b;

    @NonNull
    public final YYFrameLayout c;

    private i5(@NonNull View r1, @NonNull YYFrameLayout r2, @NonNull YYFrameLayout r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static i5 a(@NonNull View r3) {
        int r0 = R.id.gaming_container;
        YYFrameLayout r1 = (YYFrameLayout) androidx.viewbinding.b.a(r3, R.id.gaming_container);
        if (r1 == null) goto L9;
        r0 = R.id.prepare_container;
        YYFrameLayout r2 = (YYFrameLayout) androidx.viewbinding.b.a(r3, R.id.prepare_container);
        if (r2 == null) goto L9;
        return new i5(r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static i5 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.room_game_container_channel, r2);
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
