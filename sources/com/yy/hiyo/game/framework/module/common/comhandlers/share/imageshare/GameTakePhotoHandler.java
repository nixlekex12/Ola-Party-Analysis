package com.yy.hiyo.game.framework.module.common.comhandlers.share.imageshare;

import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.w1;
import com.yy.framework.core.v;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import com.yy.hiyo.game.framework.bean.s;
import java.io.File;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class GameTakePhotoHandler implements IGameCallAppHandler {

    @NotNull
    public static final a b = null;

    @NotNull
    private final com.yy.hiyo.game.service.bean.j a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
    }

    public GameTakePhotoHandler(@NotNull com.yy.hiyo.game.service.bean.j r2) {
        Intrinsics.checkNotNullParameter(r2, "playContext");
        this.a = r2;
    }

    public static /* synthetic */ void a(Object r0, s r1) {
        d(r0, r1);
    }

    public static /* synthetic */ void b(Object r0, GameTakePhotoHandler r1) {
        c(r0, r1);
    }

    /* JADX WARN: Type inference failed for: r6v6, types: [T, java.lang.Object, java.lang.String] */
    private static final void c(final Object r6, GameTakePhotoHandler r7) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        JSONObject r3 = new JSONObject((String) r6);     // Catch: Exception -> L18
        String r4 = r3.optString("savePath");     // Catch: Exception -> L18
        if (r3.has("format") == true) goto L6;
    L8:
        boolean r0 = false;
    L9:
        com.yy.base.logger.m.l("GameTakePhotoHandler", "savePath:" + r4, new Object[0]);     // Catch: Exception -> L18
        final s r5 = new s();     // Catch: Exception -> L18
        if (r0 == false) goto L13;
        u.X(new i(r6, r5), 100);     // Catch: Exception -> L18
        return;
    L13:
        byte[] r8 = w1.p0(new File(r4));     // Catch: Exception -> L18
        final Ref$ObjectRef r1 = new Ref$ObjectRef();     // Catch: Exception -> L18
        r1.element = "";     // Catch: Exception -> L18
        if (r8 == null) goto L16;
        ?? r9 = p1.a(r8);     // Catch: Exception -> L18
        Intrinsics.checkNotNullExpressionValue(r9, "byteToStringUtf8(bytes)");     // Catch: Exception -> L18
        r1.element = r9;     // Catch: Exception -> L18
    L16:
        com.yy.weight.extensions.k.w(r7, new GameTakePhotoHandler$callApp$1$3(r5, r1));     // Catch: Exception -> L18
        return;
    L6:
        if (Intrinsics.c(r3.optString("format"), "png") == false) goto L8;
        r0 = true;
    L18:
        e = move-exception;
        com.yy.base.logger.m.d("GameTakePhotoHandler", "callApp, ex = " + e, new Object[0]);
    }

    private static final void d(Object r2, s r3) {
        Intrinsics.checkNotNullParameter(r3, "$saveBean");
        String r4 = new JSONObject((String) r2).optString("savePath");
        r3.d(true);
        Intrinsics.checkNotNullExpressionValue(r4, "filePath");
        r3.c(r4);
        com.yy.base.logger.m.l("GameTakePhotoHandler", "savePath:" + r4, new Object[0]);
        v.r().e(com.yy.framework.core.d.SEND_GAME_PHOTO, r3);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(final E r3, @NotNull IComGameCallAppCallBack r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        com.yy.base.logger.m.l("GameTakePhotoHandler", "callApp:" + r3, new Object[0]);
        if ((r3 instanceof String) == false) goto L6;
        u.q(new h(r3, this));
        return;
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
        return "hg.takeScenePhotoPageCallback";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return true;
    }
}
