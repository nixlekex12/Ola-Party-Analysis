package com.yy.game.module.share;

import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.framework.core.m;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import kotlin.LazyThreadSafetyMode;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class CoopGameShareDialogHandler implements IGameCallAppHandler {

    @NotNull
    private final String a;

    @NotNull
    private final j b;

    public CoopGameShareDialogHandler(@NotNull final m r3) {
        Intrinsics.checkNotNullParameter(r3, "env");
        this.a = "CoopGameShareDialogHandler";
        this.b = k.a(LazyThreadSafetyMode.NONE, new CoopGameShareDialogHandler$gameShareController$2(r3));
    }

    private final CoopGameShareController a() {
        return (CoopGameShareController) this.b.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(E r4, @NotNull IComGameCallAppCallBack r5) {
        Intrinsics.checkNotNullParameter(r5, "callback");
        com.yy.base.logger.m.l(this.a, "callApp reqJson: " + r4, new Object[0]);
        if ((r4 instanceof String) == true) goto L5;
    L12:
        com.yy.base.logger.m.d(this.a, "callApp reqJson is invalid", new Object[0]);
        return;
    L5:
        if (((CharSequence) r4).length() != 0) goto L7;
        boolean r6 = true;
    L8:
        if (r6 == true) goto L12;
        a().zO((String) r4);
        return;
    L7:
        r6 = false;
        goto L8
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
        return "hg.openShareDialog";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return null;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return true;
    }
}
