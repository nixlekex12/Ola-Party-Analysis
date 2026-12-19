package com.yy.hiyo.channel.databinding;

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
public final class f1 implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYFrameLayout b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYTextView d;

    private f1(@NonNull YYLinearLayout r1, @NonNull YYFrameLayout r2, @NonNull YYImageView r3, @NonNull YYTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static f1 a(@NonNull View r4) {
        int r0 = R.id.iconLayout;
        YYFrameLayout r1 = (YYFrameLayout) androidx.viewbinding.b.a(r4, R.id.iconLayout);
        if (r1 == null) goto L11;
        r0 = R.id.ivIcon;
        YYImageView r2 = (YYImageView) androidx.viewbinding.b.a(r4, R.id.ivIcon);
        if (r2 == null) goto L11;
        r0 = R.id.tvEvaluate;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.tvEvaluate);
        if (r3 == null) goto L11;
        return new f1((YYLinearLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static f1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_act_feedback_item, r3, false);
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
