package com.yy.hiyo.login.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatEditText;
import com.live.party.R;

/* JADX INFO: loaded from: classes8.dex */
public final class i implements androidx.viewbinding.a {

    @NonNull
    private final LinearLayout a;

    @NonNull
    public final AppCompatEditText b;

    @NonNull
    public final View c;

    private i(@NonNull LinearLayout r1, @NonNull AppCompatEditText r2, @NonNull View r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static i a(@NonNull View r3) {
        int r0 = R.id.input;
        AppCompatEditText r1 = (AppCompatEditText) androidx.viewbinding.b.a(r3, R.id.input);
        if (r1 == null) goto L9;
        r0 = R.id.line;
        View r2 = androidx.viewbinding.b.a(r3, R.id.line);
        if (r2 == null) goto L9;
        return new i((LinearLayout) r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public LinearLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
