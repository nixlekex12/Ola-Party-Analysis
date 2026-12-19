package com.yy.hiyo.gamelist.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.gamelist.home.ui.widget.flipper.FixedViewFlipper;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class j implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final RoundImageView b;

    @NonNull
    public final FixedViewFlipper c;

    @NonNull
    public final YYTextView d;

    private j(@NonNull YYRelativeLayout r1, @NonNull RoundImageView r2, @NonNull FixedViewFlipper r3, @NonNull YYTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static j a(@NonNull View r4) {
        int r0 = R.id.cover;
        RoundImageView r1 = (RoundImageView) androidx.viewbinding.b.a(r4, R.id.cover);
        if (r1 == null) goto L11;
        r0 = R.id.flipper;
        FixedViewFlipper r2 = (FixedViewFlipper) androidx.viewbinding.b.a(r4, R.id.flipper);
        if (r2 == null) goto L11;
        r0 = R.id.title;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.title);
        if (r3 == null) goto L11;
        return new j((YYRelativeLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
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
