package com.yy.hiyo.newhome.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final RecycleImageView c;

    private a(@NonNull YYConstraintLayout r1, @NonNull RecycleImageView r2, @NonNull RecycleImageView r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static a a(@NonNull View r3) {
        int r0 = R.id.actIcon;
        RecycleImageView r1 = (RecycleImageView) androidx.viewbinding.b.a(r3, R.id.actIcon);
        if (r1 == null) goto L9;
        r0 = R.id.newActIcon;
        RecycleImageView r2 = (RecycleImageView) androidx.viewbinding.b.a(r3, R.id.newActIcon);
        if (r2 == null) goto L9;
        return new a((YYConstraintLayout) r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_home_act_entry_view, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYConstraintLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
