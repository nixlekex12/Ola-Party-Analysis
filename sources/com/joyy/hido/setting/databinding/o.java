package com.joyy.hido.setting.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class o implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final TextView d;

    @NonNull
    public final SimpleTitleBar f;

    private o(@NonNull YYLinearLayout r1, @NonNull YYTextView r2, @NonNull RecycleImageView r3, @NonNull TextView r4, @NonNull SimpleTitleBar r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static o a(@NonNull View r8) {
        int r0 = R.id.btnBind;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.btnBind);
        if (r4 == null) goto L13;
        r0 = R.id.icon;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r8, R.id.icon);
        if (r5 == null) goto L13;
        r0 = R.id.tips;
        TextView r6 = (TextView) androidx.viewbinding.b.a(r8, R.id.tips);
        if (r6 == null) goto L13;
        r0 = R.id.titleBar;
        SimpleTitleBar r7 = (SimpleTitleBar) androidx.viewbinding.b.a(r8, R.id.titleBar);
        if (r7 == null) goto L13;
        return new o((YYLinearLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static o c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.account_security_other_bind_status, r3, false);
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
