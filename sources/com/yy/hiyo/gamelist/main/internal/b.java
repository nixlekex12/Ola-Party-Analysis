package com.yy.hiyo.gamelist.main.internal;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.GameLoadingNativeAdData;
import com.yy.appbase.unifyconfig.config.n4;
import com.yy.appbase.unifyconfig.e;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.wallet.base.h;
import com.yy.socialplatformbase.data.AdvertiseType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class b {

    @SourceDebugExtension
    public static final class a implements e<n4> {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        public void a(@Nullable n4 r4) {
            if (r4 != null) goto L4;
            return;
        L4:
            b r0 = this.a;
            List<GameLoadingNativeAdData> r5 = r4.b();
            ArrayList r1 = new ArrayList(r.w(r5, 10));
            Iterator<T> r6 = r5.iterator();
        L6:
            if (r6.hasNext() == false) goto L8;
            r1.add(Integer.valueOf(((GameLoadingNativeAdData) r6.next()).getAd_id()));
            goto L6
        L8:
            b.a(r0, r1);
        }

        @Override // com.yy.appbase.unifyconfig.e
        public /* bridge */ /* synthetic */ void le(com.yy.appbase.unifyconfig.config.a r1) {
            a((n4) r1);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.gamelist.main.internal.b$b, reason: collision with other inner class name */
    @SourceDebugExtension
    public static final class RunnableC1936b implements Runnable {
        final /* synthetic */ int a;

        public RunnableC1936b(int r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ((h) ServiceManagerProxy.getService(h.class)).el(this.a, AdvertiseType.nativeAd.type, null);
        }
    }

    public b() {
    }

    public static final /* synthetic */ void a(b r0, List r1) {
        r0.c(r1);
    }

    private final void c(List<Integer> r8) {
        int r1 = 0;
        m.l("GameNativeAdPreload", "requestAd %s", new Object[]{r8});
        Iterator<T> r9 = r8.iterator();
    L4:
        if (r9.hasNext() == false) goto L9;
        Object r0 = r9.next();
        int r2 = r1 + 1;
        if (r1 >= 0) goto L8;
        r.v();
    L8:
        u.X(new RunnableC1936b(((Number) r0).intValue()), ((long) (r1 * 1000)) + 1000);
        r1 = r2;
        goto L4
    }

    public final void b() {
        if (com.yy.base.env.a.e() == false) goto L5;
        return;
    L5:
        m.l("GameNativeAdPreload", "preloadAd", new Object[0]);
        UnifyConfig.INSTANCE.fetchConfigData(BssCode.GAME_LOADING_NATIVE_AD, new a(this));
    }
}
