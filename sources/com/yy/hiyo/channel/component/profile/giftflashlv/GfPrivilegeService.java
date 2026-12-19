package com.yy.hiyo.channel.component.profile.giftflashlv;

import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.bean.e0;
import com.yy.hiyo.channel.base.bean.g0;
import com.yy.hiyo.channel.base.service.n0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import moneycom.yy.hiyo.proto.EPrizeType;
import net.ihago.money.api.privilege.GELevelConf;
import net.ihago.money.api.privilege.GiftDiamondLevelConf;
import net.ihago.money.api.privilege.GiftEffectConf;
import net.ihago.money.api.privilege.PrivilegeNotify;
import net.ihago.money.api.privilege.UpSeatUserHat;
import net.ihago.money.api.privilege.Uri;
import net.ihago.money.api.privilege.UserHatChange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class GfPrivilegeService implements n0 {

    @NotNull
    public static final a i = null;

    @NotNull
    private final com.yy.hiyo.channel.component.profile.giftflashlv.a a;

    @NotNull
    private final Map<Long, List<e0>> b;

    @Nullable
    private n0.a c;

    @NotNull
    private final Map<Long, List<Long>> d;
    private long f;
    private long g;

    @NotNull
    private final List<Function1<g0, Unit>> h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        i = new a(null);
    }

    public GfPrivilegeService() {
        this.a = new com.yy.hiyo.channel.component.profile.giftflashlv.a();
        this.b = new LinkedHashMap();
        this.d = new LinkedHashMap();
        this.f = 300;
        this.h = new ArrayList();
    }

    public static final /* synthetic */ void b(GfPrivilegeService r0, GiftEffectConf r1, List r2) {
        r0.h(r1, r2);
    }

    public static final /* synthetic */ Map c(GfPrivilegeService r0) {
        return r0.b;
    }

    public static final /* synthetic */ Map d(GfPrivilegeService r0) {
        return r0.d;
    }

    public static final /* synthetic */ void e(GfPrivilegeService r0, PrivilegeNotify r1) {
        r0.n(r1);
    }

    public static final /* synthetic */ void f(GfPrivilegeService r0, long r1) {
        r0.f = r1;
    }

    private final void h(GiftEffectConf r20, List<GiftDiamondLevelConf> r21) {
        ArrayList r1 = new ArrayList();
        List<GELevelConf> r2 = r20.lv_confs;
        Intrinsics.checkNotNullExpressionValue(r2, "conf.lv_confs");
        Iterator r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L18;
        GELevelConf r4 = (GELevelConf) r3.next();
        Long r5 = r20.id;
        Intrinsics.checkNotNullExpressionValue(r5, "conf.id");
        long r7 = r5.longValue();
        Long r6 = r4.level;
        Intrinsics.checkNotNullExpressionValue(r6, "lv.level");
        long r9 = r6.longValue();
        String r11 = r4.banner_bg_url;
        Intrinsics.checkNotNullExpressionValue(r11, "lv.banner_bg_url");
        String r12 = r4.wipe_url;
        Intrinsics.checkNotNullExpressionValue(r12, "lv.wipe_url");
        String r13 = r4.send_user_bg_url;
        Intrinsics.checkNotNullExpressionValue(r13, "lv.send_user_bg_url");
        String r14 = r4.common_effect_bg_url;
        Intrinsics.checkNotNullExpressionValue(r14, "lv\n                .common_effect_bg_url");
        String r15 = r4.image;
        Intrinsics.checkNotNullExpressionValue(r15, "lv.image");
        Boolean r8 = r4.is_large;
        Intrinsics.checkNotNullExpressionValue(r8, "lv.is_large");
        boolean r16 = r8.booleanValue();
        Iterator<T> r10 = r21.iterator();
    L7:
        if (r10.hasNext() == false) goto L12;
        Object r17 = r10.next();
        Iterator r18 = r3;
        if (Intrinsics.c(((GiftDiamondLevelConf) r17).level, r4.level) == true) goto L13;
        r3 = r18;
    L13:
        GiftDiamondLevelConf r19 = (GiftDiamondLevelConf) r17;
        if (r19 == null) goto L16;
        Long r110 = r19.diamond;
    L17:
        r1.add(new e0(r7, r9, r11, r12, r13, r14, r15, r16, r110));
        r3 = r18;
        goto L4
    L16:
        r110 = null;
        goto L17
    L12:
        r18 = r3;
        r17 = null;
        goto L13
    L18:
        Map<Long, List<e0>> r22 = this.b;
        Long r0 = r20.id;
        Intrinsics.checkNotNullExpressionValue(r0, "conf.id");
        r22.put(r0, r1);
    }

    private final e0 i(List<e0> r8, long r9) {
        e0 r0 = null;
        if (r8 == null) goto L21;
        Iterator<T> r10 = r8.iterator();
    L6:
        if (r10.hasNext() == false) goto L21;
        e0 r1 = (e0) r10.next();
        Long r2 = r1.b();
        long r3 = 0;
        if (r2 == null) goto L10;
        long r5 = r2.longValue();
    L12:
        if (r5 <= r9) goto L13;
        if (r0 == null) goto L6;
        Long r4 = r1.b();
        if (r4 == null) goto L19;
        r3 = r4.longValue();
    L19:
        if (r3 <= r9) goto L6;
        m.l("GfPrivilegeService", "giftFlashEffect " + r0, new Object[0]);
        goto L21
    L13:
        r0 = r1;
        goto L6
    L10:
        r5 = 0;
    L21:
        return r0;
    }

    private final void l(g0 r3) {
        Iterator<T> r0 = this.h.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((Function1) r0.next()).invoke(r3);
        goto L4
    }

    private final void n(PrivilegeNotify r21) {
        if (r21.uri.getValue() != Uri.UriPrivilegeUpdate.getValue()) goto L11;
        Integer r2 = r21.privilege_update.privilege_type;
        int r3 = EPrizeType.EPrizeGiftEffect.getValue();
        if (r2 != null) goto L8;
        return;
    L8:
        if (r2.intValue() != r3) goto L21;
        Map<Long, List<Long>> r4 = this.d;
        Long r5 = r21.privilege_update.uid;
        Intrinsics.checkNotNullExpressionValue(r5, "notify.privilege_update.uid");
        List<Long> r6 = r21.privilege_update.ids;
        Intrinsics.checkNotNullExpressionValue(r6, "notify.privilege_update.ids");
        r4.put(r5, r6);
        m.l("GfPrivilegeService", "initGFConfigs updateUserGFId  uid " + r21.privilege_update.uid + " ids" + r21.privilege_update.ids, new Object[0]);
        return;
    L21:
        return;
    L11:
        if (r21.uri.getValue() != Uri.UriUpSeatUserHat.getValue()) goto L17;
        UpSeatUserHat r1 = r21.up_seat_hat;
        if (r1 == null) goto L23;
        String r11 = r1.version;
        Intrinsics.checkNotNullExpressionValue(r11, "it.version");
        Long r7 = r1.uid;
        Intrinsics.checkNotNullExpressionValue(r7, "it.uid");
        long r12 = r7.longValue();
        Long r8 = r1.hat_id;
        Intrinsics.checkNotNullExpressionValue(r8, "it.hat_id");
        long r14 = r8.longValue();
        Long r9 = r1.expire_ts;
        Intrinsics.checkNotNullExpressionValue(r9, "it.expire_ts");
        long r16 = r9.longValue();
        String r10 = r1.cid;
        Intrinsics.checkNotNullExpressionValue(r10, "it.cid");
        Boolean r13 = r1.show_hat;
        Intrinsics.checkNotNullExpressionValue(r13, "it.show_hat");
        g0 r15 = new g0(r11, r12, r14, r16, r10, r13.booleanValue());
    L15:
        l(r15);
        return;
    L23:
        return;
    L17:
        if (r21.uri.getValue() != Uri.UriUserHatChange.getValue()) goto L25;
        UserHatChange r17 = r21.user_hat_change;
        if (r17 == null) goto L26;
        String r18 = r17.version;
        Intrinsics.checkNotNullExpressionValue(r18, "it.version");
        Long r19 = r17.uid;
        Intrinsics.checkNotNullExpressionValue(r19, "it.uid");
        long r110 = r19.longValue();
        Long r20 = r17.hat_id;
        Intrinsics.checkNotNullExpressionValue(r20, "it.hat_id");
        long r111 = r20.longValue();
        Long r22 = r17.expire_ts;
        Intrinsics.checkNotNullExpressionValue(r22, "it.expire_ts");
        long r112 = r22.longValue();
        String r23 = r17.cid;
        Intrinsics.checkNotNullExpressionValue(r23, "it.cid");
        Boolean r24 = r17.show_hat;
        Intrinsics.checkNotNullExpressionValue(r24, "it.show_hat");
        r15 = new g0(r18, r110, r111, r112, r23, r24.booleanValue());
        goto L15
    L26:
        return;
    }

    private final void p() {
        this.a.b(new GfPrivilegeService$reqGFConfig$1(this));
    }

    @Override // com.yy.hiyo.channel.base.service.n0
    @Nullable
    public e0 G5(long r11, long r13) {
        if (this.c != null) goto L7;
        m.d("GfPrivilegeService", "getGFConfigByUid mCallback is null", new Object[0]);
        return null;
    L7:
        if ((System.currentTimeMillis() - this.g) < (this.f * ((long) 1000))) goto L10;
        n0.a r0 = this.c;
        Intrinsics.e(r0);
        Nn(r0.a());
    L10:
        if (this.d.containsKey(Long.valueOf(r11)) == false) goto L26;
        List<Long> r1 = this.d.get(Long.valueOf(r11));
        if (r1 == null) goto L19;
        ArrayList r4 = new ArrayList();
        Iterator<T> r2 = r1.iterator();
    L15:
        if (r2.hasNext() == false) goto L20;
        Object r5 = r2.next();
        if (this.b.keySet().contains(Long.valueOf(((Number) r5).longValue())) == false) goto L15;
        r4.add(r5);
    L20:
        if (r4 == null) goto L22;
        int r3 = r4.size();
    L23:
        if (r3 <= 0) goto L26;
        Map<Long, List<e0>> r12 = this.b;
        Intrinsics.e(r4);
        return i(r12.get(r4.get(0)), r13);
    L22:
        r3 = 0;
        goto L23
    L19:
        r4 = null;
    L26:
        m.l("GfPrivilegeService", "getGFConfigByUid uid" + r11 + ", amound" + r13 + "  userGfIdRefreshTime " + this.g + " return null ", new Object[0]);
        return null;
    }

    @Override // com.yy.hiyo.channel.base.service.n0
    public void Nn(@NotNull List<Long> r9) {
        Intrinsics.checkNotNullParameter(r9, "uids");
        m.l("GfPrivilegeService", "reqSeatUsersGFId uid " + r9, new Object[0]);
        final ArrayList r0 = new ArrayList();
        Iterator<T> r10 = r9.iterator();
    L4:
        if (r10.hasNext() == false) goto L11;
        Object r2 = r10.next();
        if (((Number) r2).longValue() <= 0) goto L8;
        boolean r3 = true;
    L9:
        if (r3 == false) goto L4;
        r0.add(r2);
        goto L4
    L8:
        r3 = false;
        goto L9
    L11:
        this.g = System.currentTimeMillis();
        this.a.c(r0, new GfPrivilegeService$reqUsersGFId$1(this, r0));
    }

    @Override // com.yy.hiyo.channel.base.service.n0
    public void hr(@NotNull Function1<? super g0, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.h.add(r2);
    }

    @Override // com.yy.hiyo.channel.base.service.n0
    public void onDestroy() {
        m.l("GfPrivilegeService", "onDestroy", new Object[0]);
        this.a.e();
        this.h.clear();
        this.b.clear();
        this.d.clear();
        this.c = null;
        this.g = 0;
        this.f = 300;
    }

    @Override // com.yy.hiyo.channel.base.service.n0
    public void yK(@NotNull n0.a r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        this.c = r3;
        m.l("GfPrivilegeService", "initGFConfigs", new Object[0]);
        this.a.d(new GfPrivilegeService$initGFConfigs$1(this));
        p();
    }
}
