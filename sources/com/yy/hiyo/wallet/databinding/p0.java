package com.yy.hiyo.wallet.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.ui.widget.MoveSpotLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.wallet.prop.common.pannel.ui.GiftViewPage;

/* JADX INFO: loaded from: classes9.dex */
public final class p0 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final GiftViewPage c;

    @NonNull
    public final MoveSpotLayout d;

    private p0(@NonNull View r1, @NonNull YYTextView r2, @NonNull GiftViewPage r3, @NonNull MoveSpotLayout r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static p0 a(@NonNull View r4) {
        int r0 = R.id.tv_package_empty;
        YYTextView r1 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.tv_package_empty);
        if (r1 == null) goto L11;
        r0 = R.id.vpf_gift_pagers;
        GiftViewPage r2 = (GiftViewPage) androidx.viewbinding.b.a(r4, R.id.vpf_gift_pagers);
        if (r2 == null) goto L11;
        r0 = R.id.vpmsl_move_spot;
        MoveSpotLayout r3 = (MoveSpotLayout) androidx.viewbinding.b.a(r4, R.id.vpmsl_move_spot);
        if (r3 == null) goto L11;
        return new p0(r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static p0 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_new_gift_panel_item, r2);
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
