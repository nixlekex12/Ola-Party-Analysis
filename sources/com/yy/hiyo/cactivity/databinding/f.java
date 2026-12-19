package com.yy.hiyo.cactivity.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYLinearLayout b;

    @NonNull
    public final YYTextView c;

    private f(@NonNull YYLinearLayout r1, @NonNull YYLinearLayout r2, @NonNull YYTextView r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static f a(@NonNull View r3) {
        YYLinearLayout r0 = (YYLinearLayout) r3;
        YYTextView r2 = (YYTextView) androidx.viewbinding.b.a(r3, R.id.tvCreate);
        if (r2 == null) goto L7;
        return new f(r0, r0, r2);
    L7:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(R.id.tvCreate)));
    }

    @NonNull
    public static f c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_channel_act_create_btn, r3, false);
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
