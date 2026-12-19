package com.joyy.hido.setting.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class k implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final YYTextView d;

    private k(@NonNull YYLinearLayout r1, @NonNull YYTextView r2, @NonNull RecycleImageView r3, @NonNull YYTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static k a(@NonNull View r4) {
        int r0 = R.id.contentText;
        YYTextView r1 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.contentText);
        if (r1 == null) goto L11;
        r0 = R.id.icon;
        RecycleImageView r2 = (RecycleImageView) androidx.viewbinding.b.a(r4, R.id.icon);
        if (r2 == null) goto L11;
        r0 = R.id.rightTips;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.rightTips);
        if (r3 == null) goto L11;
        return new k((YYLinearLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static k c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.account_security_item, r3, false);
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
