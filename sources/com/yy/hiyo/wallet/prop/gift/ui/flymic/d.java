package com.yy.hiyo.wallet.prop.gift.ui.flymic;

import android.graphics.Point;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import com.yy.appbase.common.FacePoint;
import com.yy.appbase.degrade.DiscardResult;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.e0;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.hiyo.wallet.base.revenue.gift.bean.f;
import com.yy.hiyo.wallet.base.revenue.gift.bean.g;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class d implements c<b> {
    private static String m = "GiftFlyMicPresent";
    private static final int n = 0;
    private static int o;
    private static int p;
    private ViewGroup a;
    private com.yy.hiyo.wallet.base.revenue.gift.event.d b;
    private String c;
    private com.yy.hiyo.wallet.base.revenue.gift.d d;
    private ViewGroup e;
    private int f;
    private FacePoint g;
    private Set<Long> h;
    private Map<Long, FacePoint> i;
    private Map<Long, FacePoint> j;
    private List<FacePoint> k;
    private com.yy.appbase.degrade.b<com.yy.hiyo.wallet.prop.gift.ui.flymic.a> l;

    class a extends com.yy.appbase.degrade.d<com.yy.hiyo.wallet.prop.gift.ui.flymic.a> {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.degrade.d, com.yy.appbase.degrade.c
        @NotNull
        public /* bridge */ /* synthetic */ DiscardResult c(Object r1, float r2, int r3, int r4) {
            return j((com.yy.hiyo.wallet.prop.gift.ui.flymic.a) r1, r2, r3, r4);
        }

        @Override // com.yy.appbase.degrade.d, com.yy.appbase.degrade.c
        @Nullable
        public List<com.yy.hiyo.wallet.prop.gift.ui.flymic.a> d(@NotNull List<? extends com.yy.hiyo.wallet.prop.gift.ui.flymic.a> r1, float r2, int r3, int r4) {
            return com.yy.hiyo.wallet.base.revenue.gift.c.f(r1, r2, r3, r4);
        }

        @Override // com.yy.appbase.degrade.d, com.yy.appbase.degrade.c
        public boolean e() {
            return false;
        }

        @Override // com.yy.appbase.degrade.d, com.yy.appbase.degrade.c
        public /* bridge */ /* synthetic */ boolean f(Object r1) {
            return h((com.yy.hiyo.wallet.prop.gift.ui.flymic.a) r1);
        }

        @Override // com.yy.appbase.degrade.c
        public /* bridge */ /* synthetic */ void g(Object r1) {
            i((com.yy.hiyo.wallet.prop.gift.ui.flymic.a) r1);
        }

        public boolean h(com.yy.hiyo.wallet.prop.gift.ui.flymic.a r3) {
            if (r3.a().y() == false) goto L5;
            return true;
        L5:
            if (r3.b() != 1) goto L7;
            return true;
        L7:
            if (r3.b() == 2) goto L13;
            return false;
        L13:
            return true;
        }

        public void i(com.yy.hiyo.wallet.prop.gift.ui.flymic.a r2) {
            d.b(this.a, r2);
        }

        @NotNull
        public DiscardResult j(com.yy.hiyo.wallet.prop.gift.ui.flymic.a r1, float r2, int r3, int r4) {
            return DiscardResult.NONE;
        }
    }

    static {
        n = w0.d(45.0f);
        o = 0;
        p = 100;
    }

    public d(ViewGroup r3, ViewGroup r4, com.yy.hiyo.wallet.base.revenue.gift.event.d r5, String r6, com.yy.hiyo.wallet.base.revenue.gift.d r7) {
        this.c = "";
        this.h = new androidx.collection.b(8);
        this.k = new ArrayList();
        this.a = g(r3);
        this.e = g(r4);
        this.b = r5;
        this.d = r7;
        int r8 = w0.j(this.a.getContext());
        this.f = r8;
        o = r8 / 2;
        p = w0.d(40.0f);
        this.c = r6;
    }

    static /* synthetic */ void b(d r0, com.yy.hiyo.wallet.prop.gift.ui.flymic.a r1) {
        r0.m(r1);
    }

    private void e(com.yy.hiyo.wallet.base.revenue.gift.bean.d r2, int r3, int r4) {
        if (m.o() == true) goto L6;
        m.o();
    L6:
        if (f(r2) == true) goto L8;
        return;
    L8:
        if (r2.p() == null) goto L12;
        com.yy.hiyo.wallet.prop.gift.ui.flymic.a r0 = new com.yy.hiyo.wallet.prop.gift.ui.flymic.a(r2, r3, r4);
        i().a(r0, 0);
        return;
    }

    private boolean f(@NonNull com.yy.hiyo.wallet.base.revenue.gift.bean.d r1) {
        if (r1.x() == false) goto L6;
        return false;
    L6:
        return true;
    }

    private ViewGroup g(ViewGroup r4) {
        YYFrameLayout r0 = new YYFrameLayout(r4.getContext());
        r4.addView(r0, new ViewGroup.LayoutParams(-1, -1));
        return r0;
    }

    @NotNull
    private com.yy.appbase.degrade.b<com.yy.hiyo.wallet.prop.gift.ui.flymic.a> i() {
        com.yy.appbase.degrade.b<com.yy.hiyo.wallet.prop.gift.ui.flymic.a> r0 = this.l;
        if (r0 == null) goto L5;
        return r0;
    L5:
        com.yy.appbase.degrade.b<com.yy.hiyo.wallet.prop.gift.ui.flymic.a> r1 = ((com.yy.appbase.degrade.a) ServiceManagerProxy.getService(com.yy.appbase.degrade.a.class)).pd("gift_mic_fly", new a(this));
        this.l = r1;
        return r1;
    }

    private int j(com.yy.hiyo.wallet.base.revenue.gift.bean.d r5) {
        if (r.e(r5.v()) == false) goto L11;
    L10:
        return 0;
    L11:
        JSONArray r0 = new JSONObject(r5.v()).optJSONArray("cards");     // Catch: Exception -> L8
        if (r0 == null) goto L10;
        return r0.length();
    L8:
        e = move-exception;
        m.c(m, "getVipCardCount %s", e, new Object[]{r5.v()});
        goto L10
    }

    private void l(com.yy.hiyo.wallet.base.revenue.gift.bean.d r8, int r9, int r10) {
        this.h.clear();
        this.k.clear();
        Iterator<f> r0 = r8.h().h().iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        f r1 = r0.next();
        if (r1.b() <= 0) goto L4;
        this.h.add(Long.valueOf(r1.b()));
        goto L4
    L9:
        if (this.d == null) goto L48;
        long r2 = r8.h().j();
        Map<Long, FacePoint> r3 = this.b.N(this.d, Collections.singleton(Long.valueOf(r2)));
        this.j = r3;
        if (r3 == null) goto L29;
        if (r9 != 0) goto L14;
    L21:
        FacePoint r11 = new FacePoint();
        this.g = r11;
        ((Point) r11).x = o;
        ((Point) r11).y = p;
        if (this.b.P(this.d, r8.h().j()) == false) goto L29;
        FacePoint r12 = this.j.get(Long.valueOf(r2));
        if (r12 == null) goto L29;
        if (e0.i() == false) goto L28;
        FacePoint r13 = this.g;
        ((Point) r13).x = -((Point) r12).x;
        ((Point) r13).y = ((Point) r12).y;
        goto L29
    L28:
        this.g = r12;
        goto L29
    L14:
        if (r9 == 3) goto L21;
        this.g = new FacePoint();
        int r14 = j(r8);
        if (r14 == 0) goto L19;
        FacePoint r15 = this.g;
        ((Point) r15).x = (com.yy.appbase.f.o + com.yy.appbase.f.B) + (n * r14);
    L20:
        FacePoint r16 = this.g;
        ((Point) r16).y = r10 + com.yy.appbase.f.i;
        goto L29
    L19:
        FacePoint r17 = this.g;
        ((Point) r17).x = com.yy.appbase.f.z;
    L29:
        Map<Long, FacePoint> r18 = this.b.N(this.d, this.h);
        this.i = r18;
        if (r18 == null) goto L59;
        Iterator<Map.Entry<Long, FacePoint>> r19 = r18.entrySet().iterator();
    L33:
        if (r19.hasNext() == false) goto L60;
        Map.Entry<Long, FacePoint> r20 = r19.next();
        if (r20 == null) goto L33;
        FacePoint r110 = new FacePoint();
        ((Point) r110).x = this.b.F().x;
        ((Point) r110).y = this.b.F().y;
        long r4 = r20.getKey().longValue();
        FacePoint r21 = r20.getValue();
        if (this.b.P(this.d, r4) == false) goto L47;
        if (r21 == null) goto L47;
        if (e0.i() == false) goto L46;
        int r5 = ((Point) r21).x;
        if (r5 >= 0) goto L45;
        r5 = -r5;
    L45:
        ((Point) r110).x = r5;
        ((Point) r110).y = ((Point) r21).y;
        goto L47
    L46:
        r110 = r21;
    L47:
        this.k.add(r110);
        goto L33
    L60:
        return;
    L59:
        return;
    }

    private void m(com.yy.hiyo.wallet.prop.gift.ui.flymic.a r11) {
        com.yy.hiyo.wallet.base.revenue.gift.bean.d r0 = r11.a();
        int r7 = r11.b();
        int r12 = r11.c();
        g r1 = r0.h();
        l(r0, r7, r12);
        if (r0.e() == null) goto L5;
        String r13 = r0.p().getGradeIcon(String.valueOf(r0.e().j));
    L6:
        int r8 = r1.c();
        Iterator<FacePoint> r9 = this.k.iterator();
    L8:
        if (r9.hasNext() == false) goto L14;
        FacePoint r6 = r9.next();
        if (TextUtils.isEmpty(r13) == true) goto L12;
        int r3 = r0.p().getType();
        String r2 = r13;
    L13:
        n(r2, r3, r8, r7, r6);
        goto L8
    L12:
        r2 = r0.p().getStaticIcon();
        r3 = r0.p().getType();
        goto L13
    L14:
        return;
    L5:
        r13 = "";
        goto L6
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.flymic.c
    public /* bridge */ /* synthetic */ void a(b r1) {
        k(r1);
    }

    public void c(com.yy.hiyo.wallet.base.revenue.gift.bean.d r5, int r6) {
        int r1 = 1;
        m.l(m, "addFlyMicView result: %s", new Object[]{r5});
        if (r5 != null) goto L5;
    L9:
        r1 = 2;
    L10:
        e(r5, r1, r6);
        return;
    L5:
        if (r5.h().h() == null) goto L9;
        if (r5.h().h().size() <= 1) goto L9;
        goto L9
    }

    public void d(@NonNull com.yy.hiyo.wallet.base.revenue.gift.bean.d r2) {
        e(r2, 0, 0);
    }

    public void h() {
        ViewGroup r0 = this.a;
        int r1 = 0;
        if (r0 != null) goto L5;
    L10:
        this.a = null;
        ViewGroup r2 = this.e;
        if (r2 != null) goto L13;
    L18:
        this.e = null;
        com.yy.appbase.degrade.b<com.yy.hiyo.wallet.prop.gift.ui.flymic.a> r3 = this.l;
        if (r3 == null) goto L24;
        r3.destroy();
        return;
    L24:
        return;
    L13:
        if (r2.getChildCount() <= 0) goto L18;
        int r4 = this.e.getChildCount();
    L15:
        if (r1 >= r4) goto L17;
        ViewCompat.e(this.e.getChildAt(r1)).c();
        r1 = r1 + 1;
        goto L15
    L17:
        this.e.removeAllViews();
        goto L18
    L5:
        if (r0.getChildCount() <= 0) goto L10;
        int r5 = this.a.getChildCount();
        int r6 = 0;
    L7:
        if (r6 >= r5) goto L9;
        ViewCompat.e(this.a.getChildAt(r6)).c();
        r6 = r6 + 1;
        goto L7
    L9:
        this.a.removeAllViews();
        goto L10
    }

    public void k(b r4) {
        m.l(m, "removeFlyMicAnim", new Object[0]);
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.getAnimType() != 0) goto L9;
        ViewGroup r0 = this.a;
        if (r0 == null) goto L14;
    L11:
        r0.removeView(r4);
        return;
    L14:
        return;
    L9:
        r0 = this.e;
        if (r0 != null) goto L11;
    }

    public void n(String r9, int r10, int r11, int r12, Point r13) {
        if (this.a != null) goto L5;
    L34:
        m.l(m, "error! flyMicAniming is true or mRootView is null", new Object[0]);
        return;
    L5:
        if (this.e == null) goto L34;
        FacePoint r0 = this.g;
        if (r0 == null) goto L32;
        if (r13 == null) goto L32;
        if (((Point) r0).x < 0) goto L32;
        if (((Point) r0).y < 0) goto L32;
        if (r13.x < 0) goto L32;
        if (r13.y < 0) goto L32;
        b r1 = new b(this.a.getContext(), this, this.g, r13, r12);
        if (r11 <= 1) goto L26;
        com.yy.hiyo.wallet.prop.gift.utils.b r2 = com.yy.hiyo.wallet.prop.gift.utils.b.a;
        String r14 = String.valueOf(r11);
        if (r12 != 0) goto L24;
        SpannableStringBuilder r15 = r2.b(r14, 2);
    L25:
        r1.setComboNum(r15);
        goto L26
    L24:
        r15 = r2.c(r14, 2, 24, 32);
    L26:
        r1.setGiftType(r10);
        r1.v3(r9);
        if (r12 != 0) goto L29;
        ViewGroup r16 = this.a;
    L30:
        r16.addView(r1);
        r1.t3();
        return;
    L29:
        r16 = this.e;
    L32:
        m.l(m, "error! fly location is illegality ", new Object[0]);
    }
}
