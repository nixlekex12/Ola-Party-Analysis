package com.yy.hiyo.newhome.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.hiyo.newhome.v5.NaviItemViewV5;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final NaviItemViewV5 b;

    @NonNull
    public final NaviItemViewV5 c;

    @NonNull
    public final LinearLayout d;

    @NonNull
    public final NaviItemViewV5 f;

    @NonNull
    public final RecycleImageView g;

    @NonNull
    public final ImageView h;

    @NonNull
    public final NaviItemViewV5 i;

    private c(@NonNull View r1, @NonNull NaviItemViewV5 r2, @NonNull NaviItemViewV5 r3, @NonNull LinearLayout r4, @NonNull NaviItemViewV5 r5, @NonNull RecycleImageView r6, @NonNull ImageView r7, @NonNull NaviItemViewV5 r8) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
    }

    @NonNull
    public static c a(@NonNull View r11) {
        int r0 = R.id.chatHolder;
        NaviItemViewV5 r4 = (NaviItemViewV5) androidx.viewbinding.b.a(r11, R.id.chatHolder);
        if (r4 == null) goto L19;
        r0 = R.id.discoverHolder;
        NaviItemViewV5 r5 = (NaviItemViewV5) androidx.viewbinding.b.a(r11, R.id.discoverHolder);
        if (r5 == null) goto L19;
        r0 = R.id.items_layout;
        LinearLayout r6 = (LinearLayout) androidx.viewbinding.b.a(r11, R.id.items_layout);
        if (r6 == null) goto L19;
        r0 = R.id.mineHolder;
        NaviItemViewV5 r7 = (NaviItemViewV5) androidx.viewbinding.b.a(r11, R.id.mineHolder);
        if (r7 == null) goto L19;
        r0 = R.id.naviBg;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r11, R.id.naviBg);
        if (r8 == null) goto L19;
        r0 = R.id.partyCreateIcon;
        ImageView r9 = (ImageView) androidx.viewbinding.b.a(r11, R.id.partyCreateIcon);
        if (r9 == null) goto L19;
        r0 = R.id.partyHolder;
        NaviItemViewV5 r10 = (NaviItemViewV5) androidx.viewbinding.b.a(r11, R.id.partyHolder);
        if (r10 == null) goto L19;
        return new c(r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static c b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.navi_bar_v5_ola, r2);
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
