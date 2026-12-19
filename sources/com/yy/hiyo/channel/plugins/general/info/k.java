package com.yy.hiyo.channel.plugins.general.info;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class k extends RecyclerView.Adapter<a> {

    @Nullable
    private Function1<? super Long, Unit> i;

    @NotNull
    private final List<com.yy.hiyo.channel.component.setting.data.i> j;
    private final LayoutInflater k;

    public static final class a extends RecyclerView.a0 {
        private final CircleImageView b;
        private final YYTextView c;

        public a(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "item");
            super(r2);
            this.b = (CircleImageView) r2.findViewById(R.id.mMemberPortrait);
            this.c = (YYTextView) r2.findViewById(R.id.mMemberNickName);
        }

        public final void s(@NotNull com.yy.hiyo.channel.component.setting.data.i r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            UserInfoKS r5 = r4.c().c();
            if (r5 == null) goto L6;
            com.yy.base.imageloader.g.K(this.b, r5.avatar, R.drawable.icon_avatar_default_female);
            this.c.setText(r5.nick);
            this.itemView.setTag(Long.valueOf(r5.uid));
            return;
        }
    }

    public k(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "cxt");
        this.j = new ArrayList();
        this.k = LayoutInflater.from(r2);
    }

    public static /* synthetic */ void r(k r0, View r1) {
        u(r0, r1);
    }

    private static final void u(k r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Object r4 = r3.getTag();
        Intrinsics.f(r4, "null cannot be cast to non-null type kotlin.Long");
        long r0 = ((Long) r4).longValue();
        Function1<? super Long, Unit> r5 = r2.i;
        if (r5 == null) goto L6;
        r5.invoke(Long.valueOf(r0));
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
        return t(r1, r2);
    }

    public void s(@NotNull a r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "holder");
        r2.s(this.j.get(r3));
    }

    public final void setData(@NotNull List<com.yy.hiyo.channel.component.setting.data.i> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        this.j.addAll(r2);
        notifyDataSetChanged();
    }

    @NotNull
    public a t(@NotNull ViewGroup r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "parent");
        View r5 = this.k.inflate(R.layout.layout_item_general_page_info_admin, r3, false);
        r5.setOnClickListener(new j(this));
        Intrinsics.checkNotNullExpressionValue(r5, "root");
        return new a(r5);
    }

    public final void v(@Nullable Function1<? super Long, Unit> r1) {
        this.i = r1;
    }
}
