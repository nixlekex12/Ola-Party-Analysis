package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class h5 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final CircleImageView b;

    @NonNull
    public final CircleImageView c;

    @NonNull
    public final CircleImageView d;

    private h5(@NonNull View r1, @NonNull CircleImageView r2, @NonNull CircleImageView r3, @NonNull CircleImageView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static h5 a(@NonNull View r4) {
        int r0 = R.id.ivAvatar1;
        CircleImageView r1 = (CircleImageView) androidx.viewbinding.b.a(r4, R.id.ivAvatar1);
        if (r1 == null) goto L11;
        r0 = R.id.ivAvatar2;
        CircleImageView r2 = (CircleImageView) androidx.viewbinding.b.a(r4, R.id.ivAvatar2);
        if (r2 == null) goto L11;
        r0 = R.id.ivSymbol;
        CircleImageView r3 = (CircleImageView) androidx.viewbinding.b.a(r4, R.id.ivSymbol);
        if (r3 == null) goto L11;
        return new h5(r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static h5 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.profile_symbol_view, r2);
        return a(r2);
    L6:
        throw new NullPointerException("parent");
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public View getRoot() {
        return this.a;
    }
}
