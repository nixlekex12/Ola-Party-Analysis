package com.yy.hiyo.cactivity.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements androidx.viewbinding.a {

    @NonNull
    private final ConstraintLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final TextView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final TextView f;

    private d(@NonNull ConstraintLayout r1, @NonNull RecycleImageView r2, @NonNull TextView r3, @NonNull YYTextView r4, @NonNull TextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static d a(@NonNull View r8) {
        int r0 = R.id.closeIcon;
        RecycleImageView r4 = (RecycleImageView) androidx.viewbinding.b.a(r8, R.id.closeIcon);
        if (r4 == null) goto L13;
        r0 = R.id.content;
        TextView r5 = (TextView) androidx.viewbinding.b.a(r8, R.id.content);
        if (r5 == null) goto L13;
        r0 = R.id.okBtn;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.okBtn);
        if (r6 == null) goto L13;
        r0 = R.id.title;
        TextView r7 = (TextView) androidx.viewbinding.b.a(r8, R.id.title);
        if (r7 == null) goto L13;
        return new d((ConstraintLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static d c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.ca_pay_confirm, r3, false);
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
