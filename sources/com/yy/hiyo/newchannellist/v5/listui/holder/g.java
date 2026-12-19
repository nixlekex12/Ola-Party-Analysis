package com.yy.hiyo.newchannellist.v5.listui.holder;

import androidx.annotation.WorkerThread;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.cactivity.base.param.ActItemSource;
import com.yy.hiyo.proto.p0;
import common.Page;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.callact.ActDetail;
import net.ihago.channel.srv.callact.ActInfo;
import net.ihago.channel.srv.callact.GetRecommendListReq;
import net.ihago.channel.srv.callact.GetRecommendListRes;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
final class g {

    @SourceDebugExtension
    public static final class a implements DefaultWindow.a {

        /* JADX INFO: renamed from: com.yy.hiyo.newchannellist.v5.listui.holder.g$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class RunnableC2186a implements Runnable {
            final /* synthetic */ DefaultWindow a;

            public RunnableC2186a(DefaultWindow r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ((com.yy.hiyo.cactivity.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.cactivity.base.service.d.class)).kk().d(this.a);
            }
        }

        @SourceDebugExtension
        public static final class b implements Runnable {
            final /* synthetic */ a a;

            public b(a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public final void run() {
                DefaultWindow.removeGlobalMonitor(this.a);
            }
        }

        a() {
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void b(AbstractWindow r1) {
            com.yy.framework.core.ui.q.c(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void c(AbstractWindow r1) {
            com.yy.framework.core.ui.q.a(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void d(boolean r1, int r2, int r3, int r4, int r5) {
            com.yy.framework.core.ui.q.g(this, r1, r2, r3, r4, r5);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public void e(@NotNull DefaultWindow r4) {
            Intrinsics.checkNotNullParameter(r4, "window");
            com.yy.framework.core.ui.q.i(this, r4);
            com.yy.base.logger.m.l("ActivityListItemHolder", "onShown:  insert to " + r4, new Object[0]);
            com.yy.base.taskexecutor.u.X(new RunnableC2186a(r4), 500);
            com.yy.base.taskexecutor.u.X(new b(this), 0);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void f(DefaultWindow r1) {
            com.yy.framework.core.ui.q.f(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void h(AbstractWindow r1) {
            com.yy.framework.core.ui.q.e(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void i(AbstractWindow r1) {
            com.yy.framework.core.ui.q.h(this, r1);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void l(DefaultWindow r1) {
            com.yy.framework.core.ui.q.k(this, r1);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void n(DefaultWindow r1) {
            com.yy.framework.core.ui.q.d(this, r1);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void p(DefaultWindow r1) {
            com.yy.framework.core.ui.q.b(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void q(AbstractWindow r1) {
            com.yy.framework.core.ui.q.j(this, r1);
        }
    }

    public g() {
    }

    public final void a(@NotNull com.yy.hiyo.newchannellist.v5.listui.holder.a r3) {
        Intrinsics.checkNotNullParameter(r3, "item");
        ((com.yy.hiyo.cactivity.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.cactivity.base.service.d.class)).VG().b(r3.c(), ActItemSource.PartyList.getValue());
        DefaultWindow.addGlobalMonitor(new a());
    }

    @WorkerThread
    @NotNull
    public final Pair<Page, List<com.yy.hiyo.newchannellist.v5.listui.holder.a>> b(@NotNull Page r17) {
        Intrinsics.checkNotNullParameter(r17, "page");
        GetRecommendListReq r1 = new GetRecommendListReq.Builder().page(r17).build();
        p0.a r2 = p0.a;
        Object r3 = net.ihago.channel.srv.callact.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r3, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r1, HiAnalyticsConstant.Direction.REQUEST);
        GetRecommendListRes r4 = (GetRecommendListRes) ((net.ihago.channel.srv.callact.a) ((com.yy.hiyo.proto.l) r3)).r(r1).e().getRes();
        if (r4 == null) goto L5;
        Page r0 = r4.page;
        List<ActDetail> r5 = r4.act_details;
        if (r5 != null) goto L9;
        r5 = kotlin.collections.r.m();
    L9:
        ArrayList r6 = new ArrayList(kotlin.collections.r.w(r5, 10));
        Iterator<T> r7 = r5.iterator();
    L11:
        if (r7.hasNext() == false) goto L13;
        r6.add(((ActDetail) r7.next()).act_info);
        goto L11
    L13:
        ArrayList r8 = new ArrayList(kotlin.collections.r.w(r6, 10));
        Iterator r9 = r6.iterator();
    L15:
        if (r9.hasNext() == false) goto L30;
        ActInfo r10 = (ActInfo) r9.next();
        Intrinsics.checkNotNullExpressionValue(r10, "it");
        String r11 = r10.act_id;
        Intrinsics.checkNotNullExpressionValue(r11, "it.act_id");
        String r12 = r10.name;
        if (r12 != null) goto L19;
        String r13 = "";
    L20:
        String r14 = r10.cover;
        if (r14 != null) goto L23;
        String r15 = "";
    L24:
        long r16 = 1000;
        long r18 = r10.start_at.longValue() * r16;
        long r19 = r16 * r10.end_at.longValue();
        String r20 = r10.jump_url;
        if (r20 != null) goto L27;
        String r110 = "";
    L28:
        r8.add(new com.yy.hiyo.newchannellist.v5.listui.holder.a(r10, r11, r13, r15, r18, r19, r110));
        goto L15
    L27:
        r110 = r20;
        goto L28
    L23:
        r15 = r14;
        goto L24
    L19:
        r13 = r12;
        goto L20
    L30:
        return kotlin.o.a(r0, r8);
    L5:
        return kotlin.o.a(r17, kotlin.collections.r.m());
    }
}
