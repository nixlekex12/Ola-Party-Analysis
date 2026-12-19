package com.yy.hiyo.newhome.homgdialog.ad;

import android.content.Context;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.i0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.t1;
import com.yy.hiyo.newhome.v5.HomeNaviType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.rec.srv.home.PopupInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class ADDialogService {

    @NotNull
    public static final a e = null;

    @NotNull
    private final com.yy.hiyo.home.base.b a;

    @NotNull
    private final kotlin.j b;

    @Nullable
    private HomeNaviType c;

    @NotNull
    private final Runnable d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements f.b {
        final /* synthetic */ HomeNaviType a;
        final /* synthetic */ ADDialogService b;

        b(HomeNaviType r1, ADDialogService r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.newhome.homgdialog.ad.f.b
        public boolean a() {
            if (ADDialogService.b(this.b) != HomeNaviType.GAME) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // com.yy.hiyo.newhome.homgdialog.ad.f.b
        public void b(@Nullable PopupInfo r7) {
            int r1 = 0;
            com.yy.base.logger.m.l("ADDialogService", "click ad item: " + r7, new Object[0]);
            if (r7 == null) goto L18;
            String r0 = r7.jump_url;
            if (r0 == null) goto L18;
            HomeNaviType r2 = this.a;
            if ((!kotlin.text.h.C(r0)) == false) goto L18;
            if (r2 != null) goto L14;
            com.yy.base.logger.m.d("ADDialogService", "checkNeedShow tab type is null", new Object[0]);
            if (com.yy.base.utils.g.e() == false) goto L14;
            throw new RuntimeException("广告弹窗的tabType为空，请检查确认");
        L14:
            i0 r3 = (i0) ServiceManagerProxy.getService(i0.class);
            String r4 = t1.a(r0, "first_ent_type", "6");
            if (r2 == null) goto L17;
            r1 = r2.ordinal();
        L17:
            r3.nO(t1.a(r4, "second_ent_type", String.valueOf(r1 + 1)));
        L18:
            com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("20026441");
            String r6 = null;
            if (r7 == null) goto L21;
            Long r8 = r7.id;
        L22:
            com.yy.yylite.commonbase.hiido.a r9 = r5.p("popups_id", String.valueOf(r8)).p("function_id", "click_popups");
            if (r7 == null) goto L25;
            String r10 = r7.sub_id;
        L26:
            com.yy.yylite.commonbase.hiido.a r11 = r9.p("popups_sub_id", r10);
            if (r7 == null) goto L29;
            r6 = r7.game_id;
        L29:
            com.yy.yylite.commonbase.hiido.i.O(r11.p("gid", r6));
            return;
        L25:
            r10 = null;
            goto L26
        L21:
            r8 = null;
            goto L22
        }
    }

    static {
        e = new a(null);
    }

    public ADDialogService(@NotNull com.yy.hiyo.home.base.b r2) {
        Intrinsics.checkNotNullParameter(r2, "mDialogCallback");
        this.a = r2;
        this.b = kotlin.k.b(ADDialogService$mAdModel$2.INSTANCE);
        this.d = new com.yy.hiyo.newhome.homgdialog.ad.b(this);
    }

    public static /* synthetic */ void a(ADDialogService r0) {
        e(r0);
    }

    public static final /* synthetic */ HomeNaviType b(ADDialogService r0) {
        return r0.c;
    }

    private final void c(HomeNaviType r7) {
        c0 r1 = ServiceManagerProxy.d();
        boolean r2 = true;
        if (r1 != null) goto L5;
    L7:
        r2 = false;
    L8:
        if (r2 == false) goto L13;
        if (((com.yy.hiyo.newhome.v5.b) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.b.class)).J5() == false) goto L13;
        return;
    L13:
        if (((com.yy.hiyo.newhome.v5.b) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.b.class)).D6() == true) goto L17;
        com.yy.base.logger.m.w("ADDialogService", "can't show ad dialog now", new Object[0]);
        return;
    L17:
        if (d().j() == true) goto L19;
        return;
    L19:
        PopupInfo r0 = d().n(r7);
        if (r0 != null) goto L24;
        com.yy.base.logger.m.l("ADDialogService", "getValidAd null", new Object[0]);
        return;
    L24:
        if (this.a.c(false) == true) goto L27;
        com.yy.base.logger.m.l("ADDialogService", "check can show dialog false", new Object[0]);
        return;
    L27:
        Context r4 = this.a.W().b.get();
        if (r4 != null) goto L30;
        r4 = com.yy.base.g.b;
    L30:
        f r3 = new f(r4, r0, new b(r7, this));
        com.yy.base.logger.m.l("ADDialogService", "show ad item " + r0.id, new Object[0]);
        r3.show();
        this.a.d(com.yy.framework.core.ui.dialog.frame.g.y);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20026441").p("popups_id", String.valueOf(r0.id)).p("function_id", "show_popups").p("popups_sub_id", r0.sub_id).p("gid", r0.game_id));
        d().q(r0);
        return;
    L5:
        if (r1.b(com.yy.hiyo.newhome.v5.b.class) != true) goto L7;
        goto L7
    }

    private final ADDialogModel d() {
        return (ADDialogModel) this.b.getValue();
    }

    private static final void e(ADDialogService r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.c(r1.c);
    }

    public void f() {
        u.Z(this.d);
    }

    public void g(@NotNull HomeNaviType r2) {
        Intrinsics.checkNotNullParameter(r2, "tabType");
        u.Z(this.d);
    }

    public void h(@Nullable HomeNaviType r3) {
        this.c = r3;
        d().t();
        u.Z(this.d);
        u.X(this.d, 1000);
    }
}
