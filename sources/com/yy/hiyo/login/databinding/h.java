package com.yy.hiyo.login.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatEditText;
import com.live.party.R;

/* JADX INFO: loaded from: classes8.dex */
public final class h implements androidx.viewbinding.a {

    @NonNull
    private final LinearLayout a;

    @NonNull
    public final AppCompatEditText b;

    @NonNull
    public final View c;

    @NonNull
    public final TextView d;

    private h(@NonNull LinearLayout r1, @NonNull AppCompatEditText r2, @NonNull View r3, @NonNull TextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static h a(@NonNull View r4) {
        int r0 = R.id.input;
        AppCompatEditText r1 = (AppCompatEditText) androidx.viewbinding.b.a(r4, R.id.input);
        if (r1 == null) goto L11;
        r0 = R.id.line;
        View r2 = androidx.viewbinding.b.a(r4, R.id.line);
        if (r2 == null) goto L11;
        r0 = R.id.title;
        TextView r3 = (TextView) androidx.viewbinding.b.a(r4, R.id.title);
        if (r3 == null) goto L11;
        return new h((LinearLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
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
