package com.joyy.hido.setting.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class c0 implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYTextView c;

    private c0(@NonNull YYLinearLayout r1, @NonNull YYTextView r2, @NonNull YYTextView r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static c0 a(@NonNull View r3) {
        int r0 = R.id.contentText;
        YYTextView r1 = (YYTextView) androidx.viewbinding.b.a(r3, R.id.contentText);
        if (r1 == null) goto L9;
        r0 = R.id.rightTips;
        YYTextView r2 = (YYTextView) androidx.viewbinding.b.a(r3, R.id.rightTips);
        if (r2 == null) goto L9;
        return new c0((YYLinearLayout) r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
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
