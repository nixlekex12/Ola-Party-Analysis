package com.yy.appbase.service;

import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public interface n0 extends com.hgrouter.service.b {

    @SourceDebugExtension
    public static final class a {
        @NotNull
        public static com.yy.framework.core.m a(@NotNull n0 r0) {
            return ((h) ServiceManagerProxy.getService(h.class)).mN();
        }
    }

    @NotNull
    com.yy.framework.core.m getEnv();
}
