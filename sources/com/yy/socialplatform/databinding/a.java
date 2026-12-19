package com.yy.socialplatform.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.socialplatform.platform.google.ad.nativetemplates.TemplateView;

/* JADX INFO: loaded from: classes10.dex */
public final class a implements androidx.viewbinding.a {

    @NonNull
    private final ConstraintLayout a;

    @NonNull
    public final TemplateView b;

    private a(@NonNull ConstraintLayout r1, @NonNull TemplateView r2) {
        this.a = r1;
        this.b = r2;
    }

    @NonNull
    public static a a(@NonNull View r2) {
        TemplateView r1 = (TemplateView) androidx.viewbinding.b.a(r2, R.id.native_template_view);
        if (r1 == null) goto L7;
        return new a((ConstraintLayout) r2, r1);
    L7:
        throw new NullPointerException("Missing required view with ID: ".concat(r2.getResources().getResourceName(R.id.native_template_view)));
    }

    @NonNull
    public static a c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.hg_google_native_ad_banner_medium, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
