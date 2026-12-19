package com.yy.appbase.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYTextView b;

    private b(@NonNull YYLinearLayout r1, @NonNull YYTextView r2) {
        this.a = r1;
        this.b = r2;
    }

    @NonNull
    public static b a(@NonNull View r2) {
        YYTextView r1 = (YYTextView) androidx.viewbinding.b.a(r2, R.id.tv_content);
        if (r1 == null) goto L7;
        return new b((YYLinearLayout) r2, r1);
    L7:
        throw new NullPointerException("Missing required view with ID: ".concat(r2.getResources().getResourceName(R.id.tv_content)));
    }

    @NonNull
    public static b c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static b d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_center_toast, r3, false);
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
