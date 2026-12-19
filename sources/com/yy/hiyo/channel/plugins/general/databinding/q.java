package com.yy.hiyo.channel.plugins.general.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.hiyo.channel.component.channelactivity.view.activity.ActModuleView;
import com.yy.hiyo.channel.plugins.general.party.panel.room.CreatePartyBtn;
import com.yy.hiyo.channel.plugins.general.party.panel.room.EmptyPartyView;

/* JADX INFO: loaded from: classes7.dex */
public final class q implements androidx.viewbinding.a {

    @NonNull
    private final CoordinatorLayout a;

    @NonNull
    public final ActModuleView b;

    @NonNull
    public final CollapsingToolbarLayout c;

    @NonNull
    public final CreatePartyBtn d;

    @NonNull
    public final YYFrameLayout f;

    @NonNull
    public final EmptyPartyView g;

    @NonNull
    public final SmartRefreshLayout h;

    @NonNull
    public final YYRecyclerView i;

    @NonNull
    public final YYLinearLayout j;

    private q(@NonNull CoordinatorLayout r1, @NonNull ActModuleView r2, @NonNull CollapsingToolbarLayout r3, @NonNull CreatePartyBtn r4, @NonNull YYFrameLayout r5, @NonNull EmptyPartyView r6, @NonNull SmartRefreshLayout r7, @NonNull YYRecyclerView r8, @NonNull YYLinearLayout r9) {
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
    public static q a(@NonNull View r12) {
        int r0 = R.id.actView;
        ActModuleView r4 = (ActModuleView) androidx.viewbinding.b.a(r12, R.id.actView);
        if (r4 == null) goto L21;
        r0 = R.id.collapsingToolbar;
        CollapsingToolbarLayout r5 = (CollapsingToolbarLayout) androidx.viewbinding.b.a(r12, R.id.collapsingToolbar);
        if (r5 == null) goto L21;
        r0 = R.id.createBtn;
        CreatePartyBtn r6 = (CreatePartyBtn) androidx.viewbinding.b.a(r12, R.id.createBtn);
        if (r6 == null) goto L21;
        r0 = R.id.createLayout;
        YYFrameLayout r7 = (YYFrameLayout) androidx.viewbinding.b.a(r12, R.id.createLayout);
        if (r7 == null) goto L21;
        r0 = R.id.emptyLayout;
        EmptyPartyView r8 = (EmptyPartyView) androidx.viewbinding.b.a(r12, R.id.emptyLayout);
        if (r8 == null) goto L21;
        r0 = R.id.lyRefresh;
        SmartRefreshLayout r9 = (SmartRefreshLayout) androidx.viewbinding.b.a(r12, R.id.lyRefresh);
        if (r9 == null) goto L21;
        r0 = R.id.partyListRv;
        YYRecyclerView r10 = (YYRecyclerView) androidx.viewbinding.b.a(r12, R.id.partyListRv);
        if (r10 == null) goto L21;
        r0 = R.id.partyTitle;
        YYLinearLayout r11 = (YYLinearLayout) androidx.viewbinding.b.a(r12, R.id.partyTitle);
        if (r11 == null) goto L21;
        return new q((CoordinatorLayout) r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static q c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_party_room_page, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public CoordinatorLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
