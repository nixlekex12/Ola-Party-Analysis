package com.yy.socialplatform.platform.line;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.linecorp.linesdk.LineApiResponseCode;
import com.linecorp.linesdk.LineProfile;
import com.linecorp.linesdk.auth.LineLoginResult;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.socialplatformbase.callback.i;
import com.yy.socialplatformbase.data.LoginErrorResult;
import com.yy.socialplatformbase.data.d;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes10.dex */
public class a {
    private static String g = "1578544313";
    private String a;
    private String b;
    private Activity c;
    private boolean d;
    private final ArrayList<i> e;
    private com.linecorp.linesdk.api.a f;

    /* JADX INFO: renamed from: com.yy.socialplatform.platform.line.a$a, reason: collision with other inner class name */
    class RunnableC2702a implements Runnable {
        final /* synthetic */ a a;

        /* JADX INFO: renamed from: com.yy.socialplatform.platform.line.a$a$a, reason: collision with other inner class name */
        class RunnableC2703a implements Runnable {
            final /* synthetic */ com.linecorp.linesdk.a a;
            final /* synthetic */ RunnableC2702a b;

            RunnableC2703a(RunnableC2702a r1, com.linecorp.linesdk.a r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.g();
            }
        }

        RunnableC2702a(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            u.W(new RunnableC2703a(this, a.a(this.a).a()));
        }
    }

    static /* synthetic */ class b {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[LineApiResponseCode.values().length];
            a = r0;
            r0[LineApiResponseCode.SUCCESS.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            a[LineApiResponseCode.CANCEL.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    static {
    }

    public a(Activity r3) {
        this.a = "";
        this.b = "";
        this.e = new ArrayList(3);
        this.c = r3;
        String r0 = x0.k(R.string.line_channel_id);
        g = r0;
        this.f = new com.linecorp.linesdk.api.b(r3, r0).a();
    }

    static /* synthetic */ com.linecorp.linesdk.api.a a(a r0) {
        return r0.f;
    }

    private void d() {
        if (this.e.size() > 0) goto L5;
        return;
    L5:
        Iterator<i> r0 = this.e.iterator();
    L7:
        if (r0.hasNext() == false) goto L11;
        i r1 = r0.next();
        if (r1 == null) goto L7;
        r1.onCancel();
        goto L7
    L11:
        this.e.clear();
    }

    private void e(LineLoginResult r3) {
        if (this.e.size() > 0) goto L5;
        return;
    L5:
        LoginErrorResult r0 = new LoginErrorResult();
        r0.a = 108;
        if (r3 == null) goto L8;
        String r1 = r3.getErrorData().toString();
    L9:
        if (r3 == null) goto L11;
        String r4 = d.b(String.valueOf(r3.getResponseCode().ordinal()));
    L12:
        r0.d = r4;
        r0.b = new RuntimeException(r1);
        Iterator<i> r5 = this.e.iterator();
    L14:
        if (r5.hasNext() == false) goto L18;
        i r2 = r5.next();
        if (r2 == null) goto L14;
        r2.a(r0);
        goto L14
    L18:
        this.e.clear();
        return;
    L11:
        r4 = d.a("99999");
        goto L12
    L8:
        r1 = "";
        goto L9
    }

    private void f(LineLoginResult r4) {
        if (this.e.size() > 0) goto L5;
        return;
    L5:
        LineProfile r0 = r4.getLineProfile();
        String r5 = r4.getLineCredential().getAccessToken().getAccessToken();
        this.a = r0.getDisplayName();
        Uri r1 = r0.getPictureUrl();
        if (r1 == null) goto L8;
        this.b = r1.toString();
    L8:
        com.yy.socialplatformbase.data.c r2 = new com.yy.socialplatformbase.data.c();
        com.yy.socialplatformbase.data.b r3 = r2.a;
        r3.a = r0.getUserId();
        com.yy.socialplatformbase.data.b r6 = r2.a;
        r6.b = r5;
        r6.c = g;
        r6.d = "";
        Iterator<i> r7 = this.e.iterator();
    L10:
        if (r7.hasNext() == false) goto L14;
        i r8 = r7.next();
        if (r8 == null) goto L10;
        r8.b(r2);
        goto L10
    L14:
        this.e.clear();
    }

    public String b() {
        String r0 = this.b;
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }

    public String c() {
        String r0 = this.a;
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }

    public void g(i r4) {
        if (this.d == true) goto L5;
        this.d = true;
        Intent r0 = com.linecorp.linesdk.auth.a.b(this.c, g);
        this.c.startActivityForResult(r0, 299);
    L5:
        if (r4 != null) goto L7;
        return;
    L7:
        if (this.e.contains(r4) == true) goto L11;
        this.e.add(r4);
        return;
    }

    public void h() {
        u.q(new RunnableC2702a(this));
    }

    public void i(int r3, int r4, Intent r5) {
        if (r3 == 299) goto L6;
        m.l("LineLoginManager", "Unsupported Request", new Object[0]);
        return;
    L6:
        LineLoginResult r6 = com.linecorp.linesdk.auth.a.c(r5);
        int r7 = b.a[r6.getResponseCode().ordinal()];
        if (r7 != 1) goto L9;
        m.l("LineLoginManager", "LINE Login success by user!!", new Object[0]);
        this.d = false;
        f(r6);
        return;
    L9:
        if (r7 == 2) goto L11;
        m.l("LineLoginManager", "LINE Login FAILED!", new Object[0]);
        this.d = false;
        e(r6);
        return;
    L11:
        m.l("LineLoginManager", "LINE Login Canceled by user!!", new Object[0]);
        this.d = false;
        d();
    }
}
