package com.yy.hiyo.channel.plugins.festival.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYTextView c;

    private f(@NonNull YYLinearLayout r1, @NonNull YYImageView r2, @NonNull YYTextView r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static f a(@NonNull View r3) {
        int r0 = R.id.iv_edit;
        YYImageView r1 = (YYImageView) androidx.viewbinding.b.a(r3, R.id.iv_edit);
        if (r1 == null) goto L9;
        r0 = R.id.tv_edit;
        YYTextView r2 = (YYTextView) androidx.viewbinding.b.a(r3, R.id.tv_edit);
        if (r2 == null) goto L9;
        return new f((YYLinearLayout) r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static f c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static f d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_screen_edit, r3, false);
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
