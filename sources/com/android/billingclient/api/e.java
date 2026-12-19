package com.android.billingclient.api;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.AnyThread;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.play_billing.zzb;
import com.google.android.gms.internal.play_billing.zzfa;
import com.google.android.gms.internal.play_billing.zzfb;
import com.google.android.gms.internal.play_billing.zzfe;
import com.google.android.gms.internal.play_billing.zzff;
import com.google.android.gms.internal.play_billing.zzfh;
import com.google.android.gms.internal.play_billing.zzfj;
import com.google.android.gms.internal.play_billing.zzfl;
import com.google.android.gms.internal.play_billing.zzfm;
import com.google.android.gms.internal.play_billing.zzfu;
import com.google.android.gms.internal.play_billing.zzfw;
import com.google.android.gms.internal.play_billing.zzm;
import com.google.android.gms.internal.play_billing.zzu;
import com.google.android.gms.internal.play_billing.zzz;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
class e extends BillingClient {
    private volatile int a;
    private final String b;
    private final Handler c;
    private volatile k1 d;
    private Context e;
    private e0 f;
    private volatile com.google.android.gms.internal.play_billing.zze g;
    private volatile w h;
    private boolean i;
    private boolean j;
    private int k;
    private boolean l;
    private boolean m;
    private boolean n;
    private boolean o;
    private boolean p;
    private boolean q;
    private boolean r;
    private boolean s;
    private boolean t;
    private boolean u;
    private boolean v;
    private boolean w;
    private r0 x;
    private boolean y;
    private ExecutorService z;

    @AnyThread
    private e(Context r8, r0 r9, m r10, String r11, String r12, @Nullable c r13, @Nullable e0 r14) {
        this.c = new Handler(Looper.getMainLooper());
        this.k = 0;
        this.b = r11;
        k(r8, r10, r9, r13, r11, null);
    }

