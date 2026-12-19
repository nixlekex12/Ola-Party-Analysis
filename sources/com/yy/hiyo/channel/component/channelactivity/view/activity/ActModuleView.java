package com.yy.hiyo.channel.component.channelactivity.view.activity;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.r;
import com.yy.framework.extension.c;
import com.yy.hiyo.cactivity.base.service.d;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.databinding.u1;
import com.yy.hiyo.channel.plugins.family.base.g;
import com.yy.hiyo.proto.p0;
import com.yy.weight.extensions.k;
import common.Page;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.callact.GetActsByPidFlag;
import net.ihago.channel.srv.callact.GetActsByPidReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ActModuleView extends YYFrameLayout {

    @NotNull
    private final u1 a;

    @Nullable
    private String b;

    @JvmOverloads
    public ActModuleView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        u1 r7 = u1.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…tyModuleBinding::inflate)");
        this.a = r7;
        setBackgroundColor(-1);
        r7.d.setOnClickListener(new b(this));
        return;
    L5:
        e = move-exception;
        c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = u1.b(r8, this);
        goto L7
    }

    public static /* synthetic */ void gc(ActModuleView r0, View r1) {
        hc(r0, r1);
    }

    private static final void hc(ActModuleView r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        String r3 = r1.b;
        if (r3 == null) goto L19;
        ((d) ServiceManagerProxy.getService(d.class)).N7().b(new com.yy.hiyo.cactivity.base.param.d(r3));
        j r4 = ((l) ServiceManagerProxy.getService(l.class)).tm(r3);
        if (r4 == null) goto L13;
        y r5 = r4.x();
        if (r5 == null) goto L13;
        ChannelDetailInfo r6 = r5.a1();
        if (r6 == null) goto L13;
        ChannelInfo r7 = r6.baseInfo;
        if (r7 == null) goto L13;
        Boolean r8 = Boolean.valueOf(r7.isFamily());
    L15:
        if (com.yy.appbase.extension.a.a(r8) == false) goto L17;
        g r9 = g.a;
        r9.l();
        r9.m(true, r3);
        return;
    L17:
        g.a.m(false, "");
        return;
    L13:
        r8 = null;
        goto L15
    }

    public static final /* synthetic */ void jc(ActModuleView r0, List r1) {
        r0.pc(r1);
    }

    private final void mc() {
        Page r0 = new Page.Builder().limit(2L).offset(0L).snap(0L).build();
        GetActsByPidReq r1 = new GetActsByPidReq.Builder().pid(this.b).page(r0).flag(Integer.valueOf(GetActsByPidFlag.GABPF_ONGOING_OR_WAIT.getValue())).build();
        p0.a r2 = p0.a;
        Object r3 = net.ihago.channel.srv.callact.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r3, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r1, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.channel.srv.callact.a) ((com.yy.hiyo.proto.l) r3)).i(r1).a().a(new ActModuleView$requestData$1(this)).a(new ActModuleView$requestData$2(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.util.AttributeSet, kotlin.jvm.internal.DefaultConstructorMarker] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    private final void pc(List<com.yy.hiyo.cactivity.base.bean.a> r7) {
        this.a.b.removeAllViews();
        if (r.f(r7) == false) goto L5;
        k.E(this);
        return;
    L5:
        k.Y(this);
        Intrinsics.e(r7);
        Iterator<T> r8 = r7.iterator();
    L6:
        Boolean r1 = 0;
        r1 = 0;
        if (r8.hasNext() == false) goto L9;
        com.yy.hiyo.cactivity.base.bean.a r0 = (com.yy.hiyo.cactivity.base.bean.a) r8.next();
        Context r3 = getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "context");
        ActItemView r2 = new ActItemView(r3, r1, 2, r1);
        YYLinearLayout r4 = this.a.b;
        LinearLayout.LayoutParams r5 = new LinearLayout.LayoutParams(-1, CommonExtensionsKt.d(80).intValue());
        r5.bottomMargin = CommonExtensionsKt.d(10).intValue();
        Unit r6 = Unit.a;
        r4.addView(r2, r5);
        r2.t3(r0);
        goto L6
    L9:
        ChannelDetailInfo r9 = ((l) ServiceManagerProxy.getService(l.class)).tm(this.b).x().a1();
        if (r9 == null) goto L14;
        ChannelInfo r10 = r9.baseInfo;
        if (r10 == null) goto L14;
        r1 = Boolean.valueOf(r10.isFamily());
    L14:
        boolean r11 = com.yy.appbase.extension.a.a(r1);
        g r12 = g.a;
        if (r11 == false) goto L17;
        String r13 = this.b;
    L18:
        r12.n(r11, r13);
        return;
    L17:
        r13 = "";
        goto L18
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void lc(@Nullable String r1) {
        this.b = r1;
        if (r1 == null) goto L6;
        mc();
        return;
    }

    public final void onHide() {
    }
}
