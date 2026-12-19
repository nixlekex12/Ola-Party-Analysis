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
public final class u implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final RecycleImageView c;

    private u(@NonNull YYLinearLayout r1, @NonNull YYTextView r2, @NonNull RecycleImageView r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static u a(@NonNull View r3) {
        int r0 = R.id.question;
        YYTextView r1 = (YYTextView) androidx.viewbinding.b.a(r3, R.id.question);
        if (r1 == null) goto L9;
        r0 = R.id.rightIcon;
        RecycleImageView r2 = (RecycleImageView) androidx.viewbinding.b.a(r3, R.id.rightIcon);
        if (r2 == null) goto L9;
        return new u((YYLinearLayout) r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static u c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.account_security_quesiont_list_item, r3, false);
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
