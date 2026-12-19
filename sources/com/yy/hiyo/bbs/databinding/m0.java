package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.weight.YYPlaceHolderView;

/* JADX INFO: loaded from: classes6.dex */
public final class m0 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYPlaceHolderView b;

    private m0(@NonNull YYConstraintLayout r1, @NonNull YYPlaceHolderView r2) {
        this.a = r1;
        this.b = r2;
    }

    @NonNull
    public static m0 a(@NonNull View r2) {
        YYPlaceHolderView r1 = (YYPlaceHolderView) androidx.viewbinding.b.a(r2, R.id.discoveryFollowPlaceHolder);
        if (r1 == null) goto L7;
        return new m0((YYConstraintLayout) r2, r1);
    L7:
        throw new NullPointerException("Missing required view with ID: ".concat(r2.getResources().getResourceName(R.id.discoveryFollowPlaceHolder)));
    }

    @NonNull
    public static m0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_channel_post_list_page, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYConstraintLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
