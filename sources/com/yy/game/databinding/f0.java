package com.yy.game.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;

/* JADX INFO: loaded from: classes5.dex */
public final class f0 implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYLinearLayout b;

    private f0(@NonNull YYLinearLayout r1, @NonNull YYLinearLayout r2) {
        this.a = r1;
        this.b = r2;
    }

    @NonNull
    public static f0 a(@NonNull View r2) {
        YYLinearLayout r1 = (YYLinearLayout) androidx.viewbinding.b.a(r2, R.id.bar_container);
        if (r1 == null) goto L7;
        return new f0((YYLinearLayout) r2, r1);
    L7:
        throw new NullPointerException("Missing required view with ID: ".concat(r2.getResources().getResourceName(R.id.bar_container)));
    }

    @NonNull
    public static f0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.pkgame_tool_result_bar, r3, false);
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
