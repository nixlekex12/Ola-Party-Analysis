package com.duowan.hiyo.dress.innner.business.send;

import com.duowan.hiyo.dress.innner.business.mall.IMallLayoutBehavior;
import com.duowan.hiyo.dress.innner.business.page.bean.DressPageData;
import com.duowan.hiyo.dress.innner.business.shopcart.data.CartItem;
import com.duowan.hiyo.dress.innner.service.MallBaseItem;
import com.duowan.hiyo.dress.innner.service.MallItem;
import com.duowan.hiyo.dress.innner.service.SubMallTab;
import com.duowan.hiyo.dress.innner.service.TopMallTab;
import com.duowan.hiyo.dress.innner.service.WardrobeTab;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressSendBehavior {
    private final long a;

    @NotNull
    private final List<MallBaseItem> b;

    @NotNull
    private final j c;

    @NotNull
    private final j d;

    @NotNull
    private final j e;

    public DressSendBehavior(long r1) {
        this.a = r1;
        this.b = new ArrayList();
        this.c = k.b(new DressSendBehavior$_pageData$2(this));
        this.d = k.b(new DressSendBehavior$mallUiStateData$2(this));
        this.e = k.b(new DressSendBehavior$mMallLayoutBehavior$2(this));
    }

    public static final /* synthetic */ List a(DressSendBehavior r0, List r1) {
        return r0.g(r1);
    }

    public static final /* synthetic */ List b(DressSendBehavior r0) {
        return r0.b;
    }

    public static final /* synthetic */ DressSendBehavior$mallUiStateData$2.a c(DressSendBehavior r0) {
        return r0.j();
    }

    public static final /* synthetic */ long d(DressSendBehavior r2) {
        return r2.a;
    }

    public static final /* synthetic */ boolean e(DressSendBehavior r0, MallBaseItem r1) {
        return r0.m(r1);
    }

    public static final /* synthetic */ boolean f(DressSendBehavior r0, TopMallTab r1) {
        return r0.n(r1);
    }

    private final List<CartItem> g(List<com.duowan.hiyo.dress.innner.service.c> r11) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r12 = r11.iterator();
    L4:
        if (r12.hasNext() == false) goto L8;
        com.duowan.hiyo.dress.innner.service.c r1 = (com.duowan.hiyo.dress.innner.service.c) r12.next();
        MallItem r2 = k().getMallData().getMallItems().get(r1);
        if (r2 == null) goto L4;
        r0.add(r2);
        goto L4
    L8:
        ArrayList r13 = new ArrayList(r.w(r0, 10));
        Iterator r3 = r0.iterator();
    L10:
        if (r3.hasNext() == false) goto L12;
        MallItem r6 = (MallItem) r3.next();
        Long r4 = (Long) r.k0(r6.getLabels(), 0);
        CartItem r5 = new CartItem(r6.getKey(), r4, null, r6, k().getItemUiState(r6.getKey()), 4, null);
        r5.getSelected().setSelected(true);
        r13.add(r5);
        goto L10
    L12:
        return r13;
    }

    private final DressSendBehavior$mMallLayoutBehavior$2.a h() {
        return (DressSendBehavior$mMallLayoutBehavior$2.a) this.e.getValue();
    }

    private final DressSendBehavior$mallUiStateData$2.a j() {
        return (DressSendBehavior$mallUiStateData$2.a) this.d.getValue();
    }

    private final DressPageData l() {
        return (DressPageData) this.c.getValue();
    }

    private final boolean m(MallBaseItem r5) {
        if (r5.isBuyed() == true) goto L5;
    L14:
        return false;
    L5:
        if ((r5 instanceof MallItem) == false) goto L7;
        MallItem r6 = (MallItem) r5;
    L8:
        if (r6 == null) goto L10;
        long r0 = r6.getValidSeconds();
    L12:
        if (r0 != 0) goto L14;
        return true;
    L10:
        r0 = -1;
        goto L12
    L7:
        r6 = null;
        goto L8
    }

    private final boolean n(TopMallTab r4) {
        if ((r4 instanceof WardrobeTab) == false) goto L5;
        return false;
    L5:
        Iterator<SubMallTab> r5 = r4.getSubTabs().iterator();
    L7:
        if (r5.hasNext() == false) goto L19;
        Iterator<MallBaseItem> r0 = r5.next().getItems().iterator();
    L10:
        if (r0.hasNext() == false) goto L7;
        if (m(r0.next()) == true) goto L10;
        return true;
    L19:
        return false;
    }

    @NotNull
    public final IMallLayoutBehavior i() {
        return h();
    }

    @NotNull
    public final DressPageData k() {
        return l();
    }

    public final void o(@NotNull List<com.duowan.hiyo.dress.innner.service.c> r10) {
        Intrinsics.checkNotNullParameter(r10, "commodities");
        if ((!r10.isEmpty()) == true) goto L5;
        return;
    L5:
        if ((!this.b.isEmpty()) == false) goto L31;
        Iterator<T> r11 = r10.iterator();
    L8:
        if (r11.hasNext() == false) goto L32;
        com.duowan.hiyo.dress.innner.service.c r0 = (com.duowan.hiyo.dress.innner.service.c) r11.next();
        MallBaseItem r1 = null;
        Iterator<MallBaseItem> r2 = this.b.iterator();
    L11:
        if (r2.hasNext() == false) goto L17;
        MallBaseItem r3 = r2.next();
        if (r3.getKey().a() != r0.a()) goto L11;
        if (r3.getKey().b() != r0.b()) goto L11;
        r1 = r3;
    L17:
        if (r1 == null) goto L8;
        this.b.remove(r1);
        h().a().c(r1).getSelect().setSelected(false);
        goto L8
    L32:
        return;
    }
}
