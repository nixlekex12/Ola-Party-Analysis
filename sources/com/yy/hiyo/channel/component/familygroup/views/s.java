package com.yy.hiyo.channel.component.familygroup.views;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.utils.x1;
import com.yy.weight.image.CircleImageView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class s extends RecyclerView.Adapter<RecyclerView.a0> {

    @NotNull
    private final Context i;

    @NotNull
    private final List<com.yy.hiyo.channel.component.invite.base.b> j;

    @Nullable
    private b k;
    private long l;
    private boolean m;

    public static final class a extends RecyclerView.a0 {

        @NotNull
        private final View b;

        @NotNull
        private CircleImageView c;

        public a(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "view");
            super(r2);
            this.b = r2;
            View r3 = r2.findViewById(R.id.avatarIv);
            Intrinsics.checkNotNullExpressionValue(r3, "view.findViewById(R.id.avatarIv)");
            this.c = (CircleImageView) r3;
        }

        @NotNull
        public final CircleImageView s() {
            return this.c;
        }

        @NotNull
        public final View t() {
            return this.b;
        }
    }

    public interface b {
        void onClick();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public s(@NotNull Context r2, @NotNull List<? extends com.yy.hiyo.channel.component.invite.base.b> r3) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        Intrinsics.checkNotNullParameter(r3, "mList");
        this.i = r2;
        this.j = r3;
    }

    public static /* synthetic */ void r(s r0, View r1) {
        s(r0, r1);
    }

    private static final void s(s r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        b r2 = r0.k;
        if (r2 == null) goto L6;
        r2.onClick();
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.j.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull RecyclerView.a0 r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "vh");
        a r6 = (a) r4;
        CircleImageView r0 = r6.s();
        StringBuilder r1 = new StringBuilder();
        UserInfoKS r7 = this.j.get(r5).c;
        if (r7 == null) goto L5;
        String r8 = r7.avatar;
    L6:
        r1.append(r8);
        r1.append(x1.s(75));
        com.yy.base.imageloader.g.R(r0, r1.toString(), R.drawable.icon_avatar_default_male);
        r6.t().setOnClickListener(new r(this));
        if (this.m == false) goto L10;
        r6.s().setBorderWidth(0);
        return;
    L10:
        return;
    L5:
        r8 = null;
        goto L6
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public RecyclerView.a0 onCreateViewHolder(@NotNull ViewGroup r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "viewGroup");
        View r6 = LayoutInflater.from(this.i).inflate(R.layout.item_family_entrance_online, r4, false);
        Intrinsics.checkNotNullExpressionValue(r6, "from(mContext)\n         …online, viewGroup, false)");
        return new a(r6);
    }

    public final void t(long r1) {
        this.l = r1;
    }
}
