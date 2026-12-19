package com.yy.hiyo.game.framework.module.common.comhandlers;

import android.app.Activity;
import android.text.TextUtils;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class f1 implements IGameCallAppHandler {

    @Nullable
    private final com.yy.hiyo.game.service.b a;

    @NotNull
    private final String b;

    public static final class a extends com.yy.base.taskexecutor.u.i {
        final /* synthetic */ String a;
        final /* synthetic */ f1 b;
        final /* synthetic */ IComGameCallAppCallBack c;

        /* JADX INFO: renamed from: com.yy.hiyo.game.framework.module.common.comhandlers.f1$a$a, reason: collision with other inner class name */
        public static final class C1837a implements com.yy.appbase.permission.helper.a {
            final /* synthetic */ f1 a;
            final /* synthetic */ String b;
            final /* synthetic */ IComGameCallAppCallBack c;

            C1837a(f1 r1, String r2, IComGameCallAppCallBack r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // com.yy.appbase.permission.helper.a
            public void a(@NotNull String[] r5) {
                Intrinsics.checkNotNullParameter(r5, "permission");
                f1 r6 = this.a;
                String r3 = this.b;
                Intrinsics.checkNotNullExpressionValue(r3, "gameId");
                this.c.callGame(f1.b(r6, new Object[]{"gameId", r3, "result", 0}));
            }

            @Override // com.yy.appbase.permission.helper.a
            public void b(@NotNull String[] r5) {
                Intrinsics.checkNotNullParameter(r5, "permission");
                f1 r6 = this.a;
                String r1 = this.b;
                Intrinsics.checkNotNullExpressionValue(r1, "gameId");
                this.c.callGame(f1.b(r6, new Object[]{"gameId", r1, "result", 1}));
            }
        }

        a(String r1, f1 r2, IComGameCallAppCallBack r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            JSONObject r0 = com.yy.base.utils.json.a.f(this.a);
            if (r0 == null) goto L10;
            String r1 = r0.optString("gameId");
            com.yy.hiyo.game.service.b r2 = this.b.d();
            if (r2 == null) goto L7;
            Activity r3 = r2.getContext();
        L8:
            com.yy.appbase.permission.helper.e.J(r3, new C1837a(this.b, r1, this.c));
            return;
        L7:
            r3 = null;
            goto L8
        }
    }

    public f1(@Nullable com.yy.hiyo.game.service.b r1) {
        this.a = r1;
        this.b = "RequestRecordPermissionHandler";
    }

    private final void a(String r2, IComGameCallAppCallBack r3) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return;
    L5:
        com.yy.base.taskexecutor.u.q(new a(r2, this, r3));
    }

    public static final /* synthetic */ String b(f1 r0, Object... r1) {
        return r0.c(r1);
    }

    private final String c(Object... r7) {
        if (r7.length != 0) goto L6;
        return "{}";
    L6:
        if ((r7.length % 2) != 0) goto L18;
        JSONObject r2 = com.yy.base.utils.json.a.e();     // Catch: JSONException -> L14
        int r3 = 0;
    L10:
        if (r3 >= (r7.length - 1)) goto L12;
        r2.put(r7[r3].toString(), r7[r3 + 1]);     // Catch: JSONException -> L14
        r3 = r3 + 2;     // Catch: JSONException -> L14
        goto L10
    L12:
        String r8 = r2.toString();     // Catch: JSONException -> L14
        Intrinsics.checkNotNullExpressionValue(r8, "jsonObject.toString()");     // Catch: JSONException -> L14
        return r8;
    L14:
        e = move-exception;
        com.yy.base.logger.m.c(this.b, "formatJson", e, new Object[0]);
        return "{}";
    L18:
        throw new IllegalArgumentException("format json params is illegal");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(E r2, @NotNull IComGameCallAppCallBack r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        if ((r2 instanceof String) == false) goto L6;
        a((String) r2, r3);
        return;
    }

    @Nullable
    public final com.yy.hiyo.game.service.b d() {
        return this.a;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEvent() {
        return CocosProxyType.requestRecordAudioPermission;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEventCallback() {
        return CocosProxyType.onRecordAudioPermission;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public int getPriority() {
        return IGameCallAppHandler.DefaultImpls.getPriority(this);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getType() {
        return "hg.requestRecordAudioPermission";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "hg.requestRecordAudioPermission.callback";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return IGameCallAppHandler.DefaultImpls.isBypass(this);
    }
}
