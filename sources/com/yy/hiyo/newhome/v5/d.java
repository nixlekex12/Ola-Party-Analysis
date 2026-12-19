package com.yy.hiyo.newhome.v5;

import com.yy.appbase.service.x;
import com.yy.hiyo.newchannellist.TabType;
import com.yy.hiyo.newchannellist.f0;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface d extends x<HomeData> {

    @SourceDebugExtension
    public static final class a {
        @Nullable
        public static IHomeTabModule a(@NotNull d r2, @NotNull HomeNaviType r3) {
            Intrinsics.checkNotNullParameter(r3, "type");
            Iterator<T> r4 = r2.M().getNaviModules().iterator();
        L4:
            if (r4.hasNext() == false) goto L11;
            Object r0 = r4.next();
            if (((IHomeTabModule) r0).getTabStatus().getNaviType() != r3) goto L8;
            boolean r1 = true;
        L9:
            if (r1 == false) goto L4;
        L13:
            return (IHomeTabModule) r0;
        L8:
            r1 = false;
            goto L9
        L11:
            r0 = null;
            goto L13
        }

        public static /* synthetic */ void b(d r1, TabType r2, f0 r3, int r4, Object r5) {
            if (r5 != null) goto L12;
            if ((r4 & 1) == 0) goto L7;
            r2 = null;
        L7:
            if ((r4 & 2) == 0) goto L9;
            r3 = null;
        L9:
            r1.m5(r2, r3);
            return;
        L12:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toChannel");
        }

        public static /* synthetic */ void c(d r0, Object r1, int r2, Object r3) {
            if (r3 != null) goto L9;
            if ((r2 & 1) == 0) goto L6;
            r1 = null;
        L6:
            r0.V4(r1);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toChat");
        }

        public static /* synthetic */ void d(d r0, Object r1, int r2, Object r3) {
            if (r3 != null) goto L9;
            if ((r2 & 1) == 0) goto L6;
            r1 = null;
        L6:
            r0.mJ(r1);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toDiscover");
        }

        public static /* synthetic */ void e(d r0, Object r1, int r2, Object r3) {
            if (r3 != null) goto L9;
            if ((r2 & 1) == 0) goto L6;
            r1 = null;
        L6:
            r0.ZK(r1);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toGame");
        }

        public static /* synthetic */ void f(d r0, com.yy.hiyo.newhome.v5.module.me.a r1, int r2, Object r3) {
            if (r3 != null) goto L9;
            if ((r2 & 1) == 0) goto L6;
            r1 = null;
        L6:
            r0.NG(r1);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toMe");
        }
    }

    void NG(@Nullable com.yy.hiyo.newhome.v5.module.me.a r1);

    void V4(@Nullable Object r1);

    void WN();

    void ZK(@Nullable Object r1);

    @Nullable
    IHomeTabModule ao(@NotNull HomeNaviType r1);

    void kI(@NotNull String r1, int r2, @NotNull String r3);

    void m5(@Nullable TabType r1, @Nullable f0 r2);

    void mJ(@Nullable Object r1);

    @NotNull
    com.yy.framework.core.ui.dialog.frame.h sq();
}
