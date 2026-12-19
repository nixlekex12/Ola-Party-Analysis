package com.yy.hiyo.wallet.prop.sdk;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftBroadcastMessage;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftMulBroadcastMessage;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftPushBroMessage;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class h {

    class a implements com.yy.appbase.callback.b<com.yy.hiyo.wallet.base.revenue.gift.bean.d> {
        final /* synthetic */ com.yy.appbase.callback.b a;
        final /* synthetic */ h b;

        a(h r1, com.yy.appbase.callback.b r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(com.yy.hiyo.wallet.base.revenue.gift.bean.d r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, String r3, Object... r4) {
            this.a.W8(r2, r3, r4);
        }

        public void a(com.yy.hiyo.wallet.base.revenue.gift.bean.d r2, Object... r3) {
            this.a.O1(r2, new Object[0]);
        }
    }

    class b implements com.yy.hiyo.wallet.base.revenue.gift.event.e<List<GiftItemInfo>> {
        final /* synthetic */ int a;
        final /* synthetic */ GiftBroadcastMessage b;
        final /* synthetic */ com.yy.appbase.callback.b c;
        final /* synthetic */ h d;

        b(h r1, int r2, GiftBroadcastMessage r3, com.yy.appbase.callback.b r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        public void a(List<GiftItemInfo> r7) {
            GiftItemInfo r1 = null;
            if (r7 != null) goto L5;
        L19:
            this.c.O1(h.a(this.d, this.b, null, null), new Object[0]);
            return;
        L5:
            if (r7.size() <= 0) goto L19;
            if (this.a <= 0) goto L17;
            Iterator<GiftItemInfo> r8 = r7.iterator();
            GiftItemInfo r2 = null;
        L10:
            if (r8.hasNext() == false) goto L18;
            GiftItemInfo r3 = r8.next();
            if (r3.getPropsId() == this.a) goto L13;
            if (r3.getPropsId() != this.b.getPropsId()) goto L10;
            r2 = r3;
            goto L10
        L13:
            r1 = r3;
        L18:
            this.c.O1(h.a(this.d, this.b, r2, r1), new Object[0]);
            return;
        L17:
            r2 = r7.get(0);
            goto L18
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(List<GiftItemInfo> r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r3, String r4) {
            this.c.O1(h.a(this.d, this.b, null, null), new Object[0]);
        }
    }

    class c implements com.yy.hiyo.wallet.base.revenue.gift.event.e<List<GiftItemInfo>> {
        final /* synthetic */ com.yy.appbase.callback.b a;
        final /* synthetic */ GiftMulBroadcastMessage b;
        final /* synthetic */ h c;

        c(h r1, com.yy.appbase.callback.b r2, GiftMulBroadcastMessage r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        public void a(List<GiftItemInfo> r5) {
            if (r5 != null) goto L5;
        L7:
            this.a.O1(null, new Object[0]);
            return;
        L5:
            if (r5.size() <= 0) goto L7;
            this.a.O1(h.b(this.c, this.b, r5.get(0)), new Object[0]);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(List<GiftItemInfo> r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r3, String r4) {
            this.a.W8(r3, r4, new Object[0]);
        }
    }

    public h() {
    }

    static /* synthetic */ com.yy.hiyo.wallet.base.revenue.gift.bean.d a(h r0, GiftBroadcastMessage r1, GiftItemInfo r2, GiftItemInfo r3) {
        return r0.c(r1, r2, r3);
    }

    static /* synthetic */ com.yy.hiyo.wallet.base.revenue.gift.bean.d b(h r0, GiftMulBroadcastMessage r1, GiftItemInfo r2) {
        return r0.l(r1, r2);
    }

    @NonNull
    private com.yy.hiyo.wallet.base.revenue.gift.bean.d c(@NonNull GiftBroadcastMessage r11, GiftItemInfo r12, GiftItemInfo r13) {
        if (r12 != null) goto L5;
        com.yy.base.logger.m.d("FTGiftBroadcast", "handleGiftBroAsync can not found gift: %s", new Object[]{Integer.valueOf(r11.getPropsId())});
    L5:
        String r3 = r11.getExpand();
        com.yy.hiyo.wallet.base.revenue.gift.bean.g.b r14 = com.yy.hiyo.wallet.base.revenue.gift.bean.g.n().k(r11.getPropsCount()).l(r11.getPropsCurrencyAmount()).m(r11.getPropsId()).n(Collections.singletonList(com.yy.hiyo.wallet.base.revenue.gift.bean.f.c().e(r11.getRecvUid()).d(r11.getRecvNickname()).c())).o(com.yy.hiyo.wallet.base.revenue.gift.bean.f.c().e(r11.getUid()).d(r11.getUserNickname()).c()).p(r11.getUsedChannel()).q(r11.getUsedTime());
        String r4 = null;
        JSONObject r5 = com.yy.base.utils.json.a.f(r3);     // Catch: JSONException -> L17
        com.yy.hiyo.wallet.base.revenue.prop.bean.c r6 = com.yy.hiyo.wallet.base.revenue.gift.c.t(r5);     // Catch: JSONException -> L17
        com.yy.hiyo.wallet.base.revenue.gift.bean.i r7 = h(r5);     // Catch: JSONException -> L15
        com.yy.hiyo.wallet.base.revenue.gift.bean.h r8 = k(r5);     // Catch: JSONException -> L13
        r14.j(r7);     // Catch: JSONException -> L11
        r4 = r5.optString("vipInfo");     // Catch: JSONException -> L11
    L22:
        return com.yy.hiyo.wallet.base.revenue.gift.bean.d.B().n(r14.i()).m(r6).j(r13).p(r7).o(r8).q(r12).s(r4).k();
    L11:
        e = e;
    L20:
        com.yy.base.logger.m.c("FTGiftBroadcast", "handleGiftBro %s", e, new Object[]{r3});
    L13:
        e = e;
        r8 = null;
    L15:
        e = e;
        r7 = null;
    L19:
        r8 = r7;
    L17:
        e = e;
        r6 = null;
        r7 = null;
        goto L19
    }

    private com.yy.hiyo.wallet.base.k d() {
        return (com.yy.hiyo.wallet.base.k) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.k.class);
    }

    private com.yy.hiyo.wallet.base.revenue.gift.bean.i h(JSONObject r17) {
        if (r17 != null) goto L11;
        com.yy.base.logger.m.d("FTGiftBroadcast", "parseExpandCombo parse expand fail, for jo is null", new Object[0]);
        return null;
    L11:
        JSONObject r4 = r17.getJSONObject("comboInfo");     // Catch: Exception -> L8
        int r7 = r4.optInt("comboHits", 0);     // Catch: Exception -> L8
        long r10 = r4.optLong("intervalTime", 0);     // Catch: Exception -> L8
        long r12 = r4.optLong("firstSendTime", 0);     // Catch: Exception -> L8
        long r14 = r17.optLong("usedTimeMS", 0);     // Catch: Exception -> L8
        return new com.yy.hiyo.wallet.base.revenue.gift.bean.i(r7, r10, r4.optBoolean("isFinishCombo", false), r12, r14);
    L8:
        e = move-exception;
        com.yy.base.logger.m.c("FTGiftBroadcast", "parseExpandCombo parse expand fail", e, new Object[0]);
        return null;
    }

    private com.yy.hiyo.wallet.base.revenue.gift.bean.h k(JSONObject r8) {
        if (r8 != null) goto L13;
        com.yy.base.logger.m.d("FTGiftBroadcast", "parseGiftExpand parse expand fail, for jo is null", new Object[0]);
        return null;
    L13:
    L10:
        e = move-exception;
        com.yy.base.logger.m.c("FTGiftBroadcast", "parseGiftExpand parse expand fail", e, new Object[0]);
        return null;
    L7:
        if (r8.has("comboEffectLevel") == false) goto L15;
        JSONObject r9 = r8.getJSONObject("comboEffectLevel");     // Catch: Exception -> L10
        return new com.yy.hiyo.wallet.base.revenue.gift.bean.h(r9.optInt("lackComboCount", 0), r9.optString("triggerEffectLevel", ""), r9.optString("targetEffectLevel", ""), r9.optBoolean("comboProgressNotice", false));
    L15:
        return null;
    }

    private com.yy.hiyo.wallet.base.revenue.gift.bean.d l(GiftMulBroadcastMessage r12, GiftItemInfo r13) {
        if (r13 != null) goto L5;
        com.yy.base.logger.m.d("FTGiftBroadcast", "handleGiftBroAsync can not found gift: %s", new Object[]{Integer.valueOf(r12.getPropsId())});
    L5:
        String r3 = r12.getExpand();
        com.yy.base.logger.m.l("FTGiftBroadcast", "handleGiftBro expandStr = %s", new Object[]{r3});
        if (r12.getSenderUserInfo() != null) goto L8;
        long r4 = 0;
    L10:
        if (r12.getSenderUserInfo() != null) goto L12;
        String r6 = "";
    L13:
        com.yy.hiyo.wallet.base.revenue.gift.bean.f r5 = com.yy.hiyo.wallet.base.revenue.gift.bean.f.c().e(r4).d(r6).c();
        ArrayList r7 = new ArrayList();
        Iterator<GiftMulBroadcastMessage.UserInfo> r8 = r12.getRecverUserInfos().iterator();
    L15:
        if (r8.hasNext() == false) goto L17;
        GiftMulBroadcastMessage.UserInfo r9 = r8.next();
        r7.add(com.yy.hiyo.wallet.base.revenue.gift.bean.f.c().e(r9.getUid()).d(r9.getNickName()).c());
        goto L15
    L17:
        com.yy.hiyo.wallet.base.revenue.gift.bean.g.b r14 = com.yy.hiyo.wallet.base.revenue.gift.bean.g.n().k(r12.getPropsCount()).m(r12.getPropsId()).n(r7).o(r5).p(r12.getUsedChannel());
        com.yy.hiyo.wallet.base.revenue.prop.bean.c r10 = null;
    L32:
        e = e;
        com.yy.hiyo.wallet.base.revenue.prop.bean.c r11 = null;
        com.yy.hiyo.wallet.base.revenue.gift.bean.i r15 = null;
    L34:
        com.yy.hiyo.wallet.base.revenue.gift.bean.h r16 = r15;
    L35:
        com.yy.base.logger.m.c("FTGiftBroadcast", "handleGiftBro %s", e, new Object[]{r3});
        String r0 = null;
    L36:
        r10 = r11;
    L38:
        return com.yy.hiyo.wallet.base.revenue.gift.bean.d.B().n(r14.i()).m(r10).p(r15).o(r16).q(r13).s(r0).k();
    L19:
        if (TextUtils.isEmpty(r3) == true) goto L31;
        JSONObject r17 = com.yy.base.utils.json.a.f(r3);     // Catch: JSONException -> L32
        r11 = com.yy.hiyo.wallet.base.revenue.gift.c.t(r17);     // Catch: JSONException -> L32
        r15 = h(r17);     // Catch: JSONException -> L29
        r16 = k(r17);     // Catch: JSONException -> L27
        r14.j(r15);     // Catch: JSONException -> L25
        r0 = r17.optString("vipInfo");     // Catch: JSONException -> L25
    L25:
        e = e;
    L27:
        e = e;
        r16 = null;
    L29:
        e = e;
        r15 = null;
        goto L34
    L31:
        r0 = null;
        r15 = null;
        r16 = null;
        goto L38
    L12:
        r6 = r12.getSenderUserInfo().getNickName();
        goto L13
    L8:
        r4 = r12.getSenderUserInfo().getUid();
        goto L10
    }

    public void e(@NonNull GiftBroadcastMessage r7, com.yy.appbase.callback.b<com.yy.hiyo.wallet.base.revenue.gift.bean.d> r8) {
        ArrayList r0 = new ArrayList();
        int r2 = com.yy.base.utils.json.a.f(r7.getExpand()).optInt("boxPropId", 0);     // Catch: JSONException -> L9
        if (r2 > 0) goto L14;
    L12:
        r0.add(Integer.valueOf(r7.getPropsId()));
        d().On(r7.getUsedChannel(), r0, new b(this, r2, r7, r8));
        return;
    L14:
        r0.add(Integer.valueOf(r2));     // Catch: JSONException -> L7
    L7:
        e = e;
    L11:
        com.yy.base.logger.m.c("FTGiftBroadcast", "handleGiftBro %s", e, new Object[0]);
    L9:
        e = e;
        r2 = 0;
        goto L11
    }

    public void f(GiftMulBroadcastMessage r5, com.yy.appbase.callback.b<com.yy.hiyo.wallet.base.revenue.gift.bean.d> r6) {
        ArrayList r0 = new ArrayList();
        r0.add(Integer.valueOf(r5.getPropsId()));
        d().On(r5.getUsedChannel(), r0, new c(this, r6, r5));
    }

    public void g(GiftPushBroMessage r3, com.yy.hiyo.wallet.base.revenue.gift.event.e<List<GiftItemInfo>> r4) {
        ArrayList r0 = new ArrayList();
        r0.add(Integer.valueOf(r3.getPropsId()));
        d().On(r3.getUsedChannel(), r0, r4);
    }

    public com.yy.hiyo.wallet.base.revenue.gift.bean.d i(String r7) {
        com.yy.base.logger.m.o();
        if (TextUtils.isEmpty(r7) == false) goto L16;
        com.yy.base.logger.m.d("FTGiftBroadcast", "handleGiftBro giftMsg is empty!!", new Object[0]);
        return null;
    L16:
        GiftBroadcastMessage r4 = (GiftBroadcastMessage) com.yy.base.utils.json.a.j(r7, GiftBroadcastMessage.class);     // Catch: Exception -> L13
        if (r4 != null) goto L10;
        com.yy.base.logger.m.d("FTGiftBroadcast", "handleGiftBro parse giftMsg is null, %s", new Object[]{r7});     // Catch: Exception -> L13
    L15:
        return null;
    L10:
        return c(r4, null, null);
    L13:
        e = move-exception;
        com.yy.base.logger.m.c("FTGiftBroadcast", "handleGiftBro parse giftMsg error, %s", e, new Object[]{r7});
        goto L15
    }

    public void j(String r7, com.yy.appbase.callback.b<com.yy.hiyo.wallet.base.revenue.gift.bean.d> r8) {
        com.yy.base.logger.m.o();
        if (TextUtils.isEmpty(r7) == false) goto L16;
        com.yy.base.logger.m.d("FTGiftBroadcast", "handleGiftBro giftMsg is empty!!", new Object[0]);
        r8.O1(null, new Object[0]);
        return;
    L16:
        GiftBroadcastMessage r4 = (GiftBroadcastMessage) com.yy.base.utils.json.a.j(r7, GiftBroadcastMessage.class);     // Catch: Exception -> L12
        if (r4 == null) goto L10;
        e(r4, new a(this, r8));     // Catch: Exception -> L12
    L15:
        return;
    L10:
        r8.O1(null, new Object[0]);     // Catch: Exception -> L12
        com.yy.base.logger.m.d("FTGiftBroadcast", "handleGiftBro parse giftMsg is null, %s", new Object[]{r7});     // Catch: Exception -> L12
    L12:
        e = move-exception;
        r8.O1(null, new Object[0]);
        com.yy.base.logger.m.c("FTGiftBroadcast", "handleGiftBro parse giftMsg error, %s", e, new Object[]{r7});
    }

    public void m(String r7, com.yy.appbase.callback.b<com.yy.hiyo.wallet.base.revenue.gift.bean.d> r8) {
        com.yy.base.logger.m.o();
        if (TextUtils.isEmpty(r7) == false) goto L16;
        com.yy.base.logger.m.d("FTGiftBroadcast", "parseMulGiftBro giftMsg is empty!!", new Object[0]);
        r8.O1(null, new Object[0]);
        return;
    L16:
        GiftMulBroadcastMessage r4 = (GiftMulBroadcastMessage) com.yy.base.utils.json.a.j(r7, GiftMulBroadcastMessage.class);     // Catch: Exception -> L12
        if (r4 == null) goto L10;
        f(r4, r8);     // Catch: Exception -> L12
    L15:
        return;
    L10:
        com.yy.base.logger.m.d("FTGiftBroadcast", "parseMulGiftBro parse giftMsg is null, %s", new Object[]{r7});     // Catch: Exception -> L12
        r8.O1(null, new Object[0]);     // Catch: Exception -> L12
    L12:
        e = move-exception;
        com.yy.base.logger.m.c("FTGiftBroadcast", "parseMulGiftBro parse giftMsg error, %s", e, new Object[]{r7});
        r8.O1(null, new Object[0]);
    }
}
