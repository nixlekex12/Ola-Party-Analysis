package com.yy.hiyo.channel.cbase.module.radio.beauty;

import android.content.Context;
import android.content.SharedPreferences;
import com.yy.appbase.data.LocalEffectItemBDBean;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.BeautyIntensityConfigData;
import com.yy.appbase.unifyconfig.config.u0;
import com.yy.base.logger.m;
import com.yy.base.utils.g1;
import com.yy.base.utils.w1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class e implements f {
    private final int a;

    @Nullable
    private g b;

    @NotNull
    private final com.yy.hiyo.videoeffect.orangefilter.a c;
    private int d;
    private int e;

    public e(int r3, @Nullable com.yy.appbase.callback.b<Boolean> r4) {
        this.a = r3;
        com.hgrouter.service.b r0 = ServiceManagerProxy.getService(com.yy.hiyo.videoeffect.orangefilter.a.class);
        Intrinsics.checkNotNullExpressionValue(r0, "getService(IOrangeFilterService::class.java)");
        com.yy.hiyo.videoeffect.orangefilter.a r1 = (com.yy.hiyo.videoeffect.orangefilter.a) r0;
        this.c = r1;
        r1.Vk(r3, r4);
        m.l("BeautyPresenter", "mOrganFilterService initService", new Object[0]);
    }

    private final BeautyIntensityConfigData a() {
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

    private final SharedPreferences b() {
        long r0 = com.yy.appbase.account.b.n();
        g1 r2 = g1.a;
        Context r3 = com.yy.base.g.b;
        Intrinsics.checkNotNullExpressionValue(r3, "sApplicationContext");
        return r2.e(r3, "radio_beauty" + r0, 0);
    }

    private final void c() {
        SharedPreferences r0 = b();
        int r1 = r0.getInt("beautyIntensity", a().getBeautyIntensity());
        int r2 = r0.getInt("thinFaceIntensity", a().getThinFaceIntensity());
        int r3 = r0.getInt("bigEyeIntensity", 0);
        g r4 = this.b;
        if (r4 == null) goto L6;
        r4.p2(r1, r2, r3);
        return;
    }

    private final void d(String r4, int r5) {
        m.l("BeautyPresenter", "setFilterIntensity filePath=" + r4 + ", intensity=" + r5, new Object[0]);
        this.c.pO(r4);
        this.c.ln(r5);
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.beauty.f
    public void b0() {
        SharedPreferences r0 = b();
        int r1 = r0.getInt("beautyIntensity", a().getBeautyIntensity());
        int r2 = r0.getInt("thinFaceIntensity", a().getThinFaceIntensity());
        p1(r1, true);
        q1(r2, true);
        if (r0.contains("selectedFilter") == false) goto L13;
        int r3 = r0.getInt("selectedFilter", -1);
        String r5 = "";
        String r4 = r0.getString("selectedFilterPath", "");
        if (r3 != (-1)) goto L7;
    L18:
        this.c.J4();
        return;
    L7:
        if (CommonExtensionsKt.k(r4) == false) goto L18;
        int r6 = r0.getInt("filterIntensity" + r3, a().getFilterIntensity());
        if (r4 == null) goto L12;
        r5 = r4;
    L12:
        d(r5, r6);
        goto L18
    L13:
        LocalEffectItemBDBean r7 = this.c.Z6();
        if (r7 == null) goto L18;
        String r8 = r7.unzipPath + '/' + this.c.ED(r7.unzipPath);
        if (w1.j0(r8) == false) goto L18;
        int r9 = a().getFilterIntensity();
        d(r8, r9);
        SharedPreferences.Editor r10 = b().edit();
        Intrinsics.checkNotNullExpressionValue(r10, "editor");
        r10.putInt("selectedFilter", r7.id);
        r10.putString("selectedFilterPath", r8);
        r10.putInt("filterIntensity" + r7.id, r9);
        r10.apply();
        goto L18
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.beauty.f
    public void n1() {
        m.l("BeautyPresenter", "destroyOrangeFilter", new Object[0]);
        this.c.jM();
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.beauty.f
    public void o1(@NotNull g r2) {
        Intrinsics.checkNotNullParameter(r2, "iBeautyView");
        this.b = r2;
        r2.setPresenter(this);
        c();
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.beauty.f
    public void p1(int r3, boolean r4) {
        if (r4 == false) goto L4;
        SharedPreferences.Editor r5 = b().edit();
        Intrinsics.checkNotNullExpressionValue(r5, "editor");
        r5.putInt("beautyIntensity", r3);
        r5.apply();
    L4:
        this.c.fd(r3);
        com.yy.hiyo.channel.cbase.channelhiido.f r6 = com.yy.hiyo.channel.cbase.channelhiido.f.a;
        StringBuilder r0 = new StringBuilder();
        r0.append(this.d);
        r0.append('$');
        r0.append(r3);
        r6.t(r0.toString());
        this.d = r3;
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.beauty.f
    public void q1(int r3, boolean r4) {
        if (r4 == false) goto L4;
        SharedPreferences.Editor r5 = b().edit();
        Intrinsics.checkNotNullExpressionValue(r5, "editor");
        r5.putInt("thinFaceIntensity", r3);
        r5.apply();
    L4:
        this.c.Dp(r3);
        com.yy.hiyo.channel.cbase.channelhiido.f r6 = com.yy.hiyo.channel.cbase.channelhiido.f.a;
        StringBuilder r0 = new StringBuilder();
        r0.append(this.e);
        r0.append('$');
        r0.append(r3);
        r6.L0(r0.toString());
        this.e = r3;
    }
}
