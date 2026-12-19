package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYToolBar;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes7.dex */
public final class c2 implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYRelativeLayout b;

    @NonNull
    public final YYToolBar c;

    @NonNull
    public final YYView d;

    @NonNull
    public final YYView f;

    @NonNull
    public final YYView g;

    @NonNull
    public final YYImageView h;

    @NonNull
    public final YYRelativeLayout i;

    @NonNull
    public final YYRelativeLayout j;

    private c2(@NonNull YYLinearLayout r1, @NonNull YYRelativeLayout r2, @NonNull YYToolBar r3, @NonNull YYView r4, @NonNull YYView r5, @NonNull YYView r6, @NonNull YYImageView r7, @NonNull YYRelativeLayout r8, @NonNull YYRelativeLayout r9) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
        this.j = r9;
    }

    @NonNull
    public static c2 a(@NonNull View r12) {
        int r0 = R.id.blackListRl;
        YYRelativeLayout r4 = (YYRelativeLayout) androidx.viewbinding.b.a(r12, R.id.blackListRl);
        if (r4 == null) goto L21;
        r0 = R.id.channel_permission_toolBar;
        YYToolBar r5 = (YYToolBar) androidx.viewbinding.b.a(r12, R.id.channel_permission_toolBar);
        if (r5 == null) goto L21;
        r0 = R.id.divider_first;
        YYView r6 = (YYView) androidx.viewbinding.b.a(r12, R.id.divider_first);
        if (r6 == null) goto L21;
        r0 = R.id.divider_second;
        YYView r7 = (YYView) androidx.viewbinding.b.a(r12, R.id.divider_second);
        if (r7 == null) goto L21;
        r0 = R.id.divider_three;
        YYView r8 = (YYView) androidx.viewbinding.b.a(r12, R.id.divider_three);
        if (r8 == null) goto L21;
        r0 = R.id.openPartySettingSwitch;
        YYImageView r9 = (YYImageView) androidx.viewbinding.b.a(r12, R.id.openPartySettingSwitch);
        if (r9 == null) goto L21;
        r0 = R.id.partyPermissionLayout;
        YYRelativeLayout r10 = (YYRelativeLayout) androidx.viewbinding.b.a(r12, R.id.partyPermissionLayout);
        if (r10 == null) goto L21;
        r0 = R.id.whiteListRl;
        YYRelativeLayout r11 = (YYRelativeLayout) androidx.viewbinding.b.a(r12, R.id.whiteListRl);
        if (r11 == null) goto L21;
        return new c2((YYLinearLayout) r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static c2 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_channel_permission, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYLinearLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
