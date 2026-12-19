package com.yy.hiyo.channel.plugins.general.teamup.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.base.service.ITeamUpGameProfileService;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class r extends RecyclerView.Adapter<t> {
    private final boolean i;

    @Nullable
    private final ITeamUpGameProfileService.d j;

    @NotNull
    private final List<Long> k;

    @NotNull
    private String l;

    public r(boolean r1, @Nullable ITeamUpGameProfileService.d r2) {
        this.i = r1;
        this.j = r2;
        this.k = new ArrayList();
        this.l = "";
    }

    public static /* synthetic */ void r(r r0, YYRecyclerView r1, List r2) {
        w(r0, r1, r2);
    }

    public static /* synthetic */ void s(r r0, List r1) {
        y(r0, r1);
    }

    private static final void w(r r1, YYRecyclerView r2, List r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$listView");
        Intrinsics.checkNotNullParameter(r3, "$data");
        r1.x(r2, r3);
    }

    private final void x(YYRecyclerView r2, final List<Long> r3) {
        Runnable r0 = new q(this, r3);
        if (r2.isComputingLayout() == false) goto L5;
        r2.post(r0);
        return;
    L5:
        r0.run();
    }

    private static final void y(r r2, List r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$data");
        r2.k.clear();
        r2.k.addAll(r3);
        com.yy.base.logger.m.l("TeamUpFriendsAdapter", "mData size:" + r2.k.size(), new Object[0]);
        r2.notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.k.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.a0 r1, int r2) {
        t((t) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(ViewGroup r1, int r2) {
        return u(r1, r2);
    }

    public void t(@NotNull t r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "holder");
        if (r5 >= this.k.size()) goto L6;
        r4.w(this.k.get(r5).longValue(), this.l, this.k.size());
        return;
    }

    @NotNull
    public t u(@NotNull ViewGroup r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "parent");
        LayoutInflater r5 = LayoutInflater.from(r3.getContext());
        if (this.i == false) goto L5;
        int r0 = R.layout.item_panel_teamup_card_join_user;
    L6:
        View r6 = r5.inflate(r0, r3, false);
        Intrinsics.checkNotNullExpressionValue(r6, "from(parent.context)\n   …rent, false\n            )");
        return new t(r6, this.j);
    L5:
        r0 = R.layout.item_teamup_card_join_user;
        goto L6
    }

    public final void v(@NotNull final YYRecyclerView r2, @NotNull final List<Long> r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "listView");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r4, "gid");
        this.l = r4;
        if (com.yy.base.utils.r.f(r3) == false) goto L5;
        return;
    L5:
        u.W(new p(this, r2, r3));
    }
}
