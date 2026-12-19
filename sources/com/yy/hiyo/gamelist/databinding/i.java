package com.yy.hiyo.gamelist.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.gamelist.home.ui.widget.flipper.FixedViewFlipper;

/* JADX INFO: loaded from: classes8.dex */
public final class i implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final FixedViewFlipper c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYLinearLayout f;

    private i(@NonNull YYRelativeLayout r1, @NonNull RecycleImageView r2, @NonNull FixedViewFlipper r3, @NonNull YYTextView r4, @NonNull YYLinearLayout r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static i a(@NonNull View r8) {
        int r0 = R.id.cover;
        RecycleImageView r4 = (RecycleImageView) androidx.viewbinding.b.a(r8, R.id.cover);
        if (r4 == null) goto L13;
        r0 = R.id.flipper;
        FixedViewFlipper r5 = (FixedViewFlipper) androidx.viewbinding.b.a(r8, R.id.flipper);
        if (r5 == null) goto L13;
        r0 = R.id.title;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.title);
        if (r6 == null) goto L13;
        r0 = R.id.viewBg;
        YYLinearLayout r7 = (YYLinearLayout) androidx.viewbinding.b.a(r8, R.id.viewBg);
        if (r7 == null) goto L13;
        return new i((YYRelativeLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public YYRelativeLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
