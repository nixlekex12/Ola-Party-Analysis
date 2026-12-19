package com.yy.hiyo.wallet.prop.service;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.logger.m;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftDynamicExpandInfo;
import com.yy.hiyo.wallet.prop.common.pannel.GiftPanelData;
import com.yy.hiyo.wallet.prop.common.pannel.bean.c;
import com.yy.mobile.framework.revenuesdk.gift.callbackresult.i;
import com.yy.mobile.framework.revenuesdk.gift.o;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class a implements o<i> {

    @NotNull
    private static final C2540a f = null;
    private final int a;
    private final int b;

    @NotNull
    private final GiftPanelData c;

    @Nullable
    private i d;

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.prop.service.a$a, reason: collision with other inner class name */
    private static final class C2540a {
        private C2540a() {
        }

        public /* synthetic */ C2540a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new C2540a(null);
    }

    public a(int r2, int r3, @NotNull GiftPanelData r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    private final void f() {
        i r0 = this.d;
        if (r0 == null) goto L5;
        List<i.a> r1 = r0.a();
    L6:
        boolean r2 = true;
        if (r1 != null) goto L9;
    L12:
        boolean r3 = true;
    L13:
        if (r3 == true) goto L35;
        Map<Integer, List<c>> r4 = this.c.getMCacheAllGiftByPropIdMap();
        if (r4 != null) goto L17;
    L20:
        if (r2 == true) goto L43;
        i r5 = this.d;
        if (r5 == null) goto L41;
        List<i.a> r6 = r5.a();
        if (r6 == null) goto L42;
        Iterator<T> r7 = r6.iterator();
    L28:
        if (r7.hasNext() == false) goto L44;
        i.a r8 = (i.a) r7.next();
        List<c> r9 = this.c.getMCacheAllGiftByPropIdMap().get(Integer.valueOf(r8.a()));
        if (r9 == null) goto L28;
        Iterator<T> r10 = r9.iterator();
    L33:
        if (r10.hasNext() == false) goto L28;
        ((c) r10.next()).e().setCornerExpiryTime(r8.b().a());
        m.l("PropListDynamicAndBaseMergeManager", "updateDynamicResource channelId " + this.a + " propsId " + r8.a() + ' ' + r8.b().a(), new Object[0]);
        goto L33
    L44:
        return;
    L42:
        return;
    L41:
        return;
    L43:
        return;
    L17:
        if (r4.isEmpty() == true) goto L20;
        r2 = false;
        goto L20
    L35:
        return;
    L9:
        if (r1.isEmpty() == true) goto L12;
        r3 = false;
        goto L13
    L5:
        r1 = null;
        goto L6
    }

    public final int a() {
        return this.a;
    }

    public final int b() {
        return this.b;
    }

    public final void c() {
        f();
    }

    public void d(@Nullable i r4) {
        StringBuilder r0 = new StringBuilder();
        r0.append("onSuccess result ");
        if (r4 == null) goto L7;
        List<i.a> r1 = r4.a();
        if (r1 == null) goto L7;
        Integer r2 = Integer.valueOf(r1.size());
    L8:
        r0.append(r2);
        m.l("PropListDynamicAndBaseMergeManager", r0.toString(), new Object[0]);
        this.d = r4;
        f();
        return;
    L7:
        r2 = null;
        goto L8
    }

    public final void e() {
        i r0 = this.d;
        if (r0 == null) goto L18;
        List<i.a> r1 = r0.a();
        if (r1 == null) goto L28;
        Iterator<T> r2 = r1.iterator();
    L8:
        if (r2.hasNext() == false) goto L29;
        i.a r3 = (i.a) r2.next();
        List<c> r4 = this.c.getMCacheAllGiftByPropIdMap().get(Integer.valueOf(r3.a()));
        if (r4 == null) goto L8;
        Iterator<T> r5 = r4.iterator();
    L13:
        if (r5.hasNext() == false) goto L8;
        GiftDynamicExpandInfo r6 = ((c) r5.next()).e();
        if (r6 == null) goto L13;
        r6.setCornerExpiryTime(-1);
        goto L13
    L29:
        return;
    L28:
        return;
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.o
    public void onFail(int r3, @Nullable String r4) {
        m.d("PropListDynamicAndBaseMergeManager", "onFail code " + r3 + " failReason " + r4, new Object[0]);
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.o
    public /* bridge */ /* synthetic */ void onSuccess(i r1) {
        d(r1);
    }
}
