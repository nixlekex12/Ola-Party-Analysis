package com.yy.hiyo.search.ui;

import android.content.Context;
import android.os.Message;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.recommend.bean.d;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.appbase.ui.dialog.m0;
import com.yy.base.utils.x0;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.search.base.c;
import com.yy.hiyo.search.ui.window.NewHomeSearchWindow;
import java.util.Iterator;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class HomeSearchController extends k {

    @NotNull
    public static final a g = null;

    @NotNull
    private final j a;

    @NotNull
    private final j b;

    @NotNull
    private final j c;

    @Nullable
    private NewHomeSearchWindow d;

    @NotNull
    private final j f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements h0 {
        final /* synthetic */ HomeSearchController a;

        b(HomeSearchController r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            HomeSearchController.tO(this.a).Uz();
        }
    }

    static {
        g = new a(null);
    }

    public HomeSearchController(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.a = kotlin.k.b(HomeSearchController$channelService$2.INSTANCE);
        this.b = kotlin.k.b(new HomeSearchController$searchService$2(this));
        this.c = kotlin.k.b(new HomeSearchController$homeSearchService$2(this));
        this.f = kotlin.k.b(HomeSearchController$progressDialog$2.INSTANCE);
    }

    public static final /* synthetic */ com.yy.hiyo.search.base.a tO(HomeSearchController r0) {
        return r0.xO();
    }

    private final void vO() {
        if (CommonExtensionsKt.k(zO().a().lastEnterChannelId) == false) goto L22;
        long r0 = com.yy.appbase.account.b.n();
        boolean r1 = wO().tm(zO().a().lastEnterChannelId).t3().x4(r0);
        int r2 = 0;
        Iterator<d> r3 = xO().a().getRecChannels().iterator();
    L6:
        if (r3.hasNext() == false) goto L16;
        d r4 = r3.next();
        int r5 = r2 + 1;
        if (r2 >= 0) goto L11;
        r.v();
    L11:
        if (Intrinsics.c(r4.getId(), zO().a().lastEnterChannelId) == false) goto L15;
        NewHomeSearchWindow r6 = this.d;
        if (r6 == null) goto L15;
        r6.wd(r2, r1);
    L15:
        r2 = r5;
        goto L6
    L16:
        zO().a().lastEnterChannelId = "";
        return;
    }

    private final l wO() {
        Object r0 = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-channelService>(...)");
        return (l) r0;
    }

    private final com.yy.hiyo.search.base.a xO() {
        return (com.yy.hiyo.search.base.a) this.c.getValue();
    }

    private final m0 yO() {
        return (m0) this.f.getValue();
    }

    private final c zO() {
        return (c) this.b.getValue();
    }

    public final void AO() {
        getDialogLinkManager().x(new f0(x0.k(R.string.title_search_delete_history), x0.k(R.string.dialog_btn_yes), x0.k(R.string.dialog_btn_no), true, true, new b(this)));
    }

    public final void BO() {
        this.mDialogLinkManager.x(yO());
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r5) {
        super.handleMessage(r5);
        if (r5 == null) goto L5;
        Integer r1 = Integer.valueOf(r5.what);
    L6:
        int r2 = com.yy.appbase.a.F;
        if (r1 != null) goto L10;
        return;
    L10:
        if (r1.intValue() != r2) goto L16;
        NewHomeSearchWindow r3 = this.d;
        if (r3 == null) goto L14;
        this.mWindowMgr.p(false, r3);
    L14:
        xO().a().setSearchClickFrom(r5.arg1);
        Context r4 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r4, "mContext");
        NewHomeSearchWindow r6 = new NewHomeSearchWindow(r4, this);
        this.d = r6;
        this.mWindowMgr.r(r6, true);
        com.yy.hiyo.search.base.d.c("search_pg_show", null, 2, null);
        return;
    L16:
        return;
    L5:
        r1 = null;
        goto L6
    }

    public final void onBack() {
        this.mWindowMgr.p(true, this.d);
    }

    @Override // com.yy.framework.core.b
    protected boolean onWindowBackKeyEvent() {
        if (this.mDialogLinkManager.m() == false) goto L7;
        this.mDialogLinkManager.a();
        return true;
    L7:
        return super.onWindowBackKeyEvent();
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r1) {
        super.onWindowDetach(r1);
        this.d = null;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(@Nullable AbstractWindow r1) {
        super.onWindowShown(r1);
        vO();
    }

    public final void uO() {
        if (this.mDialogLinkManager.m() == false) goto L6;
        this.mDialogLinkManager.a();
        return;
    }
}
