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
public final class o1 implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final ChannelMemberTopBar b;

    @NonNull
    public final YYRecyclerView c;

    @NonNull
    public final CommonStatusLayout d;

    @NonNull
    public final YYView f;

    private o1(@NonNull YYLinearLayout r1, @NonNull ChannelMemberTopBar r2, @NonNull YYRecyclerView r3, @NonNull CommonStatusLayout r4, @NonNull YYView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static o1 a(@NonNull View r8) {
        int r0 = R.id.black_list_topbar;
        ChannelMemberTopBar r4 = (ChannelMemberTopBar) androidx.viewbinding.b.a(r8, R.id.black_list_topbar);
        if (r4 == null) goto L13;
        r0 = R.id.channel_black_setting__select_data;
        YYRecyclerView r5 = (YYRecyclerView) androidx.viewbinding.b.a(r8, R.id.channel_black_setting__select_data);
        if (r5 == null) goto L13;
        r0 = R.id.channel_black_setting__select_statusLayout;
        CommonStatusLayout r6 = (CommonStatusLayout) androidx.viewbinding.b.a(r8, R.id.channel_black_setting__select_statusLayout);
        if (r6 == null) goto L13;
        r0 = R.id.placeholder_view;
        YYView r7 = (YYView) androidx.viewbinding.b.a(r8, R.id.placeholder_view);
        if (r7 == null) goto L13;
        return new o1((YYLinearLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static o1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_channel_add_black, r3, false);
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
