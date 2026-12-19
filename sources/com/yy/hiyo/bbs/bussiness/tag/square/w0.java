package com.yy.hiyo.bbs.bussiness.tag.square;

import android.content.Context;
import androidx.annotation.MainThread;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.common.DataStatus;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class w0 {

    @NotNull
    public static final w0 a = null;

    @Nullable
    private static com.yy.hiyo.bbs.bussiness.tag.bean.b0 b;

    @NotNull
    private static DataStatus c;

    @NotNull
    private static final List<com.yy.appbase.common.f<com.yy.hiyo.bbs.bussiness.tag.bean.b0>> d = null;

    @NotNull
    private static final Map<String, com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0>> e = null;

    @SourceDebugExtension
    public static final class a implements com.yy.appbase.common.f<com.yy.hiyo.bbs.bussiness.tag.bean.a0> {
        a() {
        }

        @Override // com.yy.appbase.common.f
        public void a(long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
            w0 r0 = w0.a;
            w0.e(DataStatus.NONE);
            w0.d(null);
            Iterator r1 = w0.b().iterator();
        L4:
            if (r1.hasNext() == false) goto L6;
            ((com.yy.appbase.common.f) r1.next()).a(r3, r5);
            goto L4
        L6:
            w0.b().clear();
        }

        public void b(@Nullable com.yy.hiyo.bbs.bussiness.tag.bean.a0 r4) {
            if (r4 == null) goto L9;
            w0 r0 = w0.a;
            w0.e(DataStatus.READY);
            w0.d(new com.yy.hiyo.bbs.bussiness.tag.bean.b0(r4.b(), r4.c()));
            com.yy.hiyo.bbs.base.bean.a1 r1 = (com.yy.hiyo.bbs.base.bean.a1) kotlin.collections.r.j0(r4.c());
            if (r1 != null) goto L6;
        L8:
            com.yy.base.logger.m.o();
        L10:
            Iterator r5 = w0.b().iterator();
        L12:
            if (r5.hasNext() == false) goto L14;
            ((com.yy.appbase.common.f) r5.next()).onSuccess(w0.a());
            goto L12
        L14:
            w0.b().clear();
            return;
        L6:
            if (r4.a() == null) goto L8;
            w0.c().put(r1.a(), r4.a());
            goto L8
        L9:
            w0 r6 = w0.a;
            w0.e(DataStatus.NONE);
            w0.d(null);
            goto L10
        }

        @Override // com.yy.appbase.common.f
        public /* bridge */ /* synthetic */ void onSuccess(com.yy.hiyo.bbs.bussiness.tag.bean.a0 r1) {
            b(r1);
        }
    }

    public static final class b implements com.yy.appbase.common.f<com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0>> {
        final /* synthetic */ com.yy.hiyo.bbs.bussiness.tag.bean.v a;
        final /* synthetic */ String b;
        final /* synthetic */ com.yy.appbase.common.f<com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0>> c;

        b(com.yy.hiyo.bbs.bussiness.tag.bean.v r1, String r2, com.yy.appbase.common.f<com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0>> r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.common.f
        public void a(long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
            if (this.a.f() == false) goto L5;
            w0.c().remove(this.b);
        L5:
            com.yy.appbase.common.f<com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0>> r0 = this.c;
            if (r0 == null) goto L9;
            r0.a(r3, r5);
            return;
        }

        public void b(@Nullable com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0> r3) {
            if (this.a.f() == false) goto L5;
            w0.c().put(this.b, r3);
        L5:
            com.yy.appbase.common.f<com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0>> r0 = this.c;
            if (r0 == null) goto L9;
            r0.onSuccess(r3);
            return;
        }

        @Override // com.yy.appbase.common.f
        public /* bridge */ /* synthetic */ void onSuccess(com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0> r1) {
            b(r1);
        }
    }

    static {
        a = new w0();
        c = DataStatus.NONE;
        d = new ArrayList();
        e = new LinkedHashMap();
    }

    private w0() {
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.bussiness.tag.bean.b0 a() {
        return b;
    }

    public static final /* synthetic */ List b() {
        return d;
    }

    public static final /* synthetic */ Map c() {
        return e;
    }

    public static final /* synthetic */ void d(com.yy.hiyo.bbs.bussiness.tag.bean.b0 r0) {
        b = r0;
    }

    public static final /* synthetic */ void e(DataStatus r0) {
        c = r0;
    }

    private final void g(String r3) {
        SquareDataFetcher.a.m(new a(), r3);
    }

    public static /* synthetic */ void i(w0 r0, String r1, com.yy.hiyo.bbs.bussiness.tag.bean.v r2, com.yy.appbase.common.f r3, boolean r4, int r5, Object r6) {
        if ((r5 & 8) == 0) goto L5;
        r4 = false;
    L5:
        r0.h(r1, r2, r3, r4);
    }

    private final void k() {
        if (com.yy.base.taskexecutor.u.O() == false) goto L5;
        return;
    L5:
        if (com.yy.base.g.f == true) goto L8;
        return;
    L8:
        throw new RuntimeException("should in main thread");
    }

    public final void f() {
        com.yy.base.logger.m.l("BbsSquareSquareDataManager", "clear data", new Object[0]);
        k();
        c = DataStatus.NONE;
        b = null;
        e.clear();
    }

    @MainThread
    public final void h(@NotNull String r5, @NotNull com.yy.hiyo.bbs.bussiness.tag.bean.v r6, @Nullable com.yy.appbase.common.f<com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0>> r7, boolean r8) {
        Intrinsics.checkNotNullParameter(r5, "topicId");
        Intrinsics.checkNotNullParameter(r6, "paging");
        com.yy.base.logger.m.l("BbsSquareSquareDataManager", "fetchTopicData paging=" + r6 + ", useCacheIfFirstPage=" + r8, new Object[0]);
        k();
        if (r6.f() == false) goto L11;
        if (r8 == false) goto L11;
        com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0> r9 = e.get(r5);
        if (r9 == null) goto L11;
        com.yy.base.logger.m.l("BbsSquareSquareDataManager", "fetchTopicData cache hit", new Object[0]);
        if (r7 == null) goto L13;
        r7.onSuccess(r9);
        return;
    L13:
        return;
    L11:
        com.yy.base.logger.m.l("BbsSquareSquareDataManager", "fetchTopicData from server", new Object[0]);
        SquareDataFetcher.a.n(r5, r6, new b(r6, r5, r7));
    }

    @MainThread
    public final void j(@Nullable com.yy.appbase.common.f<com.yy.hiyo.bbs.bussiness.tag.bean.b0> r8, boolean r9, @NotNull Context r10) {
        Intrinsics.checkNotNullParameter(r10, "context");
        com.yy.base.logger.m.l("BbsSquareSquareDataManager", "fetchTopics, useCache=" + r9, new Object[0]);
        k();
        if (r9 == false) goto L11;
        if (c != DataStatus.READY) goto L11;
        com.yy.base.logger.m.l("BbsSquareSquareDataManager", "fetchTopics cache hit", new Object[0]);
        if (r8 == null) goto L26;
        r8.onSuccess(b);
        return;
    L26:
        return;
    L11:
        if (com.yy.appbase.account.b.n() > 0) goto L16;
        String r11 = "fetchTopics when logout!!!useCache:" + r9;
        com.yy.base.logger.m.d("BbsSquareSquareDataManager", r11, new Object[0]);
        if (r8 == null) goto L27;
        r8.a(-1, r11);
        return;
    L27:
        return;
    L16:
        if (r8 == null) goto L18;
        d.add(r8);
    L18:
        DataStatus r12 = c;
        DataStatus r13 = DataStatus.LOADING;
        if (r12 == r13) goto L28;
        c = r13;
        com.yy.base.logger.m.l("BbsSquareSquareDataManager", "fetchTopics from server", new Object[0]);
        if (com.yy.location.d.d() == true) goto L23;
        return;
    L23:
        if (com.yy.location.d.f(false) == null) goto L30;
        com.yy.location.e r14 = com.yy.location.d.f(false);
        Intrinsics.e(r14);
        String r15 = r14.a();
        Intrinsics.checkNotNullExpressionValue(r15, "currentCity");
        g(r15);
        return;
    L30:
        return;
    }
}
