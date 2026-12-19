package com.yy.hiyo.channel.creator.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.channel.creator.widget.SharePlatformView;

/* JADX INFO: loaded from: classes7.dex */
public final class n implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final YYImageView g;

    @NonNull
    public final YYEditText h;

    @NonNull
    public final RecycleImageView i;

    @NonNull
    public final CommonStatusLayout j;

    @NonNull
    public final YYFrameLayout k;

    @NonNull
    public final YYView l;

    @NonNull
    public final YYConstraintLayout m;

    @NonNull
    public final SharePlatformView n;

    @NonNull
    public final YYTextView o;

    @NonNull
    public final YYView p;

    private n(@NonNull YYConstraintLayout r1, @NonNull YYImageView r2, @NonNull YYTextView r3, @NonNull YYTextView r4, @NonNull YYImageView r5, @NonNull YYImageView r6, @NonNull YYEditText r7, @NonNull RecycleImageView r8, @NonNull CommonStatusLayout r9, @NonNull YYFrameLayout r10, @NonNull YYView r11, @NonNull YYConstraintLayout r12, @NonNull SharePlatformView r13, @NonNull YYTextView r14, @NonNull YYView r15) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
        this.j = r9;
        this.k = r10;
        this.l = r11;
        this.m = r12;
        this.n = r13;
        this.o = r14;
        this.p = r15;
    }

    @NonNull
    public static n a(@NonNull View r19) {
        int r1 = R.id.bg_multivideo_bottom;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r19, R.id.bg_multivideo_bottom);
        if (r5 == null) goto L31;
        r1 = R.id.channel_name_title_room_create;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.channel_name_title_room_create);
        if (r6 == null) goto L31;
        r1 = R.id.create_btn_room_create;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.create_btn_room_create);
        if (r7 == null) goto L31;
        r1 = R.id.icon_back_iv_room_create;
        YYImageView r8 = (YYImageView) androidx.viewbinding.b.a(r19, R.id.icon_back_iv_room_create);
        if (r8 == null) goto L31;
        r1 = R.id.icon_set_secure_screen;
        YYImageView r9 = (YYImageView) androidx.viewbinding.b.a(r19, R.id.icon_set_secure_screen);
        if (r9 == null) goto L31;
        r1 = R.id.input_et_room_create;
        YYEditText r10 = (YYEditText) androidx.viewbinding.b.a(r19, R.id.input_et_room_create);
        if (r10 == null) goto L31;
        r1 = R.id.ivLockRoom;
        RecycleImageView r11 = (RecycleImageView) androidx.viewbinding.b.a(r19, R.id.ivLockRoom);
        if (r11 == null) goto L31;
        r1 = R.id.loading_status_create_room;
        CommonStatusLayout r12 = (CommonStatusLayout) androidx.viewbinding.b.a(r19, R.id.loading_status_create_room);
        if (r12 == null) goto L31;
        r1 = R.id.mVideoPreviewView;
        YYFrameLayout r13 = (YYFrameLayout) androidx.viewbinding.b.a(r19, R.id.mVideoPreviewView);
        if (r13 == null) goto L31;
        r1 = R.id.red_dot_secure_screen;
        YYView r14 = (YYView) androidx.viewbinding.b.a(r19, R.id.red_dot_secure_screen);
        if (r14 == null) goto L31;
        YYConstraintLayout r15 = (YYConstraintLayout) r19;
        r1 = R.id.share_view;
        SharePlatformView r16 = (SharePlatformView) androidx.viewbinding.b.a(r19, R.id.share_view);
        if (r16 == null) goto L31;
        r1 = R.id.tvPermission;
        YYTextView r17 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.tvPermission);
        if (r17 == null) goto L31;
        r1 = R.id.vPreviewBg;
        YYView r18 = (YYView) androidx.viewbinding.b.a(r19, R.id.vPreviewBg);
        if (r18 == null) goto L31;
        return new n(r15, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18);
    L31:
        throw new NullPointerException("Missing required view with ID: ".concat(r19.getResources().getResourceName(r1)));
    }

    @NonNull
    public static n c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_multi_video_create, r3, false);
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
