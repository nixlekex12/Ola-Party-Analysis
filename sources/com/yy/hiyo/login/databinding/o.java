package com.yy.hiyo.login.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class o implements androidx.viewbinding.a {

    @NonNull
    private final ConstraintLayout a;

    @NonNull
    public final RoundImageView b;

    @NonNull
    public final TextView c;

    @NonNull
    public final RecycleImageView d;

    private o(@NonNull ConstraintLayout r1, @NonNull RoundImageView r2, @NonNull TextView r3, @NonNull RecycleImageView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static o a(@NonNull View r4) {
        int r0 = R.id.icon;
        RoundImageView r1 = (RoundImageView) androidx.viewbinding.b.a(r4, R.id.icon);
        if (r1 == null) goto L11;
        r0 = R.id.name;
        TextView r2 = (TextView) androidx.viewbinding.b.a(r4, R.id.name);
        if (r2 == null) goto L11;
        r0 = R.id.select_icon;
        RecycleImageView r3 = (RecycleImageView) androidx.viewbinding.b.a(r4, R.id.select_icon);
        if (r3 == null) goto L11;
        return new o((ConstraintLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static o c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.login_change_bind_phone_others_step_two_order_platform_item, r3, false);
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
