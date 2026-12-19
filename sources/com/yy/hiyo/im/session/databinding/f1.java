package com.yy.hiyo.im.session.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.memoryrecycle.views.YYLinearLayout;

/* JADX INFO: loaded from: classes8.dex */
public final class f1 implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final SimpleTitleBar b;

    @NonNull
    public final YYLinearLayout c;

    private f1(@NonNull YYLinearLayout r1, @NonNull SimpleTitleBar r2, @NonNull YYLinearLayout r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static f1 a(@NonNull View r2) {
        SimpleTitleBar r1 = (SimpleTitleBar) androidx.viewbinding.b.a(r2, R.id.titleBar);
        if (r1 == null) goto L7;
        YYLinearLayout r3 = (YYLinearLayout) r2;
        return new f1(r3, r1, r3);
    L7:
        throw new NullPointerException("Missing required view with ID: ".concat(r2.getResources().getResourceName(R.id.titleBar)));
    }

    @NonNull
    public static f1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_follow_me_window, r3, false);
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
