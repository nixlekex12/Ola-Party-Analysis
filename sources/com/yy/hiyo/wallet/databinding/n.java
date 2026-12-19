package com.yy.hiyo.wallet.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYScrollView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes9.dex */
public final class n implements androidx.viewbinding.a {

    @NonNull
    private final YYScrollView a;

    @NonNull
    public final YYFrameLayout b;

    @NonNull
    public final YYConstraintLayout c;

    @NonNull
    public final YYLinearLayout d;

    @NonNull
    public final YYTextView f;

    private n(@NonNull YYScrollView r1, @NonNull YYFrameLayout r2, @NonNull YYConstraintLayout r3, @NonNull YYLinearLayout r4, @NonNull YYTextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static n a(@NonNull View r8) {
        int r0 = R.id.diy_gift_edit_text_target_ly;
        YYFrameLayout r4 = (YYFrameLayout) androidx.viewbinding.b.a(r8, R.id.diy_gift_edit_text_target_ly);
        if (r4 == null) goto L13;
        r0 = R.id.diy_gift_input_content_ly;
        YYConstraintLayout r5 = (YYConstraintLayout) androidx.viewbinding.b.a(r8, R.id.diy_gift_input_content_ly);
        if (r5 == null) goto L13;
        r0 = R.id.diy_gift_random_tv;
        YYLinearLayout r6 = (YYLinearLayout) androidx.viewbinding.b.a(r8, R.id.diy_gift_random_tv);
        if (r6 == null) goto L13;
        r0 = R.id.diy_gift_title_tv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.diy_gift_title_tv);
        if (r7 == null) goto L13;
        return new n((YYScrollView) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static n c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static n d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_diy_gift_edit_input, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYScrollView b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
