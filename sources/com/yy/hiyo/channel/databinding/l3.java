package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class l3 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final YYRelativeLayout d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYImageView g;

    @NonNull
    public final YYImageView h;

    private l3(@NonNull View r1, @NonNull YYTextView r2, @NonNull RecycleImageView r3, @NonNull YYRelativeLayout r4, @NonNull YYTextView r5, @NonNull YYImageView r6, @NonNull YYImageView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static l3 a(@NonNull View r10) {
        int r0 = R.id.back_tv;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.back_tv);
        if (r4 == null) goto L17;
        r0 = R.id.bg_img;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r10, R.id.bg_img);
        if (r5 == null) goto L17;
        r0 = R.id.bottom_view;
        YYRelativeLayout r6 = (YYRelativeLayout) androidx.viewbinding.b.a(r10, R.id.bottom_view);
        if (r6 == null) goto L17;
        r0 = R.id.choose_tv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.choose_tv);
        if (r7 == null) goto L17;
        r0 = R.id.received_iv;
        YYImageView r8 = (YYImageView) androidx.viewbinding.b.a(r10, R.id.received_iv);
        if (r8 == null) goto L17;
        r0 = R.id.send_iv;
        YYImageView r9 = (YYImageView) androidx.viewbinding.b.a(r10, R.id.send_iv);
        if (r9 == null) goto L17;
        return new l3(r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static l3 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_group_bg_preview_page, r2);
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
