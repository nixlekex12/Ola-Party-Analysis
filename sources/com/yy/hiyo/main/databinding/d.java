package com.yy.hiyo.main.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final YYFrameLayout b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final YYTextView d;

    private d(@NonNull YYRelativeLayout r1, @NonNull YYFrameLayout r2, @NonNull RecycleImageView r3, @NonNull YYTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static d a(@NonNull View r4) {
        int r0 = R.id.ws_container;
        YYFrameLayout r1 = (YYFrameLayout) androidx.viewbinding.b.a(r4, R.id.ws_container);
        if (r1 == null) goto L11;
        r0 = R.id.ws_logo;
        RecycleImageView r2 = (RecycleImageView) androidx.viewbinding.b.a(r4, R.id.ws_logo);
        if (r2 == null) goto L11;
        r0 = R.id.ws_skip;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.ws_skip);
        if (r3 == null) goto L11;
        return new d((YYRelativeLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static d c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.window_sp, r3, false);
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
