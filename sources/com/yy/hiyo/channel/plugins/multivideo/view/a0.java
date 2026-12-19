package com.yy.hiyo.channel.plugins.multivideo.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.x1;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class a0 extends RecyclerView.Adapter<z> {

    @NotNull
    public static final a j = null;

    @NotNull
    private List<com.yy.hiyo.channel.plugins.multivideo.d> i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        j = new a(null);
    }

    public a0() {
        this.i = kotlin.collections.r.m();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.i.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.a0 r1, int r2) {
        r((z) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(ViewGroup r1, int r2) {
        return s(r1, r2);
    }

    public void r(@NotNull z r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "holder");
        UserInfoKS r6 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(this.i.get(r5).e());
        Intrinsics.checkNotNullExpressionValue(r6, "getService(IUserInfoServ…Info(mData[position].uid)");
        com.yy.base.imageloader.g.R(r4.s().b, r6.avatar + x1.j(75), R.drawable.icon_avatar_default_male);
    }

    @NotNull
    public z s(@NotNull ViewGroup r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "parent");
        Context r0 = r5.getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "parent.context");
        LayoutInflater r2 = LayoutInflater.from(r0);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.multivideo.databinding.f r7 = com.yy.hiyo.channel.plugins.multivideo.databinding.f.c(r2, r5, false);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(parent.co…udioSeatBinding::inflate)");
        return new z(r7);
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r0, e);
        LayoutInflater r1 = LayoutInflater.from(r0);
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");
        r7 = com.yy.hiyo.channel.plugins.multivideo.databinding.f.c(r1, r5, false);
        goto L7
    }

    public final void setData(@NotNull List<com.yy.hiyo.channel.plugins.multivideo.d> r9) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.DATA);
        boolean r1 = false;
        com.yy.base.logger.m.l("MiniAudioSeatAdapter", "setData " + r9, new Object[0]);
        if (this.i.size() != r9.size()) goto L16;
        Iterator<T> r0 = this.i.iterator();
        int r2 = 0;
    L6:
        if (r0.hasNext() == false) goto L14;
        Object r3 = r0.next();
        int r4 = r2 + 1;
        if (r2 >= 0) goto L11;
        kotlin.collections.r.v();
    L11:
        if (((com.yy.hiyo.channel.plugins.multivideo.d) r3).e() == r9.get(r2).e()) goto L13;
        r1 = true;
    L13:
        r2 = r4;
        goto L6
    L14:
        if (r1 == true) goto L16;
        return;
    L16:
        this.i = r9;
        notifyDataSetChanged();
    }
}
