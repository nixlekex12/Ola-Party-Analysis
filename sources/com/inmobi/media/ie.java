package com.inmobi.media;

import android.content.Context;
import android.os.Build;
import android.webkit.WebView;
import androidx.annotation.UiThread;
import androidx.annotation.WorkerThread;
import com.iab.omid.library.inmobi.Omid;
import com.inmobi.commons.core.configs.AdConfig;
import com.tradplus.ads.inmobix.BuildConfig;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class ie {

    @NotNull
    public static final ie a = null;

    @JvmField
    public static boolean b;

    @NotNull
    public static final y0.b c = null;

    public static final class a implements y0.b {
        public a() {
        }

        public static final void b(boolean r0) {
            if (r0 == false) goto L4;
            ie.a(ie.a);
            return;
        L4:
            ie.a();
        }

        @Override // com.inmobi.media.y0.b
        @UiThread
        public void a(final boolean r2) {
            vc.a(r2);
            vc.a(new ch(r2));
        }
    }

    static {
        a = new ie();
        c = new a();
    }

    public ie() {
    }

    @JvmStatic
    @WorkerThread
    public static final void a() {
        u2.a.d();     // Catch: Exception -> L16
        fd.d();     // Catch: Exception -> L16
        yc.a.e();     // Catch: Exception -> L16
        c1 r1 = c1.a;     // Catch: Exception -> L16
        c1.j.set(true);     // Catch: Exception -> L16
        r1.e();     // Catch: Exception -> L16
        sb.a.c();     // Catch: Exception -> L16
        t3 r2 = w5.c;     // Catch: Exception -> L16
        if (r2 == null) goto L10;
        Iterator<T> r3 = r2.c.iterator();     // Catch: Exception -> L16
    L8:
        if (r3.hasNext() == false) goto L10;
        ((s3) r3.next()).b();     // Catch: Exception -> L16
    L10:
        u6 r4 = w5.d;     // Catch: Exception -> L16
        k4 r5 = r4.b;     // Catch: Exception -> L16
        if (r5 == null) goto L14;
        r5.a();     // Catch: Exception -> L16
    L14:
        vc.f().a(r4.d);     // Catch: Exception -> L16
        cd.a.a();     // Catch: Exception -> L16
        return;
    L16:
        e = move-exception;
        Intrinsics.checkNotNullExpressionValue("ie", "TAG");
        Intrinsics.o("Encountered unexpected error in stopping SDK components; ", e.getMessage());
        Intrinsics.checkNotNullExpressionValue("ie", "TAG");
        p7.a((byte) 1, "ie", "SDK encountered unexpected error while stopping internal components");
    }

    public static final /* synthetic */ void a(ie r0) {
        r0.b();
    }

    public static final void b(Context r2) {
        Intrinsics.checkNotNullParameter(r2, "$context");
        Intrinsics.checkNotNullExpressionValue("ie", "TAG");
        Intrinsics.checkNotNullParameter(r2, "context");
        WebView r0 = new WebView(r2);
        r0.setWebViewClient(new jf());
        r0.clearCache(true);
    }

    public static final void d(Context r13) {
        Intrinsics.checkNotNullParameter(r13, "$context");
        wc r0 = wc.a;
        if (r0.b(r13) == true) goto L5;
    L7:
        d3 r1 = d3.a;
        Intrinsics.checkNotNullExpressionValue("d3", "TAG");
        LinkedList<e4> r2 = new LinkedList(u1.a(nc.a.c(), null, null, null, null, null, null, 63, null));
        d3.b = r2;
        d3.c = (LinkedList) r2.clone();
        c0 r3 = c0.a;
        h0.a("AdQualityComponent", "starting");
        if (c0.e != null) goto L10;
        c0.e = new b0(c0.f);
    L10:
        b0 r4 = c0.e;
        Integer r5 = null;
        if (r4 != null) goto L14;
        Intrinsics.x("executor");
        r4 = null;
    L14:
        if (r4.b.get() == true) goto L19;
        b0 r6 = c0.e;
        if (r6 != null) goto L18;
        Intrinsics.x("executor");
        r6 = null;
    L18:
        r6.c();
    L20:
        u5.b();
        u5.a();
        w3 r7 = w3.a;
        AdConfig r8 = (AdConfig) u2.a.a("ads", vc.b(), null);
        i0 r9 = r8.getAdReqDeprecateChecker();
        if (r9 != null) goto L23;
        boolean r10 = true;
    L24:
        w3.f = r10;
        r7.e();
        if (r8.getRendering().getEnableImmersive() == true) goto L27;
    L56:
        a.b();
        c1 r11 = c1.a;     // Catch: Exception -> L59
        r11.d();     // Catch: Exception -> L59
        r11.a();     // Catch: Exception -> L59
    L60:
        wc.a.a(r13, BuildConfig.NETWORK_VERSION);
        b = true;
        return;
    L59:
        Intrinsics.checkNotNullExpressionValue("ie", "TAG");
        goto L60
    L27:
        if (w3.j == false) goto L40;
        Context r12 = vc.d();
        if (r12 == null) goto L40;
        String r14 = t6.b.a(r12, "display_info_store").a("safe_area", null);
        if (r14 != null) goto L64;
    L34:
        JSONObject r15 = null;
    L38:
        w3.g = r15;
        Intrinsics.checkNotNullExpressionValue("w3", "TAG");
        Intrinsics.o("Replenished Safe Area ", w3.g);
        goto L40
    L64:
        r15 = new JSONObject(r14);     // Catch: JSONException -> L37
    L37:
        Intrinsics.checkNotNullExpressionValue("w3", "TAG");
    L40:
        if (w3.j == false) goto L56;
        if (r7.g() == null) goto L45;
        Intrinsics.checkNotNullExpressionValue("w3", "TAG");
        goto L56
    L45:
        Context r16 = vc.d();
        if (r16 == null) goto L56;
        Integer r17 = Integer.valueOf(t6.b.a(r16, "display_info_store").a("nav_bar_type", -1));
        w3.h = r17;
        if (r17 != null) goto L52;
    L54:
        r5 = w3.h;
    L55:
        w3.h = r5;
        Intrinsics.checkNotNullExpressionValue("w3", "TAG");
        Intrinsics.o("Replenished NavBar - ", w3.h);
        goto L56
    L52:
        if (r17.intValue() != (-1)) goto L54;
    L23:
        r10 = r9.a.a(0, true);
        goto L24
    L19:
        h0.a("AdQualityComponent", "already started");
        goto L20
    L5:
        if (((ArrayList) r4.a(r13)).isEmpty() == false) goto L7;
        r0.a(r13, false);
        goto L7
    }

    @WorkerThread
    public final void a(@NotNull final Context r8) {
        Intrinsics.checkNotNullParameter(r8, "context");
        wc r1 = wc.a;
        if (r1.a(r8) != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == false) goto L32;
        n4.a.a().execute(new bh(r8));
        Intrinsics.checkNotNullParameter(r8, "context");
        t6.a r3 = t6.b;
        List r0 = kotlin.collections.r.p(new String[]{r3.a("carb_store"), r3.a("aes_key_store"), r3.a("mraid_js_store"), r3.a("omid_js_store"), r3.a("user_info_store"), r3.a("coppa_store"), r3.a("gesture_info_store"), r3.a("display_info_store"), r3.a("unified_id_info_store"), r3.a("app_bundle_store")});
        int r4 = Build.VERSION.SDK_INT;
        Iterator r5 = r0.iterator();
        if (r4 < 24) goto L16;
    L13:
        if (r5.hasNext() == false) goto L22;
        com.bytedance.sdk.openadsdk.component.reward.a.a(r8, (String) r5.next());
    L22:
        r1.a(r8, !((ArrayList) r4.a(r8)).isEmpty());
        vc r6 = vc.a;
        Context r9 = r8.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(r9, "context.applicationContext");
        r6.a(r9);
        return;
    L16:
        if (r5.hasNext() == false) goto L22;
        File r7 = new File("/data/data/" + r8.getPackageName() + "/shared_prefs/" + ((String) r5.next()) + ".xml");
        if (r7.exists() == false) goto L16;
        if (r7.delete() == false) goto L16;
        Intrinsics.checkNotNullExpressionValue("r4", "TAG");
        r7.getName();
        goto L16
    L32:
        return;
    L5:
        if (Intrinsics.c(r1.a(r8), BuildConfig.NETWORK_VERSION) == false) goto L8;
        r2 = false;
        goto L9
    }

    @WorkerThread
    public final void b() {
        be.a.a();     // Catch: Exception -> L5
        x0 r1 = x0.a;     // Catch: Exception -> L5
        u2.a.c();     // Catch: Exception -> L5
        m2.a.g();     // Catch: Exception -> L5
        fd.c();     // Catch: Exception -> L5
        yc.a.d();     // Catch: Exception -> L5
        hf r2 = hf.a;     // Catch: Exception -> L5
        c1.a.d();     // Catch: Exception -> L5
        sb r3 = sb.a;     // Catch: Exception -> L5
        sb.c.set(true);     // Catch: Exception -> L5
        r3.b();     // Catch: Exception -> L5
        vc.f().a(new int[]{2, 1, 100, 151, 150, 152}, sb.g);     // Catch: Exception -> L5
        w5.a.a();     // Catch: Exception -> L5
        fd.a("SessionStarted", new HashMap(), null, 4);     // Catch: Exception -> L5
        cd.a.b();     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        Intrinsics.checkNotNullExpressionValue("ie", "TAG");
        Intrinsics.o("Encountered unexpected error in starting SDK components: ", e.getMessage());
        Intrinsics.checkNotNullExpressionValue("ie", "TAG");
        p7.a((byte) 2, "ie", "SDK encountered unexpected error while starting internal components");
    }

    @WorkerThread
    public final void c(@NotNull final Context r6) {
        Intrinsics.checkNotNullParameter(r6, "context");
        if (b == false) goto L5;
        return;
    L5:
        u2.a.c();
        fd.c();
        be.a.a();
        x0 r0 = x0.a;
        u3.a.v();
        lb r1 = lb.a;
        r1.a(lb.b);
        String r2 = lb.d;
        Context r3 = vc.d();
        if (r2 == null) goto L10;
        lb.d = r2;
        if (r3 == null) goto L10;
        t6.b.a(r3, "user_info_store").b("user_age_group", r2);
    L10:
        String r4 = lb.e;
        Context r5 = vc.d();
        lb.e = r4;
        if (r5 == null) goto L14;
        if (r4 == null) goto L14;
        t6.b.a(r5, "user_info_store").b("user_area_code", r4);
    L14:
        String r7 = lb.f;
        Context r8 = vc.d();
        if (r7 == null) goto L19;
        lb.f = r7;
        if (r8 == null) goto L19;
        t6.b.a(r8, "user_info_store").b("user_post_code", r7);
    L19:
        String r9 = lb.g;
        Context r10 = vc.d();
        if (r9 == null) goto L24;
        lb.g = r9;
        if (r10 == null) goto L24;
        t6.b.a(r10, "user_info_store").b("user_city_code", r9);
    L24:
        String r11 = lb.h;
        Context r12 = vc.d();
        if (r11 == null) goto L29;
        lb.h = r11;
        if (r12 == null) goto L29;
        t6.b.a(r12, "user_info_store").b("user_state_code", r11);
    L29:
        String r13 = lb.i;
        Context r14 = vc.d();
        if (r13 == null) goto L34;
        lb.i = r13;
        if (r14 == null) goto L34;
        t6.b.a(r14, "user_info_store").b("user_country_code", r13);
    L34:
        r1.b(lb.j);
        String r15 = lb.k;
        Context r16 = vc.d();
        if (r15 == null) goto L39;
        lb.k = r15;
        if (r16 == null) goto L39;
        t6.b.a(r16, "user_info_store").b("user_gender", r15);
    L39:
        String r17 = lb.l;
        Context r18 = vc.d();
        if (r17 == null) goto L44;
        lb.l = r17;
        if (r18 == null) goto L44;
        t6.b.a(r18, "user_info_store").b("user_education", r17);
    L44:
        String r19 = lb.m;
        Context r20 = vc.d();
        if (r19 == null) goto L49;
        lb.m = r19;
        if (r20 == null) goto L49;
        t6.b.a(r20, "user_info_store").b("user_language", r19);
    L49:
        String r21 = lb.n;
        Context r22 = vc.d();
        if (r21 == null) goto L54;
        lb.n = r21;
        if (r22 == null) goto L54;
        t6.b.a(r22, "user_info_store").b("user_interest", r21);
    L54:
        r1.a(lb.o);
        r1.b();
        r1.c();
        r1.d();
        r1.l();
        r1.e();
        r1.m();
        r1.f();
        r1.n();
        r1.h();
        r1.g();
        r1.j();
        r1.i();
        r1.k();
        r1.o();
        vc.a(new ah(r6));
    }

    @UiThread
    public final boolean c() {
        kotlin.jvm.internal.z.b(androidx.browser.customtabs.d.class).f();     // Catch: NoClassDefFoundError -> L5
        kotlin.jvm.internal.z.b(Omid.class).f();     // Catch: NoClassDefFoundError -> L5
        return false;
    L5:
        return true;
    }

    @UiThread
    public final void e(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        y0.a.a(r3, c);
    }
}
