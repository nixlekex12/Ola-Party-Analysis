package com.yy.hiyo.linkmic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.hiyo.linkmic.business.invitepanel.InviteStatusView;

/* JADX INFO: loaded from: classes8.dex */
public final class f implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYRecyclerView b;

    @NonNull
    public final SmartRefreshLayout c;

    @NonNull
    public final CommonStatusLayout d;

    @NonNull
    public final InviteStatusView f;

    @NonNull
    public final b g;

    private f(@NonNull YYConstraintLayout r1, @NonNull YYRecyclerView r2, @NonNull SmartRefreshLayout r3, @NonNull CommonStatusLayout r4, @NonNull InviteStatusView r5, @NonNull b r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static f a(@NonNull View r9) {
        int r0 = R.id.inviteList;
        YYRecyclerView r4 = (YYRecyclerView) androidx.viewbinding.b.a(r9, R.id.inviteList);
        if (r4 == null) goto L15;
        r0 = R.id.inviteListSRL;
        SmartRefreshLayout r5 = (SmartRefreshLayout) androidx.viewbinding.b.a(r9, R.id.inviteListSRL);
        if (r5 == null) goto L15;
        r0 = R.id.inviteStatusLayout;
        CommonStatusLayout r6 = (CommonStatusLayout) androidx.viewbinding.b.a(r9, R.id.inviteStatusLayout);
        if (r6 == null) goto L15;
        r0 = R.id.inviteStatusView;
        InviteStatusView r7 = (InviteStatusView) androidx.viewbinding.b.a(r9, R.id.inviteStatusView);
        if (r7 == null) goto L15;
        r0 = R.id.llInviteBtn;
        View r1 = androidx.viewbinding.b.a(r9, R.id.llInviteBtn);
        if (r1 == null) goto L15;
        YYConstraintLayout r3 = (YYConstraintLayout) r9;
        return new f(r3, r4, r5, r6, r7, b.a(r1));
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static f c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_mic_link_invite, r3, false);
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
