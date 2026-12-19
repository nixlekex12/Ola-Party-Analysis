package com.yy.hiyo.wallet.prop.gift.model;

import android.util.LongSparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import com.yy.hiyo.wallet.prop.common.pannel.GiftPanelData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.ihago.act.api.luckygift.GetPeriodPoolInfoReq;
import net.ihago.act.api.luckygift.GetPeriodPoolInfoRes;
import net.ihago.active.api.activity.ActItemGetReq;
import net.ihago.active.api.activity.ActItemGetRes;
import net.ihago.active.api.activity.FreeGiftGetLimitReq;
import net.ihago.active.api.activity.FreeGiftGetLimitRes;
import net.ihago.active.api.activity.FreeGiftGetReq;
import net.ihago.active.api.activity.FreeGiftGetRes;
import net.ihago.active.api.activity.GiftType;
import net.ihago.active.api.activity.SendGiftNotifyGetReq;
import net.ihago.active.api.activity.SendGiftNotifyGetRes;
import net.ihago.hagox.srv.tag.CheckMultiWhitelistReq;
import net.ihago.hagox.srv.tag.CheckMultiWhitelistRes;
import net.ihago.hagox.srv.tag.Resource;
import net.ihago.money.api.firstrechargeac.GetGiftInfosReq;
import net.ihago.money.api.firstrechargeac.GetGiftInfosRes;
import net.ihago.money.api.firstrechargeac.GiftInfo;
import net.ihago.money.api.giftpanel.GetGiftDescriptionReq;
import net.ihago.money.api.giftpanel.GetGiftDescriptionRes;
import net.matrix.money.api.adreward.EUri;
import net.matrix.money.api.adreward.GetViewsByLocationReq;
import net.matrix.money.api.adreward.GetViewsByLocationRes;
import net.matrix.money.api.adreward.Notify;
import net.matrix.money.api.adreward.NotifyADCallback;

/* JADX INFO: loaded from: classes9.dex */
public class a {
    private com.yy.hiyo.proto.callback.f<Notify> a;

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.prop.gift.model.a$a, reason: collision with other inner class name */
    class C2520a extends k<GetGiftInfosRes> {
        final /* synthetic */ List g;
        final /* synthetic */ com.yy.hiyo.wallet.base.revenue.gift.event.e h;
        final /* synthetic */ a i;

