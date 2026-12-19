package com.yy.hiyo.camera.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYScrollView;

/* JADX INFO: loaded from: classes6.dex */
public final class j implements androidx.viewbinding.a {

    @NonNull
    private final YYScrollView a;

    @NonNull
    public final YYLinearLayout b;

    private j(@NonNull YYScrollView r1, @NonNull YYLinearLayout r2) {
        this.a = r1;
        this.b = r2;
    }

    @NonNull
    public static j a(@NonNull View r2) {
        YYLinearLayout r1 = (YYLinearLayout) androidx.viewbinding.b.a(r2, R.id.properties_holder);
        if (r1 == null) goto L7;
        return new j((YYScrollView) r2, r1);
    L7:
        throw new NullPointerException("Missing required view with ID: ".concat(r2.getResources().getResourceName(R.id.properties_holder)));
    }

    @NonNull
    public static j c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static j d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.dialog_properties, r3, false);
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
