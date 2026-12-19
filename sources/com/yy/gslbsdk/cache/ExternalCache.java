package com.yy.gslbsdk.cache;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class ExternalCache {
    private static ExternalCache g;
    private Map<String, Map<String, List<String>>> a;
    private Map<String, Map<String, List<String>>> b;
    private boolean c;
    private NetType d;
    private int e;
    private boolean f;

    public static final enum NetType extends Enum<NetType> {
        private static final /* synthetic */ NetType[] $VALUES = null;
        public static final NetType GSLB_INNER = null;
        public static final NetType MOBILE_CMC = null;
        public static final NetType MOBILE_CNC = null;
        public static final NetType MOBILE_CTL = null;
        public static final NetType WIFI = null;
        private String name;
        private int value;

        static {
            NetType r0 = new NetType("WIFI", 0, "WIFI", 100);
            WIFI = r0;
            NetType r1 = new NetType("MOBILE_CTL", 1, "CTL", 1);
            MOBILE_CTL = r1;
            NetType r3 = new NetType("MOBILE_CNC", 2, "CNC", 2);
            MOBILE_CNC = r3;
            NetType r5 = new NetType("MOBILE_CMC", 3, "CMC", 3);
            MOBILE_CMC = r5;
            NetType r7 = new NetType("GSLB_INNER", 4, "gslb", 0);
            GSLB_INNER = r7;
            $VALUES = new NetType[]{r0, r1, r3, r5, r7};
        }

        private NetType(String r1, int r2, String r3, int r4) {
            super(r1, r2);
            this.name = r3;
            this.value = r4;
        }

        public static NetType valueOf(String r1) {
            return (NetType) Enum.valueOf(NetType.class, r1);
        }

        public static NetType[] values() {
            return (NetType[]) $VALUES.clone();
        }

        public String getName() {
            return this.name;
        }

        public int getValue() {
            return this.value;
        }
    }

    static {
    }

    private ExternalCache() {
        this.d = NetType.GSLB_INNER;
        this.e = -1;
        this.f = true;
        SharedPreferences r1 = PreferenceManager.getDefaultSharedPreferences(com.yy.gslbsdk.util.c.a);
        boolean r0 = r1.getBoolean("gslb_first_install", true);
        this.f = r0;
        if (r0 == false) goto L6;
        r1.edit().putBoolean("gslb_first_install", false).apply();
        return;
    }

    public static final ExternalCache a() {
        if (g != null) goto L6;
        g = new ExternalCache();
    L6:
        return g;
    }

    private List<String> b(Map<String, Map<String, List<String>>> r3, String r4) {
        LinkedList r0 = new LinkedList();
        Map<String, List<String>> r5 = r3.get(r4);
        if (r5 != null) goto L6;
        return r0;
    L6:
        if ("CN".equalsIgnoreCase(com.yy.gslbsdk.util.c.d) == false) goto L13;
        NetType r6 = e();
        if (r6 != NetType.WIFI) goto L10;
        List<String> r7 = d(r5);
    L11:
        r0.addAll(r7);
        goto L13
    L10:
        r7 = c(r5, r6);
    L13:
        if (TextUtils.isEmpty(com.yy.gslbsdk.util.c.d) == true) goto L19;
        List<String> r8 = r5.get(com.yy.gslbsdk.util.c.d.toUpperCase());
        if (r8 == null) goto L19;
        if (r8.isEmpty() == true) goto L19;
        r0.addAll(r8);
    L19:
        return r0;
    }

    private List<String> c(Map<String, List<String>> r4, NetType r5) {
        LinkedList r0 = new LinkedList();
        List<String> r1 = r4.get(String.valueOf(r5.getValue()));     // Catch: Exception -> L14
        if (r1 != null) goto L6;
    L8:
        List<String> r6 = r4.get(r5.getName());     // Catch: Exception -> L14
        if (r6 != null) goto L11;
    L17:
    L16:
        return r0;
    L11:
        if (r6.isEmpty() == true) goto L17;
        r0.addAll(r6);     // Catch: Exception -> L14
        goto L17
    L6:
        if (r1.isEmpty() == true) goto L8;
        r0.addAll(r1);     // Catch: Exception -> L14
    L14:
        e = move-exception;
        com.yy.gslbsdk.util.e.g("ExternalCache", e);
        goto L16
    }

    private List<String> d(Map<String, List<String>> r4) {
        LinkedList r0 = new LinkedList();
        List<String> r1 = c(r4, NetType.MOBILE_CTL);
        if (r1.isEmpty() == true) goto L5;
        r0.addAll(r1);
    L5:
        List<String> r2 = c(r4, NetType.MOBILE_CNC);
        if (r2.isEmpty() == true) goto L8;
        r0.addAll(r2);
    L8:
        List<String> r5 = c(r4, NetType.MOBILE_CMC);
        if (r5.isEmpty() == true) goto L11;
        r0.addAll(r5);
    L11:
        return r0;
    }

    private NetType e() {
        NetType r0 = this.d;
        NetType r1 = NetType.WIFI;
        if (r0 != r1) goto L6;
        return r1;
    L6:
        if (r0 != NetType.GSLB_INNER) goto L12;
        com.yy.gslbsdk.device.b r2 = DataCacheMgr.INSTANCE.getCachedNetStatusInfo();
        if (r2 == null) goto L12;
        return j(r2.a());
    L12:
        return this.d;
    }

    private boolean h() {
        NetType r0 = this.d;
        if (r0 != NetType.WIFI) goto L6;
        return true;
    L6:
        if (r0 != NetType.GSLB_INNER) goto L12;
        com.yy.gslbsdk.device.b r1 = DataCacheMgr.INSTANCE.getCachedNetStatusInfo();
        if (r1 != null) goto L10;
        return false;
    L10:
        if (r1.c() != 2) goto L15;
        return true;
    L15:
        return false;
    L12:
        return false;
    }

    private boolean i(int r2) {
        if (this.f == false) goto L6;
        r2 = r2 | 1;
    L6:
        if ((r2 & this.e) <= 0) goto L8;
        return true;
    L8:
        return false;
    }

    private NetType j(int r3) {
        NetType r0 = NetType.MOBILE_CTL;
        if (r0.getValue() != r3) goto L5;
        return r0;
    L5:
        NetType r1 = NetType.MOBILE_CNC;
        if (r1.getValue() != r3) goto L8;
        return r1;
    L8:
        NetType r2 = NetType.MOBILE_CMC;
        if (r2.getValue() != r3) goto L11;
        return r2;
    L11:
        NetType r4 = NetType.WIFI;
        if (r4.getValue() != r3) goto L15;
        return r4;
    L15:
        return NetType.GSLB_INNER;
    }

    public Map<String, List<String>> f(String r6, int r7) {
        if (this.c == true) goto L6;
        return null;
    L6:
        if (this.b != null) goto L11;
        if (this.a != null) goto L11;
        return null;
    L11:
        if (i(r7) == true) goto L13;
        return null;
    L13:
        LinkedList r8 = new LinkedList();
        Map<String, Map<String, List<String>>> r0 = this.b;
        if (r0 != null) goto L16;
    L20:
        Map<String, Map<String, List<String>>> r1 = this.a;
        if (r1 == null) goto L26;
        if (r1.containsKey(r6) == false) goto L26;
        r8.addAll(b(this.a, r6));
    L26:
        if (r8.isEmpty() == false) goto L28;
        return null;
    L28:
        LinkedList r9 = new LinkedList();
        LinkedList r2 = new LinkedList();
        int r3 = 0;
    L30:
        if (r3 >= r8.size()) goto L38;
        String r4 = (String) r8.get(r3);
        int r5 = com.yy.gslbsdk.control.a.v(r4);
        if (r5 != 4) goto L35;
        r9.add(r4);
    L37:
        r3 = r3 + 1;
        goto L30
    L35:
        if (r5 != 6) goto L37;
        r2.add(r4);
        goto L37
    L38:
        HashMap r10 = new HashMap();
        r10.put("all", r8);
        r10.put("4", r9);
        r10.put("6", r2);
        return r10;
    L16:
        if (r0.containsKey(r6) == false) goto L20;
        if (h() == true) goto L20;
        r8.addAll(b(this.b, r6));
        goto L20
    }

    public void g(String r3, int r4, com.yy.gslbsdk.b r5) {
        Map<String, List<String>> r6 = f(r3, r4);     // Catch: Exception -> L7
        if (r6 != null) goto L5;
        return;
    L5:
        r5.b = 0;     // Catch: Exception -> L7
        r5.c = 5;     // Catch: Exception -> L7
        r5.d = (String[]) r6.get("all").toArray(new String[0]);     // Catch: Exception -> L7
        r5.e = (String[]) r6.get("4").toArray(new String[0]);     // Catch: Exception -> L7
        r5.f = (String[]) r6.get("6").toArray(new String[0]);     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        com.yy.gslbsdk.util.e.g("ExternalCache", e);
    }
}
