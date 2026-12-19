package com.yy.hiyo.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.hiyo.user.profile.base.ProfileModuleTitleView;
import com.yy.weight.YYPlaceHolderView;

/* JADX INFO: loaded from: classes9.dex */
public final class n implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYPlaceHolderView b;

    @NonNull
    public final ProfileModuleTitleView c;

    private n(@NonNull View r1, @NonNull YYPlaceHolderView r2, @NonNull ProfileModuleTitleView r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static n a(@NonNull View r3) {
        int r0 = R.id.container;
        YYPlaceHolderView r1 = (YYPlaceHolderView) androidx.viewbinding.b.a(r3, R.id.container);
        if (r1 == null) goto L9;
        r0 = R.id.titleLayout;
        ProfileModuleTitleView r2 = (ProfileModuleTitleView) androidx.viewbinding.b.a(r3, R.id.titleLayout);
        if (r2 == null) goto L9;
        return new n(r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static n b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_profile_module_view, r2);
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
