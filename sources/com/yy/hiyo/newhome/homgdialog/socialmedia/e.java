package com.yy.hiyo.newhome.homgdialog.socialmedia;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.d0;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.coins.base.g;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    @NotNull
    public static final a b = null;

    @NotNull
    private final h a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
    }

    public e(@NotNull h r2) {
        Intrinsics.checkNotNullParameter(r2, "dialogLinkManager");
        this.a = r2;
    }

    public final void a() {
        boolean r0 = ((d0) ServiceManagerProxy.c().U(d0.class)).Tg();
        boolean r1 = ((g) ServiceManagerProxy.c().U(g.class)).CL().isGoldCountry;
        boolean r2 = d1.g("social_media_dialog_show" + com.yy.appbase.account.b.n(), false);
        m.l("SocialMediaRewardDialogPresenter", "onHomeMainShow, isTaskCompleted=" + r0 + ", hasShown=" + r2, new Object[0]);
        if (r0 == false) goto L8;
        if (r2 == true) goto L9;
        if (r1 == false) goto L10;
        this.a.x(new d());
        d1.u("social_media_dialog_show" + com.yy.appbase.account.b.n(), true);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20038709").p("function_id", "reward_pop_show"));
        return;
    L10:
        return;
    L9:
        return;
    }
}
