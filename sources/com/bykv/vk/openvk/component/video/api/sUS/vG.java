package com.bykv.vk.openvk.component.video.api.sUS;

/* JADX INFO: loaded from: classes.dex */
public class vG {
    private static int icD = 4;
    private static boolean pvs = false;
    private static String vG = "";

    static {
    }

    public static void icD() {
        pvs = false;
        pvs(7);
    }

    public static void pvs() {
        pvs = true;
        pvs(3);
    }

    public static void pvs(int r0) {
        icD = r0;
    }

    public static void pvs(String r0) {
        vG = r0;
    }

    public static boolean vG() {
        return pvs;
    }
}
