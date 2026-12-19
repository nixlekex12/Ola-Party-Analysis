package com.yy.hiyo.component.publicscreen.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class l7 extends RecyclerView.Adapter<j7> {

    @NotNull
    private final List<Long> i;

    @NotNull
    private String j;

    public l7() {
        this.i = new ArrayList();
        this.j = "";
    }

    public static /* synthetic */ void r(l7 r0, List r1) {
        v(r0, r1);
    }

    private static final void v(l7 r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$data");
        r1.w(r2);
    }

    private final void w(List<Long> r3) {
        this.i.clear();
        this.i.addAll(r3);
        com.yy.base.logger.m.l("TeamUpFriendsAdapter", "mData size:" + this.i.size(), new Object[0]);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.i.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.a0 r1, int r2) {
        s((j7) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(ViewGroup r1, int r2) {
        return t(r1, r2);
    }

    public void s(@NotNull j7 r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "holder");
        if (r4 >= this.i.size()) goto L6;
        r3.v(this.i.get(r4).longValue(), this.j);
        return;
    }

    @NotNull
    public j7 t(@NotNull ViewGroup r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "parent");
        View r5 = LayoutInflater.from(r3.getContext()).inflate(R.layout.item_teamup_game_latent_friend, r3, false);
        Intrinsics.checkNotNullExpressionValue(r5, "from(parent.context)\n   …nt_friend, parent, false)");
        return new j7(r5);
    }

    public final void u(@NotNull final List<Long> r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r3, "gid");
        this.j = r3;
        if (com.yy.base.utils.r.f(r2) == false) goto L5;
        return;
    L5:
        com.yy.base.taskexecutor.u.W(new k7(this, r2));
    }
}
