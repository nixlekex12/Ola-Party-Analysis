package com.yy.hiyo.tools.revenue.calculator;

import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.bean.HatEffectData;
import com.yy.hiyo.channel.base.bean.g;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.plugins.voiceroom.b;
import common.ESex;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.api.calculator.CharmValue;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class PickMeHatPresenter extends BaseChannelPresenter<b, ChannelPageContext<b>> {

    @NotNull
    public static final a k = null;

    @Nullable
    private HatEffectData h;

    @Nullable
    private HatEffectData i;

    @NotNull
    private String j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        k = new a(null);
    }

    public PickMeHatPresenter() {
        this.j = "";
    }

    private final void jf(HatEffectData r24, HatEffectData r25) {
        m.l("PickMeHatPresenter", "帽子 hatOldLevel：  " + r24.c() + "  newLevel： " + r24.b() + " data level :" + r24.a(), new Object[0]);
        if (r25.f() == r24.f()) goto L11;
        if (r25.f() <= 0) goto L7;
        com.yy.hiyo.channel.cbase.channelhiido.a.a.S4(r25.f(), r25.a(), r24.f(), r24.a(), this.j);
    L8:
        HatEffectData.HatState r2 = HatEffectData.HatState.OBTAIN_HAT;
    L9:
        r24.j(r2);
        return;
    L7:
        com.yy.hiyo.channel.cbase.channelhiido.a.a.S4(0, 0, r24.f(), r24.a(), this.j);
        goto L8
    L11:
        if (r24.c() == r24.b()) goto L13;
        r24.j(HatEffectData.HatState.UPGRADE_HAT);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.S4(r24.f(), r24.a(), r24.f(), r24.a(), this.j);
        return;
    L13:
        m.l("PickMeHatPresenter", "SHOW_HAT " + r24.e() + "  view data " + r25.e(), new Object[0]);
        if (r25.e() != 1000) goto L16;
        return;
    L16:
        if (r24.e() == r25.e()) goto L21;
        r2 = HatEffectData.HatState.SHOW_HAT;
        goto L9
    }

    private final boolean kf(HatEffectData r6, g r7, HatEffectData r8) {
        if (r6 != null) goto L4;
    L9:
        if (r8 != null) goto L11;
    L17:
        return false;
    L11:
        if (r7.e() != r8.f()) goto L17;
        HatEffectData.HatState r9 = r8.d();
        HatEffectData.HatState r10 = HatEffectData.HatState.OBTAIN_HAT;
        if (r9 != r10) goto L15;
    L16:
        return true;
    L15:
        if (r8.d() != r10) goto L17;
    L4:
        if (r7.e() != r6.f()) goto L9;
        if (r6.d() == HatEffectData.HatState.OBTAIN_HAT) goto L16;
        if (r6.d() == HatEffectData.HatState.UPGRADE_HAT) goto L16;
        goto L9
    }

    @Nullable
    public final String lf(long r7) {
        HatEffectData r0 = this.h;
        boolean r1 = true;
        if (r0 == null) goto L14;
        if (r0 != null) goto L6;
    L8:
        boolean r2 = false;
    L9:
        if (r2 == false) goto L14;
        HatEffectData r8 = this.h;
        if (r8 == null) goto L26;
        int r9 = r8.a();
        return CalculatorStyleManager.INSTANCE.getHatUrl(r9);
    L26:
        return null;
    L6:
        if (r0.f() != r7) goto L8;
        r2 = true;
    L14:
        HatEffectData r3 = this.i;
        if (r3 == null) goto L27;
        if (r3 != null) goto L18;
    L20:
        r1 = false;
    L21:
        if (r1 == false) goto L28;
        HatEffectData r10 = this.i;
        if (r10 == null) goto L29;
        int r11 = r10.a();
        return CalculatorStyleManager.INSTANCE.getHatUrl(r11);
    L29:
        return null;
    L28:
        return null;
    L18:
        if (r3.f() != r7) goto L20;
    L27:
        return null;
    }

    public final void mf() {
        com.yy.hiyo.channel.cbase.channelhiido.a.a.Y1(this.j);
    }

    public final void nf() {
        this.i = null;
        this.h = null;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.h = null;
        this.i = null;
    }

    public final void pf(@NotNull List<CharmValue> r11, @NotNull ArrayList<g> r12, @Nullable String r13) {
        Intrinsics.checkNotNullParameter(r11, "charmValueList");
        Intrinsics.checkNotNullParameter(r12, "roomCharmValueList");
        if (r13 == null) goto L5;
        this.j = r13;
    L5:
        ChannelDefine.h(getChannel().R2().yf().mode);
        Iterator<CharmValue> r14 = r11.iterator();
        HatEffectData r0 = null;
        HatEffectData r1 = null;
    L7:
        if (r14.hasNext() == false) goto L20;
        CharmValue r2 = r14.next();
        Long r3 = r2.uid;
        Intrinsics.checkNotNullExpressionValue(r3, "value.uid");
        if (r3.longValue() <= 0) goto L7;
        Integer r4 = r2.hat_new_level;
        Intrinsics.checkNotNullExpressionValue(r4, "value.hat_new_level");
        if (r4.intValue() <= 0) goto L7;
        Integer r5 = r2.sex;
        int r6 = ESex.kSexMale.getValue();
        if (r5 == null) goto L18;
        if (r5.intValue() != r6) goto L18;
        r0 = new HatEffectData();
        Long r7 = r2.uid;
        Intrinsics.checkNotNullExpressionValue(r7, "value.uid");
        r0.l(r7.longValue());
        Integer r8 = r2.hat_effect_id;
        Intrinsics.checkNotNullExpressionValue(r8, "value.hat_effect_id");
        r0.g(r8.intValue());
        Integer r9 = r2.hat_old_level;
        Intrinsics.checkNotNullExpressionValue(r9, "value.hat_old_level");
        r0.i(r9.intValue());
        Integer r10 = r2.hat_new_level;
        Intrinsics.checkNotNullExpressionValue(r10, "value.hat_new_level");
        r0.h(r10.intValue());
        Long r15 = r2.seat;
        Intrinsics.checkNotNullExpressionValue(r15, "value.seat");
        r0.k(r15.longValue());
    L18:
        r1 = new HatEffectData();
        Long r16 = r2.uid;
        Intrinsics.checkNotNullExpressionValue(r16, "value.uid");
        r1.l(r16.longValue());
        Integer r17 = r2.hat_effect_id;
        Intrinsics.checkNotNullExpressionValue(r17, "value.hat_effect_id");
        r1.g(r17.intValue());
        Integer r18 = r2.hat_old_level;
        Intrinsics.checkNotNullExpressionValue(r18, "value.hat_old_level");
        r1.i(r18.intValue());
        Integer r19 = r2.hat_new_level;
        Intrinsics.checkNotNullExpressionValue(r19, "value.hat_new_level");
        r1.h(r19.intValue());
        Long r20 = r2.seat;
        Intrinsics.checkNotNullExpressionValue(r20, "value.seat");
        r1.k(r20.longValue());
        goto L7
    L20:
        if (this.h != null) goto L23;
        this.h = new HatEffectData();
    L23:
        if (this.i != null) goto L25;
        this.i = new HatEffectData();
    L25:
        HatEffectData r110 = this.h;
        if (r110 == null) goto L29;
        if (r0 == null) goto L29;
        jf(r0, r110);
        this.h = r0;
    L29:
        HatEffectData r111 = this.i;
        if (r111 == null) goto L33;
        if (r1 == null) goto L33;
        jf(r1, r111);
        this.i = r1;
    L33:
        Iterator<g> r112 = r12.iterator();
    L35:
        if (r112.hasNext() == false) goto L47;
        g r21 = r112.next();
        if (r0 != null) goto L39;
    L41:
        if (r1 != null) goto L43;
    L45:
        r21.p(false);
        r21.s(null);
    L46:
        Intrinsics.checkNotNullExpressionValue(r21, "value");
        r21.q(kf(r0, r21, r1));
        goto L35
    L43:
        if (r21.e() != r1.f()) goto L45;
        r21.p(true);
        r21.s(r1);
        goto L46
    L39:
        if (r21.e() != r0.f()) goto L41;
        r21.p(true);
        r21.s(r0);
        goto L46
    L47:
        getChannel().Q2().Z9();
        getChannel().Q2().i9(r12);
    }
}
