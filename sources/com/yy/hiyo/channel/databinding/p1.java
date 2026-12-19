package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.channel.component.setting.view.ChannelMemberTopBar;

/* JADX INFO: loaded from: classes7.dex */
public final class p1 implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYRecyclerView b;

    @NonNull
    public final CommonStatusLayout c;

    @NonNull
    public final YYView d;

    @NonNull
    public final ChannelMemberTopBar f;

    private p1(@NonNull YYLinearLayout r1, @NonNull YYRecyclerView r2, @NonNull CommonStatusLayout r3, @NonNull YYView r4, @NonNull ChannelMemberTopBar r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static p1 a(@NonNull View r8) {
        int r0 = R.id.channel_white_setting__select_data;
        YYRecyclerView r4 = (YYRecyclerView) androidx.viewbinding.b.a(r8, R.id.channel_white_setting__select_data);
        if (r4 == null) goto L13;
        r0 = R.id.channel_white_setting_select_statusLayout;
        CommonStatusLayout r5 = (CommonStatusLayout) androidx.viewbinding.b.a(r8, R.id.channel_white_setting_select_statusLayout);
        if (r5 == null) goto L13;
        r0 = R.id.placeholder_view;
        YYView r6 = (YYView) androidx.viewbinding.b.a(r8, R.id.placeholder_view);
        if (r6 == null) goto L13;
        r0 = R.id.white_list_topbar;
        ChannelMemberTopBar r7 = (ChannelMemberTopBar) androidx.viewbinding.b.a(r8, R.id.white_list_topbar);
        if (r7 == null) goto L13;
        return new p1((YYLinearLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static p1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_channel_add_white, r3, false);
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
