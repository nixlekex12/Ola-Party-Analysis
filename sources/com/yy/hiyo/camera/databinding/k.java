package com.yy.hiyo.camera.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYScrollView;

/* JADX INFO: loaded from: classes6.dex */
public final class k implements androidx.viewbinding.a {

    @NonNull
    private final YYScrollView a;

    @NonNull
    public final RadioGroup b;

    @NonNull
    public final YYScrollView c;

    private k(@NonNull YYScrollView r1, @NonNull RadioGroup r2, @NonNull YYScrollView r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static k a(@NonNull View r2) {
        RadioGroup r1 = (RadioGroup) androidx.viewbinding.b.a(r2, R.id.dialog_radio_group);
        if (r1 == null) goto L7;
        YYScrollView r3 = (YYScrollView) r2;
        return new k(r3, r1, r3);
    L7:
        throw new NullPointerException("Missing required view with ID: ".concat(r2.getResources().getResourceName(R.id.dialog_radio_group)));
    }

    @NonNull
    public static k c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static k d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.dialog_radio_group, r3, false);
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
