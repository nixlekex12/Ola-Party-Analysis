package com.yy.hiyo.wallet.prop.common.pannel.giftpackage;

import com.yy.base.logger.m;
import com.yy.base.utils.r;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.PackageGiftInfo;
import com.yy.hiyo.wallet.base.revenue.gift.e;
import com.yy.hiyo.wallet.prop.common.pannel.y;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.active.api.activity.PropOneLimit;
import net.ihago.money.api.pay.FreeGiftConversionNotify;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class a implements e {

    @NotNull
    public static final C2509a g = null;

    @NotNull
    private final b a;

    @NotNull
    private final Map<Integer, PackageGiftInfo> b;

    @NotNull
    private final CopyOnWriteArrayList<e.a> c;
    private boolean d;
    private int e;
    private long f;

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.prop.common.pannel.giftpackage.a$a, reason: collision with other inner class name */
    public static final class C2509a {
        private C2509a() {
        }

        public /* synthetic */ C2509a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        g = new C2509a(null);
    }

    public a(@NotNull b r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        this.a = r3;
        this.b = new LinkedHashMap();
        this.c = new CopyOnWriteArrayList();
        this.e = -1;
        this.f = -1;
    }

    private final void g() {
        Iterator<Map.Entry<Integer, PackageGiftInfo>> r0 = this.b.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().getValue().setCount(0);
        goto L4
    }

    private final PackageGiftInfo i(GiftItemInfo r4) {
        if (this.b.containsKey(Integer.valueOf(r4.getPropsId())) == true) goto L5;
        PackageGiftInfo r0 = new PackageGiftInfo(r4.getPropsId());
        r0.setGiftItemInfo(r4);
        this.b.put(Integer.valueOf(r4.getPropsId()), r0);
    L5:
        return this.b.get(Integer.valueOf(r4.getPropsId()));
    }

    private final void j() {
        Iterator<e.a> r0 = this.c.iterator();
        Intrinsics.checkNotNullExpressionValue(r0, "listeners.iterator()");
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().be();
        goto L4
    }

    private final void k() {
        this.d = true;
        Iterator<e.a> r0 = this.c.iterator();
        Intrinsics.checkNotNullExpressionValue(r0, "listeners.iterator()");
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().Qd();
        goto L4
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.e
    public long a() {
        return this.f;
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.e
    public void b(@NotNull e.a r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        if (this.c.contains(r2) == false) goto L6;
        this.c.remove(r2);
        return;
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.e
    public void c(@NotNull e.a r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        if (this.c.contains(r2) == false) goto L5;
        return;
    L5:
        if (this.d == false) goto L7;
        r2.Qd();
    L7:
        this.c.add(r2);
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.e
    @Nullable
    public PackageGiftInfo d(int r2) {
        return this.b.get(Integer.valueOf(r2));
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.e
    @Nullable
    public PackageGiftInfo e(int r5) {
        if (this.b.containsKey(Integer.valueOf(r5)) == true) goto L5;
        List<GiftItemInfo> r0 = this.a.p();
        if (r0 == null) goto L5;
        Iterator<T> r1 = r0.iterator();
    L10:
        if (r1.hasNext() == false) goto L18;
        Object r2 = r1.next();
        GiftItemInfo r3 = (GiftItemInfo) r2;
        boolean r4 = false;
        if (r3 == null) goto L16;
        if (r3.getPropsId() != r5) goto L16;
        r4 = true;
    L16:
        if (r4 == false) goto L10;
    L19:
        GiftItemInfo r6 = (GiftItemInfo) r2;
        if (r6 == null) goto L5;
        PackageGiftInfo r7 = new PackageGiftInfo(r5);
        r7.setGiftItemInfo(r6);
        Integer r8 = Integer.valueOf(r5);
        this.b.put(r8, r7);
        goto L5
    L18:
        r2 = null;
    L5:
        return this.b.get(Integer.valueOf(r5));
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.e
    public int f() {
        return this.e;
    }

    public void h(@NotNull List<? extends GiftItemInfo> r9) {
        Intrinsics.checkNotNullParameter(r9, "packList");
        boolean r0 = false;
        this.e = 0;
        boolean r1 = r.f(r9);
        g();
        if (r1 == true) goto L24;
        Iterator<? extends GiftItemInfo> r10 = r9.iterator();
        boolean r2 = false;
    L6:
        if (r10.hasNext() == false) goto L22;
        GiftItemInfo r3 = r10.next();
        if (r3 == null) goto L6;
        if (d(r3.getPropsId()) == null) goto L12;
        boolean r4 = true;
    L13:
        PackageGiftInfo r5 = i(r3);
        if (r5 == null) goto L17;
        r5.setGiftItemInfo(r3);
        r5.setCount(r3.getCount());
        r5.setExpireCount(r3.getExpireCount());
        r5.setExpireDate(r3.getExpireDate());
    L17:
        if (r3.getCount() <= 0) goto L19;
        this.e++;
    L19:
        if (r5 == null) goto L6;
        if (r4 == true) goto L6;
        r2 = true;
        goto L6
    L12:
        r4 = false;
        goto L13
    L22:
        r0 = r2;
    L24:
        if (this.d == true) goto L26;
        k();
    L26:
        if (r0 == false) goto L38;
        j();
        return;
    }

    public final void l(@NotNull FreeGiftConversionNotify r7, @Nullable y r8, @Nullable List<GiftItemInfo> r9) {
        Intrinsics.checkNotNullParameter(r7, "notify");
        if (r9 != null) goto L5;
        m.d("GiftPackageManager", "notifyReceivedGift return gift list is null", new Object[0]);
    L5:
        Intrinsics.e(r9);
        Iterator<GiftItemInfo> r10 = r9.iterator();
    L7:
        if (r10.hasNext() == false) goto L29;
        GiftItemInfo r0 = r10.next();
        if (r0 == null) goto L7;
        long r1 = r0.getPropsId();
        Long r3 = r7.prop_id;
        if (r3 == null) goto L7;
        if (r1 != r3.longValue()) goto L7;
        Integer r2 = r7.conversion_count;
        Intrinsics.checkNotNullExpressionValue(r2, "notify.conversion_count");
        if (r2.intValue() > 0) goto L17;
        Boolean r4 = r7.reach_limit;
        Intrinsics.checkNotNullExpressionValue(r4, "notify.reach_limit");
        if (r4.booleanValue() == false) goto L7;
        if (r8 == null) goto L24;
        PropOneLimit r5 = r8.l(r0.getPropsId());
    L25:
        if (r5 == null) goto L7;
        PackageGiftInfo r6 = i(r0);
        if (r6 == null) goto L7;
        r6.setCount((int) r5.max_cnt_limit.longValue());
        goto L7
    L24:
        r5 = null;
        goto L25
    L17:
        PackageGiftInfo r11 = i(r0);
        if (r11 == null) goto L7;
        int r12 = r11.getCount();
        Integer r13 = r7.conversion_count;
        Intrinsics.checkNotNullExpressionValue(r13, "notify.conversion_count");
        r11.setCount(r12 + r13.intValue());
        goto L7
    }

    public final void m(@Nullable GiftItemInfo r2, int r3) {
        if (r2 == null) goto L14;
        if (r3 <= 0) goto L15;
        PackageGiftInfo r4 = d(r2.getPropsId());
        if (r4 == null) goto L7;
        GiftItemInfo r0 = r4.getGiftItemInfo();
    L8:
        if (r0 != null) goto L10;
        return;
    L10:
        if (r3 > r4.getCount()) goto L12;
        r4.setCount(r4.getCount() - r3);
        return;
    L12:
        r4.setCount(0);
        return;
    L7:
        r0 = null;
        goto L8
    L15:
        return;
    }

    public void n() {
        m.d("GiftPackageManager", "onDestroy", new Object[0]);
        this.d = false;
        this.b.clear();
        this.c.clear();
        this.f = -1;
        this.e = -1;
    }
}
