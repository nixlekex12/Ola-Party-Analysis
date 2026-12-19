package com.yy.hiyo.game.framework.module.group;

import com.yy.framework.core.m;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class f extends com.yy.hiyo.game.framework.msg.controller.c {

    @NotNull
    private final a d;

    @NotNull
    private final d f;

    @NotNull
    private final IGameCallAppHandler[] g;

    public static final class a implements g {
        final /* synthetic */ f a;
        final /* synthetic */ com.yy.hiyo.game.framework.msg.controller.a b;

        a(f r1, com.yy.hiyo.game.framework.msg.controller.a r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.game.framework.module.group.g
        @NotNull
        public String a() {
            GameInfo r0 = this.a.uO();
            if (r0 == null) goto L5;
            String r1 = r0.gid;
        L6:
            if (r1 != null) goto L9;
            return "";
        L9:
            return r1;
        L5:
            r1 = null;
            goto L6
        }

        @Override // com.yy.hiyo.game.framework.module.group.g
        @NotNull
        public com.yy.hiyo.game.framework.msg.controller.a b() {
            return this.b;
        }

        @Override // com.yy.hiyo.game.framework.module.group.g
        @Nullable
        public GameInfo l() {
            return this.a.uO();
        }
    }

    public f(@NotNull m r2, @NotNull com.yy.hiyo.game.service.c r3, @NotNull com.yy.hiyo.game.framework.msg.controller.a r4) {
        Intrinsics.checkNotNullParameter(r2, "env");
        Intrinsics.checkNotNullParameter(r3, "iCocosProxyService");
        Intrinsics.checkNotNullParameter(r4, "appNotifyGameRouter");
        super(r2, r3);
        a r5 = new a(this, r4);
        this.d = r5;
        d r6 = new d(r5);
        this.f = r6;
        this.g = new IGameCallAppHandler[]{r6};
    }

    @Override // com.yy.framework.core.b
    public void destroy() {
        super.destroy();
        IGameCallAppHandler[] r0 = this.g;
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L11;
        IGameCallAppHandler r3 = r0[r2];
        if ((r3 instanceof com.yy.hiyo.game.framework.module.group.a) == false) goto L7;
        com.yy.hiyo.game.framework.module.group.a r4 = (com.yy.hiyo.game.framework.module.group.a) r3;
    L8:
        if (r4 == null) goto L10;
        r4.a();
    L10:
        r2 = r2 + 1;
        goto L3
    L7:
        r4 = null;
        goto L8
    }

    @Override // com.yy.hiyo.game.base.module.ISupportHandler
    @NotNull
    public IGameCallAppHandler[] getSupportHandler() {
        return this.g;
    }

    @Override // com.yy.hiyo.game.framework.msg.controller.c
    public void vO(@NotNull GameInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "gameInfo");
        super.vO(r2);
        this.f.g();
    }
}
