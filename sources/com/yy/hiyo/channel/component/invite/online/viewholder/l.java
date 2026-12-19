package com.yy.hiyo.channel.component.invite.online.viewholder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class l extends me.drakeet.multitype.d<a, b> {

    public static final class a {
        public a() {
        }
    }

    public static final class b extends RecyclerView.a0 {
        public b(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "itemView");
            super(r2);
        }
    }

    public l() {
    }

    @Override // me.drakeet.multitype.d
    public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, a r2) {
        k((b) r1, r2);
    }

    @Override // me.drakeet.multitype.d
    public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
        return l(r1, r2);
    }

    protected void k(@NotNull b r2, @NotNull a r3) {
        Intrinsics.checkNotNullParameter(r2, "holder");
        Intrinsics.checkNotNullParameter(r3, "item");
    }

    @NotNull
    protected b l(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
        Intrinsics.checkNotNullParameter(r4, "inflater");
        Intrinsics.checkNotNullParameter(r5, "parent");
        View r6 = r4.inflate(R.layout.item_vip_seat_bar_channel, r5, false);
        Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(R.layou…r_channel, parent, false)");
        return new b(r6);
    }
}
