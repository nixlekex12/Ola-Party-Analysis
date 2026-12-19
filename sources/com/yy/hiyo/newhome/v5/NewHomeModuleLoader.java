package com.yy.hiyo.newhome.v5;

import androidx.annotation.Keep;
import androidx.lifecycle.LiveData;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.home.PageType;
import com.yy.appbase.service.home.PlayTabData;
import com.yy.hiyo.newhome.ad.HomePageAdHelper;
import com.yy.hiyo.newhome.homgdialog.MainDialogService;
import com.yy.hiyo.newhome.homgdialog.activity.HomeSignService;
import com.yy.hiyo.newhome.v5.navi.HomeContext;
import com.yy.hiyo.newhome.v5.navi.NaviServiceV5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@Keep
@SourceDebugExtension
public final class NewHomeModuleLoader extends com.yy.appbase.core.a {

    @NotNull
    private final kotlin.j serviceManager$delegate;

    public static final class a implements com.yy.appbase.service.home.a {

        @NotNull
        private final com.yy.appbase.safelivedata.a<com.yy.appbase.service.home.b> a;

        a() {
            this.a = new com.yy.appbase.safelivedata.a();
        }

        @Override // com.yy.appbase.service.home.a
        @NotNull
        public LiveData<com.yy.appbase.service.home.b> Kh() {
            return this.a;
        }

        @Override // com.yy.appbase.service.home.a
        @Nullable
        public PlayTabData SG() {
            return null;
        }

        @Override // com.yy.appbase.service.home.a
        @NotNull
        public PageType Ta() {
            return PageType.NONE;
        }
    }

    public NewHomeModuleLoader() {
        this.serviceManager$delegate = kotlin.k.b(NewHomeModuleLoader$serviceManager$2.INSTANCE);
    }

    private static final c afterEnvInit$lambda$4$lambda$0(NaviServiceV5 r0, com.yy.framework.core.m r1, c0 r2) {
        Intrinsics.checkNotNullParameter(r0, "$naviServiceV5");
        return r0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final d afterEnvInit$lambda$4$lambda$1(HomeContext r1, com.yy.framework.core.m r2, c0 r3) {
        Intrinsics.checkNotNullParameter(r1, "$context");
        return new NewHomeService(r1, null, 2, 0 == true ? 1 : 0);
    }

    private static final com.yy.appbase.service.home.a afterEnvInit$lambda$4$lambda$2(com.yy.framework.core.m r0, c0 r1) {
        return new a();
    }

    private static final com.yy.hiyo.home.base.channeltab.a afterEnvInit$lambda$4$lambda$3(com.yy.framework.core.m r0, c0 r1) {
        return new ChannelTabService();
    }

    public static /* synthetic */ b g(com.yy.framework.core.m r0, c0 r1) {
        return registerHomeSignService$lambda$6$lambda$5(r0, r1);
    }

    private final c0 getServiceManager() {
        return (c0) this.serviceManager$delegate.getValue();
    }

    public static /* synthetic */ com.yy.hiyo.newhome.v5.dialog.d h(com.yy.framework.core.m r0, c0 r1) {
        return registerHomeDialogService$lambda$8$lambda$7(r0, r1);
    }

    public static /* synthetic */ com.yy.appbase.service.home.a i(com.yy.framework.core.m r0, c0 r1) {
        return afterEnvInit$lambda$4$lambda$2(r0, r1);
    }

    public static /* synthetic */ d j(HomeContext r0, com.yy.framework.core.m r1, c0 r2) {
        return afterEnvInit$lambda$4$lambda$1(r0, r1, r2);
    }

    public static /* synthetic */ c k(NaviServiceV5 r0, com.yy.framework.core.m r1, c0 r2) {
        return afterEnvInit$lambda$4$lambda$0(r0, r1, r2);
    }

    public static /* synthetic */ com.yy.hiyo.home.base.channeltab.a l(com.yy.framework.core.m r0, c0 r1) {
        return afterEnvInit$lambda$4$lambda$3(r0, r1);
    }

    private final void registerHomeDialogService() {
        getServiceManager().a(com.yy.hiyo.newhome.v5.dialog.d.class, new i());
        ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.dialog.d.class);
    }

    private static final com.yy.hiyo.newhome.v5.dialog.d registerHomeDialogService$lambda$8$lambda$7(com.yy.framework.core.m r1, c0 r2) {
        Intrinsics.checkNotNullExpressionValue(r1, "env");
        return new MainDialogService(r1);
    }

    private final void registerHomeSignService() {
        getServiceManager().a(b.class, new j());
        ServiceManagerProxy.getService(b.class);
    }

    private static final b registerHomeSignService$lambda$6$lambda$5(com.yy.framework.core.m r1, c0 r2) {
        Intrinsics.checkNotNullExpressionValue(r1, "env");
        return new HomeSignService(r1);
    }

    @Override // com.yy.appbase.core.a
    public void afterEnvInit() {
        super.afterEnvInit();
        c0 r0 = getServiceManager();
        final HomeContext r1 = new HomeContext();
        final NaviServiceV5 r2 = new NaviServiceV5(r1);
        r0.a(c.class, new k(r2));
        r2.preload();
        r0.a(d.class, new l(r1));
        r0.a(com.yy.appbase.service.home.a.class, new m());
        r0.a(com.yy.hiyo.home.base.channeltab.a.class, new n());
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupFiveSecond() {
        super.afterStartupFiveSecond();
        HomePageAdHelper.d.j();
    }

    @Override // com.yy.appbase.core.e
    public void afterStartupOneSecond() {
        super.afterStartupOneSecond();
        registerHomeSignService();
        registerHomeDialogService();
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupThreeSecond() {
        super.afterStartupThreeSecond();
    }
}
