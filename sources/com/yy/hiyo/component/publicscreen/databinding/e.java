package com.yy.hiyo.component.publicscreen.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYButton;
import com.yy.hiyo.component.publicscreen.theme.themeview.YYThemeLinearLayout;
import com.yy.hiyo.component.publicscreen.theme.themeview.YYThemeTextView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes5.dex */
public final class e implements androidx.viewbinding.a {

    @NonNull
    private final YYThemeLinearLayout a;

    @NonNull
    public final YYButton b;

    @NonNull
    public final CircleImageView c;

    @NonNull
    public final YYThemeTextView d;

    private e(@NonNull YYThemeLinearLayout r1, @NonNull YYButton r2, @NonNull CircleImageView r3, @NonNull YYThemeTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static e a(@NonNull View r4) {
        int r0 = R.id.shareTipBtn;
        YYButton r1 = (YYButton) androidx.viewbinding.b.a(r4, R.id.shareTipBtn);
        if (r1 == null) goto L11;
        r0 = R.id.shareTipHead;
        CircleImageView r2 = (CircleImageView) androidx.viewbinding.b.a(r4, R.id.shareTipHead);
        if (r2 == null) goto L11;
        r0 = R.id.shareTipMsg;
        YYThemeTextView r3 = (YYThemeTextView) androidx.viewbinding.b.a(r4, R.id.shareTipMsg);
        if (r3 == null) goto L11;
        return new e((YYThemeLinearLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static e c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_c_share_tip_msg, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYThemeLinearLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
