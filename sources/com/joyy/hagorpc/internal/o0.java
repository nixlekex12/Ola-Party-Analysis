package com.joyy.hagorpc.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public class o0 implements Runnable {

    @NotNull
    private static final a d = null;

    @NotNull
    private final String a;

    @NotNull
    private final Runnable b;
    private long c;

    @Metadata
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new a(null);
    }

    public o0(@NotNull String r3, @NotNull Runnable r4) {
        Intrinsics.checkNotNullParameter(r3, "name");
        Intrinsics.checkNotNullParameter(r4, "task");
        this.a = r3;
        this.b = r4;
        this.c = com.hago.kmmbase.o.a.a();
        com.joyy.hagorpc.birdge.b.a.c("RPC_Runnable", "task: " + r3 + " create");
    }

    @Override // java.lang.Runnable
    public void run() {
        com.joyy.hagorpc.birdge.b r2 = com.joyy.hagorpc.birdge.b.a;     // Catch: Throwable -> L5
        StringBuilder r3 = new StringBuilder();     // Catch: Throwable -> L5
        r3.append("task: ");     // Catch: Throwable -> L5
        r3.append(this.a);     // Catch: Throwable -> L5
        r3.append(" begin run, has pass ");     // Catch: Throwable -> L5
        com.hago.kmmbase.o r4 = com.hago.kmmbase.o.a;     // Catch: Throwable -> L5
        r3.append(r4.a() - this.c);     // Catch: Throwable -> L5
        r3.append(" from create");     // Catch: Throwable -> L5
        r2.c("RPC_Runnable", r3.toString());     // Catch: Throwable -> L5
        this.b.run();     // Catch: Throwable -> L5
        long r0 = r4.a();
    L8:
        this.c = r0;
        return;
    L5:
        th = move-exception;
        com.joyy.hagorpc.birdge.b.a.b("RPC_Runnable", "task: " + this.a + " run error: " + kotlin.e.b(th));     // Catch: Throwable -> L10
        r0 = com.hago.kmmbase.o.a.a();
    L10:
        th = move-exception;
        this.c = com.hago.kmmbase.o.a.a();
        throw th;
    }
}
