package com.yy.hiyo.channel.module.roomrecordpage;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.appbase.data.StreamerReminderRecordDBBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.o;
import com.yy.base.utils.m;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.edge.NoticeReq;
import net.ihago.channel.srv.edge.NoticeRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class k {

    @NotNull
    public static final k a = null;

    @Nullable
    private static final o b = null;

    @NotNull
    private static final List<Long> c = null;

    public static final class a extends com.yy.hiyo.proto.callback.d<NoticeRes> {
        final /* synthetic */ com.yy.appbase.common.e<Long> d;

        a(com.yy.appbase.common.e<Long> r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, @Nullable String r2, int r3) {
            this.d.onResult(Long.valueOf(r3));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r3) {
            this.d.onResult(400L);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(NoticeRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull NoticeRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.l(r2, r3, r5);
            this.d.onResult(Long.valueOf(r3));
        }
    }

    static {
        a = new k();
        b = (o) ServiceManagerProxy.getService(o.class);
        c = new ArrayList();
    }

    private k() {
    }

    public static /* synthetic */ void a(com.yy.appbase.common.e r0, String r1, ArrayList r2) {
        f(r0, r1, r2);
    }

    private static final void f(com.yy.appbase.common.e r3, String r4, ArrayList r5) {
        Intrinsics.checkNotNullParameter(r3, "$resultCallback");
        ArrayList r0 = new ArrayList();
        Intrinsics.checkNotNullExpressionValue(r5, "datas");
        Iterator r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L8;
        StreamerReminderRecordDBBean r1 = (StreamerReminderRecordDBBean) r6.next();
        if (r1.a().equals(r4) == false) goto L4;
        r0.add(Long.valueOf(r1.b()));
        goto L4
    L8:
        List<Long> r7 = c;
        r7.clear();
        r7.addAll(r0);
        r3.onResult(r0);
    }

    public final void b(long r2, @NotNull com.yy.appbase.common.e<Long> r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        NoticeReq.Builder r0 = new NoticeReq.Builder();
        r0.uid = r2;
        r.o().M(r0.build(), new a(r4));
    }

    public final void c(long r4) {
        o r0 = b;
        if (r0 == null) goto L5;
        com.yy.appbase.data.j r1 = r0.Pk(StreamerReminderRecordDBBean.class);
    L6:
        if (r1 == null) goto L9;
        r1.u(new StreamerReminderRecordDBBean(r4, m.n()));
        c.add(Long.valueOf(r4));
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    public final boolean d(long r8) {
        Iterator<T> r0 = c.iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        Object r1 = r0.next();
        if (((Number) r1).longValue() != r8) goto L8;
        boolean r4 = true;
    L9:
        if (r4 == false) goto L4;
    L13:
        if (((Long) r1) != null) goto L22;
        return false;
    L22:
        return true;
    L8:
        r4 = false;
        goto L9
    L11:
        r1 = null;
        goto L13
    }

    public final void e(@NotNull final com.yy.appbase.common.e<List<Long>> r4) {
        Intrinsics.checkNotNullParameter(r4, "resultCallback");
        o r0 = b;
        if (r0 == null) goto L5;
        com.yy.appbase.data.j r1 = r0.Pk(StreamerReminderRecordDBBean.class);
    L6:
        if (r1 != null) goto L9;
        r4.onResult(null);
        return;
    L9:
        final String r2 = m.n();
        r1.F(new j(r4, r2));
        return;
    L5:
        r1 = null;
        goto L6
    }
}
