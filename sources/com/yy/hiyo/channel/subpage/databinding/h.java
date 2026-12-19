package com.yy.hiyo.channel.subpage.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.subpage.module.channelinfo.FamilyBannerView;
import com.yy.hiyo.channel.subpage.module.channelinfo.FamilyModuleView;
import com.yy.hiyo.channel.subpage.module.channelinfo.GroupModuleView;

/* JADX INFO: loaded from: classes7.dex */
public final class h implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final FamilyBannerView b;

    @NonNull
    public final FamilyModuleView c;

    @NonNull
    public final GroupModuleView d;

    @NonNull
    public final YYTextView f;

    private h(@NonNull YYLinearLayout r1, @NonNull FamilyBannerView r2, @NonNull FamilyModuleView r3, @NonNull GroupModuleView r4, @NonNull YYTextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static h a(@NonNull View r8) {
        int r0 = R.id.familyBannerView;
        FamilyBannerView r4 = (FamilyBannerView) androidx.viewbinding.b.a(r8, R.id.familyBannerView);
        if (r4 == null) goto L13;
        r0 = R.id.familyView;
        FamilyModuleView r5 = (FamilyModuleView) androidx.viewbinding.b.a(r8, R.id.familyView);
        if (r5 == null) goto L13;
        r0 = R.id.groupView;
        GroupModuleView r6 = (GroupModuleView) androidx.viewbinding.b.a(r8, R.id.groupView);
        if (r6 == null) goto L13;
        r0 = R.id.layer_title;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.layer_title);
        if (r7 == null) goto L13;
        return new h((YYLinearLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static h c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_drawer_channel_info_layer, r3, false);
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