    @AnyThread
    e(@Nullable String r1, r0 r2, Context r3, m0 r4, @Nullable e0 r5) {
        this.c = new Handler(Looper.getMainLooper());
        this.k = 0;
        this.b = B();
        this.e = r3.getApplicationContext();
        zzfl r6 = zzfm.zzv();
        r6.zzj(B());
        r6.zzi(this.e.getPackageName());
        this.f = new j0(this.e, (zzfm) r6.zzc());
        zzb.zzj("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.d = new k1(this.e, null, this.f);
        this.x = r2;
    }

    @AnyThread
    e(@Nullable String r9, r0 r10, Context r11, m r12, @Nullable c r13, @Nullable e0 r14) {
        this(r11, r10, r12, B(), null, r13, null);
    }

    private final g A() {
        if (this.a == 0) goto L9;
        if (this.a == 3) goto L9;
        return g0.j;
    L9:
        return g0.m;
    }

    @SuppressLint({"PrivateApi"})
    private static String B() {
        return (String) Class.forName("com.android.billingclient.ktx.BuildConfig").getField("VERSION_NAME").get(null);
    L4:
        return "6.0.1";
    }

    @Nullable
    private final Future C(Callable r5, long r6, @Nullable final Runnable r8, Handler r9) {
        if (this.z != null) goto L11;
        this.z = com.yy.base.taskexecutor.hook.a.e(zzb.zza, new s(this), "\u200bcom.android.billingclient.api.BillingClientImpl", "com.android.billingclient.api.BillingClientImpl#zzS");
    L11:
        final Future r7 = this.z.submit(r5);     // Catch: Exception -> L8
        r9.postDelayed(new x1(r7, r8), (long) (r6 * 0.95d));
        return r7;
    L8:
        e = move-exception;
        zzb.zzk("BillingClient", "Async task throws exception!", e);
        return null;
    }

    private final void D(String r10, final l r11) {
        if (d() == true) goto L7;
        e0 r12 = this.f;
        g r2 = g0.m;
        r12.b(d0.a(2, 9, r2));
        r11.c(r2, zzu.zzk());
        return;
    L7:
        if (TextUtils.isEmpty(r10) == false) goto L11;
        zzb.zzj("BillingClient", "Please provide a valid product type.");
        e0 r13 = this.f;
        g r3 = g0.g;
        r13.b(d0.a(50, 9, r3));
        r11.c(r3, zzu.zzk());
        return;
    L11:
        if (C(new z1(this, r10, r11), CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL, new w1(this, r11), y()) != null) goto L14;
        g r14 = A();
        this.f.b(d0.a(25, 9, r14));
        r11.c(r14, zzu.zzk());
        return;
    }

    private final void E(g r6, int r7, int r8) {
        if (r6.b() == 0) goto L6;
        e0 r0 = this.f;
        zzfa r2 = zzfb.zzv();
        zzfh r3 = zzfj.zzv();
        r3.zzj(r6.b());
        r3.zzi(r6.a());
        r3.zzk(r7);
        r2.zzi(r3);
        r2.zzk(5);
        zzfu r9 = zzfw.zzv();
        r9.zzi(r8);
        r2.zzj((zzfw) r9.zzc());
        r0.b((zzfb) r2.zzc());
        return;
    L6:
        e0 r10 = this.f;
        zzfe r11 = zzff.zzv();
        r11.zzj(5);
        zzfu r1 = zzfw.zzv();
        r1.zzi(r8);
        r11.zzi((zzfw) r1.zzc());
        r10.c((zzff) r11.zzc());
    }

    static /* bridge */ /* synthetic */ int F(e r0) {
        return r0.k;
    }

    static /* bridge */ /* synthetic */ Context G(e r0) {
        return r0.e;
    }

    static /* bridge */ /* synthetic */ Handler J(e r0) {
        return r0.y();
    }

    static /* bridge */ /* synthetic */ e0 K(e r0) {
        return r0.f;
    }

    static /* bridge */ /* synthetic */ g L(e r0) {
        return r0.A();
    }

    static /* bridge */ /* synthetic */ com.google.android.gms.internal.play_billing.zze M(e r0) {
        return r0.g;
    }

    static /* bridge */ /* synthetic */ Future R(e r6, Callable r7, long r8, Runnable r10, Handler r11) {
        return r6.C(r7, CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL, r10, r11);
    }

    static /* bridge */ /* synthetic */ void S(e r0, int r1) {
        r0.a = r1;
    }

    static /* bridge */ /* synthetic */ void T(e r0, int r1) {
        r0.k = r1;
    }

    static /* bridge */ /* synthetic */ void U(e r0, boolean r1) {
        r0.o = r1;
    }

    static /* bridge */ /* synthetic */ void V(e r0, boolean r1) {
        r0.p = r1;
    }

    static /* bridge */ /* synthetic */ void W(e r0, boolean r1) {
        r0.q = r1;
    }

    static /* bridge */ /* synthetic */ void X(e r0, boolean r1) {
        r0.r = r1;
    }

    static /* bridge */ /* synthetic */ void Y(e r0, boolean r1) {
        r0.s = r1;
    }

    static /* bridge */ /* synthetic */ void Z(e r0, boolean r1) {
        r0.t = r1;
    }

    static /* bridge */ /* synthetic */ void a0(e r0, boolean r1) {
        r0.u = r1;
    }

    static /* bridge */ /* synthetic */ void b0(e r0, boolean r1) {
        r0.v = r1;
    }

    static /* bridge */ /* synthetic */ void c0(e r0, boolean r1) {
        r0.w = r1;
    }

    private void k(Context r1, m r2, r0 r3, @Nullable c r4, String r5, @Nullable e0 r6) {
        this.e = r1.getApplicationContext();
        zzfl r7 = zzfm.zzv();
        r7.zzj(r5);
        r7.zzi(this.e.getPackageName());
        if (r6 != null) goto L6;
        r6 = new j0(this.e, (zzfm) r7.zzc());
    L6:
        this.f = r6;
        if (r2 != null) goto L9;
        zzb.zzj("BillingClient", "Billing client should have a valid listener but the provided is null.");
    L9:
        this.d = new k1(this.e, r2, r4, this.f);
        this.x = r3;
        if (r4 == null) goto L12;
        boolean r8 = true;
    L13:
        this.y = r8;
        return;
    L12:
        r8 = false;
        goto L13
    }

    static /* bridge */ /* synthetic */ void l(e r0, boolean r1) {
        r0.l = r1;
    }

    static /* bridge */ /* synthetic */ void m(e r0, boolean r1) {
        r0.m = r1;
    }

    static /* bridge */ /* synthetic */ void n(e r0, boolean r1) {
        r0.n = r1;
    }

    static /* bridge */ /* synthetic */ void o(e r0, com.google.android.gms.internal.play_billing.zze r1) {
        r0.g = r1;
    }

    static /* bridge */ /* synthetic */ void p(e r0, boolean r1) {
        r0.j = r1;
    }

    static /* bridge */ /* synthetic */ void q(e r0, boolean r1) {
        r0.i = r1;
    }

    static /* synthetic */ w0 x(e r17, String r18, int r19) {
        zzb.zzi("BillingClient", "Querying owned items, item type: ".concat(String.valueOf(r18)));
        ArrayList r0 = new ArrayList();
        boolean r6 = true;
        Bundle r3 = zzb.zzc(r17.n, r17.v, true, false, r17.b);
        List r4 = null;
        String r12 = null;
    L35:
        if (r17.n == false) goto L11;
        com.google.android.gms.internal.play_billing.zze r8 = r17.g;     // Catch: Exception -> L32
        if (r6 == r17.v) goto L9;
        int r9 = 9;
    L10:
        Bundle r10 = r8.zzj(r9, r17.e.getPackageName(), r18, r12, r3);     // Catch: Exception -> L32
    L12:
        x0 r11 = y0.a(r10, "BillingClient", "getPurchase()");
        g r13 = r11.a();
        if (r13 != g0.l) goto L14;
        ArrayList<String> r14 = r10.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
        ArrayList<String> r15 = r10.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
        ArrayList<String> r16 = r10.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
        int r110 = 0;
        boolean r111 = false;
    L17:
        if (r110 >= r15.size()) goto L26;
        String r112 = r15.get(r110);
        String r7 = r16.get(r110);
        zzb.zzi("BillingClient", "Sku is owned: ".concat(String.valueOf(r14.get(r110))));
        Purchase r5 = new Purchase(r112, r7);     // Catch: JSONException -> L24
        if (TextUtils.isEmpty(r5.c()) == false) goto L23;
        zzb.zzj("BillingClient", "BUG: empty/null token!");
        r111 = true;
    L23:
        r0.add(r5);
        r110 = r110 + 1;
    L24:
        e = move-exception;
        zzb.zzk("BillingClient", "Got an exception trying to decode the purchase!", e);
        e0 r1 = r17.f;
        g r2 = g0.j;
        r1.b(d0.a(51, 9, r2));
        return new w0(r2, null);
    L26:
        if (r111 == false) goto L28;
        r17.f.b(d0.a(26, 9, g0.j));
    L28:
        r12 = r10.getString("INAPP_CONTINUATION_TOKEN");
        zzb.zzi("BillingClient", "Continuation token: ".concat(String.valueOf(r12)));
        if (TextUtils.isEmpty(r12) == true) goto L46;
        r4 = null;
        r6 = true;
        goto L35
    L46:
        return new w0(g0.l, r0);
    L14:
        r17.f.b(d0.a(r11.b(), 9, r13));
        return new w0(r13, r4);
    L9:
        r9 = 19;
        goto L10
    L11:
        r10 = r17.g.zzi(3, r17.e.getPackageName(), r18, r12);     // Catch: Exception -> L32
    L32:
        e = move-exception;
        e0 r20 = r17.f;
        g r21 = g0.m;
        r20.b(d0.a(52, 9, r21));
        zzb.zzk("BillingClient", "Got exception trying to get purchasesm try to reconnect", e);
        return new w0(r21, null);
    }

    private final Handler y() {
        if (Looper.myLooper() != null) goto L6;
        return this.c;
    L6:
        return new Handler(Looper.myLooper());
    }

    private final g z(final g r3) {
        if (Thread.interrupted() == false) goto L5;
        return r3;
    L5:
        this.c.post(new y1(this, r3));
        return r3;
    }

    final /* synthetic */ Bundle H(int r8, String r9, String r10, BillingFlowParams r11, Bundle r12) throws Exception {
        return this.g.zzg(r8, this.e.getPackageName(), r9, r10, null, r12);
    }

    final /* synthetic */ Bundle I(String r7, String r8) throws Exception {
        return this.g.zzf(3, this.e.getPackageName(), r7, r8, null);
    }

    final /* synthetic */ Object N(a r8, b r9) throws Exception {
        com.google.android.gms.internal.play_billing.zze r2 = this.g;     // Catch: Exception -> L6
        String r3 = this.e.getPackageName();     // Catch: Exception -> L6
        String r10 = r8.a();     // Catch: Exception -> L6
        String r4 = this.b;     // Catch: Exception -> L6
        Bundle r5 = new Bundle();     // Catch: Exception -> L6
        r5.putString("playBillingLibraryVersion", r4);     // Catch: Exception -> L6
        Bundle r11 = r2.zzd(9, r3, r10, r5);     // Catch: Exception -> L6
        int r6 = zzb.zzb(r11, "BillingClient");
        String r12 = zzb.zzf(r11, "BillingClient");
        g.a r0 = g.c();
        r0.c(r6);
        r0.b(r12);
        r9.e(r0.a());
        return null;
    L6:
        e = move-exception;
        zzb.zzk("BillingClient", "Error acknowledge purchase!", e);
        e0 r13 = this.f;
        g r7 = g0.m;
        r13.b(d0.a(28, 3, r7));
        r9.e(r7);
        return null;
    }

    final /* synthetic */ Object O(h r8, i r9) throws Exception {
        String r10 = r8.a();
        zzb.zzi("BillingClient", "Consuming purchase with token: " + r10);     // Catch: Exception -> L16
        if (this.n == false) goto L9;
        com.google.android.gms.internal.play_billing.zze r2 = this.g;     // Catch: Exception -> L16
        String r3 = this.e.getPackageName();     // Catch: Exception -> L16
        boolean r4 = this.n;     // Catch: Exception -> L16
        String r5 = this.b;     // Catch: Exception -> L16
        Bundle r6 = new Bundle();     // Catch: Exception -> L16
        if (r4 == false) goto L8;
        r6.putString("playBillingLibraryVersion", r5);     // Catch: Exception -> L16
    L8:
        Bundle r7 = r2.zze(9, r3, r10, r6);     // Catch: Exception -> L16
        int r11 = r7.getInt("RESPONSE_CODE");     // Catch: Exception -> L16
        String r12 = zzb.zzf(r7, "BillingClient");     // Catch: Exception -> L16
    L10:
        g.a r13 = g.c();     // Catch: Exception -> L16
        r13.c(r11);     // Catch: Exception -> L16
        r13.b(r12);     // Catch: Exception -> L16
        g r14 = r13.a();     // Catch: Exception -> L16
        if (r11 != 0) goto L14;
        zzb.zzi("BillingClient", "Successfully consumed purchase.");     // Catch: Exception -> L16
    L13:
        r9.f(r14, r10);     // Catch: Exception -> L16
        return null;
    L14:
        zzb.zzj("BillingClient", "Error consuming purchase with token. Response code: " + r11);     // Catch: Exception -> L16
        this.f.b(d0.a(23, 4, r14));     // Catch: Exception -> L16
        goto L13
    L9:
        r11 = this.g.zza(3, this.e.getPackageName(), r10);     // Catch: Exception -> L16
        r12 = "";
    L16:
        e = move-exception;
        zzb.zzk("BillingClient", "Error consuming purchase!", e);
        e0 r0 = this.f;
        g r15 = g0.m;
        r0.b(d0.a(29, 4, r15));
        r9.f(r15, r10);
        return null;
    }

    final /* synthetic */ Object P(n r28, k r29) throws Exception {
        ArrayList r3 = new ArrayList();
        String r0 = r28.c();
        zzu r10 = r28.b();
        int r11 = r10.size();
        int r4 = 0;
    L3:
        String r13 = "Error trying to decode SkuDetails.";
        if (r4 >= r11) goto L81;
        int r7 = r4 + 20;
        if (r7 <= r11) goto L8;
        int r5 = r11;
    L9:
        ArrayList r6 = new ArrayList(r10.subList(r4, r5));
        ArrayList<String> r8 = new ArrayList();
        int r9 = r6.size();
        int r12 = 0;
    L10:
        if (r12 >= r9) goto L12;
        r8.add(((n.b) r6.get(r12)).b());
        r12 = r12 + 1;
        goto L10
    L12:
        Bundle r14 = new Bundle();
        r14.putStringArrayList("ITEM_ID_LIST", r8);
        r14.putString("playBillingLibraryVersion", this.b);
        com.google.android.gms.internal.play_billing.zze r15 = this.g;     // Catch: Exception -> L77
        if (true == this.w) goto L16;
        int r16 = 17;
    L17:
        String r17 = this.e.getPackageName();     // Catch: Exception -> L77
        String r18 = this.b;     // Catch: Exception -> L77
        if (TextUtils.isEmpty(null) == true) goto L90;
    L20:
        Bundle r19 = new Bundle();     // Catch: Exception -> L75
        r19.putString("playBillingLibraryVersion", r18);     // Catch: Exception -> L75
        r19.putBoolean("enablePendingPurchases", true);     // Catch: Exception -> L75
        r19.putString("SKU_DETAILS_RESPONSE_FORMAT", "PRODUCT_DETAILS");     // Catch: Exception -> L75
        ArrayList<String> r20 = new ArrayList();     // Catch: Exception -> L75
        ArrayList<String> r21 = new ArrayList();     // Catch: Exception -> L75
        zzu r22 = r10;
        int r110 = r6.size();     // Catch: Exception -> L75
        int r23 = r11;
        int r111 = 0;
        boolean r24 = false;
        boolean r25 = false;
    L21:
        if (r111 >= r110) goto L35;
        n.b r26 = (n.b) r6.get(r111);     // Catch: Exception -> L75
        ArrayList r27 = r6;
        r20.add(null);     // Catch: Exception -> L33
        r25 = r25 | (!TextUtils.isEmpty(null));
        String r30 = r26.c();     // Catch: Exception -> L75
        int r210 = r110;
        if (r30.equals("first_party") == false) goto L32;
        zzm.zzc(null, "Serialized DocId is required for constructing ExtraParams to query ProductDetails for all first party products.");     // Catch: Exception -> L46
        r21.add(null);     // Catch: Exception -> L46
        r24 = true;
    L46:
        e = e;
        Object r112 = null;
    L79:
        int r113 = 6;
    L80:
        zzb.zzk("BillingClient", "queryProductDetailsAsync got a remote exception (try to reconnect).", e);
        this.f.b(d0.a(43, 7, g0.j));
        r13 = "An internal error occurred.";
    L82:
        g.a r1 = g.c();
        r1.c(r113);
        r1.b(r13);
        r29.a(r1.a(), r3);
        return r112;
    L32:
        r111 = r111 + 1;
        r110 = r210;
        r6 = r27;
    L33:
        e = e;
        r112 = null;
        goto L79
    L35:
        if (r25 == false) goto L38;
        r19.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", r20);     // Catch: Exception -> L75
    L38:
        if (r21.isEmpty() == true) goto L40;
        r19.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", r21);     // Catch: Exception -> L75
    L40:
        if (r24 == false) goto L48;
        Object r114 = null;
        if (TextUtils.isEmpty(null) == true) goto L49;
        r19.putString("accountName", null);     // Catch: Exception -> L46
    L49:
        int r31 = r16;
        r112 = r114;
        r113 = 6;
        Bundle r32 = r15.zzl(r31, r17, r0, r14, r19);     // Catch: Exception -> L73
        if (r32 == null) goto L52;
        if (r32.containsKey("DETAILS_LIST") == false) goto L56;
        ArrayList<String> r33 = r32.getStringArrayList("DETAILS_LIST");
        if (r33 == null) goto L63;
        int r34 = 0;
    L66:
        if (r34 >= r33.size()) goto L72;
        ProductDetails r35 = new ProductDetails(r33.get(r34));     // Catch: JSONException -> L70
        zzb.zzi("BillingClient", "Got product details: ".concat(r35.toString()));
        r3.add(r35);
        r34 = r34 + 1;
    L70:
        e = move-exception;
        zzb.zzk("BillingClient", "Got a JSON exception trying to decode ProductDetails. \n Exception: ", e);
        e0 r2 = this.f;
        g.a r36 = g.c();
        r36.c(6);
        r36.b("Error trying to decode SkuDetails.");
        zzfb r37 = d0.a(47, 7, r36.a());
    L60:
        r2.b(r37);
        goto L82
    L72:
        r4 = r7;
        r10 = r22;
        r11 = r23;
        goto L3
    L63:
        zzb.zzj("BillingClient", "queryProductDetailsAsync got null response list");
        e0 r38 = this.f;
        zzfb r39 = d0.a(46, 7, g0.B);
    L53:
        r38.b(r39);
        r13 = "Item is unavailable for purchase.";
        r113 = 4;
        goto L82
    L56:
        int r40 = zzb.zzb(r32, "BillingClient");
        r13 = zzb.zzf(r32, "BillingClient");
        if (r40 == 0) goto L59;
        zzb.zzj("BillingClient", "getSkuDetails() failed for queryProductDetailsAsync. Response code: " + r40);
        this.f.b(d0.a(23, 7, g0.a(r40, r13)));
        r113 = r40;
        goto L82
    L59:
        zzb.zzj("BillingClient", "getSkuDetails() returned a bundle with neither an error nor a product detail list for queryProductDetailsAsync.");
        r2 = this.f;
        g.a r41 = g.c();
        r41.c(6);
        r41.b(r13);
        r37 = d0.a(45, 7, r41.a());
        goto L60
    L52:
        zzb.zzj("BillingClient", "queryProductDetailsAsync got empty product details response.");
        r38 = this.f;
        g.a r42 = g.c();
        r42.c(4);
        r42.b("Item is unavailable for purchase.");
        r39 = d0.a(44, 7, r42.a());
    L73:
        e = e;
        goto L80
    L48:
        r114 = null;
        goto L49
    L90:
        this.e.getPackageName();     // Catch: Exception -> L75
    L75:
        e = e;
        r112 = null;
        goto L79
    L16:
        r16 = 20;
    L77:
        e = e;
        r112 = null;
        goto L79
    L8:
        r5 = r7;
        goto L9
    L81:
        r112 = null;
        r13 = "";
        r113 = 0;
        goto L82
    }

    final /* synthetic */ Object Q(String r22, List r23, String r24, q r25) throws Exception {
        ArrayList r0 = new ArrayList();
        int r3 = r23.size();
        int r5 = 0;
    L3:
        String r6 = "Error trying to decode SkuDetails.";
        if (r5 >= r3) goto L43;
        int r11 = r5 + 20;
        if (r11 <= r3) goto L8;
        int r12 = r3;
    L9:
        ArrayList<String> r13 = new ArrayList(r23.subList(r5, r12));
        Bundle r7 = new Bundle();
        r7.putStringArrayList("ITEM_ID_LIST", r13);
        r7.putString("playBillingLibraryVersion", this.b);
        if (this.o == false) goto L18;
        com.google.android.gms.internal.play_billing.zze r15 = this.g;     // Catch: Exception -> L41
        String r17 = this.e.getPackageName();     // Catch: Exception -> L41
        int r4 = this.k;     // Catch: Exception -> L41
        String r8 = this.b;     // Catch: Exception -> L41
        Bundle r10 = new Bundle();     // Catch: Exception -> L41
        if (r4 < 9) goto L15;
        r10.putString("playBillingLibraryVersion", r8);     // Catch: Exception -> L41
    L15:
        if (r4 < 9) goto L17;
        r10.putBoolean("enablePendingPurchases", true);     // Catch: Exception -> L41
    L17:
        Bundle r9 = r15.zzl(10, r17, r22, r7, r10);     // Catch: Exception -> L41
    L19:
        if (r9 == null) goto L20;
        if (r9.containsKey("DETAILS_LIST") == false) goto L24;
        ArrayList<String> r14 = r9.getStringArrayList("DETAILS_LIST");
        if (r14 == null) goto L31;
        int r16 = 0;
    L34:
        if (r16 >= r14.size()) goto L40;
        SkuDetails r18 = new SkuDetails(r14.get(r16));     // Catch: JSONException -> L38
        zzb.zzi("BillingClient", "Got sku details: ".concat(r18.toString()));
        r0.add(r18);
        r16 = r16 + 1;
    L38:
        e = move-exception;
        zzb.zzk("BillingClient", "Got a JSON exception trying to decode SkuDetails.", e);
        this.f.b(d0.a(47, 8, g0.a(6, "Error trying to decode SkuDetails.")));
        r0 = null;
    L28:
        int r19 = 6;
    L44:
        g.a r2 = g.c();
        r2.c(r19);
        r2.b(r6);
        r25.b(r2.a(), r0);
        return null;
    L40:
        r5 = r11;
        goto L3
    L31:
        zzb.zzj("BillingClient", "querySkuDetailsAsync got null response list");
        e0 r1 = this.f;
        int r20 = 46;
    L21:
        r1.b(d0.a(r20, 8, g0.B));
        r6 = "Item is unavailable for purchase.";
        r0 = null;
        r19 = 4;
        goto L44
    L24:
        int r21 = zzb.zzb(r9, "BillingClient");
        r6 = zzb.zzf(r9, "BillingClient");
        if (r21 == 0) goto L27;
        zzb.zzj("BillingClient", "getSkuDetails() failed. Response code: " + r21);
        this.f.b(d0.a(23, 8, g0.a(r21, r6)));
        r19 = r21;
        goto L44
    L27:
        zzb.zzj("BillingClient", "getSkuDetails() returned a bundle with neither an error nor a detail list.");
        this.f.b(d0.a(45, 8, g0.a(6, r6)));
        goto L28
    L20:
        zzb.zzj("BillingClient", "querySkuDetailsAsync got null sku details list");
        r1 = this.f;
        r20 = 44;
        goto L21
    L18:
        r9 = this.g.zzk(3, this.e.getPackageName(), r22, r7);     // Catch: Exception -> L41
    L41:
        e = move-exception;
        zzb.zzk("BillingClient", "querySkuDetailsAsync got a remote exception (try to reconnect).", e);
        this.f.b(d0.a(43, 8, g0.m));
        r19 = -1;
        r6 = "Service connection is disconnected.";
        r0 = null;
        goto L44
    L8:
        r12 = r11;
        goto L9
    L43:
        r6 = "";
        r19 = 0;
        goto L44
    }

    @Override // com.android.billingclient.api.BillingClient
    public final void a(final a r10, final b r11) {
        if (d() == true) goto L7;
        e0 r12 = this.f;
        g r2 = g0.m;
        r12.b(d0.a(2, 3, r2));
        r11.e(r2);
        return;
    L7:
        if (TextUtils.isEmpty(r10.a()) == false) goto L11;
        zzb.zzj("BillingClient", "Please provide a valid purchase token.");
        e0 r13 = this.f;
        g r3 = g0.i;
        r13.b(d0.a(26, 3, r3));
        r11.e(r3);
        return;
    L11:
        if (this.n == true) goto L15;
        e0 r14 = this.f;
        g r4 = g0.b;
        r14.b(d0.a(27, 3, r4));
        r11.e(r4);
        return;
    L15:
        if (C(new r1(this, r10, r11), CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL, new s1(this, r11), y()) != null) goto L18;
        g r15 = A();
        this.f.b(d0.a(25, 3, r15));
        r11.e(r15);
        return;
    }

    @Override // com.android.billingclient.api.BillingClient
    public final void b(final h r11, final i r12) {
        if (d() == true) goto L7;
        e0 r0 = this.f;
        g r3 = g0.m;
        r0.b(d0.a(2, 4, r3));
        r12.f(r3, r11.a());
        return;
    L7:
        if (C(new p1(this, r11, r12), CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL, new q1(this, r12, r11), y()) != null) goto L10;
        g r1 = A();
        this.f.b(d0.a(25, 4, r1));
        r12.f(r1, r11.a());
        return;
    }

    @Override // com.android.billingclient.api.BillingClient
    public final g c(String r13) {
        if (d() == true) goto L9;
        g r14 = g0.m;
        if (r14.b() == 0) goto L7;
        this.f.b(d0.a(2, 5, r14));
    L8:
        return r14;
    L7:
        this.f.c(d0.b(5));
        goto L8
    L9:
        g r0 = g0.a;
        switch(r13.hashCode()) {
            case -422092961: goto L46;
            case 96321: goto L43;
            case 97314: goto L40;
            case 98307: goto L37;
            case 99300: goto L34;
            case 100293: goto L31;
            case 101286: goto L28;
            case 102279: goto L25;
            case 103272: goto L22;
            case 104265: goto L19;
            case 207616302: goto L16;
            case 1987365622: goto L13;
            default: goto L48;
        };
    L48:
        byte r1 = -1;
    L49:
        switch(r1) {
            case 0: goto L119;
            case 1: goto L113;
            case 2: goto L107;
            case 3: goto L101;
            case 4: goto L95;
            case 5: goto L89;
            case 6: goto L83;
            case 7: goto L77;
            case 8: goto L71;
            case 9: goto L65;
            case 10: goto L59;
            case 11: goto L53;
            default: goto L50;
        };
    L50:
        zzb.zzj("BillingClient", "Unsupported feature: ".concat(r13));
        g r15 = g0.y;
        E(r15, 34, 1);
        return r15;
    L53:
        if (this.w == false) goto L55;
        g r16 = g0.l;
    L56:
        E(r16, 60, 13);
        return r16;
    L55:
        r16 = g0.C;
        goto L56
    L59:
        if (this.u == false) goto L61;
        g r17 = g0.l;
    L62:
        E(r17, 33, 12);
        return r17;
    L61:
        r17 = g0.A;
        goto L62
    L65:
        if (this.u == false) goto L67;
        g r18 = g0.l;
    L68:
        E(r18, 32, 11);
        return r18;
    L67:
        r18 = g0.z;
        goto L68
    L71:
        if (this.t == false) goto L73;
        g r19 = g0.l;
    L74:
        E(r19, 20, 10);
        return r19;
    L73:
        r19 = g0.v;
        goto L74
    L77:
        if (this.s == false) goto L79;
        g r110 = g0.l;
    L80:
        E(r110, 61, 9);
        return r110;
    L79:
        r110 = g0.t;
        goto L80
    L83:
        if (this.s == false) goto L85;
        g r111 = g0.l;
    L86:
        E(r111, 19, 8);
        return r111;
    L85:
        r111 = g0.t;
        goto L86
    L89:
        if (this.q == false) goto L91;
        g r112 = g0.l;
    L92:
        E(r112, 21, 7);
        return r112;
    L91:
        r112 = g0.u;
        goto L92
    L95:
        if (this.r == false) goto L97;
        g r113 = g0.l;
    L98:
        E(r113, 31, 6);
        return r113;
    L97:
        r113 = g0.s;
        goto L98
    L101:
        if (this.p == false) goto L103;
        g r114 = g0.l;
    L104:
        E(r114, 30, 5);
        return r114;
    L103:
        r114 = g0.w;
        goto L104
    L107:
        if (this.m == false) goto L109;
        g r115 = g0.l;
    L110:
        E(r115, 35, 4);
        return r115;
    L109:
        r115 = g0.r;
        goto L110
    L113:
        if (this.j == false) goto L115;
        g r116 = g0.l;
    L116:
        E(r116, 10, 3);
        return r116;
    L115:
        r116 = g0.p;
        goto L116
    L119:
        if (this.i == false) goto L121;
        g r117 = g0.l;
    L122:
        E(r117, 9, 2);
        return r117;
    L121:
        r117 = g0.o;
        goto L122
    L13:
        if (r13.equals("subscriptions") == false) goto L48;
        r1 = 0;
        goto L49
    L16:
        if (r13.equals("priceChangeConfirmation") == false) goto L48;
        r1 = 2;
        goto L49
    L19:
        if (r13.equals("iii") == false) goto L48;
        r1 = 11;
        goto L49
    L22:
        if (r13.equals("hhh") == false) goto L48;
        r1 = 10;
        goto L49
    L25:
        if (r13.equals("ggg") == false) goto L48;
        r1 = 9;
        goto L49
    L28:
        if (r13.equals("fff") == false) goto L48;
        r1 = 8;
        goto L49
    L31:
        if (r13.equals("eee") == false) goto L48;
        r1 = 7;
        goto L49
    L34:
        if (r13.equals("ddd") == false) goto L48;
        r1 = 5;
        goto L49
    L37:
        if (r13.equals("ccc") == false) goto L48;
        r1 = 6;
        goto L49
    L40:
        if (r13.equals("bbb") == false) goto L48;
        r1 = 3;
        goto L49
    L43:
        if (r13.equals("aaa") == false) goto L48;
        r1 = 4;
        goto L49
    L46:
        if (r13.equals("subscriptionsUpdate") == false) goto L48;
        r1 = 1;
        goto L49
    }

    @Override // com.android.billingclient.api.BillingClient
    public final boolean d() {
        if (this.a == 2) goto L5;
        return false;
    L5:
        if (this.g != null) goto L7;
        return false;
    L7:
        if (this.h == null) goto L13;
        return true;
    L13:
        return false;
    }

    @Override // com.android.billingclient.api.BillingClient
    public final g e(Activity r32, final BillingFlowParams r33) {
        final e r8 = this;
        if (d() == true) goto L7;
        e0 r0 = r8.f;
        g r1 = g0.m;
        zzfb r2 = d0.a(2, 2, r1);
    L5:
        r0.b(r2);
        r8.z(r1);
        return r1;
    L7:
        ArrayList r3 = r33.h();
        List r4 = r33.i();
        SkuDetails r5 = (SkuDetails) zzz.zza(r3, null);
        BillingFlowParams.b r6 = (BillingFlowParams.b) zzz.zza(r4, null);
        if (r5 == null) goto L10;
        final String r7 = r5.j();
        final String r11 = r5.m();
    L12:
        if (r11.equals("subs") == false) goto L18;
        if (r8.i == true) goto L18;
        zzb.zzj("BillingClient", "Current client doesn't support subscriptions.");
        r0 = r8.f;
        r1 = g0.o;
        r2 = d0.a(9, 2, r1);
    L18:
        if (r33.r() == false) goto L27;
        if (r8.l == true) goto L27;
        zzb.zzj("BillingClient", "Current client doesn't support extra params for buy intent.");
        e0 r9 = r8.f;
        int r10 = 18;
        g r12 = g0.h;
    L23:
        zzfb r13 = d0.a(r10, 2, r12);
    L24:
        r9.b(r13);
        r8.z(r12);
        return r12;
    L27:
        if (r3.size() <= 1) goto L33;
        if (r8.s == true) goto L33;
        zzb.zzj("BillingClient", "Current client doesn't support multi-item purchases.");
        r9 = r8.f;
        r10 = 19;
        r12 = g0.t;
    L33:
        if (r4.isEmpty() == true) goto L39;
        if (r8.t == true) goto L39;
        zzb.zzj("BillingClient", "Current client doesn't support purchases with ProductDetails.");
        r9 = r8.f;
        r10 = 20;
        r12 = g0.v;
    L39:
        if (r8.l == false) goto L176;
        boolean r14 = r8.n;
        boolean r15 = r8.y;
        String r16 = r8.b;
        final Bundle r17 = new Bundle();
        r17.putString("playBillingLibraryVersion", r16);
        if (r33.c() == 0) goto L45;
        int r18 = r33.c();
    L43:
        r17.putInt("prorationMode", r18);
    L48:
        if (TextUtils.isEmpty(r33.d()) == true) goto L51;
        r17.putString("accountId", r33.d());
    L51:
        if (TextUtils.isEmpty(r33.e()) == true) goto L54;
        r17.putString("obfuscatedProfileId", r33.e());
    L54:
        if (r33.q() == false) goto L57;
        r17.putBoolean("isOfferPersonalizedByDeveloper", true);
    L57:
        if (TextUtils.isEmpty(null) == true) goto L60;
        r17.putStringArrayList("skusToReplace", new ArrayList(Arrays.asList(new String[]{null})));
    L60:
        if (TextUtils.isEmpty(r33.f()) == true) goto L62;
        r17.putString("oldSkuPurchaseToken", r33.f());
    L62:
        String r19 = null;
        if (TextUtils.isEmpty(null) == true) goto L66;
        r17.putString("oldSkuPurchaseId", null);
    L66:
        if (TextUtils.isEmpty(r33.g()) == true) goto L69;
        r17.putString("originalExternalTransactionId", r33.g());
        r19 = null;
    L69:
        if (TextUtils.isEmpty(r19) == true) goto L71;
        r17.putString("paymentsPurchaseParams", r19);
    L71:
        if (r14 == false) goto L73;
        boolean r110 = true;
        r17.putBoolean("enablePendingPurchases", true);
    L74:
        if (r15 == false) goto L76;
        r17.putBoolean("enableAlternativeBilling", r110);
    L76:
        final String r111 = r11;
        if (r3.isEmpty() == true) goto L108;
        ArrayList<String> r112 = new ArrayList();
        ArrayList<String> r113 = new ArrayList();
        String r114 = r7;
        ArrayList<String> r20 = new ArrayList();
        String r21 = "proxyPackageVersion";
        ArrayList<Integer> r22 = new ArrayList();
        String r23 = "BillingClient";
        ArrayList<String> r115 = new ArrayList();
        Iterator r24 = r3.iterator();
        boolean r25 = false;
        boolean r26 = false;
        boolean r27 = false;
        boolean r28 = false;
    L80:
        if (r24.hasNext() == false) goto L90;
        SkuDetails r29 = (SkuDetails) r24.next();
        if (r29.s().isEmpty() == true) goto L85;
        r112.add(r29.s());
    L85:
        String r30 = r29.p();
        SkuDetails r210 = r5;
        String r31 = r29.o();
        int r34 = r29.n();
        String r35 = r29.r();
        r113.add(r30);
        r25 = r25 | (!TextUtils.isEmpty(r30));
        r20.add(r31);
        r26 = r26 | (!TextUtils.isEmpty(r31));
        r22.add(Integer.valueOf(r34));
        if (r34 == 0) goto L88;
        boolean r36 = true;
    L89:
        r27 = r27 | r36;
        r28 = r28 | (!TextUtils.isEmpty(r35));
        r115.add(r35);
        r6 = r6;
        r5 = r210;
        goto L80
    L88:
        r36 = false;
        goto L89
    L90:
        SkuDetails r211 = r5;
        BillingFlowParams.b r212 = r6;
        if (r112.isEmpty() == true) goto L93;
        r17.putStringArrayList("skuDetailsTokens", r112);
    L93:
        if (r25 == false) goto L95;
        r17.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", r113);
    L95:
        if (r26 == false) goto L97;
        r17.putStringArrayList("SKU_OFFER_ID_LIST", r20);
    L97:
        if (r27 == false) goto L99;
        r17.putIntegerArrayList("SKU_OFFER_TYPE_LIST", r22);
    L99:
        if (r28 == false) goto L102;
        r17.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", r115);
    L102:
        if (r3.size() <= 1) goto L129;
        ArrayList<String> r37 = new ArrayList(r3.size() - 1);
        ArrayList<String> r38 = new ArrayList(r3.size() - 1);
        int r116 = 1;
    L105:
        if (r116 >= r3.size()) goto L107;
        r37.add(((SkuDetails) r3.get(r116)).j());
        r38.add(((SkuDetails) r3.get(r116)).m());
        r116 = r116 + 1;
        goto L105
    L107:
        r17.putStringArrayList("additionalSkus", r37);
        r17.putStringArrayList("additionalSkuTypes", r38);
    L129:
        r8 = this;
        if (r17.containsKey("SKU_OFFER_ID_TOKEN_LIST") == false) goto L137;
        if (r8.q == true) goto L137;
        r9 = r8.f;
        int r39 = 21;
        r12 = g0.u;
    L135:
        r13 = d0.a(r39, 2, r12);
    L137:
        if (r211 != null) goto L139;
    L142:
        if (r212 != null) goto L144;
    L146:
        String r40 = null;
        boolean r117 = false;
    L148:
        if (TextUtils.isEmpty(r40) == true) goto L150;
        r17.putString("accountName", r40);
    L150:
        Intent r41 = r32.getIntent();
        if (r41 != null) goto L153;
        String r42 = r23;
        zzb.zzj(r42, "Activity's intent is null.");
    L163:
        if (r8.t == false) goto L168;
        if (r4.isEmpty() == true) goto L168;
        final int r43 = 17;
    L175:
        final String r44 = r114;
        Callable r45 = new u1(this, r43, r44, r111, r33, r17);
        long r46 = 5000;
        Runnable r47 = null;
        Handler r48 = r8.c;
        Callable r49 = r45;
    L196:
        Bundle r50 = (Bundle) C(r49, r46, r47, r48).get(5000, TimeUnit.MILLISECONDS);     // Catch: Exception -> L185 CancellationException -> L187 TimeoutException -> L189
        int r51 = zzb.zzb(r50, r42);     // Catch: Exception -> L185 CancellationException -> L187 TimeoutException -> L189
        String r52 = zzb.zzf(r50, r42);     // Catch: Exception -> L185 CancellationException -> L187 TimeoutException -> L189
        if (r51 == 0) goto L182;
        zzb.zzj(r42, "Unable to buy item, Error response code: " + r51);     // Catch: Exception -> L185 CancellationException -> L187 TimeoutException -> L189
        g.a r53 = g.c();     // Catch: Exception -> L185 CancellationException -> L187 TimeoutException -> L189
        r53.c(r51);     // Catch: Exception -> L185 CancellationException -> L187 TimeoutException -> L189
        r53.b(r52);     // Catch: Exception -> L185 CancellationException -> L187 TimeoutException -> L189
        g r54 = r53.a();     // Catch: Exception -> L185 CancellationException -> L187 TimeoutException -> L189
        r8.f.b(d0.a(3, 2, r54));     // Catch: Exception -> L185 CancellationException -> L187 TimeoutException -> L189
        r8.z(r54);     // Catch: Exception -> L185 CancellationException -> L187 TimeoutException -> L189
        return r54;
    L182:
        Intent r55 = new Intent(r32, ProxyBillingActivity.class);     // Catch: Exception -> L185 CancellationException -> L187 TimeoutException -> L189
        r55.putExtra("BUY_INTENT", (PendingIntent) r50.getParcelable("BUY_INTENT"));     // Catch: Exception -> L185 CancellationException -> L187 TimeoutException -> L189
        r32.startActivity(r55);     // Catch: Exception -> L185 CancellationException -> L187 TimeoutException -> L189
        return g0.l;
    L187:
        e = e;
    L190:
        zzb.zzk(r42, "Time out while launching billing flow. Try to reconnect", e);
        r9 = r8.f;
        r39 = 4;
        r12 = g0.n;
    L189:
        e = e;
    L185:
        e = move-exception;
        zzb.zzk(r42, "Exception while launching billing flow. Try to reconnect", e);
        r9 = r8.f;
        r39 = 5;
        r12 = g0.m;
    L168:
        if (r8.r == false) goto L172;
        if (r117 == false) goto L172;
        r43 = 15;
    L172:
        if (r8.n == false) goto L174;
        r43 = 9;
        goto L175
    L174:
        r43 = 6;
        goto L175
    L153:
        r42 = r23;
        if (TextUtils.isEmpty(r41.getStringExtra("PROXY_PACKAGE")) == true) goto L163;
        String r56 = r41.getStringExtra("PROXY_PACKAGE");
        r17.putString("proxyPackage", r56);
        String r57 = r21;
        r17.putString(r57, r8.e.getPackageManager().getPackageInfo(r56, 0).versionName);     // Catch: PackageManager.NameNotFoundException -> L191
    L161:
        r17.putString(r57, "package not found");
    L160:
        r57 = r21;
        goto L161
    L144:
        if (TextUtils.isEmpty(r212.b().g()) == true) goto L146;
        String r58 = r212.b().g();
    L141:
        r17.putString("skuPackageName", r58);
        r40 = null;
        r117 = true;
        goto L148
    L139:
        if (TextUtils.isEmpty(r211.q()) == true) goto L142;
        r58 = r211.q();
        goto L141
    L108:
        r21 = "proxyPackageVersion";
        r211 = r5;
        r212 = r6;
        r114 = r7;
        r23 = "BillingClient";
        ArrayList<String> r59 = new ArrayList(r4.size() - 1);
        ArrayList<String> r60 = new ArrayList(r4.size() - 1);
        ArrayList<String> r61 = new ArrayList();
        ArrayList<String> r62 = new ArrayList();
        ArrayList<String> r63 = new ArrayList();
        int r118 = 0;
    L110:
        if (r118 >= r4.size()) goto L120;
        BillingFlowParams.b r119 = (BillingFlowParams.b) r4.get(r118);
        ProductDetails r120 = r119.b();
        if (r120.h().isEmpty() == true) goto L114;
        r61.add(r120.h());
    L114:
        r62.add(r119.c());
        if (TextUtils.isEmpty(r120.i()) == true) goto L117;
        r63.add(r120.i());
    L117:
        if (r118 <= 0) goto L119;
        r59.add(((BillingFlowParams.b) r4.get(r118)).b().c());
        r60.add(((BillingFlowParams.b) r4.get(r118)).b().d());
    L119:
        r118 = r118 + 1;
        goto L110
    L120:
        r17.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", r62);
        if (r61.isEmpty() == true) goto L124;
        r17.putStringArrayList("skuDetailsTokens", r61);
    L124:
        if (r63.isEmpty() == true) goto L127;
        r17.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", r63);
    L127:
        if (r59.isEmpty() == true) goto L129;
        r17.putStringArrayList("additionalSkus", r59);
        r17.putStringArrayList("additionalSkuTypes", r60);
        goto L129
    L73:
        r110 = true;
        goto L74
    L45:
        if (r33.b() == 0) goto L48;
        r18 = r33.b();
        goto L43
    L176:
        r42 = "BillingClient";
        r49 = new v1(r8, r7, r11);
        r46 = 5000;
        r47 = null;
        r48 = r8.c;
        goto L196
    L10:
        r7 = r6.b().c();
        r11 = r6.b().d();
        goto L12
    }

    @Override // com.android.billingclient.api.BillingClient
    public final void g(final n r10, final k r11) {
        if (d() == true) goto L7;
        e0 r12 = this.f;
        g r2 = g0.m;
        r12.b(d0.a(2, 7, r2));
        r11.a(r2, new ArrayList());
        return;
    L7:
        if (this.t == true) goto L11;
        zzb.zzj("BillingClient", "Querying product details is not supported.");
        e0 r13 = this.f;
        g r3 = g0.v;
        r13.b(d0.a(20, 7, r3));
        r11.a(r3, new ArrayList());
        return;
    L11:
        if (C(new n1(this, r10, r11), CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL, new o1(this, r11), y()) != null) goto L14;
        g r14 = A();
        this.f.b(d0.a(25, 7, r14));
        r11.a(r14, new ArrayList());
        return;
    }

    @Override // com.android.billingclient.api.BillingClient
    public final void h(o r1, l r2) {
        D(r1.b(), r2);
    }

    @Override // com.android.billingclient.api.BillingClient
    public final void i(p r11, final q r12) {
        if (d() == true) goto L6;
        e0 r13 = this.f;
        g r3 = g0.m;
        r13.b(d0.a(2, 8, r3));
        r12.b(r3, null);
        return;
    L6:
        final String r6 = r11.a();
        final List<String> r7 = r11.b();
        if (TextUtils.isEmpty(r6) == false) goto L10;
        zzb.zzj("BillingClient", "Please fix the input params. SKU type can't be empty.");
        e0 r14 = this.f;
        g r4 = g0.f;
        r14.b(d0.a(49, 8, r4));
        r12.b(r4, null);
        return;
    L10:
        if (r7 != null) goto L13;
        zzb.zzj("BillingClient", "Please fix the input params. The list of SKUs can't be empty.");
        e0 r15 = this.f;
        g r5 = g0.e;
        r15.b(d0.a(48, 8, r5));
        r12.b(r5, null);
        return;
    L13:
        final String r8 = null;
        if (C(new m1(this, r6, r7, r8, r12), CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL, new t1(this, r12), y()) != null) goto L17;
        g r16 = A();
        this.f.b(d0.a(25, 8, r16));
        r12.b(r16, null);
        return;
    }

    @Override // com.android.billingclient.api.BillingClient
    public final void j(f r10) {
        if (d() == false) goto L6;
        zzb.zzi("BillingClient", "Service connection is valid. No need to re-initialize.");
        this.f.c(d0.b(6));
        r10.a(g0.l);
        return;
    L6:
        int r3 = 1;
        if (this.a != 1) goto L11;
        zzb.zzj("BillingClient", "Client is already in the process of connecting to billing service.");
        e0 r0 = this.f;
        g r4 = g0.d;
        r0.b(d0.a(37, 6, r4));
        r10.a(r4);
        return;
    L11:
        if (this.a != 3) goto L14;
        zzb.zzj("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
        e0 r1 = this.f;
        g r5 = g0.m;
        r1.b(d0.a(38, 6, r5));
        r10.a(r5);
        return;
    L14:
        this.a = 1;
        this.d.d();
        zzb.zzi("BillingClient", "Starting in-app billing setup.");
        this.h = new w(this, r10, null);
        Intent r2 = new Intent("com.android.vending.billing.InAppBillingService.BIND");
        r2.setPackage("com.android.vending");
        List<ResolveInfo> r6 = this.e.getPackageManager().queryIntentServices(r2, 0);
        if (r6 != null) goto L17;
    L29:
        r3 = 41;
    L30:
        this.a = 0;
        zzb.zzi("BillingClient", "Billing service unavailable on device.");
        e0 r7 = this.f;
        g r8 = g0.c;
        r7.b(d0.a(r3, 6, r8));
        r10.a(r8);
        return;
    L17:
        if (r6.isEmpty() == true) goto L29;
        ServiceInfo r9 = r6.get(0).serviceInfo;
        if (r9 == null) goto L30;
        String r11 = r9.packageName;
        String r12 = r9.name;
        if ("com.android.vending".equals(r11) == false) goto L28;
        if (r12 == null) goto L28;
        ComponentName r13 = new ComponentName(r11, r12);
        Intent r14 = new Intent(r2);
        r14.setComponent(r13);
        r14.putExtra("playBillingLibraryVersion", this.b);
        if (this.e.bindService(r14, this.h, 1) == false) goto L27;
        zzb.zzi("BillingClient", "Service was bonded successfully.");
        return;
    L27:
        zzb.zzj("BillingClient", "Connection to Billing service is blocked.");
        r3 = 39;
    L28:
        zzb.zzj("BillingClient", "The device doesn't have valid Play Store.");
        r3 = 40;
        goto L30
    }

    final /* synthetic */ void r(b r5) {
        e0 r0 = this.f;
        g r1 = g0.n;
        r0.b(d0.a(24, 3, r1));
        r5.e(r1);
    }

    final /* synthetic */ void s(g r3) {
        if (this.d.c() == null) goto L6;
        this.d.c().onPurchasesUpdated(r3, null);
        return;
    L6:
        this.d.b();
        zzb.zzj("BillingClient", "No valid listener is set in BroadcastManager");
    }

    final /* synthetic */ void t(i r5, h r6) {
        e0 r0 = this.f;
        g r1 = g0.n;
        r0.b(d0.a(24, 4, r1));
        r5.f(r1, r6.a());
    }

    final /* synthetic */ void u(k r5) {
        e0 r0 = this.f;
        g r1 = g0.n;
        r0.b(d0.a(24, 7, r1));
        r5.a(r1, new ArrayList());
    }

    final /* synthetic */ void v(l r5) {
        e0 r0 = this.f;
        g r1 = g0.n;
        r0.b(d0.a(24, 9, r1));
        r5.c(r1, zzu.zzk());
    }

    final /* synthetic */ void w(q r5) {
        e0 r0 = this.f;
        g r1 = g0.n;
        r0.b(d0.a(24, 8, r1));
        r5.b(r1, null);
    }
}
