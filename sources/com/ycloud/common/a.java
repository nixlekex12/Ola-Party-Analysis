package com.ycloud.common;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    private static String[] a;
    private static String[] b;
    private static String[] c;

    static {
        a = new String[]{"HUAWEI C8813Q", "NX531J", "GT-I8552", "Lenovo A820t", "GT-N8000", "2013022", "2014811", "R823T", "N958St", "HUAWEI SC-CL00", "Lenovo A830", "Moto X Pro", "GiONEE_E6mini", "DOOV_DOOV S1", "oppo-x909", "X805", "M045", "M040", "M032", "M030", "GT-I9200", "vivo X6Plus D", "ASUS_Z00DUO", "vivo Y37A", "Coolpad A8-930", "Meitu M4", "Lenovo S898t", "vivo Y37", "vivo Y28", "OPPO A53", "R7Plusm", "SM-J7108", "vivo Y51A", "LEX651", "SM-N9100", "vivo Y67A", "CHE-TL00H", "HUAWEI_NXT-AL10", "OPPO R7", "Mi Note 2", "vivo X6Plus A", "m1 note"};
        b = new String[]{"Redmi 3"};
        c = new String[0];
    }

    public static boolean a(String r5) {
        String[] r0 = c;
        int r1 = r0.length;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L9;
        if (r0[r3].equals(r5) == true) goto L6;
        r3 = r3 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }
}
