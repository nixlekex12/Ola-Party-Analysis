package com.yy.sdk.crashreport;

import android.content.Context;
import android.util.Log;
import com.yy.hiidostatis.api.HiidoSDK;

/* JADX INFO: loaded from: classes10.dex */
public class d {
    private static Boolean a;
    private static com.yy.hiidostatis.defs.d b;

    static {
        a = Boolean.FALSE;
        b = null;
    }

    public static void a(Context r3, String r4) {
        if (a.booleanValue() == false) goto L6;
        f.d("HiidoReport", "HiidoReport has init, please check!");
        return;
    L6:
        com.yy.hiidostatis.api.h r0 = new com.yy.hiidostatis.api.h();
        r0.f("3e30f849b40eacfcdd834c2ad4b08c1d");
        r0.e(r4);
        r0.g("CrashReprotFrom");
        r0.h(i.h());
        b = HiidoSDK.o().e();
        Log.e("HiidoReport", "context " + r3.toString() + " option " + r0.toString() + " appKey " + r0.b());
        b.n(r3, r0);
        a = Boolean.TRUE;
    }

    public static void b() {
        b.p(0, "Anr", "{Anr:Anr,crashid:" + i.n() + "}");
    }

    public static void c(boolean r3, String r4) {
        if (r3 == false) goto L5;
        StringBuilder r5 = new StringBuilder();
        r5.append("{Anr:AnrSuccess,crashid:");
        r4 = i.n();
    L6:
        r5.append(r4);
        r5.append("}");
        String r6 = r5.toString();
        b.p(0, "Anr", r6);
        return;
    L5:
        r5 = new StringBuilder();
        r5.append("{Anr:AnrFailed,crashid:");
        r5.append(i.n());
        r5.append(",res:");
        goto L6
    }

    public static void d(String r4) {
        b.p(0, "Crash", "{crashFile:" + r4 + ",crashid:" + i.n() + "}");
    }

    public static void e() {
        b.p(0, "Crash", "{crash:CrashInfoComm,crashid:" + i.n() + "}");
    }

    public static void f() {
        b.p(0, "Crash", "{crash:CrashInfoStart,crashid:" + i.n() + "}");
    }

    public static void g(boolean r3, String r4) {
        if (r3 == false) goto L5;
        StringBuilder r5 = new StringBuilder();
        r5.append("{crash:CrashSuccess,crashid:");
        r4 = i.n();
    L6:
        r5.append(r4);
        r5.append("}");
        String r6 = r5.toString();
        b.p(0, "Crash", r6);
        return;
    L5:
        r5 = new StringBuilder();
        r5.append("{crash:CrashFailed,crashid:");
        r5.append(i.n());
        r5.append(",res:");
        goto L6
    }

    public static void h() {
        b.p(0, "Crash", "{crash:crashInfodelete,crashid:" + i.n() + "}");
    }

    public static void i() {
        b.p(0, "Crash", "{crash:crashfiledelete,crashid:" + i.n() + "}");
    }

    public static void j() {
        b.p(0, "Crash", "{crash:crashOlddelete,crashid:" + i.n() + "}");
    }

    public static void k(String r4) {
        b.p(0, "Crash", "{crash:crashZipdelete,crashid:" + i.n() + "}");
    }

    public static void l(boolean r3, String r4) {
        if (r3 == false) goto L5;
        StringBuilder r5 = new StringBuilder();
        r5.append("{Feedback:FeedbackSuccess,crashid:");
        r4 = i.n();
    L6:
        r5.append(r4);
        r5.append("}");
        String r6 = r5.toString();
        b.p(0, "Feedback", r6);
        return;
    L5:
        r5 = new StringBuilder();
        r5.append("{Feedback:FeedbackFailed,crashid:");
        r5.append(i.n());
        r5.append(",res:");
        goto L6
    }

    public static void m() {
        b.p(0, "Crash", "{crash:FileNull,crashid:" + i.n() + "}");
    }

    public static void n() {
        b.p(0, "Crash", "{crash:JavaCrashGen,crashid:" + i.n() + "}");
    }

    public static void o() {
        b.p(0, "Crash", "{crash:JavaCrashDumpSuc,crashid:" + i.n() + "}");
    }

    public static void p() {
        b.p(0, "Crash", "{crash:NativeCrashDumpSuc,crashid:" + i.n() + "}");
    }

    public static void q() {
        b.p(0, "Crash", "{crash:NativeCrashSymSuc,crashid:" + i.n() + "}");
    }

    public static void r(String r4, boolean r5, String r6) {
        if (r5 == false) goto L5;
        StringBuilder r7 = new StringBuilder();
        r7.append("{OtherSuccess:");
        r7.append(r4);
        r7.append(",");
        r7.append("crashid:");
        r7.append(i.n());
    L6:
        r7.append("}");
        String r8 = r7.toString();
        b.p(0, "Other", r8);
        return;
    L5:
        r7 = new StringBuilder();
        r7.append("{OtherFailed:");
        r7.append(r4);
        r7.append(",");
        r7.append("crashid:");
        r7.append(i.n());
        r7.append(",res:");
        r7.append(r6);
        goto L6
    }
}
