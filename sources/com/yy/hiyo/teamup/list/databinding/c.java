package com.yy.hiyo.teamup.list.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes9.dex */
public final class c implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final RoundImageView c;

    @NonNull
    public final YYRelativeLayout d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYView h;

    private c(@NonNull View r1, @NonNull RecycleImageView r2, @NonNull RoundImageView r3, @NonNull YYRelativeLayout r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull YYView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static c a(@NonNull View r10) {
        int r0 = R.id.float_follow_light;
        RecycleImageView r4 = (RecycleImageView) androidx.viewbinding.b.a(r10, R.id.float_follow_light);
        if (r4 == null) goto L17;
        r0 = R.id.followAvatar;
        RoundImageView r5 = (RoundImageView) androidx.viewbinding.b.a(r10, R.id.followAvatar);
        if (r5 == null) goto L17;
        r0 = R.id.followLayout;
        YYRelativeLayout r6 = (YYRelativeLayout) androidx.viewbinding.b.a(r10, R.id.followLayout);
        if (r6 == null) goto L17;
        r0 = R.id.followTips;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.followTips);
        if (r7 == null) goto L17;
        r0 = R.id.followTitle;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.followTitle);
        if (r8 == null) goto L17;
        r0 = R.id.redPoint;
        YYView r9 = (YYView) androidx.viewbinding.b.a(r10, R.id.redPoint);
        if (r9 == null) goto L17;
        return new c(r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static c b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.view_teamup_follow_float, r2);
        return a(r2);
    L6:
        throw new NullPointerException("parent");
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public View getRoot() {
        return this.a;
    }
}
