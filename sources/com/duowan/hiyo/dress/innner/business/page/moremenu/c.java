package com.duowan.hiyo.dress.innner.business.page.moremenu;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View;
import com.duowan.hiyo.dress.innner.business.hiido.e;
import com.duowan.hiyo.dress.innner.business.page.bean.DressPageData;
import com.duowan.hiyo.dress.innner.business.page.moremenu.coupon.DressCouponMenu;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.utils.s1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.weight.bubble.BubbleLinearLayout;
import com.yy.weight.bubble.BubbleStyle;
import com.yy.weight.bubble.g;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class c implements d {

    @Nullable
    private g a;

    @Nullable
    private DressMenuLayout b;

    @NotNull
    private DressMenuData c;

    @NotNull
    private Map<DressMenuId, com.duowan.hiyo.dress.innner.business.page.moremenu.widget.a> d;

    @NotNull
    private final com.yy.base.event.kvo.helper.a f;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[DressMenuId.values().length];
            r0[DressMenuId.GENDER.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L15:
            r0[DressMenuId.AVATAR_SETTING.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L23:
            r0[DressMenuId.PURCHASE_HISTORY.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L17:
            r0[DressMenuId.COUPONS.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L19:
            r0[DressMenuId.RENEWAL_SETTING.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L8:
            a = r0;
        }
    }

    public c() {
        this.c = new DressMenuData();
        this.d = new LinkedHashMap();
        this.f = new com.yy.base.event.kvo.helper.a(this);
    }

    public static /* synthetic */ void b(c r0) {
        p(r0);
    }

    private final void d() {
        if ((!this.c.getMenus().isEmpty()) == false) goto L5;
        return;
    L5:
        com.yy.base.event.kvo.list.a<DressMenuItemData> r0 = this.c.getMenus();
        Map<DressMenuId, com.duowan.hiyo.dress.innner.business.page.moremenu.widget.a> r1 = this.d;
        ArrayList r2 = new ArrayList(r1.size());
        Iterator<Map.Entry<DressMenuId, com.duowan.hiyo.dress.innner.business.page.moremenu.widget.a>> r3 = r1.entrySet().iterator();
    L7:
        if (r3.hasNext() == false) goto L9;
        r2.add(r3.next().getValue().a());
        goto L7
    L9:
        r0.d(r2);
    }

    private final void destroy() {
        this.a = null;
        this.b = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final DressMenuLayout e(Context r4) {
        if (this.b != null) goto L5;
        AttributeSet r2 = null;
        DressMenuLayout r0 = new DressMenuLayout(r4, r2, 2, 0 == true ? 1 : 0);
        this.b = r0;
        r0.setMenuData(this.c);
    L5:
        DressMenuLayout r5 = this.b;
        Intrinsics.e(r5);
        return r5;
    }

    private final void f() {
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.q.e;
        Bundle r1 = new Bundle();
        r1.putString("source", "1");
        r0.setData(r1);
        v.r().v(r0);
        h();
    }

    private final void h() {
        g r0 = this.a;
        if (r0 == null) goto L5;
        r0.dismiss();
    L5:
        destroy();
    }

    private final void i() {
        if ((!this.d.isEmpty()) == false) goto L5;
        return;
    L5:
        Map<DressMenuId, com.duowan.hiyo.dress.innner.business.page.moremenu.widget.a> r0 = this.d;
        DressMenuId r1 = DressMenuId.GENDER;
        r0.put(r1, new com.duowan.hiyo.dress.innner.business.page.moremenu.gender.a(c(r1, R.string.tips_gender)));
        Map<DressMenuId, com.duowan.hiyo.dress.innner.business.page.moremenu.widget.a> r2 = this.d;
        DressMenuId r3 = DressMenuId.AVATAR_SETTING;
        r2.put(r3, new com.duowan.hiyo.dress.innner.business.page.moremenu.setting.a(c(r3, R.string.tips_set_my_avatar)));
        Map<DressMenuId, com.duowan.hiyo.dress.innner.business.page.moremenu.widget.a> r4 = this.d;
        DressMenuId r5 = DressMenuId.PURCHASE_HISTORY;
        r4.put(r5, new com.duowan.hiyo.dress.innner.business.page.moremenu.history.a(c(r5, R.string.dress_menu_history)));
        Map<DressMenuId, com.duowan.hiyo.dress.innner.business.page.moremenu.widget.a> r6 = this.d;
        DressMenuId r7 = DressMenuId.COUPONS;
        r6.put(r7, new DressCouponMenu(c(r7, R.string.dress_menu_coupon)));
        Map<DressMenuId, com.duowan.hiyo.dress.innner.business.page.moremenu.widget.a> r8 = this.d;
        DressMenuId r9 = DressMenuId.RENEWAL_SETTING;
        r8.put(r9, new com.duowan.hiyo.dress.innner.business.page.moremenu.renewal.a(c(r9, R.string.dress_menu_renewal)));
    }

    private final void l() {
        com.yy.appbase.account.a.a().putLong("key_dress_my_coupon_page_tls", s1.k() / ((long) 1000));
    }

    private final void n(View r4) {
        if (this.a != null) goto L9;
        Context r0 = r4.getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "anchor.context");
        e(r0);
        DressMenuLayout r1 = this.b;
        if (r1 == null) goto L7;
        BubbleLinearLayout r2 = r1.getBubbleLayout();
    L8:
        g r3 = new g(r1, r2);
        this.a = r3;
        r3.o(R.style.DressSettingMenuAnim);
        goto L9
    L7:
        r2 = null;
    L9:
        g r5 = this.a;
        if (r5 == null) goto L12;
        r5.setOnDismissListener(new b(this));
    L12:
        g r6 = this.a;
        if (r6 == null) goto L15;
        r6.r(r4, BubbleStyle.ArrowDirection.Up, w0.d(5.0f));
    L15:
        Iterator<Map.Entry<DressMenuId, com.duowan.hiyo.dress.innner.business.page.moremenu.widget.a>> r7 = this.d.entrySet().iterator();
    L17:
        if (r7.hasNext() == false) goto L19;
        r7.next().getValue().b();
        goto L17
    L19:
        e.a.M();
    }

    private static final void p(c r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.destroy();
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.moremenu.d
    public void Fv() {
        h();
        Iterator<Map.Entry<DressMenuId, com.duowan.hiyo.dress.innner.business.page.moremenu.widget.a>> r0 = this.d.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().getValue().c();
        goto L4
    L6:
        this.f.a();
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.moremenu.d
    public void GF(@NotNull View r5, @NotNull DressPageData r6) {
        Intrinsics.checkNotNullParameter(r5, "anchor");
        Intrinsics.checkNotNullParameter(r6, "pageData");
        i();
        d();
        Iterator<DressMenuItemData> r0 = this.c.getMenus().iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        DressMenuItemData r1 = r0.next();
        if (r1.getId() != DressMenuId.GENDER) goto L8;
        boolean r2 = true;
    L9:
        if (r2 == false) goto L4;
    L12:
        DressMenuItemData r3 = r1;
        if (r3 == null) goto L16;
        r3.setExt(new SoftReference(r6));
    L16:
        n(r5);
        return;
    L8:
        r2 = false;
        goto L9
    L11:
        r1 = null;
        goto L12
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.moremenu.d
    public void Kb(@NotNull DressMenuItemData r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        h();
        DressMenuId r0 = r3.getId();
        int r1 = a.a[r0.ordinal()];
        if (r1 != 2) goto L5;
        f();
        e.a.Q();
        return;
    L5:
        if (r1 != 3) goto L7;
        ((com.duowan.hiyo.dress.innner.business.page.service.c) ServiceManagerProxy.getService(com.duowan.hiyo.dress.innner.business.page.service.c.class)).yu();
        e.a.O();
        return;
    L7:
        if (r1 != 4) goto L9;
        ((com.duowan.hiyo.dress.innner.business.coupons.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.innner.business.coupons.b.class)).Mx();
        l();
        r3.setRedDot(false);
        r3.setRedNum(0);
        e.a.J();
        return;
    L9:
        if (r1 != 5) goto L19;
        v.r().a(com.yy.appbase.a.W);
        e.a.L();
        return;
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.moremenu.d
    public int Uh() {
        Iterator<Map.Entry<DressMenuId, com.duowan.hiyo.dress.innner.business.page.moremenu.widget.a>> r0 = this.d.entrySet().iterator();
        long r1 = -1;
    L4:
        if (r0.hasNext() == false) goto L16;
        DressMenuItemData r3 = r0.next().getValue().a();
        if (r3.getRedNum() > 0) goto L8;
        if (r3.getRedDot() == false) goto L4;
        if (r1 >= 0) goto L4;
        r1 = 0;
        goto L4
    L8:
        if (r1 < 0) goto L9;
        r1 = r1 + r3.getRedNum();
        goto L4
    L9:
        r1 = r3.getRedNum();
        goto L4
    L16:
        m.l("DressMenuLayout", "menuRedNum redNum: " + r1, new Object[0]);
        return (int) r1;
    }

    @NotNull
    public final DressMenuItemData c(@NotNull DressMenuId r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "id");
        DressMenuItemData r0 = new DressMenuItemData(r2);
        String r4 = x0.k(r3);
        Intrinsics.checkNotNullExpressionValue(r4, "getString(strId)");
        r0.setTitle(r4);
        return r0;
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.moremenu.d
    public void onPageShow() {
        i();
        Iterator<Map.Entry<DressMenuId, com.duowan.hiyo.dress.innner.business.page.moremenu.widget.a>> r0 = this.d.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        Map.Entry<DressMenuId, com.duowan.hiyo.dress.innner.business.page.moremenu.widget.a> r1 = r0.next();
        r1.getValue().d();
        this.f.e(r1.getKey().toString(), r1.getValue().a());
        goto L4
    }

    @KvoMethodAnnotation(name = "redDot", sourceClass = DressMenuItemData.class, thread = 1)
    public final void updateRedDot(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if (r2.i() == true) goto L6;
        ((com.duowan.hiyo.dress.innner.business.page.service.c) ServiceManagerProxy.getService(com.duowan.hiyo.dress.innner.business.page.service.c.class)).Y4();
        return;
    }

    @KvoMethodAnnotation(name = "redNum", sourceClass = DressMenuItemData.class, thread = 1)
    public final void updateRedNum(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if (r2.i() == true) goto L6;
        ((com.duowan.hiyo.dress.innner.business.page.service.c) ServiceManagerProxy.getService(com.duowan.hiyo.dress.innner.business.page.service.c.class)).Y4();
        return;
    }
}
