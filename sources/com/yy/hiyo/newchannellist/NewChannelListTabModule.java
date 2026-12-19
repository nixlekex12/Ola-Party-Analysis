package com.yy.hiyo.newchannellist;

import android.content.Context;
import android.view.View;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.newchannellist.v5.listui.ChannelListMainPage;
import com.yy.hiyo.newchannellist.v5.listui.ViewHolderHelper;
import com.yy.hiyo.newhome.v5.HomeNaviType;
import com.yy.hiyo.newhome.v5.IHomeTabModule;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class NewChannelListTabModule implements IHomeTabModule {

    @NotNull
    private final IHomeTabModule.TabStatus a;

    @Nullable
    private ChannelListMainPage b;

    @NotNull
    private final kotlin.j c;

    @SourceDebugExtension
    public static final class a<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        /* JADX INFO: renamed from: com.yy.hiyo.newchannellist.NewChannelListTabModule$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C2181a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public C2181a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public a(Function1 r1) {
            this.a = r1;
        }

        public final void a(com.yy.appbase.service.c0 r4) {
            r4.d(com.yy.hiyo.search.base.a.class, new C2181a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((com.yy.appbase.service.c0) r1);
        }
    }

    @SourceDebugExtension
    public static final class b<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        @SourceDebugExtension
        public static final class a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public b(Function1 r1) {
            this.a = r1;
        }

        public final void a(com.yy.appbase.service.c0 r4) {
            r4.d(h.class, new a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((com.yy.appbase.service.c0) r1);
        }
    }

    public NewChannelListTabModule() {
        this.a = new IHomeTabModule.TabStatus(HomeNaviType.CHANNEL, null, 2, null);
        this.c = kotlin.k.b(NewChannelListTabModule$canReleasePage$2.INSTANCE);
    }

    private final boolean a() {
        return ((Boolean) this.c.getValue()).booleanValue();
    }

    private final void b() {
        ServiceManagerProxy.b(new a(NewChannelListTabModule$getData$1.INSTANCE));
    }

    public void c(@Nullable View r1) {
        IHomeTabModule.a.b(this, r1);
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    @NotNull
    public String currentSubTabId() {
        return IHomeTabModule.a.a(this);
    }

    public void d(@Nullable View r1) {
        IHomeTabModule.a.c(this, r1);
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    @NotNull
    public IHomeTabModule.TabStatus getTabStatus() {
        return this.a;
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    @NotNull
    public View getView(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        if (this.b != null) goto L5;
        this.b = new ChannelListMainPage(r4, null, 2, null);
        com.yy.base.logger.m.l("NewChannelList.NewChannelListTabModule", "getView init Page " + this.b, new Object[0]);
        b();
    L5:
        ChannelListMainPage r5 = this.b;
        Intrinsics.f(r5, "null cannot be cast to non-null type android.view.View");
        return r5;
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    public boolean onBackPress() {
        return IHomeTabModule.a.d(this);
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    public void onTabClick(boolean r1) {
        if (r1 == true) goto L7;
        ChannelListMainPage r2 = this.b;
        if (r2 == null) goto L8;
        r2.V3();
        return;
    L8:
        return;
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    public void onTabHide(boolean r5) {
        com.yy.base.logger.m.l("NewChannelList.NewChannelListTabModule", "onTabHide", new Object[0]);
        ChannelListMainPage r0 = this.b;
        if (r0 == null) goto L5;
        r0.P3();
    L5:
        c(this.b);
        if (this.b != null) goto L8;
        return;
    L8:
        if (com.yy.base.utils.g.e() == false) goto L12;
        com.yy.appbase.util.u r2 = com.yy.appbase.util.u.a;
        ChannelListMainPage r3 = this.b;
        Intrinsics.e(r3);
        com.yy.base.logger.m.l("ChannelListMainPage", "onTabHide views:%d", new Object[]{Integer.valueOf(r2.C(r3, true))});
        return;
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    public void onTabShow(boolean r3) {
        com.yy.base.logger.m.l("NewChannelList.NewChannelListTabModule", "onTabShow", new Object[0]);
        ServiceManagerProxy.b(new b(AnonymousClass1.INSTANCE));
        ChannelListMainPage r4 = this.b;
        if (r4 == null) goto L5;
        r4.z();
    L5:
        d(this.b);
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    public void onTrimMemory() {
        com.yy.base.logger.m.l("NewChannelList.NewChannelListTabModule", "onTrimMemory page: " + this.b, new Object[0]);
        if (a() == false) goto L8;
        ChannelListMainPage r0 = this.b;
        if (r0 == null) goto L7;
        r0.Q3();
    L7:
        this.b = null;
    L8:
        ViewHolderHelper.a.b().b();
    }
}
