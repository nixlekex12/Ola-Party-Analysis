package com.yy.hiyo.wallet.base.revenue.gift;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.g;
import com.yy.hiyo.wallet.base.revenue.gift.bean.i;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.zip.InflaterOutputStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class c {
    private static Comparator<Object> a;

    class a implements Runnable {
        final /* synthetic */ com.yy.hiyo.wallet.base.revenue.gift.event.e a;
        final /* synthetic */ Object b;

        a(com.yy.hiyo.wallet.base.revenue.gift.event.e r1, Object r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.b(this.b);
        }
    }

    class b implements Runnable {
        final /* synthetic */ com.yy.hiyo.wallet.base.revenue.gift.event.e a;
        final /* synthetic */ int b;
        final /* synthetic */ String c;

        b(com.yy.hiyo.wallet.base.revenue.gift.event.e r1, int r2, String r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.onFailed(this.b, this.c);
        }
    }

    static {
        a = new com.yy.hiyo.wallet.base.revenue.gift.b();
    }

    public static Long A(Object r2, Long r3) {
        if ((r2 instanceof Long) == false) goto L7;
        return (Long) r2;
    L7:
        if ((r2 instanceof Number) == false) goto L11;
        return Long.valueOf(((Number) r2).longValue());
    L11:
        if ((r2 instanceof String) == true) goto L17;
    L16:
        return r3;
    L17:
        return Long.valueOf((long) Double.parseDouble((String) r2));
    L14:
        e = move-exception;
        m.e("GiftUtils", e);
        goto L16
    }

    public static String B(Object r1) {
        if ((r1 instanceof String) == true) goto L5;
        if (r1 != null) goto L8;
        return null;
    L8:
        return String.valueOf(r1);
    L5:
        return (String) r1;
    }

    public static String C(String r1, String r2) {
        if (p1.G(r1) == true) goto L5;
        return r1;
    L5:
        if (q(r1) == false) goto L8;
        return r1;
    L8:
        return r2 + r1;
    }

    public static String D(byte[] r3) {
        if (r3 != null) goto L5;
    L12:
        return "";
    L5:
        if (r3.length == 0) goto L12;
        ByteArrayOutputStream r1 = new ByteArrayOutputStream();
        InflaterOutputStream r2 = new InflaterOutputStream(r1);
        r2.write(r3);     // Catch: IOException -> L10
        r2.close();     // Catch: IOException -> L10
        return r1.toString("UTF-8");
    L10:
        e = move-exception;
        m.e("GiftJson", e);
        goto L12
    }

    public static /* synthetic */ int a(Object r0, Object r1) {
        return r(r0, r1);
    }

    public static void b(com.yy.hiyo.wallet.base.revenue.gift.event.e r1, int r2, String r3) {
        if (r1 != null) goto L5;
        return;
    L5:
        if (u.O() == false) goto L7;
        r1.onFailed(r2, r3);
        return;
    L7:
        u.W(new b(r1, r2, r3));
    }

    public static <T> void c(com.yy.hiyo.wallet.base.revenue.gift.event.e<T> r1, T r2) {
        if (r1 != null) goto L5;
        return;
    L5:
        if (u.O() == false) goto L7;
        r1.b(r2);
        return;
    L7:
        u.W(new a(r1, r2));
    }

    public static boolean d(GiftItemInfo r4) {
        if (r4 != null) goto L5;
    L19:
        return false;
    L5:
        if (r.f(r4.getPricingList()) == true) goto L19;
        Iterator<GiftItemInfo.Pricing> r1 = r4.getPricingList().iterator();
    L9:
        if (r1.hasNext() == false) goto L17;
        GiftItemInfo.Pricing r2 = r1.next();
        if (r2 == null) goto L9;
        if (r2.getUserTypeLimit() != (-1)) goto L9;
        if (r4.getCount() != 0) goto L9;
        return false;
    L17:
        return true;
    }

    public static boolean e() {
        return false;
    }

    public static <T> List<T> f(Collection<T> r8, float r9, int r10, int r11) {
        int r0 = r8.size();
        if (r0 > 1) goto L6;
        return null;
    L6:
        PriorityQueue r2 = new PriorityQueue(r0 / 2, a);
        ArrayList r3 = new ArrayList();
        HashMap r4 = new HashMap();
        g(r8, r2, r3, r4);
        ArrayList r12 = new ArrayList(r0);
        int r5 = 0;
        if (r11 <= 0) goto L16;
        int r6 = (r0 - r2.size()) - r11;
        if (r6 <= 0) goto L16;
        r12.addAll(r2);
        int r13 = r3.size() - 1;
    L11:
        if (r13 < 0) goto L15;
        Object r14 = r3.get(r13);
        if (r5 >= r6) goto L15;
        r5 = r5 + 1;
        r12.add(r14);
        r13 = r13 - 1;
    L15:
        return r12;
    L16:
        int r15 = (int) (r2.size() * (1.0f - r9));
        int r1 = ((r0 - r2.size()) + r15) - r10;
        int r16 = r2.size() - r15;
        if (r1 > 0) goto L20;
        r16 = r16 - r1;
    L20:
        if (r11 > 0) goto L22;
    L24:
        Iterator r17 = r2.iterator();
        int r7 = 0;
    L26:
        if (r17.hasNext() == false) goto L38;
        Object r18 = r17.next();
        com.yy.hiyo.wallet.base.revenue.gift.bean.d r19 = k(r18);
        if (r7 > r16) goto L38;
        Integer r20 = (Integer) r4.get(Integer.valueOf(r19.r()));
        if (r20 != null) goto L33;
        int r21 = 0;
    L34:
        if (r21 == 0) goto L37;
        if (r19.o().b() >= r21) goto L26;
    L37:
        r12.add(r18);
        r7 = r7 + 1;
        r17.remove();
        goto L26
    L33:
        r21 = r20.intValue();
    L38:
        int r22 = (r0 - r7) - r11;
        if (r22 <= 0) goto L45;
        Iterator r23 = r2.iterator();
    L42:
        if (r23.hasNext() == false) goto L45;
        r12.add(r23.next());
        r22 = r22 - 1;
        if (r22 > 0) goto L42;
    L45:
        return r12;
    L22:
        if ((r0 - r16) <= r11) goto L24;
        r16 = r0 - r11;
        goto L24
    }

    private static <T> void g(Collection<T> r7, Queue<T> r8, List<T> r9, Map<Integer, Integer> r10) {
        Iterator<T> r11 = r7.iterator();
    L4:
        if (r11.hasNext() == false) goto L17;
        T r0 = r11.next();
        com.yy.hiyo.wallet.base.revenue.gift.bean.d r1 = k(r0);
        if (r1.y() == true) goto L7;
        if (o(r1.p()) <= 0) goto L10;
        i r2 = r1.o();
        if (r2 == null) goto L7;
        if (r2.b() <= 1) goto L7;
        r10.put(Integer.valueOf(r1.r()), Integer.valueOf(r2.b()));
    L10:
        r8.add(r0);
    L7:
        r9.add(r0);
        goto L4
    }

    @NonNull
    public static com.yy.hiyo.wallet.base.revenue.gift.bean.d h(@NonNull com.yy.hiyo.wallet.base.revenue.gift.bean.d r3, com.yy.hiyo.wallet.base.revenue.prop.bean.a r4, GiftItemInfo r5) {
        g r0 = g.n().o(r3.h().i()).n(r3.h().h()).k(r4.b).m(r4.a).l(r3.h().d()).p(r3.h().k()).q(r3.h().l()).j(r3.h().b()).i();
        return com.yy.hiyo.wallet.base.revenue.gift.bean.d.B().n(r0).p(r3.o()).q(r5).l(r4).m(r3.e()).r(r3.q()).o(r3.i()).s(r3.v()).k();
    }

    public static String i(GiftItemInfo r0) {
        if (r0 != null) goto L4;
        return "";
    L4:
        return r0.getGreetTitle();
    }

    public static String j(GiftItemInfo r0) {
        if (r0 != null) goto L4;
        return "";
    L4:
        return r0.getGreetTitle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> com.yy.hiyo.wallet.base.revenue.gift.bean.d k(T r1) {
        if ((r1 instanceof com.yy.hiyo.wallet.base.revenue.gift.bean.e) == false) goto L7;
        return ((com.yy.hiyo.wallet.base.revenue.gift.bean.e) r1).a();
    L7:
        if ((r1 instanceof com.yy.hiyo.wallet.base.revenue.gift.bean.d) == false) goto L11;
        return (com.yy.hiyo.wallet.base.revenue.gift.bean.d) r1;
    L11:
        throw new IllegalArgumentException("GiftBroResult 类型不对");
    }

    public static long l(GiftItemInfo r2, int r3) {
        return o(r2) * ((long) r3);
    }

    @Nullable
    public static GiftItemInfo.Effect m(GiftItemInfo r5, long r6) {
        GiftItemInfo.Effect r0 = null;
        if (r5 != null) goto L5;
    L18:
        return r0;
    L5:
        if (r.f(r5.getEffectLists()) == true) goto L18;
        Iterator<GiftItemInfo.Effect> r7 = r5.getEffectLists().iterator();
    L8:
        if (r7.hasNext() == false) goto L18;
        GiftItemInfo.Effect r1 = r7.next();
        if (r1 == null) goto L8;
        if (r1.getValue() <= r6) goto L14;
        if (r0 == null) goto L8;
        if (r1.getValue() <= r6) goto L8;
    L14:
        r0 = r1;
        goto L8
    }

    public static int n(GiftItemInfo r1, @Nullable GiftItemInfo r2, long r3) {
        if (r2 != null) goto L4;
    L6:
        if (r1 != null) goto L8;
    L10:
        if (r1 != null) goto L12;
    L14:
        if (r1 != null) goto L16;
    L18:
        if (r1 != null) goto L20;
    L26:
        if (r1 != null) goto L28;
    L34:
        if (r1 != null) goto L36;
    L40:
        if (r1 != null) goto L42;
    L50:
        if (r1 == null) goto L55;
        if (r1.getType() != 29) goto L55;
        int r4 = 129;
    L58:
        if (r1 != null) goto L60;
        return r4;
    L60:
        if (r1.isScreenHidden() == true) goto L62;
        return r4;
    L62:
        return r4 & (-2);
    L55:
        if (m(r1, r3) == null) goto L57;
        r4 = 5;
        goto L58
    L57:
        r4 = 3;
        goto L58
    L42:
        if (TextUtils.isEmpty(r1.getSvga()) == true) goto L44;
    L49:
        r4 = 9;
        goto L58
    L44:
        if (TextUtils.isEmpty(r1.getFullScreenSvga()) == false) goto L49;
        if (TextUtils.isEmpty(r1.getVideo()) == false) goto L49;
        if (TextUtils.isEmpty(r1.getReplaceSvga()) == true) goto L50;
    L36:
        if (r1.isEffectOnSvga() == false) goto L40;
        if (TextUtils.isEmpty(r1.getTinySvga()) == true) goto L40;
        r4 = 13;
        goto L58
    L28:
        if (r1.getType() != 31) goto L34;
        if (TextUtils.isEmpty(r1.getAmbienceInfo().b()) == true) goto L34;
        if (TextUtils.isEmpty(r1.getAmbienceInfo().e()) == true) goto L34;
        r4 = 513;
        goto L58
    L20:
        if (TextUtils.isEmpty(r1.getShootStart().getSvga()) == true) goto L26;
        if (TextUtils.isEmpty(r1.getShootFly().getSvga()) == true) goto L26;
        if (TextUtils.isEmpty(r1.getShootEnd().getSvga()) == true) goto L26;
        r4 = 65;
        goto L58
    L16:
        if (TextUtils.isEmpty(r1.getFaceChangeSvga()) == true) goto L18;
        r4 = 257;
        goto L58
    L12:
        if (TextUtils.isEmpty(r1.getVoiceSvga()) == true) goto L14;
        r4 = 33;
        goto L58
    L8:
        if (TextUtils.isEmpty(r1.getMoodSvga()) == true) goto L10;
        r4 = 17;
        goto L58
    L4:
        if (TextUtils.isEmpty(r2.getGiftBoxInfo().getNormalMp4()) == true) goto L6;
        r4 = 1025;
        goto L58
    }

    public static long o(GiftItemInfo r13) {
        if (r13 != null) goto L5;
    L26:
        if (r13 == null) goto L28;
        m.l("GiftUtils", "gift:" + r13.getPropsId() + ", getPricingList 0", new Object[0]);
    L28:
        return 0;
    L5:
        if (r.f(r13.getPricingList()) == true) goto L26;
        Iterator<GiftItemInfo.Pricing> r5 = r13.getPricingList().iterator();
        long r8 = -1;
    L9:
        if (r5.hasNext() == false) goto L19;
        GiftItemInfo.Pricing r10 = r5.next();
        if (r10 == null) goto L9;
        if (r8 != (-1)) goto L16;
        r8 = r10.getCurrencyAmount();
    L16:
        if (r10.getUserTypeLimit() == (-1)) goto L9;
        r8 = r10.getCurrencyAmount();
    L19:
        if (r8 > 0) goto L22;
        m.l("GiftUtils", "gift:" + r13.getPropsId() + ", giftPrice:" + r8, new Object[0]);
    L22:
        if (r8 != (-1)) goto L25;
        return 0;
    L25:
        return r8;
    }

    public static int p(long r4, int r6, int r7) {
        if (r4 == com.yy.appbase.account.b.n()) goto L5;
        int r5 = 1000000 * r6;
        if (r7 != 1) goto L9;
        return r5;
    L9:
        return r5 + (r6 * 100000);
    L5:
        return r6 * 1;
    }

    public static boolean q(String r2) {
        if (p1.G(r2) == true) goto L5;
        return false;
    L5:
        if (r2.indexOf("https://") != 0) goto L7;
    L8:
        return true;
    L7:
        if (r2.indexOf("http://") == 0) goto L8;
        return false;
    }

    private static /* synthetic */ int r(Object r2, Object r3) {
        return Long.compare(k(r2).f(), k(r3).f());
    }

    public static com.yy.hiyo.wallet.base.revenue.prop.bean.c s(String r1) {
        return t(com.yy.base.utils.json.a.f(r1));
    L4:
        e = move-exception;
        m.e("GiftUtils", e);
        return null;
    }

    public static com.yy.hiyo.wallet.base.revenue.prop.bean.c t(JSONObject r9) {
        com.yy.hiyo.wallet.base.revenue.prop.bean.c.b r0 = com.yy.hiyo.wallet.base.revenue.prop.bean.c.a();
        r0.f0(r9.optString("senderHeaderUrl", ""));
        r0.Z(r9.optString("receiverHeaderUrl", ""));
        r0.c0(r9.optString("bid", ""));
        r0.d0(r9.optLong("roomOwnerUid", 0));
        r0.G(r9.optInt("from_type", 0));
        JSONObject r1 = r9.optJSONObject("multiRevenueAmount");
        r0.S(r1);
        if (r1 == null) goto L5;
        r0.T(Long.valueOf(r1.optLong(com.yy.appbase.account.b.n() + "", 0)));
    L5:
        JSONObject r2 = r9.optJSONObject("ambienceCombo");
        if (r2 == null) goto L8;
        r0.K(r2.optInt("giftTotal", 0));
        r0.D(r2.optInt("expireSecond", 0));
    L8:
        r0.i0(r9.optString("staticIcon", ""));
        r0.J(r9.optString("giftSlogan", ""));
        r0.I(r9.optInt("giftLevel", 0));
        r0.m0(r9.optString("topId", ""));
        r0.j0(r9.optString("subId", ""));
        r0.z(r9.optInt("boxPropId", 0));
        JSONArray r3 = r9.optJSONArray("drawPropsList");
        if (r3 == null) goto L19;
        ArrayList r4 = new ArrayList();
        int r5 = 0;
    L12:
        if (r5 >= r3.length()) goto L18;
        com.yy.hiyo.wallet.base.revenue.prop.bean.a r6 = new com.yy.hiyo.wallet.base.revenue.prop.bean.a();     // Catch: JSONException -> L15
        JSONObject r7 = r3.getJSONObject(r5);     // Catch: JSONException -> L15
        r6.a = r7.optInt("propsId", 0);     // Catch: JSONException -> L15
        r6.b = r7.optInt("count", 0);     // Catch: JSONException -> L15
        r6.c = r7.optString("expand", "");     // Catch: JSONException -> L15
        r4.add(r6);     // Catch: JSONException -> L15
    L17:
        r5 = r5 + 1;
    L15:
        e = move-exception;
        e.printStackTrace();
        goto L17
    L18:
        r0.A(r4);
    L19:
        r0.n0(r9.optBoolean("triggerFullBroadcast", false));
        r0.F(r9.optString("familyName", ""));
        r0.E(r9.optString("familyLvIcon", ""));
        r0.C(r9.optString("diyContent", ""));
        r0.V(r9.optString("partIds", ""));
        r0.Y(r9.optString("propsParts", ""));
        return r0.B();
    }

    public static int u(long r3) {
        if (r3 < 2000) goto L7;
        return 1;
    L7:
        if (r3 < 10) goto L10;
        return 2;
    L10:
        return 3;
    }

    public static Boolean v(Object r1) {
        if ((r1 instanceof Boolean) == false) goto L7;
        return (Boolean) r1;
    L7:
        if ((r1 instanceof String) == false) goto L16;
        String r2 = (String) r1;
        if ("true".equalsIgnoreCase(r2) == false) goto L13;
        return Boolean.TRUE;
    L13:
        if ("false".equalsIgnoreCase(r2) == true) goto L15;
        return null;
    L15:
        return Boolean.FALSE;
    L16:
        return null;
    }

    public static Double w(Object r2) {
        if ((r2 instanceof Double) == false) goto L7;
        return (Double) r2;
    L7:
        if ((r2 instanceof Number) == false) goto L11;
        return Double.valueOf(((Number) r2).doubleValue());
    L11:
        if ((r2 instanceof String) == false) goto L20;
        return Double.valueOf((String) r2);
    L14:
        e = move-exception;
        m.e("GiftUtils", e);
        return null;
    L20:
        return null;
    }

    public static int x(Object r1, int r2) {
        if ((r1 instanceof Integer) == false) goto L7;
        return ((Integer) r1).intValue();
    L7:
        if ((r1 instanceof Number) == false) goto L11;
        return ((Number) r1).intValue();
    L11:
        if ((r1 instanceof String) == true) goto L18;
    L17:
        return r2;
    L18:
        return (int) Double.parseDouble((String) r1);
    L15:
        e = move-exception;
        m.e("GiftUtils", e);
        goto L17
    }

    public static Integer y(Object r2) {
        if ((r2 instanceof Integer) == false) goto L7;
        return (Integer) r2;
    L7:
        if ((r2 instanceof Number) == false) goto L11;
        return Integer.valueOf(((Number) r2).intValue());
    L11:
        if ((r2 instanceof String) == false) goto L20;
        return Integer.valueOf((int) Double.parseDouble((String) r2));
    L14:
        e = move-exception;
        m.e("GiftUtils", e);
        return null;
    L20:
        return null;
    }

    public static Long z(Object r2) {
        if ((r2 instanceof Long) == false) goto L7;
        return (Long) r2;
    L7:
        if ((r2 instanceof Number) == false) goto L11;
        return Long.valueOf(((Number) r2).longValue());
    L11:
        if ((r2 instanceof String) == false) goto L20;
        return Long.valueOf((long) Double.parseDouble((String) r2));
    L14:
        e = move-exception;
        m.e("GiftUtils", e);
        return null;
    L20:
        return null;
    }
}
