package com.duowan.hiyo.virtualmall.resource;

import com.yy.appbase.service.x;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.n;
import net.ihago.money.api.globalmetadata.CommodityTab;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public interface b extends x<VirtualMallResourceData> {

    public static final class a {
        public static /* synthetic */ void a(b r0, Collection r1, boolean r2, Function1 r3, int r4, Object r5) {
            if (r5 != null) goto L9;
            if ((r4 & 2) == 0) goto L6;
            r2 = false;
        L6:
            r0.zM(r1, r2, r3);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getCommodityTab");
        }

        public static /* synthetic */ List b(b r0, List r1, boolean r2, int r3, Object r4) {
            if (r4 != null) goto L9;
            if ((r3 & 2) == 0) goto L7;
            r2 = false;
        L7:
            return r0.Ey(r1, r2);
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getResource");
        }

        public static /* synthetic */ void c(b r0, List r1, boolean r2, Function1 r3, n r4, int r5, Object r6) {
            if (r6 != null) goto L9;
            if ((r5 & 2) == 0) goto L6;
            r2 = false;
        L6:
            r0.GM(r1, r2, r3, r4);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getResource");
        }
    }

    @NotNull
    List<CommodityItem> Ey(@NotNull List<? extends com.duowan.hiyo.virtualmall.resource.a> r1, boolean r2);

    void GM(@NotNull List<? extends com.duowan.hiyo.virtualmall.resource.a> r1, boolean r2, @Nullable Function1<? super List<CommodityItem>, Unit> r3, @Nullable n<? super Long, ? super String, ? super List<CommodityItem>, Unit> r4);

    @NotNull
    CommodityLabel MA(long r1);

    @NotNull
    List<CommodityItem> Uv(@NotNull List<? extends com.duowan.hiyo.virtualmall.resource.a> r1);

    void preload();

    void zM(@NotNull Collection<Long> r1, boolean r2, @Nullable Function1<? super Collection<CommodityTab>, Unit> r3);
}
