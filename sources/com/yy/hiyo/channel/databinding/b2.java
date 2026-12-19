package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class b2 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYRelativeLayout c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYRelativeLayout f;

    @NonNull
    public final YYImageView g;

    @NonNull
    public final YYTextView h;

    private b2(@NonNull View r1, @NonNull YYImageView r2, @NonNull YYRelativeLayout r3, @NonNull YYTextView r4, @NonNull YYRelativeLayout r5, @NonNull YYImageView r6, @NonNull YYTextView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static b2 a(@NonNull View r10) {
        int r0 = R.id.mChannelNickSettingArrow;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r10, R.id.mChannelNickSettingArrow);
        if (r4 == null) goto L17;
        r0 = R.id.mChannelNickSettingLayout;
        YYRelativeLayout r5 = (YYRelativeLayout) androidx.viewbinding.b.a(r10, R.id.mChannelNickSettingLayout);
        if (r5 == null) goto L17;
        r0 = R.id.mChannelNickSettingLayoutStatus;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.mChannelNickSettingLayoutStatus);
        if (r6 == null) goto L17;
        r0 = R.id.mOtherNickSettingLayout;
        YYRelativeLayout r7 = (YYRelativeLayout) androidx.viewbinding.b.a(r10, R.id.mOtherNickSettingLayout);
        if (r7 == null) goto L17;
        r0 = R.id.mOtherNickSettingSwitch;
        YYImageView r8 = (YYImageView) androidx.viewbinding.b.a(r10, R.id.mOtherNickSettingSwitch);
        if (r8 == null) goto L17;
        r0 = R.id.tvMyGroupNickTips;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tvMyGroupNickTips);
        if (r9 == null) goto L17;
        return new b2(r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static b2 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_channel_nick_setting_view, r2);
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