        C2520a(a r1, List r2, com.yy.hiyo.wallet.base.revenue.gift.event.e r3) {
            this.i = r1;
            this.g = r2;
            this.h = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
            x((GetGiftInfosRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r4, int r5) {
            m.l("GiftOperationModel", "requestCheckGiftInfo, onError,code=%s, msg=%s", new Object[]{Integer.valueOf(r5), r4});
            com.yy.hiyo.wallet.base.revenue.gift.event.e r0 = this.h;
            if (r0 == null) goto L6;
            r0.onFailed(r5, r4);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull AndroidMessage r1, long r2, String r4) {
            x((GetGiftInfosRes) r1, r2, r4);
        }

        public void x(@NonNull GetGiftInfosRes r6, long r7, String r9) {
            m.l("GiftOperationModel", "requestCheckGiftInfo, onResponse,code=%s, msg=%s", new Object[]{Long.valueOf(r7), r9});
            if (r.u(r7) == false) goto L15;
            LongSparseArray r8 = new LongSparseArray();
            if (com.yy.base.utils.r.g(r6.gift_infos) == true) goto L12;
            Iterator r10 = this.g.iterator();
        L8:
            if (r10.hasNext() == false) goto L12;
            Long r11 = (Long) r10.next();
            GiftInfo r0 = r6.gift_infos.get(r11);
            if (r0 == null) goto L8;
            r8.put(r11.longValue(), new com.yy.hiyo.wallet.prop.gift.data.bean.a(r11.longValue(), r0.visible.booleanValue(), p1.V(r0.position.toString())));
        L12:
            com.yy.hiyo.wallet.base.revenue.gift.event.e r12 = this.h;
            if (r12 == null) goto L24;
            r12.b(r8);
            return;
        L24:
            return;
        L15:
            com.yy.hiyo.wallet.base.revenue.gift.event.e r13 = this.h;
            if (r13 == null) goto L26;
            r13.onFailed((int) r7, r9);
            return;
        }
    }

    class b implements com.yy.hiyo.proto.callback.f<Notify> {
        final /* synthetic */ GiftPanelData a;
        final /* synthetic */ a b;

        b(a r1, GiftPanelData r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NonNull Notify r9) {
            if (r9.uri.intValue() != EUri.UriADCallback.getValue()) goto L16;
            NotifyADCallback r0 = r9.ad_callback;
            if (r0 != null) goto L7;
        L10:
            Object[] r1 = new Object[1];
            NotifyADCallback r10 = r9.ad_callback;
            if (r10 == null) goto L13;
            Object r11 = r10.uid;
        L14:
            r1[0] = r11;
            m.d("GiftOperationModel", "onNotify return uid %s", r1);
            return;
        L13:
            r11 = "null";
            goto L14
        L7:
            if (r0.uid.longValue() != com.yy.appbase.account.b.n()) goto L10;
            NotifyADCallback r4 = r9.ad_callback;
            m.l("GiftOperationModel", "onNotify views :%s,view_limit :%s", new Object[]{r4.views, r4.view_limit});
            this.a.getGiftAdData().setGiftAdWatchNum(r9.ad_callback.views.longValue());
            this.a.getGiftAdData().setGiftAdWatchLimitNum(r9.ad_callback.view_limit.longValue());
            ToastUtils.n(com.yy.base.g.b, x0.l(R.string.tip_toast_get_ad, new Object[]{r9.ad_callback.currency_amount}));
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public String h1() {
            return "net.matrix.money.api.adreward";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(@NonNull Object r1) {
            a((Notify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    class c extends k<FreeGiftGetLimitRes> {
        final /* synthetic */ k g;
        final /* synthetic */ a h;

        c(a r1, k r2) {
            this.h = r1;
            this.g = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            x((FreeGiftGetLimitRes) r1);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r2, int r3) {
            k r0 = this.g;
            if (r0 == null) goto L6;
            r0.u(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void v(@Nullable AndroidMessage r1) {
            x((FreeGiftGetLimitRes) r1);
        }

        public void x(@Nullable FreeGiftGetLimitRes r2) {
            k r0 = this.g;
            if (r0 == null) goto L6;
            r0.v(r2);
            return;
        }
    }

    class d extends k<FreeGiftGetRes> {
        final /* synthetic */ k g;
        final /* synthetic */ a h;

        d(a r1, k r2) {
            this.h = r1;
            this.g = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            x((FreeGiftGetRes) r1);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r2, int r3) {
            k r0 = this.g;
            if (r0 == null) goto L6;
            r0.u(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void v(@Nullable AndroidMessage r1) {
            x((FreeGiftGetRes) r1);
        }

        public void x(@Nullable FreeGiftGetRes r2) {
            k r0 = this.g;
            if (r0 == null) goto L6;
            r0.v(r2);
            return;
        }
    }

    class e extends k<ActItemGetRes> {
        final /* synthetic */ k g;
        final /* synthetic */ a h;

        e(a r1, k r2) {
            this.h = r1;
            this.g = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            x((ActItemGetRes) r1);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r2, int r3) {
            super.u(r2, r3);
            k r0 = this.g;
            if (r0 == null) goto L6;
            r0.u(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void v(@Nullable AndroidMessage r1) {
            x((ActItemGetRes) r1);
        }

        public void x(@Nullable ActItemGetRes r2) {
            super.v(r2);
            k r0 = this.g;
            if (r0 == null) goto L6;
            r0.v(r2);
            return;
        }
    }

    class f extends k<SendGiftNotifyGetRes> {
        final /* synthetic */ k g;
        final /* synthetic */ a h;

        f(a r1, k r2) {
            this.h = r1;
            this.g = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            x((SendGiftNotifyGetRes) r1);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r2, int r3) {
            super.u(r2, r3);
            k r0 = this.g;
            if (r0 == null) goto L6;
            r0.u(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void v(@Nullable AndroidMessage r1) {
            x((SendGiftNotifyGetRes) r1);
        }

        public void x(@Nullable SendGiftNotifyGetRes r2) {
            super.v(r2);
            k r0 = this.g;
            if (r0 == null) goto L6;
            r0.v(r2);
            return;
        }
    }

    class g extends k<GetPeriodPoolInfoRes> {
        final /* synthetic */ k g;
        final /* synthetic */ a h;

        g(a r1, k r2) {
            this.h = r1;
            this.g = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
            x((GetPeriodPoolInfoRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r2, int r3) {
            super.u(r2, r3);
            k r0 = this.g;
            if (r0 == null) goto L6;
            r0.u(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull AndroidMessage r1, long r2, String r4) {
            x((GetPeriodPoolInfoRes) r1, r2, r4);
        }

        public void x(@NonNull GetPeriodPoolInfoRes r2, long r3, String r5) {
            super.w(r2, r3, r5);
            k r0 = this.g;
            if (r0 == null) goto L6;
            r0.w(r2, r3, r5);
            return;
        }
    }

    class h extends k<GetGiftDescriptionRes> {
        final /* synthetic */ k g;
        final /* synthetic */ a h;

        h(a r1, k r2) {
            this.h = r1;
            this.g = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
            x((GetGiftDescriptionRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r2, int r3) {
            super.u(r2, r3);
            k r0 = this.g;
            if (r0 == null) goto L6;
            r0.u(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull AndroidMessage r1, long r2, String r4) {
            x((GetGiftDescriptionRes) r1, r2, r4);
        }

        public void x(@NonNull GetGiftDescriptionRes r2, long r3, String r5) {
            super.w(r2, r3, r5);
            k r0 = this.g;
            if (r0 == null) goto L6;
            r0.w(r2, r3, r5);
            return;
        }
    }

    class i extends k<GetViewsByLocationRes> {
        final /* synthetic */ GiftPanelData g;
        final /* synthetic */ k h;
        final /* synthetic */ a i;

        i(a r1, GiftPanelData r2, k r3) {
            this.i = r1;
            this.g = r2;
            this.h = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
            x((GetViewsByLocationRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r4, int r5) {
            super.u(r4, r5);
            m.d("GiftOperationModel", "getGiftAdPermission onError code %s, reason %s", new Object[]{Integer.valueOf(r5), r4});
            k r0 = this.h;
            if (r0 == null) goto L6;
            r0.u(r4, r5);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull AndroidMessage r1, long r2, String r4) {
            x((GetViewsByLocationRes) r1, r2, r4);
        }

        public void x(@NonNull GetViewsByLocationRes r4, long r5, String r7) {
            super.w(r4, r5, r7);
            m.l("GiftOperationModel", "getGiftAdPermission code %s, msg %s view_limit %s views %s", new Object[]{Long.valueOf(r5), r7, r4.view_limit, r4.views});
            GiftPanelData r0 = this.g;
            if (r0 == null) goto L5;
            r0.getGiftAdData().setGiftAdWatchLimitNum(r4.view_limit.longValue());
            this.g.getGiftAdData().setGiftAdWatchNum(r4.views.longValue());
            this.g.getGiftAdData().setGiftAdHistory(r4.history_url);
        L5:
            k r1 = this.h;
            if (r1 == null) goto L9;
            r1.w(r4, r5, r7);
            return;
        }
    }

    class j extends k<CheckMultiWhitelistRes> {
        final /* synthetic */ List g;
        final /* synthetic */ com.yy.hiyo.wallet.base.revenue.gift.event.e h;
        final /* synthetic */ a i;

        j(a r1, List r2, com.yy.hiyo.wallet.base.revenue.gift.event.e r3) {
            this.i = r1;
            this.g = r2;
            this.h = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
            x((CheckMultiWhitelistRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r2, int r3) {
            super.u(r2, r3);
            com.yy.hiyo.wallet.base.revenue.gift.event.e r0 = this.h;
            if (r0 == null) goto L6;
            r0.onFailed(r3, r2);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull AndroidMessage r1, long r2, String r4) {
            x((CheckMultiWhitelistRes) r1, r2, r4);
        }

        public void x(@NonNull CheckMultiWhitelistRes r6, long r7, String r9) {
            super.w(r6, r7, r9);
            ArrayList r10 = new ArrayList();
            int r3 = 0;
            m.l("GiftOperationModel", "reqWhiteGiftList  onResponse size %s", new Object[]{Integer.valueOf(r6.is_members.size())});
            if (r.u(r7) == false) goto L19;
            int r1 = r6.is_members.size();
            if (r1 == this.g.size()) goto L7;
            this.h.onFailed((int) r7, "error white list size not same");
            m.l("GiftOperationModel", "reqWhiteGiftList  error size %s", new Object[]{Integer.valueOf(r1)});
            return;
        L7:
            if (r3 >= r1) goto L12;
            if (r6.is_members.get(r3).booleanValue() == false) goto L11;
            r10.add((String) this.g.get(r3));
        L11:
            r3 = r3 + 1;
            goto L7
        L12:
            com.yy.hiyo.wallet.base.revenue.gift.event.e r8 = this.h;
            if (r8 == null) goto L21;
            r8.b(r10);
            return;
        L21:
            return;
        }
    }

    public a() {
    }

    public a(GiftPanelData r2) {
        this.a = new b(this, r2);
        r.o().B(this.a);
    }

    public void a(int r11, int r12) {
        if (r12 > 0) goto L4;
        return;
    L4:
        long r2 = d1.m(com.yy.appbase.account.b.n() + "key_last_collect_time" + r11);
        if (r2 == (-1)) goto L10;
        m.l("GiftOperationModel", "addCollectCountDaily, collect gift ever : id = %s", new Object[]{Integer.valueOf(r11)});
        if (com.yy.base.utils.m.q(r2) == false) goto L9;
        m.l("GiftOperationModel", "addCollectCountDaily, over zero point : id = %s, addcount = %s", new Object[]{Integer.valueOf(r11), Integer.valueOf(r12)});
        StringBuilder r3 = new StringBuilder();
    L11:
        r3.append(com.yy.appbase.account.b.n());
        r3.append("key_gift_collect_count_daily");
        r3.append(r11);
        d1.w(r3.toString(), r12);
    L12:
        d1.x(com.yy.appbase.account.b.n() + "key_last_collect_time" + r11, System.currentTimeMillis());
        return;
    L9:
        int r4 = d1.l(com.yy.appbase.account.b.n() + "key_gift_collect_count_daily" + r11, 0);
        m.l("GiftOperationModel", "addCollectCountDaily, collect at same day, id = %s, addCount = %s, old count = %s", new Object[]{Integer.valueOf(r11), Integer.valueOf(r12), Integer.valueOf(r4)});
        d1.w(com.yy.appbase.account.b.n() + "key_gift_collect_count_daily" + r11, r4 + r12);
        goto L12
    L10:
        r3 = new StringBuilder();
        goto L11
    }

    public void b(int r11) {
        long r2 = d1.m(com.yy.appbase.account.b.n() + "key_last_gift_float_time" + r11);
        if (r2 == (-1)) goto L8;
        m.l("GiftOperationModel", "addGiftFloatTime, float gift ever : %s", new Object[]{Integer.valueOf(r11)});
        if (com.yy.base.utils.m.q(r2) == false) goto L7;
        m.l("GiftOperationModel", "addGiftFloatTime, over zero point : %s", new Object[]{Integer.valueOf(r11)});
        StringBuilder r3 = new StringBuilder();
    L9:
        r3.append(com.yy.appbase.account.b.n());
        r3.append("key_gift_float_times");
        r3.append(r11);
        d1.w(r3.toString(), 1);
    L10:
        d1.x(com.yy.appbase.account.b.n() + "key_last_gift_float_time" + r11, System.currentTimeMillis());
        return;
    L7:
        int r4 = d1.l(com.yy.appbase.account.b.n() + "key_gift_float_times" + r11, 0) + 1;
        d1.w(com.yy.appbase.account.b.n() + "key_gift_float_times" + r11, r4);
        m.l("GiftOperationModel", "addGiftFloatTime, float at same day, id = %s, float times = %s", new Object[]{Integer.valueOf(r11), Integer.valueOf(r4)});
        goto L10
    L8:
        m.l("GiftOperationModel", "addGiftFloatTime, never float gift : %s", new Object[]{Integer.valueOf(r11)});
        r3 = new StringBuilder();
        goto L9
    }

    public void c(int r6, int r7) {
        if (r7 > 0) goto L4;
        return;
    L4:
        int r0 = d1.l(com.yy.appbase.account.b.n() + "key_gift_count_total" + r6, 0);
        m.l("GiftOperationModel", "addGiftTotalCount, never float gift : id = %s, addCount = %s, old count = %s", new Object[]{Integer.valueOf(r6), Integer.valueOf(r7), Integer.valueOf(r0)});
        d1.w(com.yy.appbase.account.b.n() + "key_gift_count_total" + r6, r0 + r7);
    }

    public void d() {
        d1.x(com.yy.appbase.account.b.n() + "key_last_send_gift_time", System.currentTimeMillis());
    }

    public int e(int r7) {
        long r0 = d1.m(com.yy.appbase.account.b.n() + "key_last_collect_time" + r7);
        if (r0 != (-1)) goto L6;
        return 0;
    L6:
        if (com.yy.base.utils.m.q(r0) == false) goto L9;
        return 0;
    L9:
        return d1.k(com.yy.appbase.account.b.n() + "key_gift_collect_count_daily" + r7);
    }

    public int f(int r7) {
        long r0 = d1.m(com.yy.appbase.account.b.n() + "key_last_gift_float_time" + r7);
        if (r0 != (-1)) goto L6;
        return 0;
    L6:
        if (com.yy.base.utils.m.q(r0) == false) goto L9;
        return 0;
    L9:
        return d1.k(com.yy.appbase.account.b.n() + "key_gift_float_times" + r7);
    }

    public void g(int r3, GiftPanelData r4, k<GetViewsByLocationRes> r5) {
        GetViewsByLocationReq r6 = new GetViewsByLocationReq.Builder().location(Integer.valueOf(r3)).build();
        r.o().M(r6, new i(this, r4, r5));
    }

    public long h() {
        return d1.m(com.yy.appbase.account.b.n() + "key_last_send_gift_time");
    }

    public int i(int r4) {
        return d1.k(com.yy.appbase.account.b.n() + "key_gift_count_total" + r4);
    }

    public void j(int r6, int r7) {
        if (r7 > 0) goto L4;
        return;
    L4:
        int r0 = d1.l(com.yy.appbase.account.b.n() + "key_gift_count_total" + r6, 0);
        if (r7 < r0) goto L8;
        StringBuilder r8 = new StringBuilder();
    L7:
        r8.append(com.yy.appbase.account.b.n());
        r8.append("key_gift_count_total");
        r8.append(r6);
        d1.w(r8.toString(), 0);
        return;
    L8:
        if (r7 > r0) goto L10;
        d1.w(com.yy.appbase.account.b.n() + "key_gift_count_total" + r6, r0 - r7);
        return;
    L10:
        r8 = new StringBuilder();
        goto L7
    }

    public void k(com.yy.hiyo.wallet.base.revenue.gift.bean.m r3, k<SendGiftNotifyGetRes> r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        SendGiftNotifyGetReq r5 = new SendGiftNotifyGetReq.Builder().token(r3.e()).type(GiftType.fromValue(r3.a())).build();
        r.o().M(r5, new f(this, r4));
    }

    public void l(String r5, List<String> r6, com.yy.hiyo.wallet.base.revenue.gift.event.e<List<String>> r7) {
        ArrayList r0 = new ArrayList();
        Iterator<String> r1 = r6.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        String r2 = r1.next();
        r0.add(new Resource.Builder().id(r2).build());
        goto L4
    L6:
        CheckMultiWhitelistReq r3 = new CheckMultiWhitelistReq.Builder().scene_id("receive-gift").subject_id(r5).resources(r0).build();
        r.o().N(r5, r3, new j(this, r6, r7));
    }

    public void m(List<Long> r4, com.yy.hiyo.wallet.base.revenue.gift.event.e<LongSparseArray<com.yy.hiyo.wallet.prop.gift.data.bean.a>> r5) {
        m.l("GiftOperationModel", "requestCheckGiftInfo, giftIds=%s", new Object[]{r4});
        if (com.yy.base.utils.r.f(r4) == false) goto L7;
        if (r5 == null) goto L9;
        r5.onFailed(-1, "giftIds is empty");
        return;
    L9:
        return;
    L7:
        r.o().M(new GetGiftInfosReq.Builder().gift_ids(r4).uid(Long.valueOf(com.yy.appbase.account.b.n())).build(), new C2520a(this, r4, r5));
    }

    public void n(com.yy.hiyo.wallet.base.revenue.gift.bean.a r4, k<ActItemGetRes> r5) {
        if (r4 != null) goto L4;
        return;
    L4:
        ActItemGetReq r6 = new ActItemGetReq.Builder().item_id(Long.valueOf(r4.d())).type(Integer.valueOf(r4.i())).token(r4.h()).build();
        r.o().M(r6, new e(this, r5));
    }

    public void o(String r4, k<FreeGiftGetRes> r5) {
        FreeGiftGetReq r6 = new FreeGiftGetReq.Builder().prop_id(Long.valueOf(p1.P(r4))).build();
        r.o().M(r6, new d(this, r5));
    }

    public void p(String r4, k<FreeGiftGetLimitRes> r5) {
        if (r4 != null) goto L4;
        r4 = "";
    L4:
        FreeGiftGetLimitReq r0 = new FreeGiftGetLimitReq.Builder().build();
        r.o().N(r4, r0, new c(this, r5));
    }

    public void q(int r3, k<GetGiftDescriptionRes> r4) {
        GetGiftDescriptionReq r5 = new GetGiftDescriptionReq.Builder().gift_id(Integer.valueOf(r3)).build();
        r.o().M(r5, new h(this, r4));
    }

    public void r(int r3, k<GetPeriodPoolInfoRes> r4) {
        GetPeriodPoolInfoReq r5 = new GetPeriodPoolInfoReq.Builder().prop_id(Integer.valueOf(r3)).build();
        r.o().M(r5, new g(this, r4));
    }

    public void s() {
        r.o().S(this.a);
    }
}
