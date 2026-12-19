package com.yy.hiyo.channel.base;

import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.base.utils.d1;
import com.yy.hiyo.channel.base.bean.k1;
import com.yy.hiyo.proto.p0;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.api.rrec.GetAllLabelMetasReq;
import net.ihago.room.api.rrec.IncrSyncLabelReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ChannelLabelBox {

    @NotNull
    public static final ChannelLabelBox a = null;

    @NotNull
    private static final net.ihago.room.api.rrec.b b = null;

    public static final class a extends com.google.gson.reflect.a<Map<Long, k1>> {
        a() {
        }
    }

    static {
        a = new ChannelLabelBox();
        p0.a r0 = p0.a;
        Object r1 = net.ihago.room.api.rrec.b.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r1, "T::class.java.newInstance()");
        b = (net.ihago.room.api.rrec.b) ((com.yy.hiyo.proto.l) r1);
    }

    private ChannelLabelBox() {
    }

    public static /* synthetic */ void a(Object r0, String r1) {
        r(r0, r1);
    }

    public static /* synthetic */ void b() {
        m();
    }

    public static /* synthetic */ void c() {
        o();
    }

    public static final /* synthetic */ void d(ChannelLabelBox r0, Object r1, String r2) {
        r0.q(r1, r2);
    }

    private final void k() {
        com.yy.base.logger.m.l("ChannelLabelBox", "getTasksConfig", new Object[0]);
        ChannelLabelBoxKt.g(true);
        GetAllLabelMetasReq r0 = new GetAllLabelMetasReq.Builder().build();
        net.ihago.room.api.rrec.b r1 = b;
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        r1.b(r0).a().a(ChannelLabelBox$getTasksConfig$1.INSTANCE).a(ChannelLabelBox$getTasksConfig$2.INSTANCE);
    }

    private static final void m() {
        if (ChannelLabelBoxKt.b() == true) goto L6;
        a.p();
    L6:
        if (ChannelLabelBoxKt.a() == true) goto L9;
        a.k();
        return;
    }

    private final void n() {
        com.yy.base.logger.m.l("ChannelLabelBox", "loadFromLocal isLoadLocalConfig " + ChannelLabelBoxKt.f(), new Object[0]);
        if (ChannelLabelBoxKt.f() == false) goto L5;
        return;
    L5:
        ChannelLabelBoxKt.i(true);
        com.yy.base.taskexecutor.u.q(new f());
    }

    private static final void o() {
        String r1 = com.yy.base.utils.filestorage.b.l().t(true, "room_list_task");
        String r2 = com.yy.base.utils.filestorage.b.l().t(true, "new_video_list_task");
        List r3 = com.yy.base.utils.json.a.i(r1, com.yy.hiyo.channel.base.bean.c.class);     // Catch: Exception -> L11
        ChannelLabelBoxKt.c().n(r3);     // Catch: Exception -> L11
        Map r4 = (Map) ChannelLabelBoxKt.e().f();     // Catch: Exception -> L11
        if (r4 != null) goto L6;
        r4 = new LinkedHashMap();     // Catch: Exception -> L11
    L6:
        Map r5 = (Map) com.yy.base.utils.json.a.l(r2, new a().getType());     // Catch: Exception -> L11
        if (r5 != null) goto L9;
        r5 = j0.h();     // Catch: Exception -> L11
    L9:
        r4.putAll(r5);     // Catch: Exception -> L11
        ChannelLabelBoxKt.e().n(r4);     // Catch: Exception -> L11
        com.yy.base.logger.m.l("ChannelLabelBox", "loadFromLocal: list " + r3.size() + ",tagsListc = " + r4.size(), new Object[0]);     // Catch: Exception -> L11
        return;
    L11:
        e = move-exception;
        com.yy.base.logger.m.e("ChannelLabelBox", e);
        ChannelLabelBoxKt.i(false);
    }

    private final void p() {
        ChannelLabelBoxKt.h(true);
        final long r0 = d1.n("key_tag_meta_version", 0);
        IncrSyncLabelReq r2 = new IncrSyncLabelReq.Builder().sync_time(Long.valueOf(r0)).build();
        net.ihago.room.api.rrec.b r3 = b;
        Intrinsics.checkNotNullExpressionValue(r2, HiAnalyticsConstant.Direction.REQUEST);
        r3.m(r2).a().a(new ChannelLabelBox$reqNewLabelConfig$1(r0)).a(ChannelLabelBox$reqNewLabelConfig$2.INSTANCE);
    }

    private final void q(final Object r4, final String r5) {
        com.yy.base.logger.m.l("ChannelLabelBox", "saveToFile key: " + r5, new Object[0]);
        com.yy.base.taskexecutor.u.q(new d(r4, r5));
    }

    private static final void r(Object r2, String r3) {
        Intrinsics.checkNotNullParameter(r3, "$key");
        String r4 = com.yy.base.utils.json.a.o(r2);
        com.yy.base.utils.filestorage.b.l().D(true, r4, r3);
    }

    @Nullable
    public final com.yy.hiyo.channel.base.bean.c e(int r4) {
        List r0 = (List) ChannelLabelBoxKt.c().f();
        if (r0 == null) goto L10;
        Iterator r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L15;
        com.yy.hiyo.channel.base.bean.c r2 = (com.yy.hiyo.channel.base.bean.c) r1.next();
        if (r2.a() != r4) goto L6;
        return r2;
    L15:
        return null;
    L10:
        return null;
    }

    @NotNull
    public final androidx.lifecycle.t<List<com.yy.hiyo.channel.base.bean.c>> f() {
        return ChannelLabelBoxKt.c();
    }

    @NotNull
    public final String g(int r4) {
        List r0 = (List) ChannelLabelBoxKt.c().f();
        if (r0 == null) goto L11;
        Iterator r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L16;
        com.yy.hiyo.channel.base.bean.c r2 = (com.yy.hiyo.channel.base.bean.c) r1.next();
        if (r2.a() != r4) goto L6;
        return r2.c();
    L16:
        return "";
    L11:
        return "";
    }

    public final long h(int r5) {
        return (((long) r5) * ChannelLabelBoxKt.d()) / ((long) HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
    }

    @Nullable
    public final k1 i(long r2) {
        Map r0 = (Map) ChannelLabelBoxKt.e().f();
        if (r0 != null) goto L7;
        return null;
    L7:
        return (k1) r0.get(Long.valueOf(r2));
    }

    @NotNull
    public final androidx.lifecycle.t<Map<Long, k1>> j() {
        return ChannelLabelBoxKt.e();
    }

    public final void l() {
        if (ChannelLabelBoxKt.a() == true) goto L5;
    L7:
        ChannelLabelBoxKt.j(d1.n("office_svga_ratio", 4));
        n();
        com.yy.base.taskexecutor.u.X(new e(), 5000);
        return;
    L5:
        if (ChannelLabelBoxKt.b() == false) goto L7;
    }
}
