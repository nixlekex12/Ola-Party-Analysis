package com.yy.hiyo.game.framework.module.common.comhandlers;

import com.live.party.R;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements IGameCallAppHandler {

    @NotNull
    private com.yy.framework.core.m a;

    public g(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "evn");
        this.a = r2;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(E r3, @NotNull IComGameCallAppCallBack r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        if ((r3 instanceof String) == false) goto L5;
        String r5 = (String) r3;
    L6:
        if (r5 == null) goto L12;
        com.yy.base.logger.m.l("CopyClipboardHandler", "copyValueClipboard json: %s", new Object[]{r3});
        if (com.yy.base.utils.r.e((CharSequence) r3) == false) goto L10;
        return;
    L10:
        String r6 = com.yy.base.utils.json.a.f((String) r3).optString("value");
        SystemUtils.q(this.a.getContext());
        SystemUtils.z(r6);
        ToastUtils.l(this.a.getContext(), R.string.tips_copylink_ok);
        return;
    L12:
        return;
    L5:
        r5 = null;
        goto L6
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public CocosProxyType getEvent() {
        return CocosProxyType.copyToClipboard;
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
        return "hg.copyClipBoard";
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
