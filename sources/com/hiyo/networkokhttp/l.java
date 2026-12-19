package com.hiyo.networkokhttp;

import com.hiyo.grace.r0;
import com.hiyo.grace.r1;
import java.lang.reflect.Field;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class l extends WebSocketListener {

    @NotNull
    public static final a d = null;

    @NotNull
    private final r0.a a;

    @NotNull
    private final com.hiyo.netlibbase.l b;

    @Nullable
    private String c;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new a(null);
    }

    public l(@NotNull r0.a r2, @NotNull com.hiyo.netlibbase.l r3) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        Intrinsics.checkNotNullParameter(r3, "mHandler");
        this.a = r2;
        this.b = r3;
        this.c = "";
    }

    private final String a(WebSocket r4) {
        Field r0 = r4.getClass().getDeclaredField("call");     // Catch: Exception -> L6
        r0.setAccessible(true);     // Catch: Exception -> L6
        Object r5 = r0.get(r4);     // Catch: Exception -> L6
        if ((r5 instanceof Call) == false) goto L12;
        return k.a((Call) r5);
    L12:
        return null;
    L6:
        e = move-exception;
        this.a.e("OkHttpWebSocketListener", "getRemoteIp error", e);
        return null;
    }

    private final r1<?> b(WebSocket r2, Response r3) {
        String r4 = a(r2);
        if (r4 != null) goto L5;
    L8:
        boolean r0 = true;
    L9:
        if (r0 == true) goto L11;
        this.c = r4;
    L11:
        g r5 = new g(r3, this.c);
        return r1.g.c(r5.a(), r5);
    L5:
        if (r4.length() == 0) goto L8;
        r0 = false;
        goto L9
    }

    @Override // okhttp3.WebSocketListener
    public void onClosed(@NotNull WebSocket r2, int r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "webSocket");
        Intrinsics.checkNotNullParameter(r4, "reason");
        this.b.j(null, r3, r4);
    }

    @Override // okhttp3.WebSocketListener
    public void onClosing(@NotNull WebSocket r2, int r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "webSocket");
        Intrinsics.checkNotNullParameter(r4, "reason");
        this.b.l(null, r3, r4);
    }

    @Override // okhttp3.WebSocketListener
    public void onFailure(@NotNull WebSocket r3, @NotNull Throwable r4, @Nullable Response r5) {
        Intrinsics.checkNotNullParameter(r3, "webSocket");
        Intrinsics.checkNotNullParameter(r4, "t");
        if (r5 == null) goto L5;
        int r0 = r5.code();
    L6:
        this.b.m(b(r3, r5), r0, r4);
        return;
    L5:
        r0 = n.a.a(r4);
        goto L6
    }

    @Override // okhttp3.WebSocketListener
    public void onMessage(@NotNull WebSocket r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "webSocket");
        Intrinsics.checkNotNullParameter(r3, "text");
        this.b.o(r3);
    }

    @Override // okhttp3.WebSocketListener
    public void onMessage(@NotNull WebSocket r2, @NotNull ByteString r3) {
        Intrinsics.checkNotNullParameter(r2, "webSocket");
        Intrinsics.checkNotNullParameter(r3, "bytes");
        this.b.p(r3.toByteArray());
    }

    @Override // okhttp3.WebSocketListener
    public void onOpen(@NotNull WebSocket r2, @NotNull Response r3) {
        Intrinsics.checkNotNullParameter(r2, "webSocket");
        Intrinsics.checkNotNullParameter(r3, "response");
        this.b.q(b(r2, r3));
    }
}
