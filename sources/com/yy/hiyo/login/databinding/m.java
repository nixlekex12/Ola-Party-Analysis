package com.yy.hiyo.login.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class m implements androidx.viewbinding.a {

    @NonNull
    private final ConstraintLayout a;

    @NonNull
    public final LinearLayout b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final n d;

    @NonNull
    public final n f;

    @NonNull
    public final TextView g;

    @NonNull
    public final ScrollView h;

    private m(@NonNull ConstraintLayout r1, @NonNull LinearLayout r2, @NonNull YYTextView r3, @NonNull n r4, @NonNull n r5, @NonNull TextView r6, @NonNull ScrollView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static m a(@NonNull View r10) {
        int r0 = R.id.container;
        LinearLayout r4 = (LinearLayout) androidx.viewbinding.b.a(r10, R.id.container);
        if (r4 == null) goto L17;
        r0 = R.id.nextBtn;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.nextBtn);
        if (r5 == null) goto L17;
        r0 = R.id.orderA;
        View r1 = androidx.viewbinding.b.a(r10, R.id.orderA);
        if (r1 == null) goto L17;
        n r6 = n.a(r1);
        r0 = R.id.orderB;
        View r2 = androidx.viewbinding.b.a(r10, R.id.orderB);
        if (r2 == null) goto L17;
        n r7 = n.a(r2);
        r0 = R.id.privacy;
        TextView r8 = (TextView) androidx.viewbinding.b.a(r10, R.id.privacy);
        if (r8 == null) goto L17;
        r0 = R.id.scrollView;
        ScrollView r9 = (ScrollView) androidx.viewbinding.b.a(r10, R.id.scrollView);
        if (r9 == null) goto L17;
        return new m((ConstraintLayout) r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static m c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.login_change_bind_phone_others_step_two, r3, false);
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
