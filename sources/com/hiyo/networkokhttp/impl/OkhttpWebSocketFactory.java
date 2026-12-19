package com.hiyo.networkokhttp.impl;

import android.content.Context;
import com.hiyo.grace.Request;
import com.hiyo.grace.v0;
import com.hiyo.grace.y1;
import com.hiyo.grace.z1;
import com.hiyo.netlibbase.l;
import com.hiyo.networkokhttp.c;
import com.hiyo.networkokhttp.f;
import com.hiyo.networkokhttp.m;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class OkhttpWebSocketFactory {

    @NotNull
    private final c a;

    @Metadata
    public static final class a implements l.a {
        final /* synthetic */ OkhttpWebSocketFactory a;

        a(OkhttpWebSocketFactory r1) {
            this.a = r1;
        }

        @Override // com.hiyo.netlibbase.l.a
        public void a(@NotNull String r2, @NotNull String r3, @Nullable String r4) {
            Intrinsics.checkNotNullParameter(r2, "redirectHeader");
            Intrinsics.checkNotNullParameter(r3, "host");
            OkhttpWebSocketFactory.a(this.a).c().e(tag(), "close all connection because websocket", null);
            OkhttpWebSocketFactory.a(this.a).d().connectionPool().evictAll();
        }

        @Override // com.hiyo.netlibbase.l.a
        public int b() {
            v0 r0 = v0.a;
            Object r1 = OkhttpWebSocketFactory.a(this.a).c().appContext();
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
            return "OkHttpWebSocket";
        }
    }

    public OkhttpWebSocketFactory(@NotNull c r2) {
        Intrinsics.checkNotNullParameter(r2, "mNetwork");
        this.a = r2;
    }

    public static final /* synthetic */ c a(OkhttpWebSocketFactory r0) {
        return r0.a;
    }

    @NotNull
    public y1 b(@NotNull Request<?> r4, @Nullable z1 r5, @Nullable Object r6) {
        Intrinsics.checkNotNullParameter(r4, "request");
        final l r0 = new l(this.a.c(), r4, r5, new a(this));
        okhttp3.Request r7 = f.a.a(r4, this.a.c(), r6, new OkhttpWebSocketFactory$newWebSocket$actualReq$1(r0));
        com.hiyo.networkokhttp.l r8 = new com.hiyo.networkokhttp.l(this.a.c(), r0);
        m r9 = new m(this.a.d().newWebSocket(r7, r8), r4);
        r0.u(r9);
        r0.f(this.a.h() * ((long) 5));
        return r9;
    }
}
