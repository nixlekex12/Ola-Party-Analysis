package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.hiyo.channel.component.bottombar.v2.widget.ActBanner;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final ActBanner b;

    private c(@NonNull View r1, @NonNull ActBanner r2) {
        this.a = r1;
        this.b = r2;
    }

    @NonNull
    public static c a(@NonNull View r2) {
        ActBanner r1 = (ActBanner) androidx.viewbinding.b.a(r2, R.id.voice_banner);
        if (r1 == null) goto L7;
        return new c(r2, r1);
    L7:
        throw new NullPointerException("Missing required view with ID: ".concat(r2.getResources().getResourceName(R.id.voice_banner)));
    }

    @NonNull
    public static c b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.bottom_act_container, r2);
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
