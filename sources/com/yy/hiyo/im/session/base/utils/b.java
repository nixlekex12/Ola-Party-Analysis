package com.yy.hiyo.im.session.base.utils;

import android.app.Activity;
import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import android.provider.ContactsContract;
import com.yy.appbase.permission.checker.f;
import com.yy.appbase.permission.helper.e;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.SystemUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class b {
    public static boolean a;

    class a implements Runnable {
        final /* synthetic */ Activity a;
        final /* synthetic */ d b;

        /* JADX INFO: renamed from: com.yy.hiyo.im.session.base.utils.b$a$a, reason: collision with other inner class name */
        class RunnableC1950a implements Runnable {
            final /* synthetic */ boolean a;
            final /* synthetic */ a b;

            RunnableC1950a(a r1, boolean r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                d r0 = this.b.b;
                if (r0 == null) goto L6;
                r0.a(this.a);
                return;
            }
        }

        a(Activity r1, d r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.a == true) goto L5;
            return;
        L5:
            u.W(new RunnableC1950a(this, e.r(this.a)));
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.im.session.base.utils.b$b, reason: collision with other inner class name */
    class RunnableC1951b implements Runnable {
        final /* synthetic */ Runnable a;

        RunnableC1951b(Runnable r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.t() == true) goto L10;
        L8:
            this.a.run();
            return;
        L10:
            new f().a();     // Catch: Throwable -> L7
            m.l("ContactUtils", "has per!", new Object[0]);     // Catch: Throwable -> L7
        L7:
            m.l("ContactUtils", "has no per!", new Object[0]);
            goto L8
        }
    }

    private static class c {
        final long a;
        final String b;
        final List<String> c;

        private c(long r2, String r4) {
            this.c = new ArrayList();
            this.a = r2;
            this.b = r4;
        }

        /* synthetic */ c(long r1, String r3, a r4) {
            this(r1, r3);
        }

        public c a(String r2) {
            this.c.add(r2);
            return this;
        }
    }

    public interface d {
        void a(boolean r1);
    }

    static {
        a = com.yy.hiyo.im.session.base.utils.a.a;
    }

    private static String a(String r7, List<c> r8) throws JSONException {
        if (m.o() == false) goto L5;
        m.o();
    L5:
        JSONObject r0 = com.yy.base.utils.json.a.e();
        r0.put("country", r7);
        JSONArray r9 = new JSONArray();
        Iterator<c> r10 = r8.iterator();
    L7:
        if (r10.hasNext() == false) goto L13;
        c r1 = r10.next();
        JSONObject r2 = com.yy.base.utils.json.a.e();
        r2.put("nick", r1.b);
        JSONArray r3 = new JSONArray();
        Iterator<String> r4 = r1.c.iterator();
    L10:
        if (r4.hasNext() == false) goto L12;
        String r5 = r4.next();
        JSONObject r6 = com.yy.base.utils.json.a.e();
        r6.put("number", r5);
        r3.put(r6);
        goto L10
    L12:
        r2.put("phone", r3);
        r9.put(r2);
        goto L7
    L13:
        r0.put("list", r9);
        return r0.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static List<c> b(Context r14) {
        m.o();
        Cursor r5 = null;
        Object[] r6 = 0;
        Cursor r7 = r14.getContentResolver().query(ContactsContract.Contacts.CONTENT_URI, new String[]{"_id", "display_name"}, null, null, null);     // Catch: Throwable -> L18
        if (r7 != null) goto L63;
        HashMap r8 = null;
    L16:
        if (r7 == null) goto L23;
    L17:
        r7.close();
    L23:
        if (r8 == null) goto L61;
    L25:
        r5 = r14.getContentResolver().query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, new String[]{"contact_id", "data1"}, null, null, null);     // Catch: Throwable -> L37
        if (r5 == null) goto L35;
        int r15 = r5.getColumnIndex("contact_id");     // Catch: Throwable -> L37
        int r0 = r5.getColumnIndex("data1");     // Catch: Throwable -> L37
        r5.moveToFirst();     // Catch: Throwable -> L37
    L28:
        if (r5.isAfterLast() == true) goto L35;
        c r1 = (c) r8.get(Long.valueOf(r5.getLong(r15)));     // Catch: Throwable -> L37
        if (r1 == null) goto L33;
        r1.a(r5.getString(r0));     // Catch: Throwable -> L37
    L33:
        r5.moveToNext();     // Catch: Throwable -> L37
    L37:
        th = move-exception;
        m.e("ContactUtils", th);     // Catch: Throwable -> L49
        if (r5 == null) goto L42;
    L36:
        r5.close();
    L42:
        if (m.o() == false) goto L48;
        Iterator r16 = r8.values().iterator();
    L45:
        if (r16.hasNext() == false) goto L48;
        c r2 = (c) r16.next();
        m.o();
    L48:
        return new ArrayList(r8.values());
    L49:
        th = move-exception;
        if (r5 == null) goto L52;
        r5.close();
    L52:
        throw th;
    L35:
        if (r5 == null) goto L42;
    L61:
        r8 = new HashMap();     // Catch: Throwable -> L37
        goto L25
    L63:
        r8 = new HashMap(r7.getCount());     // Catch: Throwable -> L13
        int r3 = r7.getColumnIndex("_id");     // Catch: Throwable -> L11
        int r4 = r7.getColumnIndex("display_name");     // Catch: Throwable -> L11
        r7.moveToFirst();     // Catch: Throwable -> L11
    L8:
        if (r7.isAfterLast() == true) goto L16;
        long r9 = r7.getLong(r3);     // Catch: Throwable -> L11
        r8.put(Long.valueOf(r9), new c(r9, r7.getString(r4), r6 == true ? 1 : 0));     // Catch: Throwable -> L11
        r7.moveToNext();     // Catch: Throwable -> L11
    L11:
        th = th;
    L65:
        m.e("ContactUtils", th);     // Catch: Throwable -> L53
        if (r7 == null) goto L23;
    L53:
        th = move-exception;
        if (r7 == null) goto L56;
        r7.close();
    L56:
        throw th;
    L13:
        th = th;
        r8 = null;
    L18:
        th = th;
        r7 = null;
        r8 = null;
        goto L65
    }

    public static String c(Context r3) throws JSONException {
        List<c> r0 = b(r3);
        if (r0 != null) goto L5;
    L7:
        String r4 = a(d(r3), r0);
        if (m.o() == false) goto L10;
        m.o();
    L10:
        return r4;
    L5:
        if (r0.size() < 1000) goto L7;
        r0 = r0.subList(0, 1000);
        goto L7
    }

    private static String d(Context r1) {
        String r2 = SystemUtils.e();
        if (r2 != null) goto L7;
        return "";
    L7:
        return r2.toUpperCase(Locale.US);
    }

    public static void e(Activity r1, d r2) {
        m.o();
        a = true;
        a r0 = new a(r1, r2);
        if (Build.VERSION.SDK_INT < 23) goto L5;
        u.q(r0);
        return;
    L5:
        u.q(new RunnableC1951b(r0));
    }
}
