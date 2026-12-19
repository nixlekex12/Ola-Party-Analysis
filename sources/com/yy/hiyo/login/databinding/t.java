package com.yy.hiyo.login.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class t implements androidx.viewbinding.a {

    @NonNull
    private final FrameLayout a;

    @NonNull
    public final YYTextView b;

    private t(@NonNull FrameLayout r1, @NonNull YYTextView r2) {
        this.a = r1;
        this.b = r2;
    }

    @NonNull
    public static t a(@NonNull View r2) {
        YYTextView r1 = (YYTextView) androidx.viewbinding.b.a(r2, R.id.msg);
        if (r1 == null) goto L7;
        return new t((FrameLayout) r2, r1);
    L7:
        throw new NullPointerException("Missing required view with ID: ".concat(r2.getResources().getResourceName(R.id.msg)));
    }

    @NonNull
    public static t c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.login_change_bind_top_error, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public FrameLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
