package com.yy.hiyo.login.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class k implements androidx.viewbinding.a {

    @NonNull
    private final ConstraintLayout a;

    @NonNull
    public final AppCompatEditText b;

    @NonNull
    public final View c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final RecycleImageView f;

    private k(@NonNull ConstraintLayout r1, @NonNull AppCompatEditText r2, @NonNull View r3, @NonNull YYTextView r4, @NonNull RecycleImageView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static k a(@NonNull View r8) {
        int r0 = R.id.edittext;
        AppCompatEditText r4 = (AppCompatEditText) androidx.viewbinding.b.a(r8, R.id.edittext);
        if (r4 == null) goto L13;
        r0 = R.id.line;
        View r5 = androidx.viewbinding.b.a(r8, R.id.line);
        if (r5 == null) goto L13;
        r0 = R.id.status;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.status);
        if (r6 == null) goto L13;
        r0 = R.id.statusIcon;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r8, R.id.statusIcon);
        if (r7 == null) goto L13;
        return new k((ConstraintLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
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
