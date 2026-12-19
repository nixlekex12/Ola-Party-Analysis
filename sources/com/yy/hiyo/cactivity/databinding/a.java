package com.yy.hiyo.cactivity.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements androidx.viewbinding.a {

    @NonNull
    private final ConstraintLayout a;

    @NonNull
    public final ConstraintLayout b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final LinearLayout d;

    @NonNull
    public final TextView f;

    private a(@NonNull ConstraintLayout r1, @NonNull ConstraintLayout r2, @NonNull RecycleImageView r3, @NonNull LinearLayout r4, @NonNull TextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static a a(@NonNull View r6) {
        ConstraintLayout r2 = (ConstraintLayout) r6;
        int r0 = R.id.deleteBtn;
        RecycleImageView r3 = (RecycleImageView) androidx.viewbinding.b.a(r6, R.id.deleteBtn);
        if (r3 == null) goto L11;
        r0 = R.id.items_layout;
        LinearLayout r4 = (LinearLayout) androidx.viewbinding.b.a(r6, R.id.items_layout);
        if (r4 == null) goto L11;
        r0 = R.id.title;
        TextView r5 = (TextView) androidx.viewbinding.b.a(r6, R.id.title);
        if (r5 == null) goto L11;
        return new a(r2, r2, r3, r4, r5);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r6.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.ca_award_card_view, r3, false);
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
