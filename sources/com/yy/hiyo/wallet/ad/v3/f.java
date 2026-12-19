package com.yy.hiyo.wallet.ad.v3;

import com.yy.base.taskexecutor.u;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class f {

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ com.yy.socialplatformbase.callback.c a;
        final /* synthetic */ int b;
        final /* synthetic */ String c;

        public a(com.yy.socialplatformbase.callback.c r1, int r2, String r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.onError(this.b, this.c);
        }
    }

    public static final /* synthetic */ void a(com.yy.socialplatformbase.callback.c r0, int r1, String r2) {
        b(r0, r1, r2);
    }

    private static final void b(com.yy.socialplatformbase.callback.c r1, int r2, String r3) {
        u.W(new a(r1, r2, r3));
    }
}
