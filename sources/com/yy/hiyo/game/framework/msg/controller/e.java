package com.yy.hiyo.game.framework.msg.controller;

import com.yy.base.utils.p1;
import com.yy.hiyo.game.base.GameCallAPPMsgType;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import com.yy.hiyo.game.service.m;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class e extends b {

    @NotNull
    private final a c;

    @SourceDebugExtension
    public static final class a implements m {
        final /* synthetic */ e a;
        final /* synthetic */ IGameCallAppHandler[] b;
        final /* synthetic */ com.yy.hiyo.game.service.c c;

        a(e r1, IGameCallAppHandler[] r2, com.yy.hiyo.game.service.c r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hiyo.game.service.m
        @NotNull
        public String[] a() {
            return this.a.yO();
        }

        @Override // com.yy.hiyo.game.service.m
        public void b(@NotNull String r6, @NotNull Map<String, ? extends Object> r7, int r8) {
            Intrinsics.checkNotNullParameter(r6, "type");
            Intrinsics.checkNotNullParameter(r7, "msgObj");
            int r1 = 0;
            if (p1.E(r6) == false) goto L6;
            com.yy.base.logger.m.d("BaseGameCallAppController", "type message empty !!!", new Object[0]);
            return;
        L6:
            g r0 = new g(r8, this.c);
            IGameCallAppHandler[] r9 = this.b;
            int r2 = r9.length;
        L7:
            if (r1 >= r2) goto L24;
            IGameCallAppHandler r3 = r9[r1];
            if (r3.getType().equals(r6) == true) goto L10;
            r1 = r1 + 1;
            goto L7
        L10:
            String r10 = r3.getTypeCallback();
            if (r10 == null) goto L13;
            r0.c(r10);
        L13:
            GameCallAPPMsgType.Companion r11 = GameCallAPPMsgType.Companion;
            if (r7.containsKey(r11.getVERSION()) == true) goto L16;
            r3.callApp(r7, r0);
            return;
        L16:
            if (Intrinsics.c(r7.get(r11.getVERSION()), Long.valueOf(r11.getVERSION_NUM())) == true) goto L18;
            return;
        L18:
            if ((r7.get("objectId") instanceof Long) == false) goto L20;
            Object r12 = r7.get("objectId");
            Intrinsics.f(r12, "null cannot be cast to non-null type kotlin.Long");
            r0.b(((Long) r12).longValue());
        L20:
            Object r13 = r7.get("jsondata");
            Intrinsics.f(r13, "null cannot be cast to non-null type kotlin.String");
            r3.callApp((String) r13, r0);
            return;
        }

        @Override // com.yy.hiyo.game.service.m
        public int c(@Nullable String r10) {
            IGameCallAppHandler[] r0 = this.b;
            int r1 = r0.length;
            int r3 = 0;
        L3:
            if (r3 >= r1) goto L12;
            IGameCallAppHandler r4 = r0[r3];
            IGameCallAppHandler[] r5 = this.b;
            int r6 = r5.length;
            int r7 = 0;
        L5:
            if (r7 >= r6) goto L11;
            IGameCallAppHandler r8 = r5[r7];
            if (Intrinsics.c(r8.getType(), r10) == true) goto L9;
            r7 = r7 + 1;
            goto L5
        L9:
            return r8.getPriority();
        L11:
            r3 = r3 + 1;
            goto L3
        L12:
            return -1;
        }

        @Override // com.yy.hiyo.game.service.m
        public /* bridge */ /* synthetic */ void d(String r7, String r8, int r9, Long r10) {
            e(r7, r8, r9, r10.longValue());
        }

        public void e(@NotNull String r4, @NotNull String r5, int r6, long r7) {
            Intrinsics.checkNotNullParameter(r4, "type");
            Intrinsics.checkNotNullParameter(r5, "reqJson");
            int r1 = 0;
            if (p1.E(r4) == false) goto L6;
            com.yy.base.logger.m.d("BaseGameCallAppController", "type message empty !!!", new Object[0]);
            return;
        L6:
            g r0 = new g(r6, this.c);
            r0.b(r7);
            IGameCallAppHandler[] r8 = this.b;
            int r9 = r8.length;
        L7:
            if (r1 >= r9) goto L16;
            IGameCallAppHandler r10 = r8[r1];
            if (r10.getType().equals(r4) == true) goto L10;
            r1 = r1 + 1;
            goto L7
        L10:
            String r11 = r10.getTypeCallback();
            if (r11 == null) goto L13;
            r0.c(r11);
        L13:
            r10.callApp(r5, r0);
            return;
        }
    }

    public e(@Nullable com.yy.framework.core.m r2, @NotNull com.yy.hiyo.game.service.c r3, @NotNull IGameCallAppHandler[] r4) {
        Intrinsics.checkNotNullParameter(r3, "iCocosProxyService");
        Intrinsics.checkNotNullParameter(r4, "supportHandlers");
        super(r2, r3, r4);
        this.c = new a(this, r4, r3);
    }

    @Override // com.yy.hiyo.game.framework.msg.controller.b
    public void tO() {
        super.tO();
        com.yy.hiyo.game.service.c r0 = this.a;
        if (r0 == null) goto L6;
        r0.Vv(this.c);
        return;
    }

    @Override // com.yy.hiyo.game.framework.msg.controller.b
    protected void wO() {
        com.yy.hiyo.game.service.c r0 = this.a;
        if (r0 == null) goto L6;
        r0.ft(this.c);
        return;
    }

    @NotNull
    public final String[] yO() {
        ArrayList r0 = new ArrayList();
        IGameCallAppHandler[] r1 = vO();
        Intrinsics.checkNotNullExpressionValue(r1, "supportHandlers");
        int r2 = r1.length;
        int r4 = 0;
    L3:
        if (r4 >= r2) goto L12;
        IGameCallAppHandler r5 = r1[r4];
        if (r5.getType().length() <= 0) goto L7;
        boolean r6 = true;
    L8:
        if (r6 == false) goto L10;
        r0.add(r5.getType());
    L10:
        r4 = r4 + 1;
        goto L3
    L7:
        r6 = false;
        goto L8
    L12:
        return (String[]) r0.toArray(new String[0]);
    }
}
