package com.pgl.ssdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.hardware.input.InputManager;
import android.os.Build;
import android.view.InputDevice;
import android.view.MotionEvent;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.pgl.ssdk.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public class C3991u {
    private static int a;
    private static int b;
    private static int c;
    private static int d;
    private static int e;
    private static int f;
    private static boolean g;
    private static InputManager h;

    /* JADX INFO: renamed from: com.pgl.ssdk.u$a */
    static class a implements Runnable {
        final /* synthetic */ Context a;
        final /* synthetic */ int b;

        a(Context r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            InputManager r0 = C3991u.a(this.a);
            if (r0 != null) goto L5;
            return;
        L5:
            InputDevice r1 = r0.getInputDevice(this.b);
            C3991u.g();
            if (r1 != null) goto L11;
            C3991u.a();
            C3991u.b();
            String r2 = "nihc";
        L8:
            C3991u.a(r2);
            return;
        L11:
            if (r1.isVirtual() == false) goto L14;
            C3991u.c();
            C3991u.d();
            r2 = "vihc";
            goto L8
        L14:
            if (Build.VERSION.SDK_INT >= 29) goto L16;
            return;
        L16:
            if (a0.a(r1) == false) goto L20;
            C3991u.e();
            C3991u.f();
            C3991u.a("eihc");
            return;
        }
    }

    static /* synthetic */ int a() {
        int r0 = c;
        c = r0 + 1;
        return r0;
    }

    static InputManager a(Context r1) {
        if (h != null) goto L6;
        h = (InputManager) r1.getSystemService("input");
    L6:
        return h;
    }

    public static void a(MotionEvent r2, Context r3) {
        if (r2 == null) goto L11;
        if (r3 != null) goto L5;
        return;
    L5:
        if (r2.getRawX() <= 0.0f) goto L7;
    L9:
        AbstractC3974c.a(new a(r3, r2.getDeviceId()));
        return;
    L7:
        if (r2.getRawY() > 0.0f) goto L9;
        return;
    }

    static void a(String r2) {
        SharedPreferences r0 = L.a(C3992v.b());     // Catch: Throwable -> L6
        if (r0 == null) goto L9;
        int r1 = r0.getInt(r2, 0);     // Catch: Throwable -> L6
        r0.edit().putInt(r2, r1 + 1).apply();     // Catch: Throwable -> L6
        return;
    L9:
        return;
    }

    public static void a(JSONObject r2) {
        r2.put("vihc", d);     // Catch: JSONException -> L15
        r2.put("eihc", e);     // Catch: JSONException -> L15
        r2.put("nihc", f);     // Catch: JSONException -> L15
        r2.put("vic", a);     // Catch: JSONException -> L15
        r2.put("nic", c);     // Catch: JSONException -> L15
        r2.put("eic", b);     // Catch: JSONException -> L15
        return;
    }

    static /* synthetic */ int b() {
        int r0 = f;
        f = r0 + 1;
        return r0;
    }

    static /* synthetic */ int c() {
        int r0 = a;
        a = r0 + 1;
        return r0;
    }

    static /* synthetic */ int d() {
        int r0 = d;
        d = r0 + 1;
        return r0;
    }

    static /* synthetic */ int e() {
        int r0 = b;
        b = r0 + 1;
        return r0;
    }

    static /* synthetic */ int f() {
        int r0 = e;
        e = r0 + 1;
        return r0;
    }

    public static void g() {
        if (g == false) goto L10;
        return;
    L10:
        SharedPreferences r0 = L.a(C3992v.b());     // Catch: Throwable -> L9
        if (r0 == null) goto L12;
        f = r0.getInt("nihc", 0);     // Catch: Throwable -> L9
        e = r0.getInt("eihc", 0);     // Catch: Throwable -> L9
        d = r0.getInt("vihc", 0);     // Catch: Throwable -> L9
        g = true;     // Catch: Throwable -> L9
        return;
    L12:
        return;
    }
}
