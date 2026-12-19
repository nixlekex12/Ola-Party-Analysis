package com.yy.hiyo.bbs.service;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.bbs.srv.mgr.GetHomePageHotPostRes;
import net.ihago.bbs.srv.mgr.PostInfo;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
final class PostService$fetchHomeHotPost$2 extends Lambda implements kotlin.jvm.functions.n<GetHomePageHotPostRes, Long, String, Unit> {
    final /* synthetic */ Function1<com.yy.hiyo.bbs.base.bean.postinfo.a, Unit> $callback;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ GetHomePageHotPostRes a;
        final /* synthetic */ Function1 b;

        public a(GetHomePageHotPostRes r1, Function1 r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            List<PostInfo> r0 = this.a.posts;
            if (r0 == null) goto L10;
            Intrinsics.checkNotNullExpressionValue(r0, "posts");
            ArrayList r1 = new ArrayList();
            Iterator<T> r2 = r0.iterator();
        L6:
            if (r2.hasNext() == false) goto L11;
            PostInfo r3 = (PostInfo) r2.next();
            com.yy.hiyo.bbs.base.q r4 = com.yy.hiyo.bbs.base.q.a;
            Intrinsics.checkNotNullExpressionValue(r3, "it");
            String r5 = this.a.token;
            Intrinsics.checkNotNullExpressionValue(r5, "message.token");
            BasePostInfo r6 = r4.f(r3, r5);
            if (r6 == null) goto L6;
            r1.add(r6);
        L11:
            com.yy.base.taskexecutor.u.X(new b(this.b, r1, this.a), 0);
            return;
        L10:
            r1 = null;
            goto L11
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ Function1 a;
        final /* synthetic */ List b;
        final /* synthetic */ GetHomePageHotPostRes c;

        public b(Function1 r1, List r2, GetHomePageHotPostRes r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Function1 r0 = this.a;
            List r2 = this.b;
            GetHomePageHotPostRes r1 = this.c;
            r0.invoke(new com.yy.hiyo.bbs.base.bean.postinfo.a(r2, r1.tid, r1.title, 0, 0, 24, null));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    PostService$fetchHomeHotPost$2(Function1<? super com.yy.hiyo.bbs.base.bean.postinfo.a, Unit> r1) {
        this.$callback = r1;
        super(3);
    }

    @Override // kotlin.jvm.functions.n
    public /* bridge */ /* synthetic */ Unit invoke(GetHomePageHotPostRes r3, Long r4, String r5) {
        invoke(r3, r4.longValue(), r5);
        return Unit.a;
    }

    public final void invoke(@NotNull GetHomePageHotPostRes r1, long r2, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r1, CrashHianalyticsData.MESSAGE);
        Intrinsics.checkNotNullParameter(r4, "<anonymous parameter 2>");
        Function1<com.yy.hiyo.bbs.base.bean.postinfo.a, Unit> r3 = this.$callback;
        com.yy.weight.extensions.a.C2724a r5 = com.yy.weight.extensions.a.C2724a.b;
        com.yy.base.taskexecutor.u.T(new a(r1, r3), 0, r5.a());
    }
}
