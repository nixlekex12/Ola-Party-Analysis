package com.yy.hiyo.channel.creator.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;

/* JADX INFO: loaded from: classes7.dex */
public final class k implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final CommonStatusLayout b;

    @NonNull
    public final y c;

    @NonNull
    public final YYConstraintLayout d;

    private k(@NonNull YYConstraintLayout r1, @NonNull CommonStatusLayout r2, @NonNull y r3, @NonNull YYConstraintLayout r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static k a(@NonNull View r3) {
        int r0 = R.id.loading_status;
        CommonStatusLayout r1 = (CommonStatusLayout) androidx.viewbinding.b.a(r3, R.id.loading_status);
        if (r1 == null) goto L9;
        r0 = R.id.page_family_create;
        View r2 = androidx.viewbinding.b.a(r3, R.id.page_family_create);
        if (r2 == null) goto L9;
        YYConstraintLayout r4 = (YYConstraintLayout) r3;
        return new k(r4, r1, y.a(r2), r4);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static k c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_channel_create, r3, false);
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
