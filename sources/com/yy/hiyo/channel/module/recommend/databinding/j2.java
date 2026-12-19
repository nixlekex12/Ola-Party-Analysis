package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.hiyo.channel.module.recommend.v5.PartyTopBar;
import com.yy.weight.viewpager.YYViewPager;

/* JADX INFO: loaded from: classes7.dex */
public final class j2 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYViewPager b;

    @NonNull
    public final PartyTopBar c;

    private j2(@NonNull View r1, @NonNull YYViewPager r2, @NonNull PartyTopBar r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static j2 a(@NonNull View r3) {
        int r0 = R.id.partyViewPager;
        YYViewPager r1 = (YYViewPager) androidx.viewbinding.b.a(r3, R.id.partyViewPager);
        if (r1 == null) goto L9;
        r0 = R.id.topBar;
        PartyTopBar r2 = (PartyTopBar) androidx.viewbinding.b.a(r3, R.id.topBar);
        if (r2 == null) goto L9;
        return new j2(r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static j2 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.page_party, r2);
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
