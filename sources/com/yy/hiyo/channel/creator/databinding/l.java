package com.yy.hiyo.channel.creator.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.LoadingStatusLayout;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.creator.widget.SharePlatformView;
import com.yy.weight.image.NiceImageView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class l implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYEditText f;

    @NonNull
    public final NiceImageView g;

    @NonNull
    public final RoundImageView h;

    @NonNull
    public final RecycleImageView i;

    @NonNull
    public final LoadingStatusLayout j;

    @NonNull
    public final YYConstraintLayout k;

    @NonNull
    public final SharePlatformView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final YYTextView n;

    @NonNull
    public final YYTextView o;

    @NonNull
    public final YYTextView p;

    @NonNull
    public final x q;

    private l(@NonNull YYConstraintLayout r3, @NonNull YYTextView r4, @NonNull YYTextView r5, @NonNull YYImageView r6, @NonNull YYEditText r7, @NonNull NiceImageView r8, @NonNull RoundImageView r9, @NonNull RecycleImageView r10, @NonNull LoadingStatusLayout r11, @NonNull YYConstraintLayout r12, @NonNull SharePlatformView r13, @NonNull YYTextView r14, @NonNull YYTextView r15, @NonNull YYTextView r16, @NonNull YYTextView r17, @NonNull x r18) {
        this.a = r3;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.f = r7;
        this.g = r8;
        this.h = r9;
        this.i = r10;
        this.j = r11;
        this.k = r12;
        this.l = r13;
        this.m = r14;
        this.n = r15;
        this.o = r16;
        this.p = r17;
        this.q = r18;
    }

    @NonNull
    public static l a(@NonNull View r20) {
        int r1 = R.id.btn_next_step;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r20, R.id.btn_next_step);
        if (r5 == null) goto L33;
        r1 = R.id.channelItem;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r20, R.id.channelItem);
        if (r6 == null) goto L33;
        r1 = R.id.icon_back_iv_room_create;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r20, R.id.icon_back_iv_room_create);
        if (r7 == null) goto L33;
        r1 = R.id.input_et_room_create;
        YYEditText r8 = (YYEditText) androidx.viewbinding.b.a(r20, R.id.input_et_room_create);
        if (r8 == null) goto L33;
        r1 = R.id.iv_avatar;
        NiceImageView r9 = (NiceImageView) androidx.viewbinding.b.a(r20, R.id.iv_avatar);
        if (r9 == null) goto L33;
        r1 = R.id.ivGroupCover;
        RoundImageView r10 = (RoundImageView) androidx.viewbinding.b.a(r20, R.id.ivGroupCover);
        if (r10 == null) goto L33;
        r1 = R.id.ivLockRoom;
        RecycleImageView r11 = (RecycleImageView) androidx.viewbinding.b.a(r20, R.id.ivLockRoom);
        if (r11 == null) goto L33;
        r1 = R.id.loading_layout;
        LoadingStatusLayout r12 = (LoadingStatusLayout) androidx.viewbinding.b.a(r20, R.id.loading_layout);
        if (r12 == null) goto L33;
        YYConstraintLayout r13 = (YYConstraintLayout) r20;
        r1 = R.id.share_view;
        SharePlatformView r14 = (SharePlatformView) androidx.viewbinding.b.a(r20, R.id.share_view);
        if (r14 == null) goto L33;
        r1 = R.id.tv_change_cover;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r20, R.id.tv_change_cover);
        if (r15 == null) goto L33;
        r1 = R.id.tv_description;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r20, R.id.tv_description);
        if (r16 == null) goto L33;
        r1 = R.id.tvPermission;
        YYTextView r17 = (YYTextView) androidx.viewbinding.b.a(r20, R.id.tvPermission);
        if (r17 == null) goto L33;
        r1 = R.id.tv_title;
        YYTextView r18 = (YYTextView) androidx.viewbinding.b.a(r20, R.id.tv_title);
        if (r18 == null) goto L33;
        r1 = R.id.view_upload_avatar_mask;
        View r2 = androidx.viewbinding.b.a(r20, R.id.view_upload_avatar_mask);
        if (r2 == null) goto L33;
        return new l(r13, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, x.a(r2));
    L33:
        throw new NullPointerException("Missing required view with ID: ".concat(r20.getResources().getResourceName(r1)));
    }

    @NonNull
    public static l c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_create_channel, r3, false);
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
