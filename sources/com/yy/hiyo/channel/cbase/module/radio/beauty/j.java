package com.yy.hiyo.channel.cbase.module.radio.beauty;

import android.content.Context;
import android.content.SharedPreferences;
import com.yy.appbase.data.EffectItemDBBean;
import com.yy.appbase.data.LocalEffectItemBDBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.BeautyIntensityConfigData;
import com.yy.appbase.unifyconfig.config.u0;
import com.yy.base.logger.m;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.g1;
import com.yy.base.utils.p1;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class j implements h, t {

    @NotNull
    private final com.yy.hiyo.videoeffect.orangefilter.a a;

    @NotNull
    private final List<Object> b;
    private i c;
    private int d;

    @SourceDebugExtension
    public static final class a implements com.yy.hiyo.videoeffect.core.a<LocalEffectItemBDBean> {
        final /* synthetic */ j a;

        a(j r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.videoeffect.core.a
        public void a(@NotNull List<LocalEffectItemBDBean> r9, int r10) {
            Intrinsics.checkNotNullParameter(r9, "list");
            if (r10 != 0) goto L51;
            ArrayList r11 = new ArrayList();
            Iterator r12 = new ArrayList(r9).iterator();
        L6:
            if (r12.hasNext() == false) goto L50;
            LocalEffectItemBDBean r1 = (LocalEffectItemBDBean) r12.next();
            if (r1.a() == null) goto L6;
            Intrinsics.checkNotNullExpressionValue(r1, "filterData");
            com.yy.hiyo.videoeffect.orangefilter.data.c r2 = new com.yy.hiyo.videoeffect.orangefilter.data.c();
            r2.g(r1.id);
            EffectItemDBBean r3 = r1.a();
            String r4 = r3.expandJson;
            boolean r5 = true;
            if (r4 != null) goto L12;
            Boolean r6 = null;
        L17:
            String r7 = "";
            if (com.yy.appbase.extension.a.a(r6) == false) goto L24;
            String r8 = com.yy.base.utils.json.a.f(r4).getJSONObject("name").optString(SystemUtils.n(), "");     // Catch: Exception -> L21
            Intrinsics.checkNotNullExpressionValue(r8, "nameListContent.optStrin….getSystemLanguage(), \"\")");     // Catch: Exception -> L21
            r7 = r8;
        L21:
            e = move-exception;
            e.printStackTrace();
        L24:
            if (r7.length() <= 0) goto L26;
            boolean r13 = true;
        L27:
            if (r13 == false) goto L29;
            r2.h(r7);
        L30:
            r2.j(r3.thumb);
            String r14 = r1.effectPath;
            if (r14 != null) goto L33;
        L36:
            boolean r15 = true;
        L37:
            if (r15 == false) goto L39;
            boolean r16 = false;
        L40:
            if (r14 != null) goto L42;
        L45:
            if (r5 == true) goto L48;
            if (r16 == false) goto L48;
            int r17 = 2;
        L49:
            r2.f(r17);
            r11.add(r2);
        L48:
            r17 = 0;
            goto L49
        L42:
            if (r14.length() == 0) goto L45;
            r5 = false;
            goto L45
        L39:
            r16 = new File(r14).exists();
            goto L40
        L33:
            if (r14.length() == 0) goto L36;
            r15 = false;
            goto L37
        L29:
            r2.h(r3.name);
            goto L30
        L26:
            r13 = false;
            goto L27
        L12:
            if (r4.length() <= 0) goto L14;
            boolean r18 = true;
        L15:
            r6 = Boolean.valueOf(r18);
            goto L17
        L14:
            r18 = false;
            goto L15
        L50:
            j.f(this.a).clear();
            j.f(this.a).add(new com.yy.hiyo.videoeffect.orangefilter.data.d());
            j.f(this.a).addAll(r11);
            j.h(this.a);
            j.g(this.a);
            return;
        L51:
            m.l("OrangeFilterPresenter", "onResult,[list, code:" + r10 + "] mask list is empty ", new Object[0]);
        }
    }

    public j() {
        com.hgrouter.service.b r0 = ServiceManagerProxy.getService(com.yy.hiyo.videoeffect.orangefilter.a.class);
        Intrinsics.checkNotNullExpressionValue(r0, "getService(IOrangeFilterService::class.java)");
        this.a = (com.yy.hiyo.videoeffect.orangefilter.a) r0;
        this.b = new ArrayList();
    }

    public static final /* synthetic */ List f(j r0) {
        return r0.b;
    }

    public static final /* synthetic */ void g(j r0) {
        r0.m();
    }

    public static final /* synthetic */ void h(j r0) {
        r0.n();
    }

    private final BeautyIntensityConfigData i() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.BEAUTY_INTENSITY_CONFIG);
        if ((r0 instanceof u0) == false) goto L5;
        u0 r1 = (u0) r0;
    L6:
        if (r1 == null) goto L10;
        BeautyIntensityConfigData r2 = r1.a();
        if (r2 == null) goto L10;
        return r2;
    L10:
        return BeautyIntensityConfigData.Companion.a();
    L5:
        r1 = null;
        goto L6
    }

    private final SharedPreferences j() {
        long r0 = com.yy.appbase.account.b.n();
        g1 r2 = g1.a;
        Context r3 = com.yy.base.g.b;
        Intrinsics.checkNotNullExpressionValue(r3, "sApplicationContext");
        return r2.e(r3, "radio_beauty" + r0, 0);
    }

    private final int k(int r4) {
        return j().getInt("filterIntensity" + r4, 70);
    }

    private final void l(int r3, String r4) {
        SharedPreferences.Editor r0 = j().edit();
        Intrinsics.checkNotNullExpressionValue(r0, "editor");
        r0.putInt("selectedFilter", r3);
        r0.putString("selectedFilterPath", r4);
        r0.apply();
    }

    private final void m() {
        i r0 = this.c;
        if (r0 != null) goto L5;
        Intrinsics.x("mOrangeFilterPanelView");
        r0 = null;
    L5:
        r0.J2(this.b);
    }

    private final void n() {
        SharedPreferences r0 = j();
        int r1 = r0.getInt("selectedFilter", -1);
        String r3 = r0.getString("selectedFilterPath", "");
        i r5 = null;
        if (r1 != (-1)) goto L5;
    L28:
        if (r1 == (-1)) goto L30;
        return;
    L30:
        if (p1.E(r3) == true) goto L32;
        return;
    L32:
        if ((!this.b.isEmpty()) == true) goto L34;
        return;
    L34:
        if ((this.b.get(0) instanceof com.yy.hiyo.videoeffect.orangefilter.data.d) == false) goto L51;
        Object r2 = this.b.get(0);
        Intrinsics.f(r2, "null cannot be cast to non-null type com.yy.hiyo.videoeffect.orangefilter.data.OrangeFilterNoneItemData");
        ((com.yy.hiyo.videoeffect.orangefilter.data.d) r2).b(true);
        i r4 = this.c;
        if (r4 != null) goto L38;
        Intrinsics.x("mOrangeFilterPanelView");
    L39:
        r5.H(0, true);
        return;
    L38:
        r5 = r4;
        goto L39
    L51:
        return;
    L5:
        if (p1.G(r3) == false) goto L28;
        int r6 = r0.getInt("filterIntensity" + r1, i().getFilterIntensity());
        Iterator<T> r7 = this.b.iterator();
    L8:
        if (r7.hasNext() == false) goto L20;
        Object r8 = r7.next();
        if ((r8 instanceof com.yy.hiyo.videoeffect.orangefilter.data.c) == false) goto L12;
        com.yy.hiyo.videoeffect.orangefilter.data.c r9 = (com.yy.hiyo.videoeffect.orangefilter.data.c) r8;
    L13:
        if (r9 != null) goto L15;
    L17:
        boolean r10 = false;
    L18:
        if (r10 == false) goto L8;
    L22:
        if ((r8 instanceof com.yy.hiyo.videoeffect.orangefilter.data.c) == false) goto L46;
        ((com.yy.hiyo.videoeffect.orangefilter.data.c) r8).i(true);
        i r11 = this.c;
        if (r11 != null) goto L26;
        Intrinsics.x("mOrangeFilterPanelView");
    L27:
        r5.F(r6);
        return;
    L26:
        r5 = r11;
        goto L27
    L46:
        return;
    L15:
        if (r1 != r9.b()) goto L17;
        r10 = true;
        goto L18
    L12:
        r9 = null;
        goto L13
    L20:
        r8 = null;
        goto L22
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.beauty.h
    public void a(int r3, int r4, boolean r5) {
        if (r5 == false) goto L4;
        SharedPreferences.Editor r6 = j().edit();
        Intrinsics.checkNotNullExpressionValue(r6, "editor");
        r6.putInt("filterIntensity" + r3, r4);
        r6.apply();
    L4:
        this.a.ln(r4);
        k.a(r4);
        i r7 = this.c;
        if (r7 != null) goto L7;
        Intrinsics.x("mOrangeFilterPanelView");
        r7 = null;
    L7:
        r7.F(r4);
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.beauty.h
    public void b() {
        this.d = -1;
        this.a.jI();
        if ((this.b.get(0) instanceof com.yy.hiyo.videoeffect.orangefilter.data.d) == false) goto L5;
        Object r1 = this.b.get(0);
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.hiyo.videoeffect.orangefilter.data.OrangeFilterNoneItemData");
        ((com.yy.hiyo.videoeffect.orangefilter.data.d) r1).b(true);
    L5:
        i r2 = this.c;
        i r4 = null;
        if (r2 != null) goto L8;
        Intrinsics.x("mOrangeFilterPanelView");
        r2 = null;
    L8:
        r2.H(0, true);
        int r3 = this.b.size();
        int r6 = 1;
    L9:
        if (r6 >= r3) goto L17;
        Object r7 = this.b.get(r6);
        Intrinsics.f(r7, "null cannot be cast to non-null type com.yy.hiyo.videoeffect.orangefilter.data.OrangeFilterItemData");
        if (((com.yy.hiyo.videoeffect.orangefilter.data.c) r7).d() == false) goto L16;
        Object r8 = this.b.get(r6);
        Intrinsics.f(r8, "null cannot be cast to non-null type com.yy.hiyo.videoeffect.orangefilter.data.OrangeFilterItemData");
        ((com.yy.hiyo.videoeffect.orangefilter.data.c) r8).i(false);
        i r9 = this.c;
        if (r9 != null) goto L15;
        Intrinsics.x("mOrangeFilterPanelView");
        r9 = null;
    L15:
        r9.H(r6, true);
    L16:
        r6 = r6 + 1;
        goto L9
    L17:
        k.a(-1);
        i r5 = this.c;
        if (r5 != null) goto L20;
        Intrinsics.x("mOrangeFilterPanelView");
    L21:
        r4.a2();
        SharedPreferences.Editor r10 = j().edit();
        Intrinsics.checkNotNullExpressionValue(r10, "editor");
        r10.putInt("selectedFilter", -1);
        r10.putString("selectedFilterPath", "");
        r10.apply();
        return;
    L20:
        r4 = r5;
        goto L21
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.beauty.h
    public void c(@NotNull com.yy.hiyo.videoeffect.orangefilter.data.c r9) {
        Intrinsics.checkNotNullParameter(r9, "item");
        if (this.d == r9.b()) goto L5;
    L7:
        com.yy.hiyo.channel.cbase.channelhiido.f r0 = com.yy.hiyo.channel.cbase.channelhiido.f.a;
        int r1 = r9.b();
        if (r9.a() != 2) goto L10;
        boolean r3 = true;
    L11:
        r0.E(r1, r3);
        i r2 = null;
        if (r9.a() != 2) goto L36;
        this.d = r9.b();
        this.a.y9(r9.b());
        l(r9.b(), this.a.RB());
        a(r9.b(), k(r9.b()), false);
        int r4 = this.b.size();
        int r5 = 1;
    L14:
        if (r5 >= r4) goto L28;
        if (Intrinsics.c(this.b.get(r5), r9) == false) goto L21;
        Object r7 = this.b.get(r5);
        Intrinsics.f(r7, "null cannot be cast to non-null type com.yy.hiyo.videoeffect.orangefilter.data.OrangeFilterItemData");
        ((com.yy.hiyo.videoeffect.orangefilter.data.c) r7).i(true);
        i r8 = this.c;
        if (r8 != null) goto L20;
    L19:
        Intrinsics.x("mOrangeFilterPanelView");
        r8 = null;
    L20:
        r8.H(r5, true);
    L26:
        r5 = r5 + 1;
        goto L14
    L21:
        Object r10 = this.b.get(r5);
        Intrinsics.f(r10, "null cannot be cast to non-null type com.yy.hiyo.videoeffect.orangefilter.data.OrangeFilterItemData");
        if (((com.yy.hiyo.videoeffect.orangefilter.data.c) r10).d() == false) goto L26;
        Object r11 = this.b.get(r5);
        Intrinsics.f(r11, "null cannot be cast to non-null type com.yy.hiyo.videoeffect.orangefilter.data.OrangeFilterItemData");
        ((com.yy.hiyo.videoeffect.orangefilter.data.c) r11).i(false);
        r8 = this.c;
        if (r8 != null) goto L20;
    L28:
        if ((this.b.get(0) instanceof com.yy.hiyo.videoeffect.orangefilter.data.d) == false) goto L30;
        Object r12 = this.b.get(0);
        Intrinsics.f(r12, "null cannot be cast to non-null type com.yy.hiyo.videoeffect.orangefilter.data.OrangeFilterNoneItemData");
        ((com.yy.hiyo.videoeffect.orangefilter.data.d) r12).b(false);
    L30:
        i r13 = this.c;
        if (r13 != null) goto L33;
        Intrinsics.x("mOrangeFilterPanelView");
    L34:
        r2.H(0, true);
        return;
    L33:
        r2 = r13;
        goto L34
    L36:
        if (r9.a() != 0) goto L53;
        z r6 = z.i();
        com.yy.hiyo.videoeffect.core.c r14 = com.yy.hiyo.videoeffect.core.c.a;
        r6.t(r14.b(), this);
        z.i().p(r14.b(), this);
        this.a.Nm(r9.b());
        int r15 = this.b.size();
        int r16 = 1;
    L38:
        if (r16 >= r15) goto L54;
        if (Intrinsics.c(this.b.get(r16), r9) == false) goto L45;
        Object r17 = this.b.get(r16);
        Intrinsics.f(r17, "null cannot be cast to non-null type com.yy.hiyo.videoeffect.orangefilter.data.OrangeFilterItemData");
        ((com.yy.hiyo.videoeffect.orangefilter.data.c) r17).f(1);
        i r18 = this.c;
        if (r18 != null) goto L44;
        Intrinsics.x("mOrangeFilterPanelView");
        r18 = null;
    L44:
        r18.H(r16, false);
    L45:
        r16 = r16 + 1;
        goto L38
    L54:
        return;
    L53:
        return;
    L10:
        r3 = false;
        goto L11
    L5:
        if (r9.a() != 2) goto L7;
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.beauty.h
    public void d(@NotNull i r2) {
        Intrinsics.checkNotNullParameter(r2, "iView");
        this.c = r2;
        r2.setPresenter(this);
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.beauty.h
    public void e() {
        if (this.b.isEmpty() == false) goto L5;
        this.a.Ov(new a(this));
    L5:
        com.yy.hiyo.channel.cbase.channelhiido.f.a.F(this.d);
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r7) {
        int r0 = 1;
        if (r7 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L26;
        int r3 = this.b.size();
    L10:
        if (r0 >= r3) goto L20;
        Object r4 = r7.b;
        Intrinsics.f(r4, "null cannot be cast to non-null type kotlin.Int");
        int r5 = ((Integer) r4).intValue();
        if ((this.b.get(r0) instanceof com.yy.hiyo.videoeffect.orangefilter.data.c) == false) goto L19;
        Object r6 = this.b.get(r0);
        Intrinsics.f(r6, "null cannot be cast to non-null type com.yy.hiyo.videoeffect.orangefilter.data.OrangeFilterItemData");
        if (((com.yy.hiyo.videoeffect.orangefilter.data.c) r6).b() != r5) goto L19;
        Object r8 = this.b.get(r0);
        Intrinsics.f(r8, "null cannot be cast to non-null type com.yy.hiyo.videoeffect.orangefilter.data.OrangeFilterItemData");
        com.yy.hiyo.videoeffect.orangefilter.data.c r9 = (com.yy.hiyo.videoeffect.orangefilter.data.c) r8;
        r9.f(2);
        i r10 = this.c;
        if (r10 != null) goto L18;
        Intrinsics.x("mOrangeFilterPanelView");
        r10 = null;
    L18:
        r10.H(r0, false);
        c(r9);
    L19:
        r0 = r0 + 1;
        goto L10
    L20:
        z.i().t(com.yy.hiyo.videoeffect.core.c.a.b(), this);
        return;
    L26:
        return;
    L5:
        if (r7.a != com.yy.hiyo.videoeffect.core.c.a.b()) goto L7;
        r2 = true;
        goto L8
    }
}
