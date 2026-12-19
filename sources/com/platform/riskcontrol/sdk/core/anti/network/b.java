package com.platform.riskcontrol.sdk.core.anti.network;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.dw.android.itna.DwItna;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.m0;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.UUID;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b<T extends m0, P> implements e<P> {
    private boolean a;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;
    private String g;

    protected b(@NonNull String r2, @NonNull String r3, @NonNull String r4, @NonNull String r5, @NonNull String r6, @Nullable String r7) {
        this.b = "0";
        this.c = "0";
        this.d = "";
        this.e = "";
        this.f = "";
        this.g = "";
        if (TextUtils.isEmpty(r2) == true) goto L6;
        this.b = r2;
    L6:
        if (TextUtils.isEmpty(r3) == true) goto L9;
        this.c = r3;
    L9:
        if (TextUtils.isEmpty(r4) == true) goto L12;
        this.e = r4;
    L12:
        if (TextUtils.isEmpty(r5) == true) goto L15;
        this.d = r5;
    L15:
        if (TextUtils.isEmpty(r6) == true) goto L18;
        this.f = r6;
    L18:
        if (TextUtils.isEmpty(r7) == true) goto L20;
        this.g = r7;
        return;
    L20:
        com.platform.riskcontrol.sdk.core.utils.d.d(h(), "<Anti> no httpBackupHost, use the httpHost");
        this.g = r6;
    }

    public static /* synthetic */ void b(b r0, long r1, String r3, f r4) {
        r0.i(r1, r3, r4);
    }

    private void c(T r22, long r23, @NotNull f<P> r25) {
        b<T, P> r8 = this;
        String r13 = r8.g(r8.a);
        String r14 = r8.e(r8.a);
        DwItna.g("" + r23);
        String r0 = r8.c;
        if (r0 == null) goto L5;
        DwItna.f(r0);
    L5:
        long r16 = System.currentTimeMillis();
        int r9 = 0;
    L7:
        if (r9 >= 3) goto L116;
        String r5 = UUID.randomUUID().toString();
        if ((r9 % 2) == 0) goto L11;
        boolean r1 = true;
    L12:
        String r2 = r8.f(r1);
        String r3 = Uri.parse(r2).buildUpon().scheme("https").appendPath(r13).appendPath(r14).appendQueryParameter("ver", r8.d).appendQueryParameter("traceid", r5).toString();
        com.platform.riskcontrol.sdk.core.utils.d.d(h(), "<Anti> yyuid:" + r23 + ", traceId: " + r5 + ", url: " + r3);
        StringBuilder r4 = new StringBuilder();
        r4.append("");
        r4.append(r2);
        String r6 = r4.toString();
        HashMap r7 = new HashMap();     // Catch: Throwable -> L49 Exception -> L51 IOException -> L61 UnknownHostException -> L71 SocketTimeoutException -> L81 UninitializedMessageException -> L91
        r7.put("Context", r14);     // Catch: Throwable -> L49 Exception -> L51 IOException -> L61 UnknownHostException -> L71 SocketTimeoutException -> L81 UninitializedMessageException -> L91
        r7.put("AppId", r8.b);     // Catch: Throwable -> L49 Exception -> L51 IOException -> L61 UnknownHostException -> L71 SocketTimeoutException -> L81 UninitializedMessageException -> L91
        r7.put("Uid", String.valueOf(r23));     // Catch: Throwable -> L49 Exception -> L51 IOException -> L61 UnknownHostException -> L71 SocketTimeoutException -> L81 UninitializedMessageException -> L91
        r7.put("ServiceName", r13);     // Catch: Throwable -> L49 Exception -> L51 IOException -> L61 UnknownHostException -> L71 SocketTimeoutException -> L81 UninitializedMessageException -> L91
        r7.put("FunctionName", r14);     // Catch: Throwable -> L49 Exception -> L51 IOException -> L61 UnknownHostException -> L71 SocketTimeoutException -> L81 UninitializedMessageException -> L91
        r7.put("TraceId", r5);     // Catch: Throwable -> L49 Exception -> L51 IOException -> L61 UnknownHostException -> L71 SocketTimeoutException -> L81 UninitializedMessageException -> L91
        r7.put("ProtoType", "http");     // Catch: Throwable -> L49 Exception -> L51 IOException -> L61 UnknownHostException -> L71 SocketTimeoutException -> L81 UninitializedMessageException -> L91
        r7.put("InstId", r14);     // Catch: Throwable -> L49 Exception -> L51 IOException -> L61 UnknownHostException -> L71 SocketTimeoutException -> L81 UninitializedMessageException -> L91
        r7.put("ServerId", r14);     // Catch: Throwable -> L49 Exception -> L51 IOException -> L61 UnknownHostException -> L71 SocketTimeoutException -> L81 UninitializedMessageException -> L91
    L109:
        com.platform.riskcontrol.sdk.core.net.a.b r10 = com.platform.riskcontrol.sdk.core.net.b.b(new com.platform.riskcontrol.sdk.core.net.a.C0603a.C0604a(r3).d(r22).c(r7).b(10000).f(10000).e(10000).a());     // Catch: Exception -> L39 IOException -> L41 UnknownHostException -> L43 SocketTimeoutException -> L45 UninitializedMessageException -> L47 Throwable -> L49
        int r11 = r10.b();     // Catch: Exception -> L39 IOException -> L41 UnknownHostException -> L43 SocketTimeoutException -> L45 UninitializedMessageException -> L47 Throwable -> L49
        if (r11 != 200) goto L26;
        com.platform.riskcontrol.sdk.core.utils.d.d(h(), "<Anti> http:" + r11);     // Catch: Exception -> L39 IOException -> L41 UnknownHostException -> L43 SocketTimeoutException -> L45 UninitializedMessageException -> L47 Throwable -> L49
        P r12 = r8.k(r10.a());     // Catch: Exception -> L39 IOException -> L41 UnknownHostException -> L43 SocketTimeoutException -> L45 UninitializedMessageException -> L47 Throwable -> L49
        if (r12 == null) goto L23;
        com.platform.riskcontrol.sdk.core.utils.d.d(h(), "<Anti> response success");     // Catch: Exception -> L39 IOException -> L41 UnknownHostException -> L43 SocketTimeoutException -> L45 UninitializedMessageException -> L47 Throwable -> L49
        String r19 = r5;
        int r15 = 2;
        r25.b(r11, r6, r12, r16);     // Catch: Exception -> L29 IOException -> L31 UnknownHostException -> L33 SocketTimeoutException -> L35 UninitializedMessageException -> L37 Throwable -> L49
    L37:
        e = e;
    L94:
        UninitializedMessageException r17 = e;
        if (r9 != r15) goto L102;
        d(r17, 20100, r19, r16, r25);     // Catch: Throwable -> L49
    L102:
        String r18 = h();
        StringBuilder r20 = new StringBuilder();
    L103:
        r20.append("<Anti> request end cost: ");
        r20.append(System.currentTimeMillis() - r16);
        r20.append("ms");
        com.platform.riskcontrol.sdk.core.utils.d.d(r18, r20.toString());
    L104:
        r9 = r9 + 1;
        r8 = this;
    L35:
        e = e;
    L84:
        SocketTimeoutException r21 = e;
        if (r9 != r15) goto L90;
        d(r21, 20001, r19, r16, r25);     // Catch: Throwable -> L49
    L90:
        r18 = h();
        r20 = new StringBuilder();
    L33:
        e = e;
    L74:
        UnknownHostException r24 = e;
        if (r9 != r15) goto L80;
        d(r24, 20002, r19, r16, r25);     // Catch: Throwable -> L49
    L80:
        r18 = h();
        r20 = new StringBuilder();
    L31:
        e = e;
    L64:
        IOException r26 = e;
        if (r9 != r15) goto L70;
        d(r26, 20050, r19, r16, r25);     // Catch: Throwable -> L49
    L70:
        r18 = h();
        r20 = new StringBuilder();
    L29:
        e = e;
    L54:
        Exception r27 = e;
        if (r9 != r15) goto L60;
        d(r27, 20901, r19, r16, r25);     // Catch: Throwable -> L49
    L60:
        r18 = h();
        r20 = new StringBuilder();
        goto L103
    L22:
        com.platform.riskcontrol.sdk.core.utils.d.d(h(), "<Anti> request end cost: " + (System.currentTimeMillis() - r16) + "ms");
        return;
    L23:
        r19 = r5;
        r15 = 2;
        com.platform.riskcontrol.sdk.core.utils.d.d(h(), "<Anti> response fail");     // Catch: Exception -> L29 IOException -> L31 UnknownHostException -> L33 SocketTimeoutException -> L35 UninitializedMessageException -> L37 Throwable -> L49
        String r28 = "res is empty!";
    L25:
        r25.a(r11, r28, r19, r16);     // Catch: Exception -> L29 IOException -> L31 UnknownHostException -> L33 SocketTimeoutException -> L35 UninitializedMessageException -> L37 Throwable -> L49
        com.platform.riskcontrol.sdk.core.utils.d.d(h(), "<Anti> request end cost: " + (System.currentTimeMillis() - r16) + "ms");
        r9 = r9;
        goto L104
    L26:
        r19 = r5;
        r28 = "http error: " + r2;     // Catch: Exception -> L29 IOException -> L31 UnknownHostException -> L33 SocketTimeoutException -> L35 UninitializedMessageException -> L37 Throwable -> L49
    L47:
        e = e;
        r19 = r5;
    L93:
        r15 = 2;
    L45:
        e = e;
        r19 = r5;
    L83:
        r15 = 2;
    L43:
        e = e;
        r19 = r5;
    L73:
        r15 = 2;
    L41:
        e = e;
        r19 = r5;
    L63:
        r15 = 2;
    L39:
        e = e;
        r19 = r5;
    L53:
        r15 = 2;
    L49:
        th = move-exception;
        com.platform.riskcontrol.sdk.core.utils.d.d(h(), "<Anti> request end cost: " + (System.currentTimeMillis() - r16) + "ms");
        throw th;
    L91:
        e = e;
        r19 = r5;
    L81:
        e = e;
        r19 = r5;
    L71:
        e = e;
        r19 = r5;
    L61:
        e = e;
        r19 = r5;
    L51:
        e = e;
        r19 = r5;
        goto L53
    L11:
        r1 = false;
        goto L12
    }

    private void d(Exception r8, int r9, String r10, long r11, f<P> r13) {
        String r6 = r8.getMessage();
        if (r11 != 0) goto L5;
        r11 = System.currentTimeMillis();
    L5:
        r13.a(r9, r6, r10, r11);
        r8.printStackTrace();
        com.platform.riskcontrol.sdk.core.utils.d.c(h(), r6, new Object[0]);
    }

    private String f(boolean r1) {
        if (r1 == false) goto L5;
        return this.g;
    L5:
        return this.f;
    }

    private /* synthetic */ void i(long r8, String r10, f r11) {
        c(j(r8, r10, this.e, this.d), r8, r11);
        return;
    L9:
        e = move-exception;
        Exception r1 = e;
        int r2 = 20101;
    L7:
        d(r1, r2, "", 0, r11);
        return;
    L11:
        e = move-exception;
        r1 = e;
        r2 = 20103;
    L5:
        e = move-exception;
        r1 = e;
        r2 = 20900;
        goto L7
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.network.e
    public void a(final long r9, @NotNull final String r11, @NotNull final f<P> r12) {
        com.platform.riskcontrol.sdk.core.utils.d.d(h(), "<Anti> request " + r11 + ", isTest:" + this.a);
        com.platform.riskcontrol.sdk.core.anti.c.b().execute(new a(this, r9, r11, r12));
    }

    protected abstract String e(boolean r1);

    protected abstract String g(boolean r1);

    protected abstract String h();

    protected abstract T j(long r1, String r3, String r4, String r5) throws UninitializedMessageException, JSONException;

    protected abstract P k(byte[] r1) throws UninitializedMessageException, IOException;

    public b l(boolean r1) {
        this.a = r1;
        return this;
    }
}
