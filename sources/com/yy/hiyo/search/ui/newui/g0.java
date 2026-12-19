package com.yy.hiyo.search.ui.newui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class g0 extends RecyclerView.Adapter<NSearchInputAssociateView.c> {
    final /* synthetic */ NSearchInputAssociateView i;

    public static final class a implements NSearchInputAssociateView.a {
        final /* synthetic */ NSearchInputAssociateView a;

        a(NSearchInputAssociateView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.search.ui.newui.NSearchInputAssociateView.a
        public void a(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
            NSearchInputAssociateView.a r0 = this.a.getClickListener();
            if (r0 == null) goto L6;
            r0.a(r2);
            return;
        }
    }

    g0(NSearchInputAssociateView r1) {
        this.i = r1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return NSearchInputAssociateView.E(this.i).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.a0 r1, int r2) {
        r((NSearchInputAssociateView.c) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(ViewGroup r1, int r2) {
        return s(r1, r2);
    }

    public void r(@NotNull NSearchInputAssociateView.c r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "holder");
        Object r0 = NSearchInputAssociateView.E(this.i).get(r4);
        Intrinsics.checkNotNullExpressionValue(r0, "mDatas[position]");
        r3.u(r4, (String) r0, NSearchInputAssociateView.F(this.i));
    }

    @NotNull
    public NSearchInputAssociateView.c s(@NotNull ViewGroup r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "parent");
        View r6 = LayoutInflater.from(r4.getContext()).inflate(R.layout.n_search_associate_item, r4, false);
        Intrinsics.checkNotNullExpressionValue(r6, "from(parent.context).inf…iate_item, parent, false)");
        return new NSearchInputAssociateView.c(r6, new a(this.i));
    }
}
