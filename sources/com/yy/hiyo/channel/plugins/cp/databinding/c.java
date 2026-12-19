package com.yy.hiyo.channel.plugins.cp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.channel.plugins.cp.room.seat.CpSeatItemView;
import com.yy.weight.YYPlaceHolderView;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYView b;

    @NonNull
    public final YYPlaceHolderView c;

    @NonNull
    public final YYConstraintLayout d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final CpSeatItemView g;

    @NonNull
    public final CpSeatItemView h;

    @NonNull
    public final YYTextView i;

    private c(@NonNull View r1, @NonNull YYView r2, @NonNull YYPlaceHolderView r3, @NonNull YYConstraintLayout r4, @NonNull YYTextView r5, @NonNull CpSeatItemView r6, @NonNull CpSeatItemView r7, @NonNull YYTextView r8) {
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
        int r0 = R.id.bgImg;
        YYView r4 = (YYView) androidx.viewbinding.b.a(r11, R.id.bgImg);
        if (r4 == null) goto L19;
        r0 = R.id.cpPanelHolder;
        YYPlaceHolderView r5 = (YYPlaceHolderView) androidx.viewbinding.b.a(r11, R.id.cpPanelHolder);
        if (r5 == null) goto L19;
        r0 = R.id.inviteBg;
        YYConstraintLayout r6 = (YYConstraintLayout) androidx.viewbinding.b.a(r11, R.id.inviteBg);
        if (r6 == null) goto L19;
        r0 = R.id.inviteTv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.inviteTv);
        if (r7 == null) goto L19;
        r0 = R.id.leftSeatItem;
        CpSeatItemView r8 = (CpSeatItemView) androidx.viewbinding.b.a(r11, R.id.leftSeatItem);
        if (r8 == null) goto L19;
        r0 = R.id.rightSeatItem;
        CpSeatItemView r9 = (CpSeatItemView) androidx.viewbinding.b.a(r11, R.id.rightSeatItem);
        if (r9 == null) goto L19;
        r0 = R.id.sendTv;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.sendTv);
        if (r10 == null) goto L19;
        return new c(r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static c b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_cp_seat_view, r2);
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
