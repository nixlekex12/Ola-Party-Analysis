package com.yy.im.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes9.dex */
public final class n implements androidx.viewbinding.a {

    @NonNull
    private final YYTextView a;

    @NonNull
    public final YYTextView b;

    private n(@NonNull YYTextView r1, @NonNull YYTextView r2) {
        this.a = r1;
        this.b = r2;
    }

    @NonNull
    public static n a(@NonNull View r1) {
        if (r1 == null) goto L6;
        YYTextView r2 = (YYTextView) r1;
        return new n(r2, r2);
    L6:
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static n c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.im_profile_card_label_vh, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYTextView b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
