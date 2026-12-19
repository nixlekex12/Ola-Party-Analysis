package com.hago.android.discover.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final CircleImageView b;

    @NonNull
    public final YYTextView c;

    private e(@NonNull YYRelativeLayout r1, @NonNull CircleImageView r2, @NonNull YYTextView r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static e a(@NonNull View r3) {
        int r0 = R.id.countryIconIv;
        CircleImageView r1 = (CircleImageView) androidx.viewbinding.b.a(r3, R.id.countryIconIv);
        if (r1 == null) goto L9;
        r0 = R.id.countryNameTv;
        YYTextView r2 = (YYTextView) androidx.viewbinding.b.a(r3, R.id.countryNameTv);
        if (r2 == null) goto L9;
        return new e((YYRelativeLayout) r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static e c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_country, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYRelativeLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
