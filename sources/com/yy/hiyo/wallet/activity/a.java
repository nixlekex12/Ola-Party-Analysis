package com.yy.hiyo.wallet.activity;

import android.text.TextUtils;
import android.util.LruCache;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.huawei.hms.actions.SearchIntents;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.r;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import com.yy.hiyo.wallet.base.action.ActivityActionList;
import com.yy.hiyo.wallet.base.action.GiftPanelAction;
import com.yy.hiyo.wallet.base.action.RoomActivityAction;
import com.yy.hiyo.wallet.base.action.RoomActivityActionList;
import com.yy.hiyo.wallet.base.action.RoomRightBannerNotify;
import com.yy.hiyo.wallet.base.action.WalletBannerAction;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftDesResponse;
import com.yy.hiyo.wallet.base.revenue.proto.RevenueProtoRes;
import com.yy.hiyo.wallet.pay.PayUtils;
import com.yy.webservice.event.JsEvent;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import javax.annotation.Nonnull;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import net.ihago.money.api.appconfigcenter.ActivityBannerInfo;
import net.ihago.money.api.appconfigcenter.ActivityBannerNotify;
import net.ihago.money.api.appconfigcenter.ActivityConfigPush;
import net.ihago.money.api.appconfigcenter.BannerNotifyCmd;
import net.ihago.money.api.appconfigcenter.BubbleNotify;
import net.ihago.money.api.appconfigcenter.GetActivityBannerInfoReq;
import net.ihago.money.api.appconfigcenter.GetActivityBannerInfoRsp;
import net.ihago.money.api.appconfigcenter.GetGiftPanelBannerInfoReq;
import net.ihago.money.api.appconfigcenter.GetGiftPanelBannerInfoRsp;
import net.ihago.money.api.appconfigcenter.GetRoomRightBannerInfoReq;
import net.ihago.money.api.appconfigcenter.GetRoomRightBannerInfoRsp;
import net.ihago.money.api.appconfigcenter.GetSpinachListBannersReq;
import net.ihago.money.api.appconfigcenter.GetSpinachListBannersRsp;
import net.ihago.money.api.appconfigcenter.InfoCode;
import net.ihago.money.api.appconfigcenter.PushUri;
import net.ihago.money.api.appconfigcenter.RetCode;
import net.ihago.money.api.appconfigcenter.RoomDynamicBannerGift;
import net.ihago.money.api.appconfigcenter.RoomDynamicBannerGiftAndBubble;
import net.ihago.money.api.appconfigcenter.RoomDynamicBannerShake;
import net.ihago.money.api.gameuser.GetGameInfoReq;
import net.ihago.money.api.gameuser.GetGameInfoRes;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public class a implements com.yy.hiyo.wallet.activity.f {
    private static int k;
    private LruCache<String, com.yy.hiyo.wallet.base.action.b<GiftPanelAction>> a;
    private LruCache<String, com.yy.hiyo.wallet.base.action.b<WalletBannerAction>> b;
    private LruCache<String, com.yy.hiyo.wallet.base.action.b<RoomActivityActionList>> c;
    private LruCache<String, com.yy.hiyo.wallet.base.action.b<ActivityActionList>> d;
    private LruCache<String, ActivityBannerInfo> f;
    private Set<com.yy.hiyo.wallet.base.e.a> g;
    private com.yy.hiyo.wallet.base.e.c h;
    private com.yy.hiyo.wallet.base.e.b i;
    private com.yy.hiyo.proto.callback.f j;

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.activity.a$a, reason: collision with other inner class name */
    class RunnableC2441a implements Runnable {
        final /* synthetic */ a a;

        RunnableC2441a(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.n(this.a) == null) goto L6;
            a.n(this.a).refreshData();
            return;
        }
    }

    class b extends com.yy.hiyo.wallet.activity.g<GetGiftPanelBannerInfoRsp> {
        final /* synthetic */ String h;
        final /* synthetic */ com.yy.hiyo.wallet.base.action.c i;
        final /* synthetic */ String j;
        final /* synthetic */ com.yy.base.callback.a k;
        final /* synthetic */ a l;

        b(a r1, String r2, long r3, String r5, com.yy.hiyo.wallet.base.action.c r6, String r7, com.yy.base.callback.a r8) {
            this.l = r1;
            this.h = r5;
            this.i = r6;
            this.j = r7;
            this.k = r8;
            super(r2, r3);
        }

        private void B(GiftPanelAction r4) {
            m.l("ActivityModel", "fetchGiftActivities updateData %s", new Object[]{r4});
            if (r4 == null) goto L5;
            com.yy.hiyo.wallet.base.action.b r0 = new com.yy.hiyo.wallet.base.action.b();
            r0.d = r4;
            r0.a = this.h;
            r0.c = this.i;
            a.b(this.l).put(this.j, r0);
        L6:
            a.c(this.l);
            com.yy.base.callback.a r1 = this.k;
            if (r1 == null) goto L10;
            r1.onResponse(r4);
            return;
        L10:
            return;
        L5:
            a.b(this.l).remove(this.j);
            goto L6
        }

        protected void A(@NotNull GetGiftPanelBannerInfoRsp r1) {
            B(GiftPanelAction.from(r1.info));
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r1, int r2) {
            super.u(r1, r2);
            B(null);
        }

        @Override // com.yy.hiyo.wallet.activity.g
        protected /* bridge */ /* synthetic */ boolean x(@Nonnull AndroidMessage r1, long r2) {
            return z((GetGiftPanelBannerInfoRsp) r1, r2);
        }

        @Override // com.yy.hiyo.wallet.activity.g
        protected /* bridge */ /* synthetic */ void y(@NotNull AndroidMessage r1) {
            A((GetGiftPanelBannerInfoRsp) r1);
        }

        protected boolean z(@Nonnull GetGiftPanelBannerInfoRsp r4, long r5) {
            if (r4.sequence.longValue() == r5) goto L5;
        L11:
            return false;
        L5:
            if (r4.ret_code.intValue() != RetCode.Ok.getValue()) goto L11;
            if (r4.info_code.intValue() != InfoCode.Has.getValue()) goto L11;
            if (r4.info.__isDefaultInstance() == true) goto L11;
            return true;
        }
    }

    class c extends com.yy.hiyo.wallet.activity.g<GetRoomRightBannerInfoRsp> {
        final /* synthetic */ String h;
        final /* synthetic */ com.yy.hiyo.wallet.base.action.c i;
        final /* synthetic */ String j;
        final /* synthetic */ com.yy.base.callback.a k;
        final /* synthetic */ a l;

        c(a r1, String r2, long r3, String r5, com.yy.hiyo.wallet.base.action.c r6, String r7, com.yy.base.callback.a r8) {
            this.l = r1;
            this.h = r5;
            this.i = r6;
            this.j = r7;
            this.k = r8;
            super(r2, r3);
        }

        private void B(RoomActivityActionList r4) {
            m.l("ActivityModel", "fetchRoomActivities updateData %s", new Object[]{r4});
            if (r4 != null) goto L5;
        L7:
            a.p(this.l).remove(this.j);
        L8:
            a.q(this.l);
            com.yy.base.callback.a r0 = this.k;
            if (r0 == null) goto L12;
            r0.onResponse(r4);
            return;
        L12:
            return;
        L5:
            if (r.f(r4.list) == true) goto L7;
            com.yy.hiyo.wallet.base.action.b r1 = new com.yy.hiyo.wallet.base.action.b();
            r1.d = r4;
            r1.a = this.h;
            r1.c = this.i;
            a.p(this.l).put(this.j, r1);
            goto L8
        }

        protected void A(@Nonnull GetRoomRightBannerInfoRsp r4) {
            m.l("ActivityModel", "fetchRoomActivities onSuccess", new Object[0]);
            B(RoomActivityActionList.from(r4));
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r3, int r4) {
            super.u(r3, r4);
            m.l("ActivityModel", "fetchRoomActivities onError reason=%s, code=%d", new Object[]{r3, Integer.valueOf(r4)});
            B(null);
        }

        @Override // com.yy.hiyo.wallet.activity.g
        protected /* bridge */ /* synthetic */ boolean x(@NonNull AndroidMessage r1, long r2) {
            return z((GetRoomRightBannerInfoRsp) r1, r2);
        }

        @Override // com.yy.hiyo.wallet.activity.g
        protected /* bridge */ /* synthetic */ void y(@Nonnull AndroidMessage r1) {
            A((GetRoomRightBannerInfoRsp) r1);
        }

        protected boolean z(@NonNull GetRoomRightBannerInfoRsp r1, long r2) {
            if (r1.ret_code.intValue() != RetCode.Ok.getValue()) goto L5;
            return true;
        L5:
            return false;
        }
    }

    class d extends com.yy.hiyo.wallet.base.revenue.proto.a.c {
        final /* synthetic */ com.yy.appbase.callback.b c;
        final /* synthetic */ a d;

        d(a r1, com.yy.appbase.callback.b r2) {
            this.d = r1;
            this.c = r2;
        }

        public static /* synthetic */ void c(d r0, RevenueProtoRes r1, com.yy.appbase.callback.b r2) {
            r0.d(r1, r2);
        }

        private /* synthetic */ void d(RevenueProtoRes r2, com.yy.appbase.callback.b r3) {
            a.s(this.d, r2, r3);
        }

        @Override // com.yy.base.okhttp.callback.a
        public void a(com.hiyo.grace.g r3, Exception r4, int r5) {
            m.c("ActivityModel", "requestRechargeListAsync", r4, new Object[0]);
            String r6 = r4.getMessage();
            this.c.W8(-1, r6, new Object[0]);
        }

        @Override // com.yy.base.okhttp.callback.a
        public /* bridge */ /* synthetic */ void b(Object r1, int r2) {
            e((RevenueProtoRes) r1, r2);
        }

        public void e(final RevenueProtoRes r3, int r4) {
            m.l("ActivityModel", "requestRechargeListAsync onResponse: %s", new Object[]{r3});
            if (u.O() == false) goto L5;
            final com.yy.appbase.callback.b r5 = this.c;
            u.q(new com.yy.hiyo.wallet.activity.b(this, r3, r5));
            return;
        L5:
            a.s(this.d, r3, this.c);
        }
    }

    class e extends com.yy.hiyo.wallet.activity.g<GetActivityBannerInfoRsp> {
        final /* synthetic */ int h;
        final /* synthetic */ String i;
        final /* synthetic */ com.yy.hiyo.wallet.base.action.c j;
        final /* synthetic */ String k;
        final /* synthetic */ com.yy.base.callback.a l;
        final /* synthetic */ a m;

        e(a r1, String r2, long r3, int r5, String r6, com.yy.hiyo.wallet.base.action.c r7, String r8, com.yy.base.callback.a r9) {
            this.m = r1;
            this.h = r5;
            this.i = r6;
            this.j = r7;
            this.k = r8;
            this.l = r9;
            super(r2, r3);
        }

        private void B(ActivityActionList r8, int r9) {
            if (r8 != null) goto L5;
        L7:
            m.l("ActivityModel", "fetchActivityBannerInfo, remove cacheKey:%s  location:%s", new Object[]{this.k, Integer.valueOf(r9)});
            a.t(this.m).remove(this.k);
        L8:
            a.u(this.m);
            com.yy.base.callback.a r10 = this.l;
            if (r10 == null) goto L12;
            r10.onResponse(r8);
            return;
        L12:
            return;
        L5:
            if (r.f(r8.list) == true) goto L7;
            com.yy.hiyo.wallet.base.action.b r4 = new com.yy.hiyo.wallet.base.action.b();
            r4.d = r8;
            r4.b = r9;
            r4.a = this.i;
            r4.c = this.j;
            a.t(this.m).put(this.k, r4);
            m.l("ActivityModel", "fetchActivityBannerInfo, updateData cacheKey:%s location:%s", new Object[]{this.k, Integer.valueOf(r9)});
            goto L8
        }

        protected void A(@Nonnull GetActivityBannerInfoRsp r2) {
            B(ActivityActionList.from(r2), this.h);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r1, int r2) {
            super.u(r1, r2);
            B(null, this.h);
        }

        @Override // com.yy.hiyo.wallet.activity.g
        protected /* bridge */ /* synthetic */ boolean x(@NonNull AndroidMessage r1, long r2) {
            return z((GetActivityBannerInfoRsp) r1, r2);
        }

        @Override // com.yy.hiyo.wallet.activity.g
        protected /* bridge */ /* synthetic */ void y(@Nonnull AndroidMessage r1) {
            A((GetActivityBannerInfoRsp) r1);
        }

        protected boolean z(@NonNull GetActivityBannerInfoRsp r1, long r2) {
            if (r1.ret_code.intValue() == RetCode.Ok.getValue()) goto L5;
        L7:
            return false;
        L5:
            if (r.f(r1.infos) == true) goto L7;
            return true;
        }
    }

    class f extends k<GetSpinachListBannersRsp> {
        final /* synthetic */ com.yy.base.callback.a g;
        final /* synthetic */ a h;

        f(a r1, String r2, com.yy.base.callback.a r3) {
            this.h = r1;
            this.g = r3;
            super(r2);
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            x((GetSpinachListBannersRsp) r1);
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
            y((GetSpinachListBannersRsp) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r1, int r2) {
            super.u(r1, r2);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void v(@Nullable AndroidMessage r1) {
            x((GetSpinachListBannersRsp) r1);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull AndroidMessage r1, long r2, String r4) {
            y((GetSpinachListBannersRsp) r1, r2, r4);
        }

        public void x(@Nullable GetSpinachListBannersRsp r2) {
            super.v(r2);
            ActivityActionList r3 = ActivityActionList.from(r2);
            com.yy.base.callback.a r0 = this.g;
            if (r0 == null) goto L6;
            r0.onResponse(r3);
            return;
        }

        public void y(@NonNull GetSpinachListBannersRsp r1, long r2, String r4) {
            super.w(r1, r2, r4);
            ActivityActionList r3 = ActivityActionList.from(r1);
            com.yy.base.callback.a r5 = this.g;
            if (r5 == null) goto L6;
            r5.onResponse(r3);
            return;
        }
    }

    class g extends k<GetGameInfoRes> {
        final /* synthetic */ com.yy.base.callback.a g;
        final /* synthetic */ a h;

        g(a r1, com.yy.base.callback.a r2) {
            this.h = r1;
            this.g = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
            x((GetGameInfoRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r2, int r3) {
            super.u(r2, r3);
            m.l("ActivityModel", "reqFloatGameTag onError code %s", new Object[]{Integer.valueOf(r3)});
            this.g.onResponse(null);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull AndroidMessage r1, long r2, String r4) {
            x((GetGameInfoRes) r1, r2, r4);
        }

        public void x(@NonNull GetGameInfoRes r1, long r2, String r4) {
            super.w(r1, r2, r4);
            m.l("ActivityModel", "reqFloatGameTag onResponse code %s", new Object[]{Long.valueOf(r2)});
            this.g.onResponse(r1);
        }
    }

    class h extends k<GetActivityBannerInfoRsp> {
        final /* synthetic */ Function1 g;
        final /* synthetic */ int h;
        final /* synthetic */ a i;

        h(a r1, Function1 r2, int r3) {
            this.i = r1;
            this.g = r2;
            this.h = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            x((GetActivityBannerInfoRsp) r1);
        }

        @Override // com.yy.hiyo.proto.callback.d
        public long j() {
            return 0;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r3, int r4) {
            super.u(r3, r4);
            m.l("ActivityModel", "getWalletBannerInfo failed %s, %d", new Object[]{r3, Integer.valueOf(r4)});
            Function1 r5 = this.g;
            if (r5 == null) goto L6;
            r5.invoke(null);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void v(@Nullable AndroidMessage r1) {
            x((GetActivityBannerInfoRsp) r1);
        }

        public void x(@Nullable GetActivityBannerInfoRsp r5) {
            Function1 r0 = this.g;
            if (r0 == null) goto L5;
            r0.invoke(r5);
        L5:
            String r1 = a.v(this.i, this.h);
            a.x(this.i).evictAll();
            if (a.y(this.i, r5) == false) goto L8;
            a.x(this.i).put(r1, r5.info);
            m.l("ActivityModel", "getWalletBannerInfo success has WalletActivityInfo", new Object[0]);
            return;
        L8:
            m.l("ActivityModel", "getWalletBannerInfo success no WalletActivityInfo", new Object[0]);
        }
    }

    class i implements Runnable {
        final /* synthetic */ RoomRightBannerNotify a;
        final /* synthetic */ com.yy.hiyo.wallet.base.action.c b;
        final /* synthetic */ a c;

        i(a r1, RoomRightBannerNotify r2, com.yy.hiyo.wallet.base.action.c r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c.C(this.a.a, this.b, null, true);
        }
    }

    class j implements com.yy.hiyo.proto.callback.f<ActivityConfigPush> {
        final /* synthetic */ a a;

        j(a r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NonNull ActivityConfigPush r5) {
            m.l("ActivityModel", "mActivityConfigPush onNotify", new Object[0]);
            if (r5 == null) goto L27;
            m.l("ActivityModel", "mActivityConfigPush onNotify " + r5.getUriValue(), new Object[0]);
            if (r5.getUriValue() != PushUri.UriRoomDynamicBannerNotify.getValue()) goto L11;
            ActivityBannerNotify r0 = r5.room_dynamic_notify;
            if (r0 == null) goto L40;
            a.d(this.a, r0, r5.header.roomid);
            return;
        L40:
            return;
        L11:
            if (r5.getUriValue() != PushUri.UriRoomDynamicBannerShake.getValue()) goto L15;
            a.e(this.a, r5.room_dynamic_shake);
            return;
        L15:
            if (r5.getUriValue() != PushUri.UriRoomDynamicBannerBubble.getValue()) goto L19;
            a.f(this.a, r5.bubble_notify);
            return;
        L19:
            if (r5.getUriValue() != PushUri.UriRoomDynamicBannerGift.getValue()) goto L23;
            a.h(this.a, r5.room_dynamic_gift);
            return;
        L23:
            if (r5.getUriValue() != PushUri.UriRoomDynamicBannerGiftAndBubble.getValue()) goto L27;
            a.i(this.a, r5.room_dynamic_banner_gift_and_bubble);
            return;
        L27:
            if (com.yy.base.env.m.e == false) goto L29;
            return;
        L29:
            if (d1.g(com.yy.appbase.d.g, false) == false) goto L31;
            return;
        L31:
            if (d1.g("close_channel_bottom_activity", false) == true) goto L46;
            if (r5 != null) goto L35;
            return;
        L35:
            if (r5.getUriValue() != PushUri.UriRoomRightBannerNotify.getValue()) goto L44;
            net.ihago.money.api.appconfigcenter.RoomRightBannerNotify r6 = r5.room_right_notify;
            if (r6 == null) goto L45;
            a.l(this.a, RoomRightBannerNotify.a(r6));
            return;
        L45:
            return;
        L44:
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public String h1() {
            return "net.ihago.money.api.appconfigcenter";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(@NonNull Object r1) {
            a((ActivityConfigPush) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    static {
    }

    public a() {
        this.j = new j(this);
        this.a = new LruCache(16);
        this.b = new LruCache(16);
        this.c = new LruCache(16);
        this.d = new LruCache(16);
        this.f = new LruCache(16);
        com.yy.hiyo.proto.r.o().B(this.j);
    }

    private void A() {
        com.yy.hiyo.wallet.base.action.c r0 = new com.yy.hiyo.wallet.base.action.c(0);
        String r2 = H("", r0, 6);
        ActivityActionList r3 = (ActivityActionList) D(this.d, r2);
        com.yy.hiyo.wallet.base.action.b<ActivityActionList> r4 = new com.yy.hiyo.wallet.base.action.b();
        r4.d = r3;
        r4.a = "";
        r4.c = r0;
        this.d.evictAll();
        this.d.put(r2, r4);
    }

    private <T extends ActivityAction> T D(LruCache<String, com.yy.hiyo.wallet.base.action.b<T>> r1, String r2) {
        com.yy.hiyo.wallet.base.action.b<T> r3 = r1.get(r2);
        if (r3 != null) goto L7;
        return null;
    L7:
        return r3.d;
    }

    private String E(int r4) {
        return r4 + "-" + com.yy.appbase.account.b.n();
    }

    @NonNull
    private static String H(String r3, com.yy.hiyo.wallet.base.action.c r4, int r5) {
        return r3 + "_" + r4.d() + "_" + r4.c() + "_" + r4.b() + "_" + com.yy.appbase.account.b.n() + "_" + r5;
    }

    private void J(BubbleNotify r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        com.yy.hiyo.wallet.base.e.b r0 = this.i;
        if (r0 == null) goto L8;
        r0.b(r2);
        return;
    }

    private void K(RoomDynamicBannerGift r3) {
        if (r3 != null) goto L5;
        m.l("ActivityModel", "handleDynamicBannerGift data is null", new Object[0]);
        return;
    L5:
        com.yy.hiyo.wallet.base.e.b r0 = this.i;
        if (r0 == null) goto L9;
        r0.g(r3);
        return;
    }

    private void N(ActivityBannerNotify r6, String r7) {
        BannerNotifyCmd r8 = r6.cmd;
        if (r8 != null) goto L5;
        return;
    L5:
        if (r8 != BannerNotifyCmd.CmdRefreshNew) goto L11;
        long r3 = 0;
        if (r6.refresh_rand_seond.intValue() <= 0) goto L9;
        r3 = new Random().nextInt(r6.refresh_rand_seond.intValue()) + 1;
        m.l("ActivityModel", "time=%d", new Object[]{Long.valueOf(r3)});
    L9:
        u.X(new RunnableC2441a(this), r3);
        return;
    L11:
        if (r8 != BannerNotifyCmd.CmdOpen) goto L15;
        com.yy.hiyo.wallet.base.e.b r9 = this.i;
        if (r9 == null) goto L21;
        r9.c(true);
        return;
    L21:
        return;
    L15:
        com.yy.hiyo.wallet.base.e.b r10 = this.i;
        if (r10 == null) goto L23;
        r10.c(false);
        return;
    }

    private void O(RoomDynamicBannerShake r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        com.yy.hiyo.wallet.base.e.b r0 = this.i;
        if (r0 == null) goto L8;
        r0.e(r2);
        return;
    }

    private void R(RoomDynamicBannerGiftAndBubble r5) {
        if (r5 != null) goto L6;
        m.l("ActivityModel", "handleDynamicGiftAndBubble data is null", new Object[0]);
        return;
    L6:
        m.l("ActivityModel", "handleDynamicGiftAndBubble, data:{picUrl=%s,giftId=%s,isPackageFirst=%s,jumpUrl=%s,text=%s}", new Object[]{r5.pic_url, r5.gift_id, r5.package_first, r5.url, r5.text});
        com.yy.hiyo.wallet.base.e.b r0 = this.i;
        if (r0 == null) goto L10;
        r0.f(r5);
    L10:
        if (r5.gift_id.longValue() <= 0) goto L17;
        com.yy.hiyo.channel.base.service.j r6 = ((l) ServiceManagerProxy.getService(l.class)).T0();
        if (r6 == null) goto L18;
        com.yy.hiyo.wallet.base.revenue.prop.e r7 = ((com.yy.hiyo.wallet.base.k) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.k.class)).qm(r6.e());
        if (r7 == null) goto L19;
        r7.v(null);
        return;
    L19:
        return;
    L18:
        return;
    }

    private void S(RevenueProtoRes r3, com.yy.appbase.callback.b<GiftDesResponse> r4) {
        GiftDesResponse r5 = (GiftDesResponse) com.yy.hiyo.wallet.pay.request.b.c(r3, GiftDesResponse.class);
        if (r5 != null) goto L6;
        r4.W8(-2, "", new Object[0]);
        return;
    L6:
        r4.O1(r5, new Object[0]);
    }

    private void T(RoomRightBannerNotify r12) {
        if (this.h != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r12.a) == false) goto L7;
        r12.a = this.h.a();
    L7:
        com.yy.hiyo.wallet.base.action.c r0 = this.h.h(r12.a);
        if (r0 != null) goto L11;
        m.l("ActivityModel", "handleRoomRightBannerNotify tagInfo is null", new Object[0]);
        return;
    L11:
        m.l("ActivityModel", "handleRoomRightBannerNotify PluginType=%s  pluginid %s, roomId=%s", new Object[]{Integer.valueOf(r0.d()), r0.b(), ""});
        RoomActivityActionList r3 = (RoomActivityActionList) D(this.c, H(r12.a, r0, 0));
        if (r3 == null) goto L17;
        long r6 = r3.version;
        if (r6 < r12.c) goto L17;
        m.l("ActivityModel", "handleRoomRightBannerNotify action.version=%s, roomRightBannerNotify.version=%s", new Object[]{Long.valueOf(r6), Long.valueOf(r12.c)});
        return;
    L17:
        RoomRightBannerNotify.BannerNotifyCmd r4 = r12.b;
        if (r4 != RoomRightBannerNotify.BannerNotifyCmd.OPEN) goto L22;
    L19:
        RoomActivityActionList r1 = r12.d;
    L20:
        g0(r1, r12.a, r0);
        return;
    L22:
        if (r4 != RoomRightBannerNotify.BannerNotifyCmd.CLOSEBANNER) goto L25;
        r1 = null;
        goto L20
    L25:
        if (r4 != RoomRightBannerNotify.BannerNotifyCmd.CLOSEACTTYPE) goto L45;
        RoomActivityActionList r2 = r12.d;
        if (r2 != null) goto L29;
        return;
    L29:
        if (r.f(r2.list) == true) goto L114;
        if (r3 != null) goto L32;
        return;
    L32:
        if (r.f(r3.list) == true) goto L116;
        ArrayList r5 = new ArrayList(4);
        Iterator<RoomActivityAction> r7 = r3.list.iterator();
    L35:
        if (r7.hasNext() == false) goto L42;
        RoomActivityAction r8 = r7.next();
        Iterator<RoomActivityAction> r9 = r12.d.list.iterator();
    L38:
        if (r9.hasNext() == false) goto L35;
        if (r8.activityType != r9.next().activityType) goto L38;
        r5.add(r8);
    L42:
        r3.list.removeAll(r5);
    L43:
        g0(r3, r12.a, r0);
        return;
    L116:
        return;
    L114:
        return;
    L45:
        if (r4 != RoomRightBannerNotify.BannerNotifyCmd.ADDACT) goto L68;
        RoomActivityActionList r10 = r12.d;
        if (r10 != null) goto L49;
        return;
    L49:
        if (r.f(r10.list) == true) goto L119;
        ArrayList r11 = new ArrayList(4);
        if (r3 == null) goto L19;
        if (r.f(r3.list) == true) goto L19;
        Iterator<RoomActivityAction> r13 = r12.d.list.iterator();
    L56:
        if (r13.hasNext() == false) goto L66;
        RoomActivityAction r14 = r13.next();
        Iterator<RoomActivityAction> r15 = r3.list.iterator();
    L59:
        if (r15.hasNext() == false) goto L63;
        if (r15.next().activityType != r14.activityType) goto L59;
        boolean r16 = true;
    L64:
        if (r16 == true) goto L56;
        r11.add(r14);
        goto L56
    L63:
        r16 = false;
        goto L64
    L66:
        r3.list.addAll(r11);
        goto L43
    L119:
        return;
    L68:
        if (r4 != RoomRightBannerNotify.BannerNotifyCmd.CLOSEACTID) goto L86;
        RoomActivityActionList r17 = r12.d;
        if (r17 != null) goto L72;
        return;
    L72:
        if (r.f(r17.list) == true) goto L121;
        if (r3 != null) goto L75;
        return;
    L75:
        if (r.f(r3.list) == true) goto L123;
        r5 = new ArrayList(4);
        Iterator<RoomActivityAction> r18 = r3.list.iterator();
    L78:
        if (r18.hasNext() == false) goto L42;
        RoomActivityAction r19 = r18.next();
        Iterator<RoomActivityAction> r20 = r12.d.list.iterator();
    L81:
        if (r20.hasNext() == false) goto L78;
        if (r19.id != r20.next().id) goto L81;
        r5.add(r19);
        goto L81
    L123:
        return;
    L121:
        return;
    L86:
        if (r4 == RoomRightBannerNotify.BannerNotifyCmd.REFRESH) goto L88;
        return;
    L88:
        if (r12.e <= 0) goto L125;
        int r21 = new Random().nextInt(r12.e) + 1;
        m.l("ActivityModel", "time=%d", new Object[]{Integer.valueOf(r21)});
        u.X(new i(this, r12, r0), r21 * 1000);
        return;
    }

    private boolean W(GetActivityBannerInfoRsp r3) {
        if (r3 == null) goto L15;
        ActivityBannerInfo r4 = r3.info;
        if (r4 != null) goto L8;
        return false;
    L8:
        if (r4.countdown_remain_seconds.intValue() <= 0) goto L10;
    L13:
        return true;
    L10:
        if (TextUtils.isEmpty(r4.pic_url) == false) goto L13;
        if (TextUtils.isEmpty(r4.title) == false) goto L13;
        return false;
    L15:
        return false;
    }

    private void X() {
        List<com.yy.hiyo.wallet.base.action.b<ActivityActionList>> r0 = z(this.d);
        Set<com.yy.hiyo.wallet.base.e.a> r1 = this.g;
        if (r1 == null) goto L8;
        Iterator<com.yy.hiyo.wallet.base.e.a> r2 = r1.iterator();
    L6:
        if (r2.hasNext() == false) goto L10;
        r2.next().k3(r0);
        goto L6
    L10:
        return;
    }

    private void Y() {
        List<com.yy.hiyo.wallet.base.action.b<GiftPanelAction>> r0 = z(this.a);
        Set<com.yy.hiyo.wallet.base.e.a> r1 = this.g;
        if (r1 == null) goto L8;
        Iterator<com.yy.hiyo.wallet.base.e.a> r2 = r1.iterator();
    L6:
        if (r2.hasNext() == false) goto L10;
        r2.next().E3(r0);
        goto L6
    L10:
        return;
    }

    private void Z(com.yy.hiyo.wallet.base.e.a r5) {
        List<com.yy.hiyo.wallet.base.action.b<GiftPanelAction>> r0 = z(this.a);
        List<com.yy.hiyo.wallet.base.action.b<WalletBannerAction>> r1 = z(this.b);
        List<com.yy.hiyo.wallet.base.action.b<RoomActivityActionList>> r2 = z(this.c);
        List<com.yy.hiyo.wallet.base.action.b<ActivityActionList>> r3 = z(this.d);
        r5.E3(r0);
        r5.x4(r1);
        r5.ce(r2);
        r5.k3(r3);
    }

    static /* synthetic */ LruCache b(a r0) {
        return r0.a;
    }

    static /* synthetic */ void c(a r0) {
        r0.Y();
    }

    static /* synthetic */ void d(a r0, ActivityBannerNotify r1, String r2) {
        r0.N(r1, r2);
    }

    private void d0() {
        List<com.yy.hiyo.wallet.base.action.b<RoomActivityActionList>> r0 = z(this.c);
        Set<com.yy.hiyo.wallet.base.e.a> r1 = this.g;
        if (r1 == null) goto L8;
        Iterator<com.yy.hiyo.wallet.base.e.a> r2 = r1.iterator();
    L6:
        if (r2.hasNext() == false) goto L10;
        r2.next().ce(r0);
        goto L6
    L10:
        return;
    }

    static /* synthetic */ void e(a r0, RoomDynamicBannerShake r1) {
        r0.O(r1);
    }

    static /* synthetic */ void f(a r0, BubbleNotify r1) {
        r0.J(r1);
    }

    private void g0(RoomActivityActionList r5, String r6, com.yy.hiyo.wallet.base.action.c r7) {
        m.l("ActivityModel", "fetchRoomActivities updateData %s， roomId=%s, roomTag=%s", new Object[]{r5, r6, r7});
        if (r5 != null) goto L5;
    L7:
        this.c.remove(H(r6, r7, 0));
    L8:
        d0();
        return;
    L5:
        if (r.f(r5.list) == true) goto L7;
        com.yy.hiyo.wallet.base.action.b<RoomActivityActionList> r0 = new com.yy.hiyo.wallet.base.action.b();
        r0.d = r5;
        r0.a = r6;
        r0.c = r7;
        this.c.put(H(r6, r7, 0), r0);
        goto L8
    }

    static /* synthetic */ void h(a r0, RoomDynamicBannerGift r1) {
        r0.K(r1);
    }

    static /* synthetic */ void i(a r0, RoomDynamicBannerGiftAndBubble r1) {
        r0.R(r1);
    }

    static /* synthetic */ void l(a r0, RoomRightBannerNotify r1) {
        r0.T(r1);
    }

    static /* synthetic */ com.yy.hiyo.wallet.base.e.b n(a r0) {
        return r0.i;
    }

    static /* synthetic */ LruCache p(a r0) {
        return r0.c;
    }

    static /* synthetic */ void q(a r0) {
        r0.d0();
    }

    static /* synthetic */ void s(a r0, RevenueProtoRes r1, com.yy.appbase.callback.b r2) {
        r0.S(r1, r2);
    }

    static /* synthetic */ LruCache t(a r0) {
        return r0.d;
    }

    static /* synthetic */ void u(a r0) {
        r0.X();
    }

    static /* synthetic */ String v(a r0, int r1) {
        return r0.E(r1);
    }

    static /* synthetic */ LruCache x(a r0) {
        return r0.f;
    }

    static /* synthetic */ boolean y(a r0, GetActivityBannerInfoRsp r1) {
        return r0.W(r1);
    }

    private <T extends ActivityAction> List<com.yy.hiyo.wallet.base.action.b<T>> z(LruCache<String, com.yy.hiyo.wallet.base.action.b<T>> r7) {
        ArrayList r0 = new ArrayList();
        Map<String, com.yy.hiyo.wallet.base.action.b<T>> r8 = r7.snapshot();
        Iterator<String> r1 = r8.keySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        String r2 = r1.next();
        if (r2.contains("" + com.yy.appbase.account.b.n()) == false) goto L4;
        r0.add(r8.get(r2));
        goto L4
    L8:
        return r0;
    }

    @Override // com.yy.hiyo.wallet.base.e
    public ActivityActionList Ad(String r2, com.yy.hiyo.wallet.base.action.c r3, int r4) {
        if (r3 != null) goto L4;
        r3 = new com.yy.hiyo.wallet.base.action.c(0);
    L4:
        String r5 = H(r2, r3, r4);
        return (ActivityActionList) D(this.d, r5);
    }

    public void C(String r12, com.yy.hiyo.wallet.base.action.c r13, @Nullable com.yy.base.callback.a<RoomActivityActionList> r14, boolean r15) {
        String r8 = H(r12, r13, 0);
        RoomActivityActionList r1 = (RoomActivityActionList) D(this.c, r8);
        Object[] r2 = new Object[6];
        r2[0] = r12;
        boolean r3 = true;
        r2[1] = r13;
        if (r1 != null) goto L5;
    L7:
        r3 = false;
    L8:
        r2[2] = Boolean.valueOf(r3);
        r2[3] = Boolean.valueOf(r15);
        r2[4] = r1;
        r2[5] = r8;
        m.l("ActivityModel", "fetchRoomActivities roomId %s, tag %s, 是否有缓存 cache %b, 强制请求 force %b, action %s, %s", r2);
        if (r1 != null) goto L11;
    L16:
        long r4 = System.currentTimeMillis();
        GetRoomRightBannerInfoReq.Builder r16 = new GetRoomRightBannerInfoReq.Builder();
        String r5 = "";
        if (r13.g() != null) goto L19;
        String r0 = "";
    L20:
        GetRoomRightBannerInfoReq.Builder r17 = r16.room_tag_id(r0);
        if (r13.f() == null) goto L24;
        r5 = r13.f();
    L24:
        GetRoomRightBannerInfoReq.Builder r18 = r17.room_tag(r5).sequence(Long.valueOf(r4));
        Boolean r6 = Boolean.TRUE;
        GetRoomRightBannerInfoReq r19 = r18.multi_infos(r6).plugin_gid(r13.b()).app_filter_time(r6).channel_role(Integer.valueOf(r13.a())).plugin_sub_type(Integer.valueOf(r13.c())).plugin_type(Integer.valueOf(r13.d())).build();
        com.yy.hiyo.proto.r.o().N(r12, r19, new c(this, "ActivityModel fetchRoomActivities", r4, r12, r13, r8, r14));
        return;
    L19:
        r0 = r13.g();
        goto L20
    L11:
        if (r1.isExpire() == true) goto L16;
        if (r15 == true) goto L16;
        if (r14 == null) goto L26;
        m.l("ActivityModel", "fetchRoomActivities user cache", new Object[0]);
        r14.onResponse(r1);
        return;
    L26:
        return;
    L5:
        if (r1.isExpire() == true) goto L7;
        goto L7
    }

    @Override // com.yy.hiyo.wallet.base.e
    public void Dr(@Nullable com.yy.base.callback.a<ActivityActionList> r3) {
        Nj(2, r3, false);
    }

    @Override // com.yy.hiyo.wallet.base.e
    public void Nj(int r7, @javax.annotation.Nullable com.yy.base.callback.a<ActivityActionList> r8, boolean r9) {
        v4("", new com.yy.hiyo.wallet.base.action.c(0), r7, r8, r9);
    }

    @Override // com.yy.hiyo.wallet.base.e
    public void O1(String r12, com.yy.hiyo.wallet.base.action.c r13, @Nullable com.yy.base.callback.a<GiftPanelAction> r14, boolean r15) {
        String r8 = H(r12, r13, 0);
        GiftPanelAction r1 = (GiftPanelAction) D(this.a, r8);
        Object[] r2 = new Object[6];
        r2[0] = r12;
        boolean r3 = true;
        r2[1] = r13;
        if (r1 != null) goto L5;
    L7:
        r3 = false;
    L8:
        r2[2] = Boolean.valueOf(r3);
        r2[3] = Boolean.valueOf(r15);
        r2[4] = r1;
        r2[5] = r8;
        m.l("ActivityModel", "fetchGiftActivities roomId %s, tag %s, 是否有缓存 cache %b, 强制请求 force %b, %s, %s", r2);
        if (r1 != null) goto L11;
    L16:
        long r4 = System.currentTimeMillis();
        GetGiftPanelBannerInfoReq.Builder r16 = new GetGiftPanelBannerInfoReq.Builder().sequence(Long.valueOf(r4));
        String r5 = "";
        if (r13.g() != null) goto L19;
        String r0 = "";
    L20:
        GetGiftPanelBannerInfoReq.Builder r17 = r16.room_tag_id(r0);
        if (r13.f() == null) goto L24;
        r5 = r13.f();
    L24:
        GetGiftPanelBannerInfoReq r18 = r17.room_tag(r5).plugin_type(Integer.valueOf(r13.d())).plugin_sub_type(Integer.valueOf(r13.c())).channel_role(Integer.valueOf(r13.a())).plugin_gid(r13.b()).build();
        com.yy.hiyo.proto.r.o().N(r12, r18, new b(this, "ActivityModel fetchGiftActivities", r4, r12, r13, r8, r14));
        return;
    L19:
        r0 = r13.g();
        goto L20
    L11:
        if (r1.isExpire() == true) goto L16;
        if (r15 == true) goto L16;
        if (r14 == null) goto L26;
        m.l("ActivityModel", "fetchGiftActivities user cache", new Object[0]);
        r14.onResponse(r1);
        return;
    L26:
        return;
    L5:
        if (r1.isExpire() == true) goto L7;
        goto L7
    }

    @Override // com.yy.hiyo.wallet.base.e
    public void Ob(String r7, com.yy.hiyo.wallet.base.action.c r8, int r9, @Nullable com.yy.base.callback.a<ActivityActionList> r10) {
        v4(r7, r8, r9, r10, false);
    }

    @Override // com.yy.hiyo.wallet.base.e
    public void Pb(String r2, List<String> r3, com.yy.base.callback.a<GetGameInfoRes> r4) {
        GetGameInfoReq r5 = new GetGameInfoReq.Builder().game_id(r3).build();
        com.yy.hiyo.proto.r.o().H(r5, new g(this, r4));
    }

    @Override // com.yy.hiyo.wallet.base.e
    public void Qk(com.yy.hiyo.wallet.base.e.b r1) {
        this.i = r1;
    }

    @Override // com.yy.hiyo.wallet.base.e
    public void S7(com.yy.hiyo.wallet.base.e.a r3) {
        Set<com.yy.hiyo.wallet.base.e.a> r0 = this.g;
        if (r0 == null) goto L5;
        r0.remove(r3);
    L5:
        int r4 = k - 1;
        k = r4;
        m.l("ActivityModel", "removeUpdateListener:%d", new Object[]{Integer.valueOf(r4)});
    }

    @Override // com.yy.hiyo.wallet.base.e
    public void SA(com.yy.hiyo.wallet.base.e.c r1) {
        this.h = r1;
    }

    @Override // com.yy.hiyo.wallet.base.e
    public /* synthetic */ com.yy.hiyo.wallet.base.action.b Uk(List r1, String r2, com.yy.hiyo.wallet.base.action.c r3, int r4) {
        return com.yy.hiyo.wallet.base.c.b(this, r1, r2, r3, r4);
    }

    @Override // com.yy.hiyo.wallet.base.e
    public void VB(int r6, String r7, int r8, com.yy.appbase.callback.b<GiftDesResponse> r9) {
        com.yy.hiyo.wallet.base.revenue.proto.b.C2467b r0 = com.yy.hiyo.wallet.base.revenue.proto.b.g();
        r0.i(1802);
        r0.n(0);
        r0.k(1085);
        r0.l(com.yy.appbase.account.b.v());
        String r2 = com.yy.hiyo.wallet.base.revenue.proto.a.f();
        com.yy.appbase.data.f r3 = com.yy.hiyo.wallet.base.revenue.proto.a.c(r8);
        r3.f("seq", r2);
        r3.f("bid", r7);
        r3.f("propId", Integer.valueOf(r6));
        r3.f("usedChannel", Integer.valueOf(PayUtils.t(r8)));
        r0.m(r3.b());
        com.yy.hiyo.wallet.base.revenue.proto.b r10 = r0.j();
        String r11 = com.yy.hiyo.wallet.base.revenue.proto.a.d(SearchIntents.EXTRA_QUERY, r10.d());
        m.l("ActivityModel", "requestRechargeListAsync url: %s", new Object[]{r11});
        com.yy.hiyo.wallet.base.revenue.proto.a.e(r11, r10, new d(this, r9));
    }

    @Override // com.yy.hiyo.wallet.base.e
    public void aI() {
        m.l("ActivityModel", "clearAllRoomActivities 清除全部房间活动配置", new Object[0]);
        this.a.evictAll();
        this.c.evictAll();
        this.b.evictAll();
        this.f.evictAll();
        A();
    }

    @Override // com.yy.hiyo.wallet.base.e
    public void au(int r3, boolean r4, boolean r5, @Nullable Function1<? super GetActivityBannerInfoRsp, Unit> r6) {
        GetActivityBannerInfoReq r7 = new GetActivityBannerInfoReq.Builder().location(Integer.valueOf(r3)).multi_infos(Boolean.valueOf(r4)).app_filter_time(Boolean.valueOf(r5)).build();
        h r8 = new h(this, r6, r3);
        com.yy.hiyo.proto.r.o().H(r7, r8);
    }

    @Override // com.yy.hiyo.wallet.base.e
    public void jF(int r4, com.yy.base.callback.a<ActivityActionList> r5) {
        GetSpinachListBannersReq r6 = new GetSpinachListBannersReq.Builder().sequence(Long.valueOf(System.currentTimeMillis())).channel_role(Integer.valueOf(r4)).build();
        com.yy.hiyo.proto.r.o().H(r6, new f(this, "ActivityModel", r5));
    }

    @Override // com.yy.hiyo.wallet.base.e
    public RoomDynamicBannerGiftAndBubble jm() {
        com.yy.hiyo.wallet.base.e.b r0 = this.i;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.d();
    }

    @Override // com.yy.hiyo.wallet.base.e
    public void jr(String r4, com.yy.hiyo.wallet.base.action.c r5, boolean r6) {
        m.l("ActivityModel", "updateActivity roomId %s, roomTag %s, 强制请求 forceUpdate %b", new Object[]{r4, r5, Boolean.valueOf(r6)});
        ((com.yy.hiyo.wallet.base.b) ServiceManagerProxy.d().U(com.yy.hiyo.wallet.base.b.class)).O1(r4, r5, null, true);
        Dr(null);
        C(r4, r5, null, true);
    }

    @Override // com.yy.hiyo.wallet.base.e
    public /* synthetic */ com.yy.hiyo.wallet.base.action.b nk(List r1, String r2, com.yy.hiyo.wallet.base.action.c r3) {
        return com.yy.hiyo.wallet.base.c.a(this, r1, r2, r3);
    }

    @Override // com.yy.hiyo.wallet.base.e
    @Nullable
    public ActivityBannerInfo nz(int r2) {
        String r3 = E(r2);
        return this.f.get(r3);
    }

    @Override // com.yy.hiyo.wallet.base.e
    public void o9(com.yy.hiyo.wallet.base.e.a r4) {
        if (this.g != null) goto L5;
        this.g = new HashSet();
    L5:
        int r0 = k + 1;
        k = r0;
        m.l("ActivityModel", "addUpdateListener:%d", new Object[]{Integer.valueOf(r0)});
        if (r4 == null) goto L9;
        this.g.add(r4);
        Z(r4);
        return;
    }

    @Override // com.yy.hiyo.wallet.base.e
    public void v4(String r15, com.yy.hiyo.wallet.base.action.c r16, int r17, @Nullable com.yy.base.callback.a<ActivityActionList> r18, boolean r19) {
        String r8 = H(r15, r16, r17);
        ActivityActionList r0 = (ActivityActionList) D(this.d, r8);
        Object[] r1 = new Object[5];
        r1[0] = Integer.valueOf(r17);
        if (r0 != null) goto L5;
    L7:
        boolean r4 = false;
    L8:
        r1[1] = Boolean.valueOf(r4);
        r1[2] = Boolean.valueOf(r19);
        r1[3] = r0;
        r1[4] = r8;
        m.l("ActivityModel", "fetchActivityBannerInfo, location %d, 是否有缓存 cache %b, 强制请求 force %b, action %s, %s", r1);
        if (r0 != null) goto L11;
    L16:
        long r3 = System.currentTimeMillis();
        GetActivityBannerInfoReq.Builder r2 = new GetActivityBannerInfoReq.Builder();
        String r5 = "";
        if (r16.g() != null) goto L19;
        String r6 = "";
    L20:
        GetActivityBannerInfoReq.Builder r7 = r2.room_tag_id(r6);
        if (r16.f() == null) goto L24;
        r5 = r16.f();
    L24:
        GetActivityBannerInfoReq.Builder r9 = r7.room_tag(r5).seat(Integer.valueOf(r16.h() - 1)).sequence(Long.valueOf(r3)).room_role(Integer.valueOf(r16.e())).channel_role(Integer.valueOf(r16.a())).location(Integer.valueOf(r17)).plugin_gid(r16.b()).plugin_type(Integer.valueOf(r16.d())).plugin_sub_type(Integer.valueOf(r16.c()));
        Boolean r10 = Boolean.TRUE;
        GetActivityBannerInfoReq.Builder r11 = r9.multi_infos(r10).app_filter_time(r10);
        if (TextUtils.isEmpty(r16.k) == true) goto L27;
        r11.current_gid(r16.k);
    L27:
        com.yy.hiyo.proto.r.o().I(r15, r11.build(), new e(this, "ActivityModel fetchActivityBannerInfo", r3, r17, r15, r16, r8, r18));
        return;
    L19:
        r6 = r16.g();
        goto L20
    L11:
        if (r0.isExpire() == true) goto L16;
        if (r19 == true) goto L16;
        if (r18 == null) goto L29;
        m.l("ActivityModel", "fetchActivityBannerInfo user cache location: %d", new Object[]{Integer.valueOf(r17)});
        r18.onResponse(r0);
        return;
    L29:
        return;
    L5:
        if (r0.isExpire() == true) goto L7;
        r4 = true;
        goto L8
    }

    @Override // com.yy.hiyo.wallet.base.e
    public JsEvent[] yc(com.yy.framework.core.m r2) {
        return new com.yy.hiyo.wallet.js.j(r2).tO();
    }
}
