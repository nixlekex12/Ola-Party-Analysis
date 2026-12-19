package com.vk.sdk.api;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.huawei.hms.framework.common.ContainerUtils;
import com.vk.sdk.VKSdk;
import com.vk.sdk.VKServiceActivity;
import com.vk.sdk.api.httpClient.VKAbstractOperation;
import com.vk.sdk.api.httpClient.VKHttpClient;
import com.vk.sdk.api.model.VKApiModel;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class VKRequest extends com.vk.sdk.d {
    public final Context a;
    public final String b;
    private final VKParameters c;
    private VKParameters d;
    private VKAbstractOperation f;
    private int g;
    private ArrayList<VKRequest> h;
    private Class<? extends VKApiModel> i;
    private com.vk.sdk.api.d j;
    private String k;
    private boolean l;
    private Looper m;

    @Nullable
    public d n;
    public boolean o;
    public int p;
    public boolean q;
    public boolean r;
    public boolean s;
    public WeakReference<e> t;

    @Deprecated
    public static final enum HttpMethod extends Enum<HttpMethod> {
        private static final /* synthetic */ HttpMethod[] $VALUES = null;
        public static final HttpMethod GET = null;
        public static final HttpMethod POST = null;

        static {
            HttpMethod r0 = new HttpMethod("GET", 0);
            GET = r0;
            HttpMethod r1 = new HttpMethod("POST", 1);
            POST = r1;
            $VALUES = new HttpMethod[]{r0, r1};
        }

        private HttpMethod(String r1, int r2) {
            super(r1, r2);
        }

        public static HttpMethod valueOf(String r1) {
            return (HttpMethod) Enum.valueOf(HttpMethod.class, r1);
        }

        public static HttpMethod[] values() {
            return (HttpMethod[]) $VALUES.clone();
        }
    }

    public static final enum VKProgressType extends Enum<VKProgressType> {
        private static final /* synthetic */ VKProgressType[] $VALUES = null;
        public static final VKProgressType Download = null;
        public static final VKProgressType Upload = null;

        static {
            VKProgressType r0 = new VKProgressType("Download", 0);
            Download = r0;
            VKProgressType r1 = new VKProgressType("Upload", 1);
            Upload = r1;
            $VALUES = new VKProgressType[]{r0, r1};
        }

        private VKProgressType(String r1, int r2) {
            super(r1, r2);
        }

        public static VKProgressType valueOf(String r1) {
            return (VKProgressType) Enum.valueOf(VKProgressType.class, r1);
        }

        public static VKProgressType[] values() {
            return (VKProgressType[]) $VALUES.clone();
        }
    }

    class a extends com.vk.sdk.api.httpClient.c.a {
        final /* synthetic */ VKRequest a;

        /* JADX INFO: renamed from: com.vk.sdk.api.VKRequest$a$a, reason: collision with other inner class name */
        class RunnableC0667a implements Runnable {
            final /* synthetic */ a a;

            RunnableC0667a(a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.a.C();
            }
        }

        a(VKRequest r1) {
            this.a = r1;
        }

        @Override // com.vk.sdk.api.httpClient.VKAbstractOperation.c
        public /* bridge */ /* synthetic */ void a(VKAbstractOperation r1, JSONObject r2) {
            c((com.vk.sdk.api.httpClient.c) r1, r2);
        }

        @Override // com.vk.sdk.api.httpClient.VKAbstractOperation.c
        public /* bridge */ /* synthetic */ void b(VKAbstractOperation r1, com.vk.sdk.api.c r2) {
            d((com.vk.sdk.api.httpClient.c) r1, r2);
        }

        public void c(com.vk.sdk.api.httpClient.c r2, JSONObject r3) {
            if (r3.has("error") == true) goto L16;
            VKRequest r4 = this.a;
            if ((VKRequest.c(r4) instanceof com.vk.sdk.api.httpClient.d) == false) goto L12;
            Object r0 = ((com.vk.sdk.api.httpClient.d) VKRequest.c(this.a)).k;
        L13:
            VKRequest.d(r4, r3, r0);
            return;
        L12:
            r0 = null;
            goto L13
        L16:
            com.vk.sdk.api.c r1 = new com.vk.sdk.api.c(r3.getJSONObject("error"));     // Catch: JSONException -> L15
            if (VKRequest.a(this.a, r1) == false) goto L7;
            return;
        L7:
            VKRequest.b(this.a, r1);     // Catch: JSONException -> L15
            return;
        }

        public void d(com.vk.sdk.api.httpClient.c r3, com.vk.sdk.api.c r4) {
            int r0 = r4.d;
            if (r0 != (-102)) goto L5;
        L13:
            VKRequest r5 = this.a;
            if (r5.p == 0) goto L20;
            int r6 = VKRequest.f(r5);
            VKRequest r1 = this.a;
            if (r6 < r1.p) goto L20;
            VKRequest.b(r1, r4);
            return;
        L20:
            VKRequest r7 = this.a;
            d r8 = r7.n;
            if (r8 == null) goto L23;
            r8.a(r7, VKRequest.e(r7), this.a.p);
        L23:
            VKRequest.g(this.a, new RunnableC0667a(this), 300);
            return;
        L5:
            if (r0 == (-101)) goto L13;
            if (r3 == null) goto L13;
            VKHttpClient.e r2 = r3.g;
            if (r2 == null) goto L13;
            if (r2.a != 200) goto L13;
            VKRequest.d(this.a, r3.p(), null);
        }
    }

    class b implements Runnable {
        final /* synthetic */ boolean a;
        final /* synthetic */ com.vk.sdk.api.c b;
        final /* synthetic */ VKRequest c;

        b(VKRequest r1, boolean r2, com.vk.sdk.api.c r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a == false) goto L8;
            d r0 = this.c.n;
            if (r0 == null) goto L8;
            r0.c(this.b);
        L8:
            if (VKRequest.h(this.c) != null) goto L10;
            return;
        L10:
            if (VKRequest.h(this.c).size() <= 0) goto L23;
            Iterator r1 = VKRequest.h(this.c).iterator();
        L13:
            if (r1.hasNext() == false) goto L24;
            d r2 = ((VKRequest) r1.next()).n;
            if (r2 == null) goto L13;
            r2.c(this.b);
            goto L13
        L24:
            return;
        }
    }

    class c implements Runnable {
        final /* synthetic */ boolean a;
        final /* synthetic */ e b;
        final /* synthetic */ VKRequest c;

        c(VKRequest r1, boolean r2, e r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (VKRequest.h(this.c) == null) goto L11;
            if (VKRequest.h(this.c).size() <= 0) goto L11;
            Iterator r0 = VKRequest.h(this.c).iterator();
        L8:
            if (r0.hasNext() == false) goto L11;
            ((VKRequest) r0.next()).C();
        L11:
            if (this.a == false) goto L17;
            d r1 = this.c.n;
            if (r1 == null) goto L18;
            r1.b(this.b);
            return;
        L18:
            return;
        }
    }

    public static abstract class d {
        public d() {
        }

        public void a(VKRequest r1, int r2, int r3) {
        }

        public abstract void b(e r1);

        public abstract void c(com.vk.sdk.api.c r1);
    }

    public VKRequest(String r2) {
        this(r2, null);
    }

    public VKRequest(String r2, VKParameters r3) {
        this(r2, r3, null);
    }

    public VKRequest(String r3, VKParameters r4, Class<? extends VKApiModel> r5) {
        this.l = true;
        this.a = com.vk.sdk.e.a();
        this.b = r3;
        if (r4 != null) goto L5;
        r4 = new VKParameters();
    L5:
        this.c = new VKParameters(r4);
        this.g = 0;
        this.q = true;
        this.p = 1;
        this.k = "en";
        this.r = true;
        this.o = true;
        z(r5);
    }

    static /* synthetic */ boolean a(VKRequest r0, com.vk.sdk.api.c r1) {
        return r0.t(r1);
    }

    static /* synthetic */ void b(VKRequest r0, com.vk.sdk.api.c r1) {
        r0.u(r1);
    }

    static /* synthetic */ VKAbstractOperation c(VKRequest r0) {
        return r0.f;
    }

    static /* synthetic */ void d(VKRequest r0, JSONObject r1, Object r2) {
        r0.v(r1, r2);
    }

    static /* synthetic */ int e(VKRequest r0) {
        return r0.g;
    }

    static /* synthetic */ int f(VKRequest r1) {
        int r0 = r1.g + 1;
        r1.g = r0;
        return r0;
    }

    static /* synthetic */ void g(VKRequest r0, Runnable r1, int r2) {
        r0.y(r1, r2);
    }

    static /* synthetic */ ArrayList h(VKRequest r0) {
        return r0.h;
    }

    private String l(com.vk.sdk.a r6) {
        return com.vk.sdk.util.c.h(String.format(Locale.US, "/method/%s?%s", new Object[]{this.b, com.vk.sdk.util.b.b(this.d)}) + r6.d);
    }

    private com.vk.sdk.api.httpClient.c.a m() {
        return new a(this);
    }

    private String n() {
        String r0 = this.k;
        Resources r1 = Resources.getSystem();
        if (this.r == false) goto L12;
        if (r1 == null) goto L13;
        String r2 = r1.getConfiguration().locale.getLanguage();
        if (r2.equals("uk") == false) goto L9;
        r2 = "ua";
    L9:
        if (Arrays.asList(new String[]{"ru", "en", "ua", "es", "fi", "de", "it"}).contains(r2) == false) goto L11;
        return r2;
    L11:
        return this.k;
    L13:
        return r0;
    L12:
        return r0;
    }

    public static VKRequest s(long r0) {
        return (VKRequest) com.vk.sdk.d.getRegisteredObject(r0);
    }

    private boolean t(com.vk.sdk.api.c r5) {
        if (r5.d != (-101)) goto L21;
        com.vk.sdk.api.c r0 = r5.b;
        VKSdk.notifySdkAboutApiError(r0);
        int r1 = r0.d;
        if (r1 != 16) goto L12;
        com.vk.sdk.a r6 = com.vk.sdk.a.b();
        if (r6 == null) goto L9;
        r6.e = true;
        r6.f();
    L9:
        w();
        return true;
    L12:
        if (this.o == false) goto L23;
        r0.c = this;
        if (r5.b.d != 14) goto L19;
        this.f = null;
        Context r7 = this.a;
        VKServiceActivity.VKServiceType r2 = VKServiceActivity.VKServiceType.Captcha;
    L16:
        VKServiceActivity.f(r7, r0, r2);
        return true;
    L19:
        if (r1 != 17) goto L24;
        r7 = this.a;
        r2 = VKServiceActivity.VKServiceType.Validation;
        goto L16
    L24:
        return false;
    L23:
        return false;
    L21:
        return false;
    }

    private void u(com.vk.sdk.api.c r3) {
        r3.c = this;
        boolean r0 = this.l;
        if (r0 == true) goto L7;
        d r1 = this.n;
        if (r1 == null) goto L7;
        r1.c(r3);
    L7:
        x(new b(this, r0, r3));
    }

    private void v(JSONObject r2, Object r3) {
        e r0 = new e();
        r0.a = this;
        r0.b = r2;
        r0.d = r3;
        this.t = new WeakReference(r0);
        VKAbstractOperation r4 = this.f;
        if ((r4 instanceof com.vk.sdk.api.httpClient.a) == false) goto L5;
        r0.c = ((com.vk.sdk.api.httpClient.a) r4).k();
    L5:
        boolean r5 = this.l;
        x(new c(this, r5, r0));
        if (r5 == true) goto L11;
        d r6 = this.n;
        if (r6 == null) goto L12;
        r6.b(r0);
        return;
    L12:
        return;
    }

    private void x(Runnable r2) {
        y(r2, 0);
    }

    private void y(Runnable r4, int r5) {
        if (this.m != null) goto L5;
        this.m = Looper.getMainLooper();
    L5:
        if (r5 <= 0) goto L7;
        new Handler(this.m).postDelayed(r4, r5);
        return;
    L7:
        new Handler(this.m).post(r4);
    }

    public void A(@Nullable d r1) {
        this.n = r1;
    }

    public void B(com.vk.sdk.api.d r1) {
        this.j = r1;
        if (r1 == null) goto L6;
        this.s = true;
        return;
    }

    public void C() {
        VKAbstractOperation r0 = p();
        this.f = r0;
        if (r0 != null) goto L6;
        return;
    L6:
        if (this.m != null) goto L8;
        this.m = Looper.myLooper();
    L8:
        VKHttpClient.c(this.f);
    }

    public void i(VKParameters r2) {
        this.c.putAll(r2);
    }

    public void j() {
        VKAbstractOperation r0 = this.f;
        if (r0 == null) goto L5;
        r0.b();
        return;
    L5:
        u(new com.vk.sdk.api.c(-102));
    }

    public void k(d r1) {
        this.n = r1;
        C();
    }

    public VKParameters o() {
        return this.c;
    }

    VKAbstractOperation p() {
        if (this.s == false) goto L12;
        if (this.i == null) goto L9;
        com.vk.sdk.api.httpClient.d r0 = new com.vk.sdk.api.httpClient.d(r(), this.i);
    L7:
        this.f = r0;
        goto L12
    L9:
        if (this.j == null) goto L12;
        r0 = new com.vk.sdk.api.httpClient.d(r(), this.j);
    L12:
        if (this.f != null) goto L14;
        this.f = new com.vk.sdk.api.httpClient.c(r());
    L14:
        VKAbstractOperation r1 = this.f;
        if ((r1 instanceof com.vk.sdk.api.httpClient.a) == false) goto L18;
        ((com.vk.sdk.api.httpClient.a) r1).o(m());
    L18:
        return this.f;
    }

    public VKParameters q() {
        if (this.d != null) goto L17;
        this.d = new VKParameters(this.c);
        com.vk.sdk.a r0 = com.vk.sdk.a.b();
        if (r0 == null) goto L9;
        this.d.put("access_token", r0.a);
        if (r0.e == false) goto L9;
        this.q = true;
    L9:
        this.d.put("v", VKSdk.getApiVersion());
        this.d.put("lang", n());
        if (this.q == false) goto L12;
        this.d.put("https", "1");
    L12:
        if (r0 == null) goto L17;
        if (r0.d == null) goto L17;
        String r1 = l(r0);
        this.d.put("sig", r1);
    L17:
        return this.d;
    }

    public VKHttpClient.c r() {
        VKHttpClient.c r0 = VKHttpClient.g(this);
        if (r0 != null) goto L6;
        u(new com.vk.sdk.api.c(-103));
        return null;
    L6:
        return r0;
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder(super.toString());
        r0.append("{");
        r0.append(this.b);
        r0.append(" ");
        VKParameters r2 = o();
        Iterator<String> r3 = r2.keySet().iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        String r4 = r3.next();
        r0.append(r4);
        r0.append(ContainerUtils.KEY_VALUE_DELIMITER);
        r0.append(r2.get(r4));
        r0.append(" ");
        goto L4
    L6:
        r0.append("}");
        return r0.toString();
    }

    public void w() {
        this.g = 0;
        this.d = null;
        this.f = null;
        C();
    }

    public void z(Class<? extends VKApiModel> r1) {
        this.i = r1;
        if (r1 == null) goto L6;
        this.s = true;
        return;
    }
}
