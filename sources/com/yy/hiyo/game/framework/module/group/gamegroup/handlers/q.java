package com.yy.hiyo.game.framework.module.group.gamegroup.handlers;

import com.yy.base.taskexecutor.u;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.framework.module.group.gamegroup.entity.CommonResp;
import com.yy.hiyo.game.framework.module.group.gamegroup.module.UrlEncodeModule;
import java.util.HashSet;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class q extends com.yy.hiyo.game.framework.module.group.gamegroup.handlers.c {

    @NotNull
    public static final a f = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ q b;
        final /* synthetic */ com.yy.hiyo.game.framework.module.group.gamegroup.e c;

        public b(String r1, q r2, com.yy.hiyo.game.framework.module.group.gamegroup.e r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            UriUrlEnableHolder r0 = (UriUrlEnableHolder) com.yy.base.utils.json.a.j(this.a, UriUrlEnableHolder.class);
            com.yy.hiyo.game.framework.module.group.g r1 = this.b.g();
            String r2 = null;
            if (r1 == null) goto L5;
            GameInfo r3 = r1.l();
        L6:
            if (r3 == null) goto L8;
            String r4 = r3.gid;
        L9:
            if (r3 == null) goto L11;
            r2 = r3.getModulerVer();
        L11:
            String r5 = r0.getUri();
            boolean r6 = true;
            if (r4 != null) goto L14;
        L17:
            boolean r7 = true;
        L19:
            if (r7 == true) goto L35;
            if (r5 != null) goto L22;
        L25:
            boolean r8 = true;
        L26:
            if (r8 == true) goto L35;
            if (r2 != null) goto L29;
        L32:
            if (r6 == true) goto L35;
            boolean r9 = UrlEncodeModule.a.c(r4, r2, r5);
            UriUrlEnableHolder r10 = new UriUrlEnableHolder();
            r10.setUri(r5);
            r10.setEnable(Boolean.valueOf(r9));
            com.yy.base.logger.m.l("GGTAG_GroupUrlEncodeProcessor", "isUseUrlEncodeUtf8 gid:" + r4 + ", uri:" + r5 + ", enable:" + r9, new Object[0]);
            this.b.o(this.c, Boolean.valueOf(r9));
            return;
        L29:
            if (r2.length() == 0) goto L32;
            r6 = false;
            goto L32
        L22:
            if (r5.length() == 0) goto L25;
            r8 = false;
        L35:
            com.yy.base.logger.m.l("GGTAG_GroupUrlEncodeProcessor", "isUseUrlEncodeUtf8 gid is null or uri is null", new Object[0]);
            this.b.l(this.c, -1, "gid is null or uri is null");
            return;
        L14:
            if (r4.length() == 0) goto L17;
            r7 = false;
            goto L19
        L8:
            r4 = null;
            goto L9
        L5:
            r3 = null;
            goto L6
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ q b;
        final /* synthetic */ com.yy.hiyo.game.framework.module.group.gamegroup.e c;

        public c(String r1, q r2, com.yy.hiyo.game.framework.module.group.gamegroup.e r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            UriUrlEnableHolder r0 = (UriUrlEnableHolder) com.yy.base.utils.json.a.j(this.a, UriUrlEnableHolder.class);
            com.yy.hiyo.game.framework.module.group.g r1 = this.b.g();
            if (r1 == null) goto L5;
            GameInfo r2 = r1.l();
        L6:
            if (r2 == null) goto L8;
            String r3 = r2.gid;
        L9:
            if (r2 == null) goto L11;
            String r4 = r2.getModulerVer();
        L12:
            String r5 = r0.getUri();
            Boolean r6 = r0.getEnable();
            if (r6 == null) goto L15;
            boolean r7 = r6.booleanValue();
        L16:
            boolean r8 = true;
            if (r3 != null) goto L19;
        L22:
            boolean r9 = true;
        L24:
            if (r9 == true) goto L40;
            if (r5 != null) goto L27;
        L30:
            boolean r10 = true;
        L31:
            if (r10 == true) goto L40;
            if (r4 != null) goto L34;
        L37:
            if (r8 == true) goto L40;
            UrlEncodeModule.a.b(r3, r4, r5, r7);
            com.yy.base.logger.m.l("GGTAG_GroupUrlEncodeProcessor", "requestUrlEncodeUtf8 gid" + r3 + ", uri" + r5 + ", enable" + r7, new Object[0]);
            this.b.o(this.c, new CommonResp(0, null, 3, null));
            return;
        L34:
            if (r4.length() == 0) goto L37;
            r8 = false;
            goto L37
        L27:
            if (r5.length() == 0) goto L30;
            r10 = false;
        L40:
            com.yy.base.logger.m.l("GGTAG_GroupUrlEncodeProcessor", "requestUrlEncodeUtf8 gid is null or uri is null", new Object[0]);
            this.b.l(this.c, -1, "gid is null or uri is null");
            return;
        L19:
            if (r3.length() == 0) goto L22;
            r9 = false;
            goto L24
        L15:
            r7 = false;
            goto L16
        L11:
            r4 = null;
            goto L12
        L8:
            r3 = null;
            goto L9
        L5:
            r2 = null;
            goto L6
        }
    }

    static {
        f = new a(null);
    }

    public q() {
    }

    private final void s(String r7, com.yy.hiyo.game.framework.module.group.gamegroup.e r8) {
        if (u.O() == false) goto L5;
        u.S(new b(r7, this, r8));
        return;
    L5:
        UriUrlEnableHolder r9 = (UriUrlEnableHolder) com.yy.base.utils.json.a.j(r7, UriUrlEnableHolder.class);
        com.yy.hiyo.game.framework.module.group.g r0 = g();
        String r1 = null;
        if (r0 == null) goto L8;
        GameInfo r2 = r0.l();
    L9:
        if (r2 == null) goto L11;
        String r3 = r2.gid;
    L12:
        if (r2 == null) goto L14;
        r1 = r2.getModulerVer();
    L14:
        String r10 = r9.getUri();
        boolean r4 = true;
        if (r3 != null) goto L17;
    L20:
        boolean r5 = true;
    L22:
        if (r5 == true) goto L38;
        if (r10 != null) goto L25;
    L28:
        boolean r6 = true;
    L29:
        if (r6 == true) goto L38;
        if (r1 != null) goto L32;
    L35:
        if (r4 == true) goto L38;
        boolean r11 = UrlEncodeModule.a.c(r3, r1, r10);
        UriUrlEnableHolder r12 = new UriUrlEnableHolder();
        r12.setUri(r10);
        r12.setEnable(Boolean.valueOf(r11));
        com.yy.base.logger.m.l("GGTAG_GroupUrlEncodeProcessor", "isUseUrlEncodeUtf8 gid:" + r3 + ", uri:" + r10 + ", enable:" + r11, new Object[0]);
        o(r8, Boolean.valueOf(r11));
        return;
    L32:
        if (r1.length() == 0) goto L35;
        r4 = false;
        goto L35
    L25:
        if (r10.length() == 0) goto L28;
        r6 = false;
    L38:
        com.yy.base.logger.m.l("GGTAG_GroupUrlEncodeProcessor", "isUseUrlEncodeUtf8 gid is null or uri is null", new Object[0]);
        l(r8, -1, "gid is null or uri is null");
        return;
    L17:
        if (r3.length() == 0) goto L20;
        r5 = false;
        goto L22
    L11:
        r3 = null;
        goto L12
    L8:
        r2 = null;
        goto L9
    }

    private final void t(String r9, com.yy.hiyo.game.framework.module.group.gamegroup.e r10) {
        if (u.O() == false) goto L5;
        u.S(new c(r9, this, r10));
        return;
    L5:
        UriUrlEnableHolder r11 = (UriUrlEnableHolder) com.yy.base.utils.json.a.j(r9, UriUrlEnableHolder.class);
        com.yy.hiyo.game.framework.module.group.g r0 = g();
        if (r0 == null) goto L8;
        GameInfo r1 = r0.l();
    L9:
        if (r1 == null) goto L11;
        String r2 = r1.gid;
    L12:
        if (r1 == null) goto L14;
        String r3 = r1.getModulerVer();
    L15:
        String r4 = r11.getUri();
        Boolean r12 = r11.getEnable();
        if (r12 == null) goto L18;
        boolean r13 = r12.booleanValue();
    L19:
        boolean r5 = true;
        if (r2 != null) goto L22;
    L25:
        boolean r6 = true;
    L27:
        if (r6 == true) goto L43;
        if (r4 != null) goto L30;
    L33:
        boolean r7 = true;
    L34:
        if (r7 == true) goto L43;
        if (r3 != null) goto L37;
    L40:
        if (r5 == true) goto L43;
        UrlEncodeModule.a.b(r2, r3, r4, r13);
        com.yy.base.logger.m.l("GGTAG_GroupUrlEncodeProcessor", "requestUrlEncodeUtf8 gid" + r2 + ", uri" + r4 + ", enable" + r13, new Object[0]);
        o(r10, new CommonResp(0, null, 3, null));
        return;
    L37:
        if (r3.length() == 0) goto L40;
        r5 = false;
        goto L40
    L30:
        if (r4.length() == 0) goto L33;
        r7 = false;
    L43:
        com.yy.base.logger.m.l("GGTAG_GroupUrlEncodeProcessor", "requestUrlEncodeUtf8 gid is null or uri is null", new Object[0]);
        l(r10, -1, "gid is null or uri is null");
        return;
    L22:
        if (r2.length() == 0) goto L25;
        r6 = false;
        goto L27
    L18:
        r13 = false;
        goto L19
    L14:
        r3 = null;
        goto L15
    L11:
        r2 = null;
        goto L12
    L8:
        r1 = null;
        goto L9
    }

    @Override // com.yy.hiyo.game.framework.module.group.gamegroup.handlers.c
    public void k(@NotNull HashSet<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "mHandlerUris");
        r2.add("requestUrlEncodeUtf8");
        r2.add("isUseUrlEncodeUtf8");
    }

    @Override // com.yy.hiyo.game.framework.module.group.gamegroup.handlers.c
    public void r(@Nullable String r2, @Nullable String r3, @NotNull com.yy.hiyo.game.framework.module.group.gamegroup.e r4) {
        Intrinsics.checkNotNullParameter(r4, "groupRequestHandler");
        if (Intrinsics.c(r2, "requestUrlEncodeUtf8") == false) goto L6;
        t(r3, r4);
        return;
    L6:
        if (Intrinsics.c(r2, "isUseUrlEncodeUtf8") == false) goto L10;
        s(r3, r4);
        return;
    }
}
