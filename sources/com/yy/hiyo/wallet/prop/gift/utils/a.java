package com.yy.hiyo.wallet.prop.gift.utils;

import android.text.TextUtils;
import com.live.party.R;
import com.yy.base.utils.x0;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.d;
import com.yy.hiyo.wallet.base.revenue.gift.bean.g;
import com.yy.hiyo.wallet.base.revenue.gift.bean.i;
import com.yy.hiyo.wallet.base.revenue.prop.bean.c;
import com.yy.mobile.framework.revenuesdk.gift.bean.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    private final GiftItemInfo d(f r6) {
        GiftItemInfo r0 = new GiftItemInfo();
        r0.setPropsId(r6.h());
        r0.setName(r6.f());
        r0.setType(r6.i());
        r0.setAppId(r6.a());
        r0.setVisible(r6.l());
        r0.setUsable(r6.j());
        List<f.c> r1 = r6.g();
        ArrayList r2 = new ArrayList(r.w(r1, 10));
        Iterator<T> r3 = r1.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        f.c r4 = (f.c) r3.next();
        r2.add(a.e(r4));
        goto L4
    L6:
        r0.setPricingList(new ArrayList(r2));
        r0.expand = r6.d();
        r0.setDesc(r6.c());
        return r0;
    }

    private final GiftItemInfo.Pricing e(f.c r4) {
        GiftItemInfo.Pricing r0 = new GiftItemInfo.Pricing();
        r0.setCurrencyAmount((int) r4.a());
        r0.setCurrencyType(r4.b());
        r0.setUserTypeLimit(r4.c());
        return r0;
    }

    @Nullable
    public final com.yy.hiyo.wallet.base.revenue.gift.param.a a(@NotNull d r23, @Nullable com.yy.hiyo.wallet.base.revenue.prop.bean.a r24) {
        Intrinsics.checkNotNullParameter(r23, "info");
        g r1 = r23.h();
        Intrinsics.checkNotNullExpressionValue(r1, "info.giftBroInfo");
        c r3 = r23.e();
        i r4 = r23.o();
        if (r24 == null) goto L6;
        GiftItemInfo r5 = r24.d;
        if (r5 == null) goto L6;
    L8:
        if (r5 != null) goto L10;
        String r7 = "";
    L12:
        if (r23.e() == null) goto L22;
        GiftItemInfo r8 = r23.p();
        if (r8 == null) goto L17;
        c r9 = r23.e();
        Intrinsics.e(r9);
        String r10 = r8.getGradeIcon(String.valueOf(r9.j));
        if (r10 == null) goto L17;
    L19:
        if (TextUtils.isEmpty(r10) == true) goto L22;
        r7 = r10;
    L17:
        r10 = "";
    L22:
        if (r4 != null) goto L24;
    L26:
        boolean r11 = false;
    L27:
        if (r4 == null) goto L29;
        int r6 = r4.b();
    L30:
        String r12 = r1.f();
        long r13 = r1.g();
        long r14 = com.yy.hiyo.wallet.base.revenue.gift.c.o(r5);
        long r17 = -1;
        if (r1.h() != null) goto L33;
    L35:
        if (r5 != null) goto L37;
    L39:
        boolean r15 = false;
    L40:
        if (r15 == false) goto L54;
        com.yy.hiyo.wallet.base.revenue.gift.bean.b r16 = r5.getAmbienceInfo();
        if (r16 == null) goto L44;
        long r18 = r16.a();
    L45:
        c r2 = r23.e();
        if (r2 == null) goto L48;
        int r19 = r2.Q;
    L50:
        if (r18 <= 0) goto L54;
        GiftItemInfo r110 = r5;
        String r21 = "";
        long r20 = ((long) r19) % r18;
        if (r20 <= 0) goto L55;
        r17 = r18 - r20;
    L55:
        long r22 = r17;
        com.yy.hiyo.wallet.base.revenue.gift.param.a.b r25 = com.yy.hiyo.wallet.base.revenue.gift.param.a.n().E(r1.j()).D(r1.m());
        if (r3 != null) goto L58;
        String r26 = r21;
    L59:
        com.yy.hiyo.wallet.base.revenue.gift.param.a.b r27 = r25.C(r26);
        if (r3 == null) goto L62;
        int r28 = r3.p;
    L63:
        com.yy.hiyo.wallet.base.revenue.gift.param.a.b r29 = r27.p(r28).B(r13).A(r12);
        if (r24 == null) goto L66;
        int r0 = r24.b;
    L67:
        com.yy.hiyo.wallet.base.revenue.gift.param.a.b r30 = r29.t(r0).v(r1.e()).x(r14).s(r6).z(r11).G((int) r22).u(r7);
        if (r3 != null) goto L70;
        String r31 = r21;
    L71:
        com.yy.hiyo.wallet.base.revenue.gift.param.a.b r32 = r30.y(r31);
        if (r110 == null) goto L74;
        int r33 = r110.getType();
    L75:
        com.yy.hiyo.wallet.base.revenue.gift.param.a.b r34 = r32.F(r33);
        if (r110 == null) goto L78;
        int r35 = r110.getCharmValue();
    L79:
        com.yy.hiyo.wallet.base.revenue.gift.param.a.b r36 = r34.r(r35);
        if (r110 == null) goto L82;
        String r37 = r110.getName();
    L84:
        return r36.w(r37).q();
    L82:
        r37 = r21;
        goto L84
    L78:
        r35 = 0;
        goto L79
    L74:
        r33 = -1;
        goto L75
    L70:
        r31 = r3.g;
        goto L71
    L66:
        r0 = r1.c();
        goto L67
    L62:
        r28 = 0;
        goto L63
    L58:
        r26 = r3.a;
        goto L59
    L48:
        r19 = 0;
        goto L50
    L44:
        r18 = 0;
    L54:
        r110 = r5;
        r21 = "";
        goto L55
    L37:
        if (r5.getType() != 31) goto L39;
        r15 = true;
        goto L40
    L33:
        if (r1.h().size() <= 1) goto L35;
        r12 = x0.k(R.string.tips_recv_all);
        r13 = -1;
        goto L35
    L29:
        r6 = 0;
        goto L30
    L24:
        if (r4.d() == false) goto L26;
        r11 = true;
        goto L27
    L10:
        r7 = r5.getStaticIcon();
    L6:
        r5 = r23.p();
        goto L8
    }

    @NotNull
    public final GiftInfo b(@NotNull com.yy.mobile.framework.revenuesdk.gift.callbackresult.d r5) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        GiftInfo r0 = new GiftInfo();
        r0.setCmd(r5.b());
        r0.setUid(r5.n());
        r0.setSeq(r5.l());
        r0.setResult(r5.k());
        r0.setAppId(r5.a());
        r0.setUsedChannel(r5.p());
        r0.setExpand(r5.e());
        r0.setCountryCode(r5.d());
        r0.setLanguage(r5.g());
        r0.setLiveCategoryId(r5.h());
        r0.setUrlPrefix(r5.o());
        r0.setSpecialList(r5.m());
        r0.setMd5Version(r5.i());
        r0.setCompress(r5.c());
        List<f> r6 = r5.j();
        ArrayList r1 = new ArrayList(r.w(r6, 10));
        Iterator<T> r7 = r6.iterator();
    L4:
        if (r7.hasNext() == false) goto L6;
        f r2 = (f) r7.next();
        r1.add(a.d(r2));
        goto L4
    L6:
        r0.parse(r1);
        return r0;
    }

    @NotNull
    public final GiftInfo c(@NotNull com.yy.mobile.framework.revenuesdk.gift.callbackresult.f r5) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        GiftInfo r0 = new GiftInfo();
        r0.setCmd(r5.b());
        r0.setUid(r5.m());
        r0.setSeq(r5.k());
        r0.setResult(r5.j());
        r0.setAppId(r5.a());
        r0.setUsedChannel(r5.o());
        r0.setExpand(r5.e());
        r0.setCountryCode(r5.d());
        r0.setLanguage(r5.f());
        r0.setLiveCategoryId(r5.g());
        r0.setUrlPrefix(r5.n());
        r0.setSpecialList(r5.l());
        r0.setMd5Version(r5.h());
        r0.setCompress(r5.c());
        List<f> r6 = r5.i();
        ArrayList r1 = new ArrayList(r.w(r6, 10));
        Iterator<T> r7 = r6.iterator();
    L4:
        if (r7.hasNext() == false) goto L6;
        f r2 = (f) r7.next();
        r1.add(a.d(r2));
        goto L4
    L6:
        r0.parse(r1);
        return r0;
    }
}
