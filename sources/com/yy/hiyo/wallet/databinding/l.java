package com.yy.hiyo.wallet.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.wallet.prop.gift.ui.diy.view.old.DiyGiftInputViewOld;

/* JADX INFO: loaded from: classes9.dex */
public final class l implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYFrameLayout b;

    @NonNull
    public final YYView c;

    @NonNull
    public final DiyGiftInputViewOld d;

    @NonNull
    public final YYFrameLayout f;

    @NonNull
    public final YYLinearLayout g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYRecyclerView i;

    private l(@NonNull View r1, @NonNull YYFrameLayout r2, @NonNull YYView r3, @NonNull DiyGiftInputViewOld r4, @NonNull YYFrameLayout r5, @NonNull YYLinearLayout r6, @NonNull YYTextView r7, @NonNull YYRecyclerView r8) {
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
    public static l a(@NonNull View r11) {
        int r0 = R.id.diy_gift_bottom_ly;
        YYFrameLayout r4 = (YYFrameLayout) androidx.viewbinding.b.a(r11, R.id.diy_gift_bottom_ly);
        if (r4 == null) goto L19;
        r0 = R.id.diy_gift_cancel_ly;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r11, R.id.diy_gift_cancel_ly);
        if (r5 == null) goto L19;
        r0 = R.id.diy_gift_edit_content_ly;
        DiyGiftInputViewOld r6 = (DiyGiftInputViewOld) androidx.viewbinding.b.a(r11, R.id.diy_gift_edit_content_ly);
        if (r6 == null) goto L19;
        r0 = R.id.diy_gift_edit_content_target_ly;
        YYFrameLayout r7 = (YYFrameLayout) androidx.viewbinding.b.a(r11, R.id.diy_gift_edit_content_target_ly);
        if (r7 == null) goto L19;
        r0 = R.id.diy_gift_random_tv;
        YYLinearLayout r8 = (YYLinearLayout) androidx.viewbinding.b.a(r11, R.id.diy_gift_random_tv);
        if (r8 == null) goto L19;
        r0 = R.id.diy_gift_title_tv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.diy_gift_title_tv);
        if (r9 == null) goto L19;
        r0 = R.id.gift_panel_container;
        YYRecyclerView r10 = (YYRecyclerView) androidx.viewbinding.b.a(r11, R.id.gift_panel_container);
        if (r10 == null) goto L19;
        return new l(r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static l b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_diy_gift_edit, r2);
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
