package com.yy.appbase.service.userguide;

import android.content.Intent;
import com.yy.appbase.deeplink.data.DeepLinkBundle;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public interface a extends com.hgrouter.service.b {

    /* JADX INFO: renamed from: com.yy.appbase.service.userguide.a$a, reason: collision with other inner class name */
    public interface InterfaceC0769a {
        void a(@NotNull String r1);
    }

    void Ba();

    boolean Ff();

    void LG();

    void T6(@Nullable Intent r1);

    void V6(@NotNull String r1, @NotNull InterfaceC0769a r2);

    @NotNull
    UserGuideModuleData a();

    void wJ(@Nullable DeepLinkBundle r1);

    void xp(boolean r1);
}
