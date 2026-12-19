package com.xiaomi.push;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class cn {
    private int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f267a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private List<cg> f268a;
    private String b;
    private String c;
    private String d;

    public static class a {
        public static final a a = null;
        public static final a b = null;
        public static final a c = null;
        public static final a d = null;
        public static final a e = null;
        public static final a f = null;
        public static final a g = null;
        public static final a h = null;
        public static final a i = null;
        public static final a j = null;
        public static final a k = null;
        public static final a l = null;
        public static final a m = null;
        public static final a n = null;
        public static final a o = null;
        public static final a p = null;
        public static final a q = null;
        public static final a r = null;
        public static final a s = null;
        public static final a t = null;
        public static final a u = null;
        public static final a v = null;
        public static final a w = null;
        public static final a x = null;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f269a;

        static {
            a = new a("internal-server-error");
            b = new a("forbidden");
            c = new a("bad-request");
            d = new a("conflict");
            e = new a("feature-not-implemented");
            f = new a("gone");
            g = new a("item-not-found");
            h = new a("jid-malformed");
            i = new a("not-acceptable");
            j = new a("not-allowed");
            k = new a("not-authorized");
            l = new a("payment-required");
            m = new a("recipient-unavailable");
            n = new a("redirect");
            o = new a("registration-required");
            p = new a("remote-server-error");
            q = new a("remote-server-not-found");
            r = new a("remote-server-timeout");
            s = new a("resource-constraint");
            t = new a("service-unavailable");
            u = new a("subscription-required");
            v = new a("undefined-condition");
            w = new a("unexpected-request");
            x = new a("request-timeout");
        }

        public a(String r1) {
            this.f269a = r1;
        }

        static /* synthetic */ String a(a r0) {
            return r0.f269a;
        }

        public String toString() {
            return this.f269a;
        }
    }

    public cn(int r1, String r2, String r3, String r4, String r5, List<cg> r6) {
        this.a = r1;
        this.f267a = r2;
        this.c = r3;
        this.b = r4;
        this.d = r5;
        this.f268a = r6;
    }

    public cn(Bundle r5) {
        this.a = r5.getInt("ext_err_code");
        if (r5.containsKey("ext_err_type") == false) goto L5;
        this.f267a = r5.getString("ext_err_type");
    L5:
        this.b = r5.getString("ext_err_cond");
        this.c = r5.getString("ext_err_reason");
        this.d = r5.getString("ext_err_msg");
        Parcelable[] r6 = r5.getParcelableArray("ext_exts");
        if (r6 == null) goto L13;
        this.f268a = new ArrayList(r6.length);
        int r0 = r6.length;
        int r1 = 0;
    L8:
        if (r1 >= r0) goto L17;
        cg r2 = cg.a((Bundle) r6[r1]);
        if (r2 == null) goto L12;
        this.f268a.add(r2);
    L12:
        r1 = r1 + 1;
        goto L8
    L17:
        return;
    }

    public cn(a r1) {
        a(r1);
        this.d = null;
    }

    private void a(a r1) {
        this.b = a.a(r1);
    }

    public Bundle a() {
        Bundle r0 = new Bundle();
        String r1 = this.f267a;
        if (r1 == null) goto L5;
        r0.putString("ext_err_type", r1);
    L5:
        r0.putInt("ext_err_code", this.a);
        String r2 = this.c;
        if (r2 == null) goto L8;
        r0.putString("ext_err_reason", r2);
    L8:
        String r3 = this.b;
        if (r3 == null) goto L11;
        r0.putString("ext_err_cond", r3);
    L11:
        String r4 = this.d;
        if (r4 == null) goto L14;
        r0.putString("ext_err_msg", r4);
    L14:
        List<cg> r5 = this.f268a;
        if (r5 == null) goto L23;
        Bundle[] r6 = new Bundle[r5.size()];
        int r7 = 0;
        Iterator<cg> r8 = this.f268a.iterator();
    L18:
        if (r8.hasNext() == false) goto L22;
        Bundle r9 = r8.next().a();
        if (r9 == null) goto L18;
        r6[r7] = r9;
        r7 = r7 + 1;
        goto L18
    L22:
        r0.putParcelableArray("ext_exts", r6);
    L23:
        return r0;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m431a() {
        StringBuilder r0 = new StringBuilder();
        r0.append("<error code=\"");
        r0.append(this.a);
        r0.append("\"");
        if (this.f267a == null) goto L6;
        r0.append(" type=\"");
        r0.append(this.f267a);
        r0.append("\"");
    L6:
        if (this.c == null) goto L8;
        r0.append(" reason=\"");
        r0.append(this.c);
        r0.append("\"");
    L8:
        r0.append(">");
        if (this.b == null) goto L12;
        r0.append("<");
        r0.append(this.b);
        r0.append(" xmlns=\"urn:ietf:params:xml:ns:xmpp-stanzas\"/>");
    L12:
        if (this.d == null) goto L14;
        r0.append("<text xml:lang=\"en\" xmlns=\"urn:ietf:params:xml:ns:xmpp-stanzas\">");
        r0.append(this.d);
        r0.append("</text>");
    L14:
        Iterator<cg> r1 = m432a().iterator();
    L16:
        if (r1.hasNext() == false) goto L18;
        r0.append(r1.next().d());
        goto L16
    L18:
        r0.append("</error>");
        return r0.toString();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized List<cg> m432a() {
        monitor-enter(this);
        List<cg> r0 = this.f268a;     // Catch: Throwable -> L11
        if (r0 != null) goto L8;
        List<cg> r1 = Collections.emptyList();     // Catch: Throwable -> L11
        monitor-exit(this);
        return r1;
    L8:
        List<cg> r2 = Collections.unmodifiableList(r0);     // Catch: Throwable -> L11
        monitor-exit(this);
        return r2;
    L11:
        th = move-exception;
        throw th;
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder();
        String r1 = this.b;
        if (r1 == null) goto L5;
        r0.append(r1);
    L5:
        r0.append("(");
        r0.append(this.a);
        r0.append(")");
        if (this.d == null) goto L9;
        r0.append(" ");
        r0.append(this.d);
    L9:
        return r0.toString();
    }
}
