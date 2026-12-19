package com.duowan.hiyo.dress.innner.business.collect;

import com.duowan.hiyo.dress.innner.business.collect.bean.DressCollectionData;
import com.duowan.hiyo.dress.innner.business.shopcart.data.CartItem;
import com.duowan.hiyo.dress.innner.service.MallBaseItem;
import com.duowan.hiyo.dress.innner.service.MallItem;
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
public final class DressCollectWishDialogBehavior {

    @NotNull
    private final List<MallBaseItem> a;

    @NotNull
    private final j b;

    @NotNull
    private final j c;

    @NotNull
    private final j d;

    public DressCollectWishDialogBehavior(long r1) {
        this.a = new ArrayList();
        this.b = k.b(new DressCollectWishDialogBehavior$_pageData$2(this));
        this.c = k.b(new DressCollectWishDialogBehavior$mallUiStateData$2(this));
        this.d = k.b(new DressCollectWishDialogBehavior$mMallLayoutBehavior$2(this));
    }

    public static final /* synthetic */ List a(DressCollectWishDialogBehavior r0, List r1) {
        return r0.d(r1);
    }

    public static final /* synthetic */ List b(DressCollectWishDialogBehavior r0) {
        return r0.a;
    }

    public static final /* synthetic */ DressCollectWishDialogBehavior$mallUiStateData$2.a c(DressCollectWishDialogBehavior r0) {
        return r0.g();
    }

    private final List<CartItem> d(List<com.duowan.hiyo.dress.innner.service.c> r17) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r1 = r17.iterator();
    L4:
        if (r1.hasNext() == false) goto L33;
        com.duowan.hiyo.dress.innner.service.c r2 = (com.duowan.hiyo.dress.innner.service.c) r1.next();
        Iterator<T> r3 = h().getMallData().iterator();
    L6:
        Object r5 = null;
        if (r3.hasNext() == false) goto L14;
        Object r4 = r3.next();
        if (((com.duowan.hiyo.dress.innner.business.collect.bean.a) r4).a() != r2.a()) goto L11;
        boolean r8 = true;
    L12:
        if (r8 == false) goto L6;
    L15:
        com.duowan.hiyo.dress.innner.business.collect.bean.a r6 = (com.duowan.hiyo.dress.innner.business.collect.bean.a) r4;
        if (r6 == null) goto L4;
        List<MallItem> r7 = r6.b();
        if (r7 == null) goto L4;
        Iterator<T> r9 = r7.iterator();
    L21:
        if (r9.hasNext() == false) goto L30;
        Object r10 = r9.next();
        MallItem r11 = (MallItem) r10;
        if (r11.getKey().b() == r2.b()) goto L25;
    L27:
        boolean r12 = false;
    L28:
        if (r12 == false) goto L21;
        r5 = r10;
        goto L30
    L25:
        if (r11.getKey().a() != r2.a()) goto L27;
        r12 = true;
    L30:
        MallItem r13 = (MallItem) r5;
        if (r13 == null) goto L4;
        CartItem r14 = new CartItem(r13.getKey(), (Long) r.k0(r13.getLabels(), 0), null, r13, h().getItemUiState(r13.getKey()), 4, null);
        r14.getSelected().setSelected(true);
        r0.add(r14);
        goto L4
    L11:
        r8 = false;
        goto L12
    L14:
        r4 = null;
        goto L15
    L33:
        return r0;
    }

    private final DressCollectWishDialogBehavior$mMallLayoutBehavior$2.a e() {
        return (DressCollectWishDialogBehavior$mMallLayoutBehavior$2.a) this.d.getValue();
    }

    private final DressCollectWishDialogBehavior$mallUiStateData$2.a g() {
        return (DressCollectWishDialogBehavior$mallUiStateData$2.a) this.c.getValue();
    }

    private final DressCollectionData i() {
        return (DressCollectionData) this.b.getValue();
    }

    @NotNull
    public final com.duowan.hiyo.dress.innner.business.mall.a f() {
        return e();
    }

    @NotNull
    public final DressCollectionData h() {
        return i();
    }

    public final void j(@NotNull List<com.duowan.hiyo.dress.innner.service.c> r10) {
        Intrinsics.checkNotNullParameter(r10, "commodities");
        if ((!r10.isEmpty()) == true) goto L5;
        return;
    L5:
        if ((!this.a.isEmpty()) == false) goto L31;
        Iterator<T> r11 = r10.iterator();
    L8:
        if (r11.hasNext() == false) goto L32;
        com.duowan.hiyo.dress.innner.service.c r0 = (com.duowan.hiyo.dress.innner.service.c) r11.next();
        MallBaseItem r1 = null;
        Iterator<MallBaseItem> r2 = this.a.iterator();
    L11:
        if (r2.hasNext() == false) goto L17;
        MallBaseItem r3 = r2.next();
        if (r3.getKey().a() != r0.a()) goto L11;
        if (r3.getKey().b() != r0.b()) goto L11;
        r1 = r3;
    L17:
        if (r1 == null) goto L8;
        this.a.remove(r1);
        e().a().c(r1).getSelect().setSelected(false);
        goto L8
    L32:
        return;
    }
}
