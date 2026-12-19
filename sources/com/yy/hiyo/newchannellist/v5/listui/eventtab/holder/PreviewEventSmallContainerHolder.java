package com.yy.hiyo.newchannellist.v5.listui.eventtab.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.hiyo.newchannellist.databinding.u;
import com.yy.hiyo.newchannellist.v5.listui.eventtab.o;
import com.yy.hiyo.newchannellist.v5.listui.holder.m;
import com.yy.hiyo.newchannellist.v5.listui.n;
import com.yy.weight.extensions.k;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class PreviewEventSmallContainerHolder extends m<o> {

    @NotNull
    private final u c;

    @NotNull
    private final me.drakeet.multitype.f d;

    public PreviewEventSmallContainerHolder(@NotNull final ViewGroup r4, @NotNull final n r5, @NotNull u r6) {
        Intrinsics.checkNotNullParameter(r4, "parent");
        Intrinsics.checkNotNullParameter(r5, "callback");
        Intrinsics.checkNotNullParameter(r6, "binding");
        YYRelativeLayout r0 = r6.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, r5);
        this.c = r6;
        me.drakeet.multitype.f r1 = new me.drakeet.multitype.f();
        this.d = r1;
        com.yy.hiyo.newchannellist.internal.c.a(r1, z.b(com.yy.hiyo.newchannellist.v5.listui.eventtab.n.class), new AnonymousClass1(r4, r5));
        r6.d.setOnClickListener(new g());
    }

    public /* synthetic */ PreviewEventSmallContainerHolder(ViewGroup r1, n r2, u r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = u.c(LayoutInflater.from(r1.getContext()), r1, false);
        Intrinsics.checkNotNullExpressionValue(r3, "inflate(LayoutInflater.f….context), parent, false)");
    L5:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void D(View r0) {
        _init_$lambda$0(r0);
    }

    private static final void _init_$lambda$0(View r0) {
        ((com.yy.hiyo.cactivity.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.cactivity.base.service.d.class)).F3().e();
        com.yy.hiyo.newchannellist.v5.listui.eventtab.d.a.f();
    }

    public void E(@NotNull o r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        RoundImageView r0 = this.c.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.bgImage");
        k.q(r0, r5.G(), 340, 220);
        this.d.y(r5.H());
        this.c.c.setAdapter(this.d);
        com.yy.hiyo.newchannellist.v5.listui.eventtab.d.a.g(getBindingAdapterPosition());
    }

    @Override // com.yy.hiyo.newchannellist.v5.listui.holder.m, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        E((o) r1);
    }
}
