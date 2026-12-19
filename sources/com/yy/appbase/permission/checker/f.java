package com.yy.appbase.permission.checker;

import android.content.Context;
import android.database.Cursor;
import android.provider.ContactsContract;
import com.yy.framework.core.y;
import com.yy.framework.core.z;

/* JADX INFO: loaded from: classes5.dex */
public class f implements k {
    private static a a;

    private static class a implements k, com.yy.framework.core.t {
        private volatile boolean a;
        private volatile boolean b;

        /* JADX INFO: renamed from: com.yy.appbase.permission.checker.f$a$a, reason: collision with other inner class name */
        class RunnableC0752a implements Runnable {
            final /* synthetic */ a a;

            RunnableC0752a(a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                z.i().p(com.yy.framework.core.e.e, this.a);
            }
        }

        a() {
            this.a = true;
            com.yy.base.taskexecutor.u.W(new RunnableC0752a(this));
        }

        @Override // com.yy.appbase.permission.checker.k
        public boolean a() throws Throwable {
            if (this.b == true) goto L5;
            Cursor r1 = null;
            r1 = com.yy.base.g.b.getContentResolver().query(ContactsContract.Contacts.CONTENT_URI, new String[]{"display_name"}, null, null, null);     // Catch: Throwable -> L24
            if (r1 != null) goto L10;
            this.a = false;     // Catch: Throwable -> L24
        L14:
            this.b = true;     // Catch: Throwable -> L24
            this.b = true;
            if (r1 != null) goto L45;
        L23:
            return false;
        L45:
            r1.close();     // Catch: Exception -> L21
        L21:
            e = move-exception;
            com.yy.base.logger.m.e("ContactsReadTest", e);
            goto L23
        L10:
            if (r1.getCount() == 0) goto L12;
            boolean r4 = true;
        L13:
            this.a = r4;     // Catch: Throwable -> L24
            goto L14
        L12:
            r4 = false;
        L24:
            this.a = false;     // Catch: Throwable -> L32
            this.b = true;     // Catch: Throwable -> L32
            this.b = true;
            if (r1 != null) goto L43;
        L31:
            return false;
        L43:
            r1.close();     // Catch: Exception -> L29
        L29:
            e = move-exception;
            com.yy.base.logger.m.e("ContactsReadTest", e);
        L32:
            th = move-exception;
            this.b = true;
            if (r1 != null) goto L47;
        L39:
            throw th;
        L47:
            r1.close();     // Catch: Exception -> L37
        L37:
            e = move-exception;
            com.yy.base.logger.m.e("ContactsReadTest", e);
            goto L39
        L5:
            return this.a;
        }

        @Override // com.yy.framework.core.t
        public void notify(y r3) {
            if (r3 != null) goto L4;
            return;
        L4:
            if (r3.a != com.yy.framework.core.e.e) goto L15;
            Object r4 = r3.b;
            if ((r4 instanceof Boolean) == true) goto L9;
            return;
        L9:
            if (((Boolean) r4).booleanValue() == true) goto L14;
            this.b = false;
            return;
        L14:
            return;
        }
    }

    static {
        a = new a();
    }

    public f() {
    }

    public f(Context r1) {
    }

    @Override // com.yy.appbase.permission.checker.k
    public boolean a() throws Throwable {
        return a.a();
    }
}
