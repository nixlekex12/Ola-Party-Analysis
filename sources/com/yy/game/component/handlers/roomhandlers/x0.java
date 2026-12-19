package com.yy.game.component.handlers.roomhandlers;

import android.content.Context;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class x0 implements IGameCallAppHandler {

    @NotNull
    public static final a b = null;

    @NotNull
    private final com.yy.hiyo.game.service.x a;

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

    public x0(@NotNull com.yy.hiyo.game.service.x r2) {
        Intrinsics.checkNotNullParameter(r2, "playerCallback");
        this.a = r2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(E r3, @NotNull IComGameCallAppCallBack r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        com.yy.base.logger.m.l("PostUserAvatarLongClick", "callApp reqJson " + r3, new Object[0]);
        if (com.yy.base.g.f == false) goto L5;
        Context r5 = com.yy.base.g.b;
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.String");
        ToastUtils.n(r5, (String) r3);
    L5:
        com.yy.hiyo.game.service.callback.t r6 = this.a.getRoomGameBridge();
        if (r6 == null) goto L9;
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.String");
        r6.d1((String) r3, true);
        return;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEvent() {
        return CocosProxyType.postUserAvatarLongClick;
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
        return "hg.postUserAvatarLongClick";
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
