package com.yy.hiyo.cactivity.mine;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.x0;
import com.yy.hiyo.cactivity.base.param.ActItemSource;
import com.yy.hiyo.proto.p0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.callact.GetPermitReq;
import net.ihago.channel.srv.callact.PermitCheckSource;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class MineCreatePage extends j {
    private com.yy.hiyo.cactivity.databinding.f h;

    public MineCreatePage(@NotNull com.yy.hiyo.cactivity.mine.base.a r2, @NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r2, "listService");
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r2, r3, r4);
    }

    public /* synthetic */ MineCreatePage(com.yy.hiyo.cactivity.mine.base.a r1, Context r2, AttributeSet r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = null;
    L5:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void Ic(MineCreatePage r0, View r1) {
        Mc(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.cactivity.databinding.f Jc(MineCreatePage r0) {
        return r0.h;
    }

    public static final /* synthetic */ void Kc(MineCreatePage r0) {
        r0.Nc();
    }

    private static final void Mc(MineCreatePage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Nc();
    }

    private final void Nc() {
        GetPermitReq r0 = new GetPermitReq.Builder().source(Integer.valueOf(PermitCheckSource.PCS_ACTIVE_RECOMMEND_CLICK.getValue())).build();
        p0.a r1 = p0.a;
        Object r2 = net.ihago.channel.srv.callact.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r2, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.channel.srv.callact.a) ((com.yy.hiyo.proto.l) r2)).q(r0).a().a(new MineCreatePage$requestGotoCreate$1(this)).a(MineCreatePage$requestGotoCreate$2.INSTANCE);
    }

    private final void Oc() {
        Sc(new MineCreatePage$showCreateBtn$1(this));
    }

    private final void Sc(final Function1<? super Boolean, Unit> r3) {
        ((com.yy.hiyo.cactivity.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.cactivity.base.service.d.class)).Q().c("", new MineCreatePage$showResidentEnt$1(r3));
    }

    @Override // com.yy.hiyo.cactivity.mine.CommonActListView
    protected void Fc() {
        super.Fc();
        Oc();
    }

    @Override // com.yy.hiyo.cactivity.mine.j, com.yy.hiyo.cactivity.mine.CommonActListView
    @NotNull
    public ActItemSource getSource() {
        return ActItemSource.MineCreate;
    }

    @Override // com.yy.hiyo.cactivity.mine.j, com.yy.hiyo.cactivity.mine.CommonActListView, com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.cactivity.mine.CommonActListView
    protected void qc() {
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        LayoutInflater r3 = LayoutInflater.from(r1);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.cactivity.databinding.f r0 = com.yy.hiyo.cactivity.databinding.f.c(r3, this, false);     // Catch: Exception -> L5
    L7:
        this.h = r0;
        ViewGroup.MarginLayoutParams r4 = null;
        if (r0 != null) goto L10;
        Intrinsics.x("btnCreate");
        r0 = null;
    L10:
        r0.b().setOnClickListener(new k(this));
        String r5 = x0.k(R.string.ca_activity_list_empty_tip);
        com.yy.hiyo.cactivity.databinding.f r6 = this.h;
        if (r6 != null) goto L13;
        Intrinsics.x("btnCreate");
        r6 = null;
    L13:
        showNoData(R.drawable.ca_icon_content_empty, r5, r6.b());
        View r2 = this.mNoDataStatus.findViewById(R.id.text_status);
        if (r2 == null) goto L16;
        ViewGroup.LayoutParams r7 = r2.getLayoutParams();
    L18:
        if ((r7 instanceof ViewGroup.MarginLayoutParams) == false) goto L20;
        r4 = (ViewGroup.MarginLayoutParams) r7;
    L20:
        if (r4 == null) goto L23;
        r4.topMargin = 0;
    L23:
        Sc(new MineCreatePage$initEmptyLayout$3(this));
        showContent();
        return;
    L16:
        r7 = null;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r1, e);
        LayoutInflater r8 = LayoutInflater.from(r1);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r0 = com.yy.hiyo.cactivity.databinding.f.c(r8, this, false);
        goto L7
    }
}
