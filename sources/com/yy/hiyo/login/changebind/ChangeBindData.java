package com.yy.hiyo.login.changebind;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.ChangedBindAccount;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class ChangeBindData extends com.yy.base.event.kvo.e {
    public ChangeBindData() {
    }

    @NotNull
    public final ChangedBindAccount getBoss() {
        return ((com.yy.hiyo.login.service.a) ServiceManagerProxy.getService(com.yy.hiyo.login.service.a.class)).M().getCommon().getChangeBindAccount();
    }
}
