package com.yy.hiyo.channel.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class s3 implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYFrameLayout b;

    @NonNull
    public final YYTextView c;

    private s3(@NonNull YYLinearLayout r1, @NonNull YYFrameLayout r2, @NonNull YYTextView r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static s3 a(@NonNull View r3) {
        int r0 = R.id.btn_close;
        YYFrameLayout r1 = (YYFrameLayout) androidx.viewbinding.b.a(r3, R.id.btn_close);
        if (r1 == null) goto L9;
        r0 = R.id.tv_quote;
        YYTextView r2 = (YYTextView) androidx.viewbinding.b.a(r3, R.id.tv_quote);
        if (r2 == null) goto L9;
        return new s3((YYLinearLayout) r3, r1, r2);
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
