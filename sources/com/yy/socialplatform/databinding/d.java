package com.yy.socialplatform.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.socialplatform.platform.google.ad.nativetemplates.TemplateView;

/* JADX INFO: loaded from: classes10.dex */
public final class d implements androidx.viewbinding.a {

    @NonNull
    private final TemplateView a;

    @NonNull
    public final TemplateView b;

    private d(@NonNull TemplateView r1, @NonNull TemplateView r2) {
        this.a = r1;
        this.b = r2;
    }

    @NonNull
    public static d a(@NonNull View r1) {
        if (r1 == null) goto L6;
        TemplateView r2 = (TemplateView) r1;
        return new d(r2, r2);
    L6:
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static d c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.hg_google_native_game_loading_banner, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public TemplateView b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
