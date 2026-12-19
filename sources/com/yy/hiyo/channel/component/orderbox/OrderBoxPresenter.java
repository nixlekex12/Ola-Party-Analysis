package com.yy.hiyo.channel.component.orderbox;

import com.yy.base.logger.m;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class OrderBoxPresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> {

    @NotNull
    private final Map<String, b> h;

    public OrderBoxPresenter() {
        this.h = new LinkedHashMap();
    }

    public static final /* synthetic */ Map jf(OrderBoxPresenter r0) {
        return r0.h;
    }

    private final void kf() {
        m.l("FTChannel.OrderBox", "clearTask " + this.h.size(), new Object[0]);
        Iterator<Map.Entry<String, b>> r0 = this.h.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().getValue().f();
        goto L4
    }

    public final void lf() {
        m.l("FTChannel.OrderBox", "closeOrderBox " + this.h.size(), new Object[0]);
        kf();
    }

    public final void mf(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "token");
        m.l("FTChannel.OrderBox", "onReceiveOrderBox " + this.h.size() + ", " + r4, new Object[0]);
        b r5 = new b(new a(e(), r4), getChannel(), new OrderBoxPresenter$onReceiveOrderBox$task$1(this));
        r5.g();
        this.h.put(r5.d(), r5);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        kf();
    }
}
