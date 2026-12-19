package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class l2 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYRecyclerView b;

    @NonNull
    public final YYLinearLayout c;

    @NonNull
    public final YYLinearLayout d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    private l2(@NonNull View r1, @NonNull YYRecyclerView r2, @NonNull YYLinearLayout r3, @NonNull YYLinearLayout r4, @NonNull RecycleImageView r5, @NonNull YYTextView r6, @NonNull YYTextView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static l2 a(@NonNull View r10) {
        int r0 = R.id.image_list;
        YYRecyclerView r4 = (YYRecyclerView) androidx.viewbinding.b.a(r10, R.id.image_list);
        if (r4 == null) goto L17;
        r0 = R.id.ll_red_point;
        YYLinearLayout r5 = (YYLinearLayout) androidx.viewbinding.b.a(r10, R.id.ll_red_point);
        if (r5 == null) goto L17;
        r0 = R.id.titleLayout;
        YYLinearLayout r6 = (YYLinearLayout) androidx.viewbinding.b.a(r10, R.id.titleLayout);
        if (r6 == null) goto L17;
        r0 = R.id.tv_more;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r10, R.id.tv_more);
        if (r7 == null) goto L17;
        r0 = R.id.tv_red_dot;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tv_red_dot);
        if (r8 == null) goto L17;
        r0 = R.id.tv_title;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tv_title);
        if (r9 == null) goto L17;
        return new l2(r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static l2 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_channel_setting_bbs, r2);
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
