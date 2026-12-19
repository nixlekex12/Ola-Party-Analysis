package com.yy.hiyo.wallet.prop;

import com.yy.base.logger.m;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftExpandInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class i {

    @NotNull
    private final ConcurrentHashMap<g, List<h>> a;

    @NotNull
    private final ConcurrentHashMap<g, GiftExpandInfo> b;

    @NotNull
    private final ConcurrentHashMap<h, GiftItemInfo> c;

    public i() {
        this.a = new ConcurrentHashMap();
        this.b = new ConcurrentHashMap();
        this.c = new ConcurrentHashMap();
    }

    private final void a(int r4) {
        if (r4 <= 0) goto L5;
        return;
    L5:
        if (com.yy.base.g.f == true) goto L7;
    L11:
        m.d("PropListCache", "currencyType value error:" + r4, new Object[0]);
        return;
    L7:
        if (com.yy.base.utils.g.e() == false) goto L11;
        throw new IllegalArgumentException("currencyType value error:" + r4);
    }

    @NotNull
    public final GiftExpandInfo b(int r2, int r3) {
        a(r3);
        g r0 = new g(r2, r3);
        GiftExpandInfo r4 = this.b.get(r0);
        if (r4 == null) goto L5;
        return r4;
    L5:
        return new GiftExpandInfo.a().a();
    }

    @Nullable
    public final GiftItemInfo c(int r7, int r8, int r9) {
        Iterator<Map.Entry<h, GiftItemInfo>> r0 = this.c.entrySet().iterator();
        GiftItemInfo r2 = null;
    L4:
        if (r0.hasNext() == false) goto L14;
        Map.Entry<h, GiftItemInfo> r3 = r0.next();
        h r4 = r3.getKey();
        GiftItemInfo r5 = r3.getValue();
        if (r4.b() != r7) goto L11;
        if (r4.a() != r8) goto L11;
        return r5;
    L11:
        if (r4.a() != r8) goto L4;
        if (r2 != null) goto L4;
        r2 = r5;
        goto L4
    L14:
        m.d("PropListCache", "getGift can not found " + r9 + ": currencyType, " + r7 + ": channel, propId: " + r8, new Object[0]);
        if (r2 == null) goto L17;
        return r2;
    L17:
        m.d("PropListCache", "getGift can not found with only propId, " + r7 + ": channel, propId: " + r8, new Object[0]);
        return null;
    }

    @NotNull
    public final List<GiftItemInfo> d(int r8, int r9) {
        a(r9);
        List<h> r10 = this.a.get(new g(r8, r9));
        if (r10 != null) goto L5;
    L7:
        boolean r2 = false;
    L9:
        if (r2 == false) goto L18;
        ArrayList r3 = new ArrayList();
        Iterator<T> r11 = r10.iterator();
    L12:
        if (r11.hasNext() == false) goto L17;
        h r4 = (h) r11.next();
        GiftItemInfo r5 = this.c.get(r4);
        if (r5 != null) goto L15;
        m.d("PropListCache", "getGiftList gift info is null, channel: %d, id: %d", new Object[]{Integer.valueOf(r8), r4});
        goto L12
    L15:
        Intrinsics.checkNotNullExpressionValue(r5, "it");
        r3.add(r5);
        goto L12
    L17:
        return r3;
    L18:
        m.d("PropListCache", "getGiftList channel is not found: %d", new Object[]{Integer.valueOf(r8)});
        return new ArrayList();
    L5:
        if ((!r10.isEmpty()) != true) goto L7;
        r2 = true;
        goto L9
    }

    public final void e(int r4, int r5, @NotNull GiftExpandInfo r6) {
        Intrinsics.checkNotNullParameter(r6, "expand");
        a(r5);
        m.l("PropListCache", "updateExpand currencyType: %d, channel: %d", new Object[]{Integer.valueOf(r5), Integer.valueOf(r4)});
        this.b.put(new g(r4, r5), r6);
    }

    public final void f(int r11, int r12, @NotNull List<? extends GiftItemInfo> r13, @NotNull GiftExpandInfo r14) {
        Intrinsics.checkNotNullParameter(r13, "list");
        Intrinsics.checkNotNullParameter(r14, "expand");
        a(r12);
        m.l("PropListCache", "updateGiftList currencyType: %d, channel: %d, size: %d", new Object[]{Integer.valueOf(r12), Integer.valueOf(r11), Integer.valueOf(r13.size())});
        if (r13.isEmpty() == false) goto L5;
        return;
    L5:
        ArrayList r0 = new ArrayList();
        Iterator<T> r15 = r13.iterator();
    L7:
        if (r15.hasNext() == false) goto L9;
        GiftItemInfo r1 = (GiftItemInfo) r15.next();
        h r9 = new h(r1.getPropsId(), r11, r12, r1.getCacheKey(), r1.isVisible());
        this.c.put(r9, r1);
        r0.add(r9);
        goto L7
    L9:
        g r16 = new g(r11, r12);
        if ((!r0.isEmpty()) == false) goto L12;
        this.a.put(r16, r0);
    L12:
        this.b.put(r16, r14);
    }
}
