package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.base.widget.FansBadgeView;

/* JADX INFO: loaded from: classes7.dex */
public final class y0 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final FansBadgeView c;

    @NonNull
    public final RecycleImageView d;

    private y0(@NonNull YYConstraintLayout r1, @NonNull YYTextView r2, @NonNull FansBadgeView r3, @NonNull RecycleImageView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static y0 a(@NonNull View r4) {
        int r0 = R.id.anchorNameTv;
        YYTextView r1 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.anchorNameTv);
        if (r1 == null) goto L11;
        r0 = R.id.fansBadgeView;
        FansBadgeView r2 = (FansBadgeView) androidx.viewbinding.b.a(r4, R.id.fansBadgeView);
        if (r2 == null) goto L11;
        r0 = R.id.selectIcon;
        RecycleImageView r3 = (RecycleImageView) androidx.viewbinding.b.a(r4, R.id.selectIcon);
        if (r3 == null) goto L11;
        return new y0((YYConstraintLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static y0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_fans_badge_container, r3, false);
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
