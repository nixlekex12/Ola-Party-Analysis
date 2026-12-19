package com.yy.hiyo.channel.base.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYConstraintLayout b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    private b(@NonNull View r1, @NonNull YYConstraintLayout r2, @NonNull YYImageView r3, @NonNull YYTextView r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull YYTextView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static b a(@NonNull View r10) {
        int r0 = R.id.activity_info;
        YYConstraintLayout r4 = (YYConstraintLayout) androidx.viewbinding.b.a(r10, R.id.activity_info);
        if (r4 == null) goto L17;
        r0 = R.id.ivClose;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r10, R.id.ivClose);
        if (r5 == null) goto L17;
        r0 = R.id.mTvBtnJoin;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.mTvBtnJoin);
        if (r6 == null) goto L17;
        r0 = R.id.tvActivityName;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tvActivityName);
        if (r7 == null) goto L17;
        r0 = R.id.tvTag;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tvTag);
        if (r8 == null) goto L17;
        r0 = R.id.tvTime;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tvTime);
        if (r9 == null) goto L17;
        return new b(r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static b b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.channel_party_notify_layout, r2);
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
