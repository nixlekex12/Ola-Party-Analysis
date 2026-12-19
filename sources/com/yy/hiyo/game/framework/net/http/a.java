package com.yy.hiyo.game.framework.net.http;

import android.text.TextUtils;
import com.hiyo.grace.Request;
import com.hiyo.grace.components.dispatcher.BizScenc;
import com.hiyo.grace.d;
import com.hiyo.grace.g;
import com.hiyo.grace.h;
import com.hiyo.grace.k0;
import com.hiyo.grace.r1;
import com.hiyo.grace.s1;
import com.yy.appbase.unifyconfig.config.ChangedBindAccount;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.yylite.commonbase.hiido.i;
import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public class a {
    private static final k0 a = null;

    /* JADX INFO: renamed from: com.yy.hiyo.game.framework.net.http.a$a, reason: collision with other inner class name */
    class C1861a extends Request.a<s1> {
        C1861a() {
        }
    }

    class b implements h<s1> {
        final /* synthetic */ int a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ com.hiyo.gamebase.launcher.a d;
        final /* synthetic */ int e;

        b(int r1, String r2, String r3, com.hiyo.gamebase.launcher.a r4, int r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
        }

        @Override // com.hiyo.grace.h
        public void onFailure(g<s1> r3, Throwable r4) {
            Object[] r5 = new Object[3];
            r5[0] = this.b;
            if (r4 == null) goto L5;
            String r0 = r4.getMessage();
        L6:
            r5[1] = r0;
            r5[2] = Integer.valueOf(this.e);
            m.d("CocsGameHttpProxy", "Http Request (%s) onFailure: %s, tag: %d", r5);
            com.hiyo.gamebase.launcher.a r6 = this.d;
            if (r6 == null) goto L10;
            r6.notifyHttpConnectionFailure(r4.getMessage(), this.e);
            return;
        L10:
            return;
        L5:
            r0 = ChangedBindAccount.PayPlatform.UNKNOWN;
            goto L6
        }

        @Override // com.hiyo.grace.h
        public void onResponse(g<s1> r5, r1<s1> r6) {
            s1 r7 = r6.c();     // Catch: Throwable -> L11 IOException -> L13
            byte[] r0 = null;
            if (r7 == null) goto L5;
            r0 = r7.b();     // Catch: Throwable -> L11 IOException -> L13
        L5:
            a.a(r6, this.c);     // Catch: Throwable -> L11 IOException -> L13
            com.hiyo.gamebase.launcher.a r8 = this.d;     // Catch: Throwable -> L11 IOException -> L13
            if (r8 == null) goto L9;
            r8.notifyHttpConnectionResponse(r6.e(), r6.j().g(), r0, this.e);     // Catch: Throwable -> L11 IOException -> L13
        L9:
            if (r6.c() == null) goto L21;
        L10:
            r6.c().close();
            return;
        L21:
            return;
        L13:
            e = move-exception;
            m.c("CocsGameHttpProxy", "request error " + this.b, e, new Object[0]);     // Catch: Throwable -> L11
            com.hiyo.gamebase.launcher.a r1 = this.d;     // Catch: Throwable -> L11
            if (r1 == null) goto L17;
            r1.notifyHttpConnectionFailure(e.getMessage(), this.e);     // Catch: Throwable -> L11
        L17:
            if (r6 != null) goto L19;
            return;
        L19:
            if (r6.c() != null) goto L10;
            return;
        L11:
            th = move-exception;
            if (r6 != null) goto L24;
        L26:
            throw th;
        L24:
            if (r6.c() == null) goto L26;
            r6.c().close();
            goto L26
        }
    }

    static {
        a = k0.e.a("application/x-www-form-urlencoded");
    }

    static /* synthetic */ void a(r1 r0, String r1) {
        c(r0, r1);
    }

    public static void b(int r16, String r17, byte[] r18, String r19, int r20, int r21, int r22, int r23, com.hiyo.gamebase.launcher.a r24, String r25) {
        C1861a r2 = new C1861a();
        r2.url(r17).connectTimeout(r22).readTimeout(r20).writeTimeout(r21).tag(Integer.valueOf(r23));
        d r7 = null;
        if (TextUtils.isEmpty(r19) == true) goto L13;
        String[] r4 = r19.split(",");
        int r10 = r4.length;
        String r12 = null;
        int r11 = 0;
    L5:
        if (r11 >= r10) goto L14;
        String[] r13 = r4[r11].split(":");
        if (r13.length != 2) goto L11;
        String r14 = r13[0].trim();
        String r15 = r13[1].trim();
        r2.header(r14, r15);
        if (r14.equals("Content-Type") == false) goto L12;
        r12 = r15;
    L12:
        r11 = r11 + 1;
        goto L5
    L11:
        m.d("CocsGameHttpProxy", "Invalid key value pair: " + r13.length, new Object[0]);
    L14:
        if (r18 != null) goto L16;
    L20:
        if (r16 == 0) goto L32;
        if (r16 == 1) goto L31;
        if (r16 != 2) goto L24;
        r2.put(r7);
    L33:
        r2.group(BizScenc.GAME_SERVICE);
        com.yy.base.okhttp.g.r().S(r2.build()).enqueue(new b(r16, r17, r25, r24, r23));
        return;
    L24:
        if (r16 != 3) goto L26;
        r2.delete();
        goto L33
    L26:
        if (r16 == 4) goto L28;
        m.d("CocsGameHttpProxy", "onHttpConnectionSend, wrong method: " + r16, new Object[0]);
        goto L33
    L28:
        r2.patch(r7);
        goto L33
    L31:
        r2.post(r7);
        goto L33
    L32:
        r2.get();
        goto L33
    L16:
        if (TextUtils.isEmpty(r12) == false) goto L18;
        k0 r5 = a;
    L19:
        r7 = d.a.d(r5, r18, 0, r18.length);
        goto L20
    L18:
        r5 = k0.e.b(r12);
        goto L19
    L13:
        r12 = null;
        goto L14
    }

    private static void c(r1<s1> r3, String r4) {
        if (r3.e() == 404) goto L5;
        return;
    L5:
        if (d1.g("key_error_request_report", false) == false) goto L12;
        String r5 = r3.k().M().toString();     // Catch: Exception -> L8
        StatisContent r0 = new StatisContent();     // Catch: Exception -> L8
        r0.h("act", "hagoperf");     // Catch: Exception -> L8
        r0.h("perftype", "game_error_request");     // Catch: Exception -> L8
        r0.h("sfield", r4);     // Catch: Exception -> L8
        r0.h("sfieldtwo", r5);     // Catch: Exception -> L8
        i.M(r0);     // Catch: Exception -> L8
        return;
    L12:
        return;
    }
}
