package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final SimpleTitleBar b;

    private c(@NonNull View r1, @NonNull SimpleTitleBar r2) {
        this.a = r1;
        this.b = r2;
    }

    @NonNull
    public static c a(@NonNull View r2) {
        SimpleTitleBar r1 = (SimpleTitleBar) androidx.viewbinding.b.a(r2, R.id.toolBar);
        if (r1 == null) goto L7;
        return new c(r2, r1);
    L7:
        throw new NullPointerException("Missing required view with ID: ".concat(r2.getResources().getResourceName(R.id.toolBar)));
    }

    @NonNull
    public static c b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.channel_discovery_tab_page, r2);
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
