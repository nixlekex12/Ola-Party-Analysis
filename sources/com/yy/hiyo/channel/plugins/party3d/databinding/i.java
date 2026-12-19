package com.yy.hiyo.channel.plugins.party3d.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.hiyo.channel.plugins.party3d.upgrade.Party3dFurnitureBannerView;
import com.yy.weight.YYPlaceHolderView;

/* JADX INFO: loaded from: classes7.dex */
public final class i implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYPlaceHolderView b;

    @NonNull
    public final YYPlaceHolderView c;

    @NonNull
    public final Party3dFurnitureBannerView d;

    private i(@NonNull View r1, @NonNull YYPlaceHolderView r2, @NonNull YYPlaceHolderView r3, @NonNull Party3dFurnitureBannerView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static i a(@NonNull View r4) {
        int r0 = R.id.activity3DHolder;
        YYPlaceHolderView r1 = (YYPlaceHolderView) androidx.viewbinding.b.a(r4, R.id.activity3DHolder);
        if (r1 == null) goto L11;
        r0 = R.id.activityHolder;
        YYPlaceHolderView r2 = (YYPlaceHolderView) androidx.viewbinding.b.a(r4, R.id.activityHolder);
        if (r2 == null) goto L11;
        r0 = R.id.furniture_banner;
        Party3dFurnitureBannerView r3 = (Party3dFurnitureBannerView) androidx.viewbinding.b.a(r4, R.id.furniture_banner);
        if (r3 == null) goto L11;
        return new i(r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static i b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_party_3d_banner_container, r2);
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
