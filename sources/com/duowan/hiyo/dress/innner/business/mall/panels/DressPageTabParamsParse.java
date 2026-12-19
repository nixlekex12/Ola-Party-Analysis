package com.duowan.hiyo.dress.innner.business.mall.panels;

import android.text.TextUtils;
import com.duowan.hiyo.dress.base.bean.DressUpItem;
import com.duowan.hiyo.dress.innner.business.mall.IMallLayoutBehavior;
import com.duowan.hiyo.dress.innner.service.CollectTab;
import com.duowan.hiyo.dress.innner.service.MallBaseItem;
import com.duowan.hiyo.dress.innner.service.SelectState;
import com.duowan.hiyo.dress.innner.service.SubMallTab;
import com.duowan.hiyo.dress.innner.service.TopMallTab;
import com.duowan.hiyo.dress.innner.service.WardrobeTab;
import com.yy.appbase.service.ServiceManagerProxy;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressPageTabParamsParse {
    public DressPageTabParamsParse() {
    }

    private final boolean b(com.duowan.hiyo.dress.base.bean.g r12, List<? extends TopMallTab> r13, IMallLayoutBehavior r14) {
        Iterator<? extends TopMallTab> r0 = r13.iterator();
    L3:
        TopMallTab r2 = null;
        if (r0.hasNext() == false) goto L31;
        r2 = r0.next();
        if (r12.m() == false) goto L10;
        if ((r2 instanceof WardrobeTab) == false) goto L3;
    L10:
        if (r12.m() == true) goto L14;
        if ((r2 instanceof WardrobeTab) == true) goto L3;
    L14:
        Iterator<SubMallTab> r1 = r2.getSubTabs().iterator();
    L16:
        if (r1.hasNext() == false) goto L3;
        SubMallTab r3 = r1.next();
        if (r12.l() != r3.isAll()) goto L16;
        Iterator<MallBaseItem> r4 = r3.getItems().iterator();
    L22:
        if (r4.hasNext() == false) goto L16;
        MallBaseItem r5 = r4.next();
        if (r5.getKey().a() != r12.b()) goto L22;
        if (r5.getKey().b() != r12.d()) goto L22;
        com.duowan.hiyo.dress.base.bean.g r15 = r14.v1();
        if (r15 == null) goto L32;
        r15.o(r5);
    L32:
        if (r2 == null) goto L44;
        if (r3 == null) goto L66;
        if (r5 == null) goto L67;
        Iterator<T> r16 = r13.iterator();
    L37:
        if (r16.hasNext() == false) goto L42;
        TopMallTab r17 = (TopMallTab) r16.next();
        r14.a().a(r17).getSelect().setSelected(Intrinsics.c(r17, r2));
        Iterator<T> r18 = r17.getSubTabs().iterator();
    L40:
        if (r18.hasNext() == false) goto L37;
        SubMallTab r6 = (SubMallTab) r18.next();
        r14.a().b(r6).getSelect().setSelected(Intrinsics.c(r6, r3));
        goto L40
    L42:
        return true;
    L67:
        return false;
    L66:
        return false;
    L44:
        return false;
    L31:
        r3 = null;
        r5 = null;
        goto L32
    }

    private final boolean c(List<? extends TopMallTab> r17, IMallLayoutBehavior r18, final List<DressUpItem> r19, int r20) {
        Iterator<T> r2 = r19.iterator();
    L3:
        TopMallTab r5 = null;
        if (r2.hasNext() == false) goto L11;
        Object r3 = r2.next();
        if (((DressUpItem) r3).getCategory() != r20) goto L8;
        boolean r6 = true;
    L9:
        if (r6 == false) goto L3;
    L12:
        DressUpItem r4 = (DressUpItem) r3;
        if (r4 == null) goto L37;
        Iterator<? extends TopMallTab> r7 = r17.iterator();
    L16:
        if (r7.hasNext() == false) goto L37;
        TopMallTab r8 = r7.next();
        if ((r8 instanceof WardrobeTab) == true) goto L16;
        if ((r8 instanceof CollectTab) == true) goto L16;
        Iterator<SubMallTab> r9 = r8.getSubTabs().iterator();
    L24:
        if (r9.hasNext() == false) goto L16;
        SubMallTab r10 = r9.next();
        Iterator<MallBaseItem> r11 = r10.getItems().iterator();
    L27:
        if (r11.hasNext() == false) goto L24;
        MallBaseItem r12 = r11.next();
        if (r12.getKey().a() != r20) goto L27;
        if (r12.getKey().b() != r4.getId()) goto L27;
        com.duowan.hiyo.dress.base.bean.g r1 = r18.v1();
        if (r1 == null) goto L36;
        r1.o(r12);
    L36:
        r5 = r8;
    L38:
        if (r5 == null) goto L48;
        if (r10 == null) goto L48;
        if (r12 == null) goto L48;
        Iterator<T> r13 = r17.iterator();
    L43:
        if (r13.hasNext() == false) goto L48;
        TopMallTab r14 = (TopMallTab) r13.next();
        r18.a().a(r14).getSelect().setSelected(Intrinsics.c(r14, r5));
        Iterator<T> r15 = r14.getSubTabs().iterator();
    L46:
        if (r15.hasNext() == false) goto L43;
        SubMallTab r16 = (SubMallTab) r15.next();
        r18.a().b(r16).getSelect().setSelected(Intrinsics.c(r16, r10));
    L48:
        ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).Bp(r19, new DressPageTabParamsParse$parseSuitList$4(r19));
        return true;
    L37:
        r10 = null;
        r12 = null;
        goto L38
    L8:
        r6 = false;
        goto L9
    L11:
        r3 = null;
        goto L12
    }

    private final void d(com.duowan.hiyo.dress.base.bean.g r10, List<? extends TopMallTab> r11, IMallLayoutBehavior r12) {
        Iterator<T> r13 = r11.iterator();
    L4:
        if (r13.hasNext() == false) goto L27;
        TopMallTab r0 = (TopMallTab) r13.next();
        if (r10.m() == false) goto L9;
        boolean r1 = r0 instanceof WardrobeTab;
    L14:
        r12.a().a(r0).getSelect().setSelected(r1);
        Iterator<T> r2 = r0.getSubTabs().iterator();
    L16:
        if (r2.hasNext() == false) goto L4;
        SubMallTab r3 = (SubMallTab) r2.next();
        if (r10.l() == false) goto L21;
        SelectState r4 = r12.a().b(r3).getSelect();
        boolean r5 = r3.isAll();
    L20:
        r4.setSelected(r5);
        goto L16
    L21:
        r4 = r12.a().b(r3).getSelect();
        if (r10.b() == r3.getKey().a()) goto L24;
    L26:
        r5 = false;
        goto L20
    L24:
        if (r10.g() != r3.getKey().b()) goto L26;
        r5 = true;
        goto L20
    L9:
        if (r10.b() == r0.getKey().a()) goto L11;
    L13:
        r1 = false;
        goto L14
    L11:
        if (r10.k() != r0.getKey().b()) goto L13;
        r1 = true;
        goto L14
    }

    public final void a(@NotNull com.duowan.hiyo.dress.base.bean.g r5, int r6, @NotNull List<? extends TopMallTab> r7, @NotNull IMallLayoutBehavior r8) {
        Intrinsics.checkNotNullParameter(r5, "params");
        Intrinsics.checkNotNullParameter(r7, "tabs");
        Intrinsics.checkNotNullParameter(r8, "behavior");
        boolean r0 = true;
        r5.p(true);
        if (TextUtils.isEmpty(r5.i()) == true) goto L15;
        List<DressUpItem> r1 = r5.j();
        if (r1 != null) goto L7;
    L10:
        if (r0 == true) goto L15;
        if (c(r7, r8, r1, r6) == false) goto L15;
        return;
    L7:
        if (r1.isEmpty() == true) goto L10;
        r0 = false;
    L15:
        if (r5.d() > 0) goto L17;
    L19:
        d(r5, r7, r8);
        return;
    L17:
        if (b(r5, r7, r8) == false) goto L19;
    }
}
