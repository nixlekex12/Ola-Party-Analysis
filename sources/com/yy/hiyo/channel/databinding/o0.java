package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes7.dex */
public final class o0 implements androidx.viewbinding.a {

    @NonNull
    private final YYFrameLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYView d;

    private o0(@NonNull YYFrameLayout r1, @NonNull YYImageView r2, @NonNull YYTextView r3, @NonNull YYView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static o0 a(@NonNull View r4) {
        int r0 = R.id.categoryMore;
        YYImageView r1 = (YYImageView) androidx.viewbinding.b.a(r4, R.id.categoryMore);
        if (r1 == null) goto L11;
        r0 = R.id.categoryTv;
        YYTextView r2 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.categoryTv);
        if (r2 == null) goto L11;
        r0 = R.id.line;
        YYView r3 = (YYView) androidx.viewbinding.b.a(r4, R.id.line);
        if (r3 == null) goto L11;
        return new o0((YYFrameLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static o0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_category_setting, r3, false);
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
