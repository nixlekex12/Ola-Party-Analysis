package com.yy.hiyo.login;

import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.base.utils.p1;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiyo.login.account.AccountInfo;
import com.yy.hiyo.login.bean.JLoginTypeInfo;
import java.io.File;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a extends com.yy.hiyo.login.b {

    /* JADX INFO: renamed from: com.yy.hiyo.login.a$a, reason: collision with other inner class name */
    class C2021a implements com.yy.socialplatformbase.callback.s {
        final /* synthetic */ g a;
        final /* synthetic */ AccountInfo b;
        final /* synthetic */ boolean c;
        final /* synthetic */ int d;
        final /* synthetic */ a e;

        /* JADX INFO: renamed from: com.yy.hiyo.login.a$a$a, reason: collision with other inner class name */
        class RunnableC2022a implements Runnable {
            final /* synthetic */ Object[] a;
            final /* synthetic */ com.yy.socialplatformbase.d b;
            final /* synthetic */ C2021a c;

            RunnableC2022a(C2021a r1, Object[] r2, com.yy.socialplatformbase.d r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                C2021a r0 = this.c;
                a r1 = r0.e;
                g r2 = r0.a;
                Object r3 = this.a[0];
                if (r3 == null) goto L5;
                String r4 = (String) r3;
            L6:
                r1.KO(r2, r4, r0.b, this.b);
                return;
            L5:
                r4 = null;
                goto L6
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.login.a$a$b */
        class b implements Runnable {
            final /* synthetic */ com.yy.socialplatformbase.d a;
            final /* synthetic */ Object[] b;
            final /* synthetic */ Runnable c;
            final /* synthetic */ C2021a d;

            /* JADX INFO: renamed from: com.yy.hiyo.login.a$a$b$a, reason: collision with other inner class name */
            class C2023a implements com.yy.base.imageloader.g.e {
                final /* synthetic */ String a;
                final /* synthetic */ File b;
                final /* synthetic */ b c;

                C2023a(b r1, String r2, File r3) {
                    this.c = r1;
                    this.a = r2;
                    this.b = r3;
                }

                @Override // com.yy.base.imageloader.g.e
                public void onFailed(Exception r4) {
                    this.c.b[0] = null;
                    a.MO(this.a, false, r4);
                    this.c.c.run();
                }

                @Override // com.yy.base.imageloader.g.e
                public void onSuccess() {
                    this.c.b[0] = this.b.getAbsolutePath();
                    a.MO(this.a, true, null);
                    this.c.c.run();
                }
            }

            b(C2021a r1, com.yy.socialplatformbase.d r2, Object[] r3, Runnable r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                String r0 = this.a.a();
                if (p1.G(r0) == false) goto L9;
                File r4 = new File(com.yy.base.utils.filestorage.b.l().d(true, this.d.e.HO()), "icon_" + this.d.b.uuid + System.currentTimeMillis() + ".jpg");
                com.yy.base.imageloader.g.o0(r0, r4, new C2023a(this, r0, r4));     // Catch: Exception -> L7
                return;
            L7:
                e = move-exception;
                com.yy.base.logger.m.e("AbstractLoginer" + this.d.d, e);
                this.b[0] = null;
                a.MO(r0, false, e);
            L10:
                com.yy.base.taskexecutor.u.W(this.c);
                return;
            L9:
                this.b[0] = null;
                goto L10
            }
        }

        C2021a(a r1, g r2, AccountInfo r3, boolean r4, int r5) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // com.yy.socialplatformbase.callback.s
        public void a(int r5, Exception r6) {
            a r7 = this.e;
            g r0 = this.a;
            String r1 = r7.IO();
            StringBuilder r2 = new StringBuilder();
            r2.append("get userinfo platformId:");
            r2.append(this.d);
            r2.append(" error:");
            if (r6 == null) goto L5;
            String r8 = r6.getMessage();
        L6:
            r2.append(r8);
            r7.LO(r0, r1, r2.toString());
            return;
        L5:
            r8 = "";
            goto L6
        }

        @Override // com.yy.socialplatformbase.callback.s
        public void b(@NotNull com.yy.socialplatformbase.d r4) {
            Object[] r0 = new Object[1];
            RunnableC2022a r1 = new RunnableC2022a(this, r0, r4);
            if (this.c == true) goto L6;
            com.yy.base.taskexecutor.u.W(r1);
            return;
        L6:
            com.yy.base.taskexecutor.u.q(new b(this, r4, r0, r1));
        }
    }

    class b implements Runnable {
        final /* synthetic */ g a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ a d;

        b(a r1, g r2, String r3, String r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            g r0 = this.a;
            if (r0 == null) goto L6;
            r0.onError(this.b, this.c);
            return;
        }
    }

    public a(com.yy.framework.core.m r1, e r2, JLoginTypeInfo r3, int r4) {
        super(r1, r2, r3, r4);
    }

    public static void MO(String r3, boolean r4, Exception r5) {
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.f("ifield", r4 ? 1 : 0);
        r0.h("sfield", r3);
        if (r4 == true) goto L9;
        if (r5 == null) goto L9;
        String r6 = r5.toString();
        if (r6.length() <= 200) goto L8;
        r6 = r6.substring(0, CrashConfig.DEFAULT_MAX_NO_OF_LINES);
    L8:
        r0.h("sfieldtwo", r6);
    L9:
        r0.h("perftype", "saveiconfromurl");
        com.yy.yylite.commonbase.hiido.i.M(r0);
    }

    protected abstract String HO();

    protected abstract String IO();

    public void JO(boolean r9, int r10, AccountInfo r11, g r12) {
        com.yy.socialplatformbase.a r0 = com.yy.socialplatformbase.c.c().d(r10);
        if (r0 == null) goto L5;
        r0.j(new C2021a(this, r12, r11, r9, r10));
        return;
    L5:
        LO(r12, IO(), "PlatformAdapter error!");
    }

    protected abstract void KO(g r1, String r2, AccountInfo r3, com.yy.socialplatformbase.d r4);

    protected void LO(g r2, String r3, String r4) {
        com.yy.base.taskexecutor.u.W(new b(this, r2, r3, r4));
    }
}
