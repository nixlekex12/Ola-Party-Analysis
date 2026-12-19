package com.yy.hiyo.channel.plugins.teamup.push.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends RecyclerView.Adapter<e> {

    @NotNull
    private final List<Long> i;

    @Nullable
    private a j;

    public c() {
        this.i = new ArrayList();
    }

    public static /* synthetic */ void r(c r0, List r1) {
        u(r0, r1);
    }

    private static final void u(c r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$data");
        r1.v(r2);
    }

    private final void v(List<Long> r3) {
        this.i.clear();
        this.i.addAll(r3);
        m.l("RecommendRoomAdapter", "mData size:" + this.i.size(), new Object[0]);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.i.size() <= 5) goto L6;
        return 5;
    L6:
        return this.i.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.a0 r1, int r2) {
        s((e) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(ViewGroup r1, int r2) {
        return t(r1, r2);
    }

    public void s(@NotNull e r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "holder");
        if (r4 >= this.i.size()) goto L6;
        r3.w(this.i.get(r4).longValue());
        return;
    }

    public final void setData(@NotNull final List<Long> r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        if (r.f(r2) == false) goto L5;
        return;
    L5:
        u.W(new b(this, r2));
    }

    @NotNull
    public e t(@NotNull ViewGroup r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "parent");
        View r5 = LayoutInflater.from(r3.getContext()).inflate(R.layout.item_teamup_recommend_room, r3, false);
        Intrinsics.checkNotNullExpressionValue(r5, "from(parent.context)\n   …mend_room, parent, false)");
        return new e(r5, this.j);
    }
}
