package com.yy.hiyo.cactivity.base.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYView d;

    @NonNull
    public final YYImageView f;

    private a(@NonNull View r1, @NonNull YYTextView r2, @NonNull YYTextView r3, @NonNull YYView r4, @NonNull YYImageView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static a a(@NonNull View r8) {
        int r0 = R.id.actStatus;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.actStatus);
        if (r4 == null) goto L13;
        r0 = R.id.startTime;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.startTime);
        if (r5 == null) goto L13;
        r0 = R.id.stateIcon;
        YYView r6 = (YYView) androidx.viewbinding.b.a(r8, R.id.stateIcon);
        if (r6 == null) goto L13;
        r0 = R.id.timeIcon;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r8, R.id.timeIcon);
        if (r7 == null) goto L13;
        return new a(r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_ca_act_status_view, r2);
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
