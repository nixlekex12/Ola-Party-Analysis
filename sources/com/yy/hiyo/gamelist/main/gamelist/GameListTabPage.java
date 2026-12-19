package com.yy.hiyo.gamelist.main.gamelist;

import android.content.Context;
import android.view.View;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.gamelist.base.service.d;
import com.yy.hiyo.gamelist.base.service.e;
import com.yy.hiyo.gamelist.main.h;
import com.yy.hiyo.newhome.v5.IHomeTabModule;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class GameListTabPage implements h {

    @NotNull
    private final e a;

    @NotNull
    private final j b;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ GameListTabPage a;
        final /* synthetic */ List b;

        public a(GameListTabPage r1, List r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (GameListTabPage.a(this.a).f() == false) goto L6;
            com.yy.hiyo.gamelist.base.service.b.a.a((com.yy.hiyo.gamelist.base.service.b) ServiceManagerProxy.getService(com.yy.hiyo.gamelist.base.service.b.class), this.b, null, 2, null);
            return;
        }
    }

    public GameListTabPage(@NotNull e r2) {
        Intrinsics.checkNotNullParameter(r2, "tabItem");
        this.a = r2;
        this.b = k.b(GameListTabPage$module$2.INSTANCE);
    }

    public static final /* synthetic */ e a(GameListTabPage r0) {
        return r0.a;
    }

    private final IHomeTabModule b() {
        return (IHomeTabModule) this.b.getValue();
    }

    private final void c(List<String> r5) {
        if ((!r5.isEmpty()) == false) goto L6;
        u.T(new a(this, r5), 10000, com.yy.weight.extensions.a.C2724a.b.a());
        return;
    }

    @Override // com.yy.hiyo.gamelist.main.h
    @NotNull
    public View getView(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        return b().getView(r2);
    }

    @Override // com.yy.hiyo.gamelist.main.h
    public void onTabHide(boolean r2) {
        b().onTabHide(r2);
    }

    @Override // com.yy.hiyo.gamelist.main.h
    public void onTabShow(boolean r2) {
        b().onTabShow(r2);
        com.yy.hiyo.gamelist.main.hiido.a.a.f(this.a);
        d r3 = this.a.a();
        Intrinsics.f(r3, "null cannot be cast to non-null type com.yy.hiyo.gamelist.base.service.TabContent.GameList");
        c(((d.a) r3).a());
    }

    @Override // com.yy.hiyo.gamelist.main.h
    public void setData(@NotNull e r2) {
        Intrinsics.checkNotNullParameter(r2, "tabItem");
    }
}
