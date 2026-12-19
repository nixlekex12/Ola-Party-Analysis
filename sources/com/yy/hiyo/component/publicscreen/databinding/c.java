package com.yy.hiyo.component.publicscreen.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.component.publicscreen.theme.themeview.YYThemeConstraintLayout;
import com.yy.hiyo.component.publicscreen.theme.themeview.YYThemeTextView;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements androidx.viewbinding.a {

    @NonNull
    private final YYThemeConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYThemeTextView c;

    private c(@NonNull YYThemeConstraintLayout r1, @NonNull YYTextView r2, @NonNull YYThemeTextView r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static c a(@NonNull View r3) {
        int r0 = R.id.okBtn;
        YYTextView r1 = (YYTextView) androidx.viewbinding.b.a(r3, R.id.okBtn);
        if (r1 == null) goto L9;
        r0 = R.id.tvMsg;
        YYThemeTextView r2 = (YYThemeTextView) androidx.viewbinding.b.a(r3, R.id.tvMsg);
        if (r2 == null) goto L9;
        return new c((YYThemeConstraintLayout) r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static c c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_paid_live_msg_invite, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYThemeConstraintLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
