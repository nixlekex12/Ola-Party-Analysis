package com.yy.hiyo.channel.plugins.pickme.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements androidx.viewbinding.a {

    @NonNull
    private final YYFrameLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYLinearLayout c;

    @NonNull
    public final YYTextView d;

    private c(@NonNull YYFrameLayout r1, @NonNull YYImageView r2, @NonNull YYLinearLayout r3, @NonNull YYTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static c a(@NonNull View r4) {
        int r0 = R.id.cpDialogCloseIv;
        YYImageView r1 = (YYImageView) androidx.viewbinding.b.a(r4, R.id.cpDialogCloseIv);
        if (r1 == null) goto L11;
        r0 = R.id.ruleContentLy;
        YYLinearLayout r2 = (YYLinearLayout) androidx.viewbinding.b.a(r4, R.id.ruleContentLy);
        if (r2 == null) goto L11;
        r0 = R.id.ruleCpValueTips;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.ruleCpValueTips);
        if (r3 == null) goto L11;
        return new c((YYFrameLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static c c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.dialog_pickme_rule_helper, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYFrameLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
