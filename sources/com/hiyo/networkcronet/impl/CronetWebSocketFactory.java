package com.hiyo.networkcronet.impl;

import android.content.Context;
import com.hiyo.grace.Request;
import com.hiyo.grace.v0;
import com.hiyo.grace.y1;
import com.hiyo.grace.z1;
import com.hiyo.netlibbase.l;
import com.hiyo.networkcronet.g;
import com.hiyo.networkcronet.h;
import com.hiyo.networkcronet.k;
import com.yy.hago.cronet.n;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class CronetWebSocketFactory {

    @NotNull
    private final k a;

    @Metadata
    public static final class a implements l.a {
        final /* synthetic */ CronetWebSocketFactory a;

        a(CronetWebSocketFactory r1) {
            this.a = r1;
        }

        @Override // com.hiyo.netlibbase.l.a
        public void a(@NotNull String r1, @NotNull String r2, @Nullable String r3) {
            Intrinsics.checkNotNullParameter(r1, "redirectHeader");
            Intrinsics.checkNotNullParameter(r2, "host");
            CronetWebSocketFactory.a(this.a).d().c(r2, "receive redirect ip");
        }

        @Override // com.hiyo.netlibbase.l.a
        public int b() {
            v0 r0 = v0.a;
            Object r1 = CronetWebSocketFactory.a(this.a).b().appContext();
            if ((r1 instanceof Context) == false) goto L5;
            Context r2 = (Context) r1;
        L7:
            return r0.b(r2);
        L5:
            r2 = null;
            goto L7
        }

        @Override // com.hiyo.netlibbase.l.a
        @NotNull
        public String tag() {
            return "CronetWebSocket";
        }
    }

    public CronetWebSocketFactory(@NotNull k r2) {
        Intrinsics.checkNotNullParameter(r2, "mNetwork");
        this.a = r2;
    }

    public static final /* synthetic */ k a(CronetWebSocketFactory r0) {
        return r0.a;
    }

    @NotNull
    public y1 b(@NotNull Request<?> r5, @Nullable z1 r6, @Nullable Object r7) {
        Intrinsics.checkNotNullParameter(r5, "request");
        final l r0 = new l(this.a.b(), r5, r6, new a(this));
        n r8 = com.hiyo.networkcronet.e.a.b(this.a.b(), r5, r7, new CronetWebSocketFactory$newWebSocket$actualReq$1(r0));
        g r9 = new g(this.a.b(), r0);
        f0 r10 = this.a.c().E(r8, r9);
        k r2 = this.a;
        Intrinsics.checkNotNullExpressionValue(r10, "webSocket");
        h r1 = new h(r2, r10, r5, r9);
        r0.u(r1);
        r0.f(this.a.g() * ((long) 5));
        return r1;
    }
}
