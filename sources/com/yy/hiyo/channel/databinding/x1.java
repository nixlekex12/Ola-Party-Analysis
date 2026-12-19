package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class x1 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYEditText b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    private x1(@NonNull View r1, @NonNull YYEditText r2, @NonNull YYTextView r3, @NonNull YYTextView r4, @NonNull YYTextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static x1 a(@NonNull View r8) {
        int r0 = R.id.tvEdit;
        YYEditText r4 = (YYEditText) androidx.viewbinding.b.a(r8, R.id.tvEdit);
        if (r4 == null) goto L13;
        r0 = R.id.tvInputLimit;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.tvInputLimit);
        if (r5 == null) goto L13;
        r0 = R.id.tvJoin;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.tvJoin);
        if (r6 == null) goto L13;
        r0 = R.id.tvTitle;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.tvTitle);
        if (r7 == null) goto L13;
        return new x1(r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static x1 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_channel_join_panel_view, r2);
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
