package com.yy.hiyo.channel.plugins.voiceroom.plugin.amongus;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class g extends com.yy.hiyo.channel.component.seat.holder.h<SeatItem> {

    @NotNull
    public static final a N = null;

    @NotNull
    private final com.yy.base.event.kvo.helper.a M;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        N = new a(null);
    }

    public g(@NotNull View r2, @NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r2, r3);
        this.M = new com.yy.base.event.kvo.helper.a(this);
    }

    @Override // com.yy.hiyo.channel.component.seat.holder.h
    protected void D() {
        this.z.clear();
        this.A.clear();
    }

    @Override // com.yy.hiyo.channel.component.seat.holder.h
    protected int J(@NotNull SeatItem r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        return w0.d(96.0f);
    }

    @Override // com.yy.hiyo.channel.component.seat.holder.h
    protected boolean N() {
        return false;
    }

    @Override // com.yy.hiyo.channel.component.seat.holder.h
    public void X(@NotNull SeatItem r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.X(r5);
        com.yy.hiyo.relation.base.a r0 = (com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class);
        if (r0 == null) goto L8;
        RelationInfo r1 = r0.zE(r5.uid);
        if (r1 == null) goto L8;
        this.M.d(r1);
    L8:
        if (r5.mCalculatorData.b() == 1) goto L11;
        View r6 = this.itemView.findViewById(R.id.followIcon);
        Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById<View>(R.id.followIcon)");
        com.yy.weight.extensions.k.E(r6);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @KvoMethodAnnotation(name = "relation", sourceClass = RelationInfo.class, thread = 1)
    public final void onFollowStatusUpdate(@NotNull com.yy.base.event.kvo.b r7) {
        Intrinsics.checkNotNullParameter(r7, "event");
        com.yy.base.event.kvo.e r8 = r7.t();
        Intrinsics.checkNotNullExpressionValue(r8, "event.source<RelationInfo>()");
        if (((RelationInfo) r8).isFollow() == false) goto L5;
    L12:
        View r9 = this.itemView.findViewById(R.id.followIcon);
        Intrinsics.checkNotNullExpressionValue(r9, "itemView.findViewById<View>(R.id.followIcon)");
        com.yy.weight.extensions.k.E(r9);
        return;
    L5:
        if (((SeatItem) getData()).uid == com.yy.appbase.account.b.n()) goto L12;
        if (((SeatItem) getData()).uid == 0) goto L12;
        if (((SeatItem) getData()).mCalculatorData.b() != 1) goto L12;
        View r10 = this.itemView.findViewById(R.id.followIcon);
        Intrinsics.checkNotNullExpressionValue(r10, "itemView.findViewById<View>(R.id.followIcon)");
        com.yy.weight.extensions.k.Y(r10);
    }

    @Override // com.yy.hiyo.channel.component.seat.holder.h, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
        this.M.a();
    }

    @Override // com.yy.hiyo.channel.component.seat.holder.h, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        X((SeatItem) r1);
    }
}
