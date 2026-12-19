package com.yy.hiyo.game.framework.report;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.oos.UploadObjectRequest;
import com.yy.appbase.service.y;
import com.yy.base.logger.i;
import com.yy.base.logger.k;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import java.io.File;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    @NotNull
    public static final a a = null;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.game.framework.report.c$a$a, reason: collision with other inner class name */
        public static final class C1864a implements com.yy.appbase.service.oos.b {
            final /* synthetic */ Function1<String, Unit> a;

            /* JADX WARN: Multi-variable type inference failed */
            C1864a(Function1<? super String, Unit> r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.service.oos.b
            public void b(@Nullable UploadObjectRequest r1, int r2, @Nullable Exception r3) {
                this.a.invoke(null);
            }

            @Override // com.yy.appbase.service.oos.b
            public /* synthetic */ boolean c() {
                return com.yy.appbase.service.oos.a.a(this);
            }

            @Override // com.yy.appbase.service.oos.b
            public void d(@Nullable UploadObjectRequest r2) {
                Function1<String, Unit> r0 = this.a;
                if (r2 == null) goto L5;
                String r3 = r2.mUrl;
            L6:
                r0.invoke(r3);
                return;
            L5:
                r3 = null;
                goto L6
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static /* synthetic */ void a(Function1 r0, String r1, boolean r2) {
            d(r0, r1, r2);
        }

        public static /* synthetic */ void b(Function1 r0, String r1) {
            e(r0, r1);
        }

        private static final void d(final Function1 r0, final String r1, boolean r2) {
            Intrinsics.checkNotNullParameter(r0, "$callback");
            Intrinsics.checkNotNullParameter(r1, "$gameId");
            u.q(new b(r0, r1));
        }

        private static final void e(Function1 r4, String r5) {
            Intrinsics.checkNotNullParameter(r4, "$callback");
            Intrinsics.checkNotNullParameter(r5, "$gameId");
            File r0 = c.a.f();     // Catch: Exception -> L13
            if (r0 != null) goto L7;
            r4.invoke(null);     // Catch: Exception -> L13
            return;
        L7:
            String r6 = r5 + '_' + System.currentTimeMillis();     // Catch: Exception -> L13
            c0 r1 = ServiceManagerProxy.d();     // Catch: Exception -> L13
            if (r1 == null) goto L17;
            y r2 = (y) r1.U(y.class);     // Catch: Exception -> L13
            if (r2 == null) goto L18;
            r2.bf(r6, r0.getAbsolutePath(), new C1864a(r4));     // Catch: Exception -> L13
            return;
        L18:
            return;
        L17:
            return;
        L13:
            e = move-exception;
            m.c("GameLogUploader", "upload failed", e, new Object[0]);
        }

        private final File f() {
            File[] r0 = com.yy.hago.xlog.g.n();
            ArrayList r7 = new ArrayList();
            long r4 = System.currentTimeMillis();
            i.d(r0, r7, r4 - ((long) 600000), r4, 1048576.0f);
            androidx.core.util.d<Integer, String> r1 = k.i().a(r7, r.m(), com.yy.appbase.account.b.n());
            if (r1 == null) goto L5;
            Integer r2 = r1.a;
        L6:
            if (r2 == null) goto L17;
            Integer r3 = r1.a;
            if (r3 != null) goto L11;
            return null;
        L11:
            if (r3.intValue() == 0) goto L13;
            return null;
        L13:
            if (com.yy.base.utils.f.a(r1.b) == true) goto L20;
            String r5 = r1.b;
            Intrinsics.e(r5);
            return new File(r5);
        L20:
            return null;
        L17:
            return null;
        L5:
            r2 = null;
            goto L6
        }

        @JvmStatic
        public final void c(@NotNull final String r2, @NotNull final Function1<? super String, Unit> r3) {
            Intrinsics.checkNotNullParameter(r2, "gameId");
            Intrinsics.checkNotNullParameter(r3, "callback");
            com.yy.hago.xlog.g.h(new com.yy.hiyo.game.framework.report.a(r3, r2));
        }
    }

    static {
        a = new a(null);
    }
}
