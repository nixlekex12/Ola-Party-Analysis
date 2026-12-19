package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class e7 extends ae<m0> {

    @NotNull
    public final byte[] d;
    public final long e;

    @Nullable
    public final l5 f;

    @NotNull
    public final WeakReference<ma> g;
    public short h;

    @Nullable
    public String i;

    public e7(@NotNull com.inmobi.ads.controllers.a r2, @NotNull ma r3, @NotNull byte[] r4, long r5, @Nullable l5 r7) {
        Intrinsics.checkNotNullParameter(r2, "adUnit");
        Intrinsics.checkNotNullParameter(r3, "oAManager");
        Intrinsics.checkNotNullParameter(r4, "response");
        super(r2, (byte) 3);
        this.d = r4;
        this.e = r5;
        this.f = r7;
        this.g = new WeakReference(r3);
    }

    @Override // com.inmobi.media.m1
    public void a() {
        l5 r0 = this.f;
        if (r0 == null) goto L6;
        r0.a("LoadWithResponseWorker", "execute task start");
    L6:
        ma r1 = this.g.get();
        if (r1 != null) goto L13;
        l5 r2 = this.f;
        if (r2 == null) goto L12;
        r2.b("LoadWithResponseWorker", "OAManager null. failing.");
    L12:
        this.h = 2142;
        b(null);
        return;
    L13:
        l5 r3 = this.f;
        if (r3 == null) goto L17;
        r3.c("LoadWithResponseWorker", "getting network response from byte array");
    L17:
        byte[] r4 = this.d;
        Intrinsics.checkNotNullParameter(r4, "response");
        fa r5 = new fa();
        r5.a(r4);
        w r6 = new w(null, r5);
        l5 r7 = this.f;     // Catch: JSONException -> L39 o -> L41
        if (r7 == null) goto L22;
        r7.c("LoadWithResponseWorker", "start parsing response");     // Catch: JSONException -> L39 o -> L41
    L22:
        JSONObject r8 = new JSONObject(r6.a.b());     // Catch: JSONException -> L39 o -> L41
        long r9 = r8.getLong("placementId");     // Catch: JSONException -> L39 o -> L41
        if (this.e != r9) goto L33;
        l5 r10 = this.f;     // Catch: JSONException -> L39 o -> L41
        if (r10 == null) goto L28;
        r10.d("placementID", String.valueOf(r9));     // Catch: JSONException -> L39 o -> L41
    L28:
        l5 r11 = this.f;     // Catch: JSONException -> L39 o -> L41
        if (r11 == null) goto L32;
        r11.c("LoadWithResponseWorker", "placement id match - success");     // Catch: JSONException -> L39 o -> L41
    L32:
        n0 r12 = r1.a.w();     // Catch: JSONException -> L39 o -> L41
        r12.getClass();     // Catch: JSONException -> L39 o -> L41
        Intrinsics.checkNotNullParameter(r8, "jsonResponse");     // Catch: JSONException -> L39 o -> L41
        b(r12.a(r8));     // Catch: JSONException -> L39 o -> L41
        return;
    L33:
        l5 r13 = this.f;     // Catch: JSONException -> L39 o -> L41
        if (r13 == null) goto L37;
        r13.b("LoadWithResponseWorker", "Placement Id of Request and response doesn't match");     // Catch: JSONException -> L39 o -> L41
    L37:
        this.h = 2144;     // Catch: JSONException -> L39 o -> L41
        throw new o(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), this.h);     // Catch: JSONException -> L39 o -> L41
    L41:
        e = move-exception;
        this.h = e.b;
        Exception r14 = e;
    L43:
        a(r14);
        return;
    L39:
        e = move-exception;
        this.h = 2145;
        this.i = e.getMessage();
        r14 = e;
        goto L43
    }

    public final void a(Exception r4) {
        l5 r0 = this.f;
        if (r0 == null) goto L6;
        String r1 = com.inmobi.ads.controllers.a.k();
        Intrinsics.checkNotNullExpressionValue(r1, "AdUnit.TAG");
        r0.a(r1, "Exception while parsing OAResponse", r4);
    L6:
        b(null);
    }

    @Override // com.inmobi.media.ae
    public void a(m0 r6) {
        m0 r7 = r6;
        l5 r0 = this.f;
        if (r0 == null) goto L6;
        r0.a("LoadWithResponseWorker", "onComplete");
    L6:
        ma r1 = this.g.get();
        if (r1 == null) goto L25;
        if (r7 != null) goto L20;
        short r8 = this.h;
        if (r8 == 0) goto L16;
        HashMap r9 = kotlin.collections.j0.j(new Pair[]{kotlin.o.a("errorCode", Short.valueOf(r8))});
        String r3 = this.i;
        if (r3 == null) goto L15;
        r9.put("reason", r3);
    L15:
        r1.a.c(r9);
    L16:
        r1.a.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), 0);
        l5 r10 = this.f;
        if (r10 == null) goto L32;
        String r2 = Intrinsics.o("adSet null. fail with error code - ", Short.valueOf(this.h));
    L29:
        r10.b("LoadWithResponseWorker", r2);
        return;
    L32:
        return;
    L20:
        l5 r4 = this.f;
        if (r4 == null) goto L24;
        r4.a("LoadWithResponseWorker", "loading response");
    L24:
        r1.a.b(r7);
        return;
    L25:
        r10 = this.f;
        if (r10 == null) goto L33;
        r2 = "oAManager is null";
        goto L29
    }

    @Override // com.inmobi.media.m1
    public void c() {
        super.c();
        l5 r0 = this.f;
        if (r0 == null) goto L6;
        r0.b("LoadWithResponseWorker", "Encountered OOM");
    L6:
        ma r1 = this.g.get();
        if (r1 == null) goto L14;
        com.inmobi.ads.controllers.a r2 = r1.a;
        if (r2 == null) goto L15;
        r2.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY), 2146);
        return;
    L15:
        return;
    }
}
