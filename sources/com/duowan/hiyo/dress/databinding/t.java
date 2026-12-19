package com.duowan.hiyo.dress.databinding;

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

/* JADX INFO: loaded from: classes2.dex */
public final class t implements androidx.viewbinding.a {

    @NonNull
    private final YYFrameLayout a;

    @NonNull
    public final YYLinearLayout b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYTextView d;

    private t(@NonNull YYFrameLayout r1, @NonNull YYLinearLayout r2, @NonNull YYImageView r3, @NonNull YYTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static t a(@NonNull View r4) {
        int r0 = R.id.lySuccessToast;
        YYLinearLayout r1 = (YYLinearLayout) androidx.viewbinding.b.a(r4, R.id.lySuccessToast);
        if (r1 == null) goto L11;
        r0 = R.id.statusIcon;
        YYImageView r2 = (YYImageView) androidx.viewbinding.b.a(r4, R.id.statusIcon);
        if (r2 == null) goto L11;
        r0 = R.id.toastText;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.toastText);
        if (r3 == null) goto L11;
        return new t((YYFrameLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static t c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.dress_top_toast, r3, false);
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
