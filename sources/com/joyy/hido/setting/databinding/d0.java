package com.joyy.hido.setting.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes4.dex */
public final class d0 implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final CircleImageView c;

    @NonNull
    public final CircleImageView d;

    private d0(@NonNull YYLinearLayout r1, @NonNull YYTextView r2, @NonNull CircleImageView r3, @NonNull CircleImageView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static d0 a(@NonNull View r4) {
        int r0 = R.id.contentText;
        YYTextView r1 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.contentText);
        if (r1 == null) goto L11;
        r0 = R.id.icon;
        CircleImageView r2 = (CircleImageView) androidx.viewbinding.b.a(r4, R.id.icon);
        if (r2 == null) goto L11;
        r0 = R.id.typeIcon;
        CircleImageView r3 = (CircleImageView) androidx.viewbinding.b.a(r4, R.id.typeIcon);
        if (r3 == null) goto L11;
        return new d0((YYLinearLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static d0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.set_security_password_verify_item_view, r3, false);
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
