package com.joyy.hido.setting.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final TextView c;

    @NonNull
    public final TextView d;

    private e(@NonNull YYConstraintLayout r1, @NonNull YYTextView r2, @NonNull TextView r3, @NonNull TextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static e a(@NonNull View r4) {
        int r0 = R.id.btnRemoveAuth;
        YYTextView r1 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.btnRemoveAuth);
        if (r1 == null) goto L11;
        r0 = R.id.loginAtText;
        TextView r2 = (TextView) androidx.viewbinding.b.a(r4, R.id.loginAtText);
        if (r2 == null) goto L11;
        r0 = R.id.title;
        TextView r3 = (TextView) androidx.viewbinding.b.a(r4, R.id.title);
        if (r3 == null) goto L11;
        return new e((YYConstraintLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static e c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.account_security_device_manager_v2_item, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYConstraintLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
