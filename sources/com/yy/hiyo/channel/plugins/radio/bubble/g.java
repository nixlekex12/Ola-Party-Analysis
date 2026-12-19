package com.yy.hiyo.channel.plugins.radio.bubble;

import com.yy.base.taskexecutor.u;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.touchbubble.BubbleInfo;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class g {

    @NotNull
    private final com.yy.appbase.degrade.b<com.yy.hiyo.channel.plugins.radio.bubble.data.a> a;
    private BubbleInfo b;

    @NotNull
    private final a c;

    public static final class a implements Runnable {
        final /* synthetic */ g a;

        a(g r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.appbase.degrade.b<com.yy.hiyo.channel.plugins.radio.bubble.data.a> r0 = this.a.e();
            g r1 = this.a;
            BubbleInfo r2 = g.b(r1);
            if (r2 != null) goto L5;
            Intrinsics.x("info");
            r2 = null;
        L5:
            r0.b(g.a(r1, r2));
            u.X(this, 100);
        }
    }

    public g(@NotNull com.yy.appbase.degrade.b<com.yy.hiyo.channel.plugins.radio.bubble.data.a> r2) {
        Intrinsics.checkNotNullParameter(r2, "limiter");
        this.a = r2;
        this.c = new a(this);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.radio.bubble.data.a a(g r0, BubbleInfo r1) {
        return r0.d(r1);
    }

    public static final /* synthetic */ BubbleInfo b(g r0) {
        return r0.b;
    }

    private final com.yy.hiyo.channel.plugins.radio.bubble.data.a d(BubbleInfo r7) {
        BubbleInfo r8 = r7.newBuilder().build();
        Intrinsics.checkNotNullExpressionValue(r8, "info");
        if (Math.random() <= 0.5d) goto L5;
        boolean r1 = true;
    L7:
        return new com.yy.hiyo.channel.plugins.radio.bubble.data.a(r8, r1);
    L5:
        r1 = false;
        goto L7
    }

    public final void c() {
        u.Z(this.c);
    }

    @NotNull
    public final com.yy.appbase.degrade.b<com.yy.hiyo.channel.plugins.radio.bubble.data.a> e() {
        return this.a;
    }

    public final void f(@NotNull BubbleInfo r3) {
        Intrinsics.checkNotNullParameter(r3, "info");
        this.b = r3;
        u.X(this.c, 100);
    }
}
