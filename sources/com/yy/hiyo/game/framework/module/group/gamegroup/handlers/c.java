package com.yy.hiyo.game.framework.module.group.gamegroup.handlers;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.framework.module.group.gamegroup.module.UrlEncodeModule;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.HashSet;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public abstract class c implements com.yy.hiyo.game.framework.module.group.gamegroup.interfaces.b {

    @NotNull
    public static final a e = null;

    @Nullable
    private String a;

    @Nullable
    private com.yy.hiyo.channel.base.service.j b;

    @NotNull
    private final HashSet<String> c;

    @Nullable
    private com.yy.hiyo.game.framework.module.group.gamegroup.interfaces.a d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ c a;
        final /* synthetic */ com.yy.hiyo.game.framework.module.group.gamegroup.e b;

        public b(c r1, com.yy.hiyo.game.framework.module.group.gamegroup.e r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.r(this.b.d(), this.b.c(), this.b);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.game.framework.module.group.gamegroup.handlers.c$c, reason: collision with other inner class name */
    @SourceDebugExtension
    public static final class RunnableC1845c implements Runnable {
        final /* synthetic */ com.yy.hiyo.game.framework.module.group.gamegroup.e a;
        final /* synthetic */ c b;

        public RunnableC1845c(com.yy.hiyo.game.framework.module.group.gamegroup.e r1, c r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            String r0 = URLDecoder.decode(this.a.c(), "UTF8");
            if (u.O() == false) goto L5;
            this.b.r(this.a.d(), r0, this.a);
            return;
        L5:
            u.W(new d(this.b, this.a, r0));
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ c a;
        final /* synthetic */ com.yy.hiyo.game.framework.module.group.gamegroup.e b;
        final /* synthetic */ String c;

        public d(c r1, com.yy.hiyo.game.framework.module.group.gamegroup.e r2, String r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.r(this.b.d(), this.c, this.b);
        }
    }

    static {
        e = new a(null);
    }

    public c() {
        this.c = new HashSet();
    }

    public static /* synthetic */ void b(Object r0, c r1, com.yy.hiyo.game.framework.module.group.gamegroup.e r2) {
        p(r0, r1, r2);
    }

    public static /* synthetic */ void c(c r0, String r1, Object r2) {
        n(r0, r1, r2);
    }

    private final String d(String r5, String r6, boolean r7) {
        com.yy.hiyo.game.framework.module.group.g r0 = g();
        String r1 = null;
        if (r0 == null) goto L5;
        GameInfo r2 = r0.l();
    L6:
        if (r2 == null) goto L8;
        String r3 = r2.gid;
    L9:
        if (r2 == null) goto L11;
        r1 = r2.getModulerVer();
    L11:
        if (r7 == true) goto L34;
        boolean r8 = false;
        if (r3 != null) goto L15;
    L18:
        boolean r4 = true;
    L19:
        if (r4 == true) goto L36;
        if (r1 != null) goto L22;
    L25:
        boolean r9 = true;
    L26:
        if (r9 == true) goto L37;
        if (r5 != null) goto L29;
    L30:
        r8 = true;
    L31:
        if (r8 == false) goto L33;
        return r6;
    L33:
        if (UrlEncodeModule.a.c(r3, r1, r5) == true) goto L34;
        return r6;
    L29:
        if (r5.length() != 0) goto L31;
    L37:
        return r6;
    L22:
        if (r1.length() == 0) goto L25;
        r9 = false;
        goto L26
    L36:
        return r6;
    L15:
        if (r3.length() == 0) goto L18;
        r4 = false;
    L34:
        String r10 = URLEncoder.encode(r6, "UTF8");
        Intrinsics.checkNotNullExpressionValue(r10, "{\n            URLEncoder…String, \"UTF8\")\n        }");
        return r10;
    L8:
        r3 = null;
        goto L9
    L5:
        r2 = null;
        goto L6
    }

    static /* synthetic */ String e(c r0, String r1, String r2, boolean r3, int r4, Object r5) {
        if (r5 != null) goto L9;
        if ((r4 & 4) == 0) goto L7;
        r3 = false;
    L7:
        return r0.d(r1, r2, r3);
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkAndEncode");
    }

    private static final void n(c r8, String r9, Object r10) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        Intrinsics.checkNotNullParameter(r9, "$uri");
        com.yy.hiyo.game.framework.module.group.gamegroup.e r0 = new com.yy.hiyo.game.framework.module.group.gamegroup.e(r8.h(), r9);
        if ((r10 instanceof String) == false) goto L5;
        String r1 = (String) r10;
    L6:
        Intrinsics.checkNotNullExpressionValue(r1, "notifyRawString");
        String r11 = e(r8, r9, r1, false, 4, null);
        r0.i(r11);
        r0.k(!Intrinsics.c(r11, r1));
        com.yy.base.logger.m.l("GGTAG_BaseGroupHandler", "notifyNotify req:" + r10 + " useUrlUtf8Encode: " + r0.e(), new Object[0]);
        com.yy.hiyo.game.framework.module.group.gamegroup.interfaces.a r12 = r8.d;
        if (r12 == null) goto L10;
        r12.a(r0);
        return;
    L10:
        return;
    L5:
        r1 = com.yy.base.utils.json.a.o(r10);
        goto L6
    }

    private static final void p(Object r2, c r3, com.yy.hiyo.game.framework.module.group.gamegroup.e r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$groupRequestHandler");
        if ((r2 instanceof String) == false) goto L5;
        String r5 = (String) r2;
    L6:
        String r0 = r4.d();
        Intrinsics.checkNotNullExpressionValue(r5, "respRawString");
        String r1 = r3.d(r0, r5, r4.e());
        r4.j(r1);
        r4.k(!Intrinsics.c(r5, r1));
        com.yy.base.logger.m.l("GGTAG_BaseGroupHandler", "notifyResponse req:" + r4 + " useUrlUtf8Encode: " + r4.e(), new Object[0]);
        com.yy.hiyo.game.framework.module.group.gamegroup.interfaces.a r6 = r3.d;
        if (r6 == null) goto L10;
        r6.c(r4);
        return;
    L10:
        return;
    L5:
        r5 = com.yy.base.utils.json.a.o(r2);
        goto L6
    }

    @Override // com.yy.hiyo.game.framework.module.group.gamegroup.interfaces.b
    public boolean a(@NotNull com.yy.hiyo.game.framework.module.group.gamegroup.e r3) {
        Intrinsics.checkNotNullParameter(r3, "reqEntity");
        if (r.Y(this.c, r3.d()) == true) goto L5;
        return false;
    L5:
        if (r3.e() == false) goto L14;
        if (u.O() == false) goto L9;
        u.S(new RunnableC1845c(r3, this));
        return true;
    L9:
        String r0 = URLDecoder.decode(r3.c(), "UTF8");
        if (u.O() == false) goto L12;
        r(r3.d(), r0, r3);
        return true;
    L12:
        u.W(new d(this, r3, r0));
        return true;
    L14:
        if (u.O() == false) goto L16;
        r(r3.d(), r3.c(), r3);
        return true;
    L16:
        u.W(new b(this, r3));
        return true;
    }

    @Override // com.yy.hiyo.game.framework.module.group.gamegroup.interfaces.b
    public void deInit() {
        this.d = null;
        this.c.clear();
        this.b = null;
    }

    @Nullable
    public final com.yy.hiyo.channel.base.service.j f() {
        return this.b;
    }

    @Nullable
    public final com.yy.hiyo.game.framework.module.group.g g() {
        com.yy.hiyo.game.framework.module.group.gamegroup.interfaces.a r0 = this.d;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.b();
    }

    @NotNull
    public final String h() {
        String r0 = this.a;
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }

    @Nullable
    protected final String i() {
        return this.a;
    }

    public void j(@NotNull String r2, @Nullable com.yy.hiyo.channel.base.service.j r3, @NotNull com.yy.hiyo.game.framework.module.group.gamegroup.interfaces.a r4) {
        Intrinsics.checkNotNullParameter(r2, "groupId");
        Intrinsics.checkNotNullParameter(r4, "notifier");
        this.a = r2;
        this.b = r3;
        this.d = r4;
        k(this.c);
        q();
    }

    public abstract void k(@NotNull HashSet<String> r1);

    public final void l(@NotNull com.yy.hiyo.game.framework.module.group.gamegroup.e r4, int r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r4, "groupRequestHandler");
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.MSG);
        com.yy.base.logger.m.d("GGTAG_BaseGroupHandler", "notifyErrorResp req:" + r4 + ", code:" + r5 + ", msg:" + r6, new Object[0]);
        r4.g(r5);
        r4.h(r6);
        com.yy.hiyo.game.framework.module.group.gamegroup.interfaces.a r7 = this.d;
        if (r7 == null) goto L6;
        r7.c(r4);
        return;
    }

    public final <T> void m(@NotNull final String r2, final T r3) {
        Intrinsics.checkNotNullParameter(r2, "uri");
        Runnable r0 = new com.yy.hiyo.game.framework.module.group.gamegroup.handlers.b(this, r2, r3);
        if (u.O() == false) goto L5;
        u.q(r0);
        return;
    L5:
        r0.run();
    }

    public final <T> void o(@NotNull final com.yy.hiyo.game.framework.module.group.gamegroup.e r2, final T r3) {
        Intrinsics.checkNotNullParameter(r2, "groupRequestHandler");
        Runnable r0 = new com.yy.hiyo.game.framework.module.group.gamegroup.handlers.a(r3, this, r2);
        if (u.O() == false) goto L5;
        u.q(r0);
        return;
    L5:
        r0.run();
    }

    public void q() {
    }

    public abstract void r(@Nullable String r1, @Nullable String r2, @NotNull com.yy.hiyo.game.framework.module.group.gamegroup.e r3);
}
