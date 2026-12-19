package com.yy.hiyo.game.framework.video.videohandlers;

import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class f implements IGameCallAppHandler {

    @NotNull
    public static final a b = null;

    @NotNull
    private final com.yy.hiyo.game.framework.video.i a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b {

        @NotNull
        private String a;
        private int b;
        private int c;
        private boolean d;
        private int e;
        private int f;
        private boolean g;

        @NotNull
        private String h;
        private long i;
        private int j;

        public b() {
            this.a = "";
            this.b = 300;
            this.c = 300;
            this.h = "";
            this.j = 1;
        }

        public final int a() {
            return this.j;
        }

        public final int b() {
            return this.c;
        }

        public final long c() {
            return this.i;
        }

        public final boolean d() {
            return this.d;
        }

        public final boolean e() {
            return this.g;
        }

        @NotNull
        public final String f() {
            return this.h;
        }

        @NotNull
        public final String g() {
            return this.a;
        }

        public final int h() {
            return this.b;
        }

        public final int i() {
            return this.e;
        }

        public final int j() {
            return this.f;
        }

        public final void k(int r1) {
            this.j = r1;
        }

        public final void l(int r1) {
            this.c = r1;
        }

        public final void m(long r1) {
            this.i = r1;
        }

        public final void n(boolean r1) {
            this.d = r1;
        }

        public final void o(boolean r1) {
            this.g = r1;
        }

        public final void p(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.h = r2;
        }

        public final void q(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.a = r2;
        }

        public final void r(int r1) {
            this.b = r1;
        }

        public final void s(int r1) {
            this.e = r1;
        }

        public final void t(int r1) {
            this.f = r1;
        }
    }

    static {
        b = new a(null);
    }

    public f(@NotNull com.yy.hiyo.game.framework.video.i r2) {
        Intrinsics.checkNotNullParameter(r2, "mCallBack");
        this.a = r2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(E r5, @NotNull IComGameCallAppCallBack r6) {
        Intrinsics.checkNotNullParameter(r6, "callback");
        if ((r5 instanceof String) == true) goto L10;
        return;
    L10:
        JSONObject r7 = com.yy.base.utils.json.a.f((String) r5);     // Catch: Exception -> L7
        b r1 = new b();     // Catch: Exception -> L7
        r1.r(r7.optInt("width", 300));     // Catch: Exception -> L7
        r1.l(r7.optInt("height", 300));     // Catch: Exception -> L7
        r1.s(r7.optInt("x", 0));     // Catch: Exception -> L7
        r1.t(r7.optInt("y", 0));     // Catch: Exception -> L7
        String r2 = r7.optString("src", "");     // Catch: Exception -> L7
        Intrinsics.checkNotNullExpressionValue(r2, "jsonObject.optString(\"src\", \"\")");     // Catch: Exception -> L7
        r1.q(r2);     // Catch: Exception -> L7
        String r3 = r7.optString("objectFit", "cover");     // Catch: Exception -> L7
        Intrinsics.checkNotNullExpressionValue(r3, "jsonObject.optString(\"objectFit\", \"cover\")");     // Catch: Exception -> L7
        r1.p(r3);     // Catch: Exception -> L7
        r1.k(r7.optInt("dataSource", 1));     // Catch: Exception -> L7
        r1.n(r7.optBoolean("loop", false));     // Catch: Exception -> L7
        r1.o(r7.optBoolean("muted", false));     // Catch: Exception -> L7
        r1.m(r6.getId());     // Catch: Exception -> L7
        this.a.zB(r1, r6);     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        com.yy.base.logger.m.d("GameVideoCreateHandler", "parseConfig error, " + e.getMessage(), new Object[0]);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEvent() {
        return null;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEventCallback() {
        return null;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public int getPriority() {
        return IGameCallAppHandler.DefaultImpls.getPriority(this);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getType() {
        return "hg.createVideo";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "hg.createVideo.onStart";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return IGameCallAppHandler.DefaultImpls.isBypass(this);
    }
}
