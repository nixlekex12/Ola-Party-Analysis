package com.yy.hiyo.relation.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.relation.findfriend.v2.ui.widget.LeftIconAuthButton;

/* JADX INFO: loaded from: classes9.dex */
public final class h implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final LeftIconAuthButton b;

    @NonNull
    public final LeftIconAuthButton c;

    @NonNull
    public final YYLinearLayout d;

    @NonNull
    public final LeftIconAuthButton f;

    @NonNull
    public final YYTextView g;

    private h(@NonNull YYLinearLayout r1, @NonNull LeftIconAuthButton r2, @NonNull LeftIconAuthButton r3, @NonNull YYLinearLayout r4, @NonNull LeftIconAuthButton r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static h a(@NonNull View r9) {
        int r0 = R.id.btn_contact;
        LeftIconAuthButton r4 = (LeftIconAuthButton) androidx.viewbinding.b.a(r9, R.id.btn_contact);
        if (r4 == null) goto L15;
        r0 = R.id.btn_facebook;
        LeftIconAuthButton r5 = (LeftIconAuthButton) androidx.viewbinding.b.a(r9, R.id.btn_facebook);
        if (r5 == null) goto L15;
        r0 = R.id.btnShareLink;
        YYLinearLayout r6 = (YYLinearLayout) androidx.viewbinding.b.a(r9, R.id.btnShareLink);
        if (r6 == null) goto L15;
        r0 = R.id.btn_zalo;
        LeftIconAuthButton r7 = (LeftIconAuthButton) androidx.viewbinding.b.a(r9, R.id.btn_zalo);
        if (r7 == null) goto L15;
        r0 = R.id.tv_tip;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tv_tip);
        if (r8 == null) goto L15;
        return new h((YYLinearLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static h c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_find_friend_no_hago_friend, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYLinearLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
