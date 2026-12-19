package com.yy.hiyo.channel.component.invite.online.onlinewithinvite.style1;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.x1;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends RecyclerView.Adapter<a> {

    @NotNull
    private final Context i;

    @NotNull
    private final List<com.yy.hiyo.channel.component.invite.base.b> j;

    @Nullable
    private OnlineView.b k;

    public static final class a extends RecyclerView.a0 {

        @NotNull
        private final View b;

        @NotNull
        private final RecycleImageView c;

        @NotNull
        private final TextView d;

        public a(@NotNull View r3) {
            Intrinsics.checkNotNullParameter(r3, "view");
            super(r3);
            this.b = r3;
            View r0 = r3.findViewById(R.id.avatarIv);
            Intrinsics.checkNotNullExpressionValue(r0, "view.findViewById(R.id.avatarIv)");
            this.c = (RecycleImageView) r0;
            View r4 = r3.findViewById(R.id.nameTv);
            Intrinsics.checkNotNullExpressionValue(r4, "view.findViewById(R.id.nameTv)");
            this.d = (TextView) r4;
        }

        @NotNull
        public final RecycleImageView s() {
            return this.c;
        }

        @NotNull
        public final TextView t() {
            return this.d;
        }

        @NotNull
        public final View u() {
            return this.b;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(@NotNull Context r2, @NotNull List<? extends com.yy.hiyo.channel.component.invite.base.b> r3) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        Intrinsics.checkNotNullParameter(r3, "mList");
        this.i = r2;
        this.j = r3;
    }

    public static /* synthetic */ void r(int r0, b r1, View r2) {
        t(r0, r1, r2);
    }

    private static final void t(int r0, b r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r0 >= r1.j.size()) goto L8;
        OnlineView.b r3 = r1.k;
        if (r3 == null) goto L9;
        r3.c(r1.j.get(r0).a);
        return;
    L9:
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.j.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.a0 r1, int r2) {
        s((a) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(ViewGroup r1, int r2) {
        return u(r1, r2);
    }

    public void s(@NotNull a r5, final int r6) {
        Intrinsics.checkNotNullParameter(r5, "holder");
        TextView r0 = r5.t();
        UserInfoKS r1 = this.j.get(r6).c;
        String r2 = null;
        if (r1 == null) goto L5;
        String r3 = r1.nick;
    L6:
        r0.setText(r3);
        RecycleImageView r4 = r5.s();
        StringBuilder r7 = new StringBuilder();
        UserInfoKS r8 = this.j.get(r6).c;
        if (r8 == null) goto L9;
        r2 = r8.avatar;
    L9:
        r7.append(r2);
        r7.append(x1.s(75));
        g.R(r4, r7.toString(), R.drawable.icon_avatar_default_male);
        r5.u().setOnClickListener(new com.yy.hiyo.channel.component.invite.online.onlinewithinvite.style1.a(r6, this));
        return;
    L5:
        r3 = null;
        goto L6
    }

    @NotNull
    public a u(@NotNull ViewGroup r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "root");
        View r6 = LayoutInflater.from(this.i).inflate(R.layout.item_party_online, r4, false);
        Intrinsics.checkNotNullExpressionValue(r6, "from(mContext).inflate(R…arty_online, root, false)");
        return new a(r6);
    }

    public final void v(@Nullable OnlineView.b r1) {
        this.k = r1;
    }
}
