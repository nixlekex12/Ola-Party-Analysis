package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.duowan.hiyo.dress.innner.business.paint.ui.widget.PaletteUnlockBtn;
import com.duowan.hiyo.dress.innner.widget.DressAutoRenewalView;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final DressAutoRenewalView b;

    @NonNull
    public final PaletteUnlockBtn c;

    @NonNull
    public final PaletteUnlockBtn d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    private e(@NonNull YYConstraintLayout r1, @NonNull DressAutoRenewalView r2, @NonNull PaletteUnlockBtn r3, @NonNull PaletteUnlockBtn r4, @NonNull RecycleImageView r5, @NonNull YYTextView r6, @NonNull YYTextView r7, @NonNull YYTextView r8) {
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
    public static e a(@NonNull View r11) {
        int r0 = R.id.autoRenewal;
        DressAutoRenewalView r4 = (DressAutoRenewalView) androidx.viewbinding.b.a(r11, R.id.autoRenewal);
        if (r4 == null) goto L19;
        r0 = R.id.btn_long_buy;
        PaletteUnlockBtn r5 = (PaletteUnlockBtn) androidx.viewbinding.b.a(r11, R.id.btn_long_buy);
        if (r5 == null) goto L19;
        r0 = R.id.btn_short_buy;
        PaletteUnlockBtn r6 = (PaletteUnlockBtn) androidx.viewbinding.b.a(r11, R.id.btn_short_buy);
        if (r6 == null) goto L19;
        r0 = R.id.close_icon;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r11, R.id.close_icon);
        if (r7 == null) goto L19;
        r0 = R.id.dialog_renewal_countdown;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.dialog_renewal_countdown);
        if (r8 == null) goto L19;
        r0 = R.id.dialog_renewal_time_desc;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.dialog_renewal_time_desc);
        if (r9 == null) goto L19;
        r0 = R.id.dialog_renewal_title;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.dialog_renewal_title);
        if (r10 == null) goto L19;
        return new e((YYConstraintLayout) r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static e c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.dialog_palette_renewal, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYConstraintLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
