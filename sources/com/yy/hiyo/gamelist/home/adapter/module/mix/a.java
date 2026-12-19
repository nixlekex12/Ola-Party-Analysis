package com.yy.hiyo.gamelist.home.adapter.module.mix;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.ModuleContainer;
import com.yy.hiyo.gamelist.home.statistics.h;
import com.yy.hiyo.x2c.X2CUtils;
import com.yy.weight.FlowLayout;
import com.yy.weight.extensions.k;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class a extends com.yy.hiyo.gamelist.home.adapter.module.b<FlowModuleData> {

    @NotNull
    private final FlowLayout g;

    public a(@NotNull ModuleContainer r4) {
        Intrinsics.checkNotNullParameter(r4, "itemView");
        super(r4);
        View r0 = X2CUtils.inflate(r4.getContext(), R.layout.home_flow_layout, r4, false);
        r4.setModuleContentView(r0);
        View r5 = r0.findViewById(R.id.flowLayout);
        Intrinsics.checkNotNullExpressionValue(r5, "content.findViewById(R.id.flowLayout)");
        this.g = (FlowLayout) r5;
    }

    private final void P(FlowModuleData r5) {
        Object[] r0 = new Object[2];
        if (r5 == null) goto L5;
        Integer r1 = Integer.valueOf(r5.hashCode());
    L6:
        r0[0] = r1;
        r0[1] = r5;
        m.b("FlowModule", "updateFlow %s, %s", r0);
        if (r5 == null) goto L12;
        k.Y(this.g);
        this.g.removeAllViewsInLayout();
        this.g.setMaxRows(r5.getRow());
        List<AItemData> r6 = r5.itemList;
        Intrinsics.checkNotNullExpressionValue(r6, "data.itemList");
        Iterator<T> r7 = r6.iterator();
    L10:
        if (r7.hasNext() == false) goto L15;
        AItemData r2 = (AItemData) r7.next();
        com.yy.hiyo.gamelist.home.adapter.item.a r3 = com.yy.hiyo.gamelist.home.adapter.a.a(r2.viewType());
        Intrinsics.checkNotNullExpressionValue(r3, "createItemPresenter<AIte…           it.viewType())");
        com.yy.hiyo.gamelist.home.adapter.item.b r4 = r3.g(this.g, r2.viewType());
        this.g.addView(r4.itemView);
        r4.u(r2);
        h.f.J(r2);
        goto L10
    L15:
        return;
    L12:
        this.g.removeAllViewsInLayout();
        k.E(this.g);
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.b, com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        N((FlowModuleData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.b, com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void D(AItemData r1) {
        O((FlowModuleData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.b
    public /* bridge */ /* synthetic */ void L(AModuleData r1) {
        N((FlowModuleData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.b
    public /* bridge */ /* synthetic */ void M(AModuleData r1) {
        O((FlowModuleData) r1);
    }

    protected void N(@NotNull FlowModuleData r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.L(r2);
        P(r2);
    }

    protected void O(@NotNull FlowModuleData r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.M(r4);
        Object[] r0 = new Object[4];
        r0[0] = Integer.valueOf(r4.hashCode());
        r0[1] = r4;
        r0[2] = Integer.valueOf(r4.getRow());
        List<AItemData> r1 = r4.itemList;
        if (r1 == null) goto L5;
        Integer r2 = Integer.valueOf(r1.size());
    L6:
        r0[3] = r2;
        m.b("FlowModule", "onItemDataChanged hash %s, %s, MaxRow %s, size %s", r0);
        P(r4);
        return;
    L5:
        r2 = null;
        goto L6
    }
}
