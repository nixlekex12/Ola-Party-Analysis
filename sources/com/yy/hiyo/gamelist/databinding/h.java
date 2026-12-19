package com.yy.hiyo.gamelist.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class h implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final CircleImageView b;

    @NonNull
    public final RoundImageView c;

    @NonNull
    public final YYTextView d;

    private h(@NonNull YYRelativeLayout r1, @NonNull CircleImageView r2, @NonNull RoundImageView r3, @NonNull YYTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static h a(@NonNull View r4) {
        int r0 = R.id.avatarV2;
        CircleImageView r1 = (CircleImageView) androidx.viewbinding.b.a(r4, R.id.avatarV2);
        if (r1 == null) goto L11;
        r0 = R.id.coverV2;
        RoundImageView r2 = (RoundImageView) androidx.viewbinding.b.a(r4, R.id.coverV2);
        if (r2 == null) goto L11;
        r0 = R.id.nameV2;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.nameV2);
        if (r3 == null) goto L11;
        return new h((YYRelativeLayout) r4, r1, r2, r3);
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
