package com.yy.hiyo.main.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.SwitchButton;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final SwitchButton b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYView f;

    private b(@NonNull View r1, @NonNull SwitchButton r2, @NonNull YYTextView r3, @NonNull YYTextView r4, @NonNull YYView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static b a(@NonNull View r8) {
        int r0 = R.id.btn_switch;
        SwitchButton r4 = (SwitchButton) androidx.viewbinding.b.a(r8, R.id.btn_switch);
        if (r4 == null) goto L13;
        r0 = R.id.tv_desc;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.tv_desc);
        if (r5 == null) goto L13;
        r0 = R.id.tv_title;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.tv_title);
        if (r6 == null) goto L13;
        r0 = R.id.view_red_point;
        YYView r7 = (YYView) androidx.viewbinding.b.a(r8, R.id.view_red_point);
        if (r7 == null) goto L13;
        return new b(r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static b b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.view_privacy_item, r2);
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
