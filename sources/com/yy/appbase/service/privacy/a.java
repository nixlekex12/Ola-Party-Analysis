package com.yy.appbase.service.privacy;

import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h0;
import com.yy.appbase.service.x;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public interface a extends x<PrivacyModuleData> {

    /* JADX INFO: renamed from: com.yy.appbase.service.privacy.a$a, reason: collision with other inner class name */
    @SourceDebugExtension
    public static final class C0768a {
        public static void a(@NotNull a r2) {
            ((h0) ServiceManagerProxy.getService(h0.class)).sw(UriProvider.T1(), "");
        }

        public static void b(@NotNull a r2) {
            ((h0) ServiceManagerProxy.getService(h0.class)).sw(UriProvider.U1(), "");
        }
    }

    void G3();

    boolean RJ();

    void b5();

    void go(boolean r1);

    void hH();

    void mC();

    void zF(boolean r1);
}
