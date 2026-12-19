package com.yy.hiyo.channel.module.anchorlevel;

import android.os.Message;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.anchorlevel.GetAnchorLevelUpgradeRes;
import net.ihago.money.api.anchorlevel.SubLevelConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends k implements h {

    @Nullable
    private AnchorLevelUpgradeWindow a;

    public static final class a implements t {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<? extends UserInfoKS> r3) {
            Intrinsics.checkNotNullParameter(r3, "userInfo");
            if (r3.size() <= 0) goto L8;
            AnchorLevelUpgradeWindow r0 = b.uO(this.a);
            if (r0 == null) goto L9;
            r0.setUserInfo(r3.get(0));
            return;
        L9:
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.module.anchorlevel.b$b, reason: collision with other inner class name */
    public static final class C1395b implements com.yy.appbase.callback.b<GetAnchorLevelUpgradeRes> {
        final /* synthetic */ b a;

        C1395b(b r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(GetAnchorLevelUpgradeRes r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable GetAnchorLevelUpgradeRes r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            if (r2 == null) goto L11;
            b r4 = this.a;
            b.vO(r4);
            AnchorLevelUpgradeWindow r0 = b.uO(r4);
            if (r0 == null) goto L7;
            r0.setData(r2);
        L7:
            b.tO(r4);
            SubLevelConfig r5 = r2.current_level_info;
            if (r5 == null) goto L12;
            Intrinsics.checkNotNullExpressionValue(r5, "current_level_info");
            com.yy.hiyo.channel.module.anchorlevel.hiido.a r6 = com.yy.hiyo.channel.module.anchorlevel.hiido.a.a;
            Integer r7 = r5.level_id;
            Intrinsics.checkNotNullExpressionValue(r7, "level_id");
            r6.d(r7.intValue());
            return;
        L12:
            return;
        }
    }

    public b(@Nullable m r1) {
        super(r1);
    }

    private final void showWindow() {
        if (this.a != null) goto L5;
        this.a = new AnchorLevelUpgradeWindow(this.mContext, this, null, 4, null);
    L5:
        this.mWindowMgr.r(this.a, false);
    }

    public static final /* synthetic */ void tO(b r0) {
        r0.wO();
    }

    public static final /* synthetic */ AnchorLevelUpgradeWindow uO(b r0) {
        return r0.a;
    }

    public static final /* synthetic */ void vO(b r0) {
        r0.showWindow();
    }

    private final void wO() {
        c0 r0 = getServiceManager();
        if (r0 == null) goto L8;
        g0 r1 = (g0) r0.U(g0.class);
        if (r1 == null) goto L9;
        r1.EB(com.yy.appbase.account.b.n(), new a(this));
        return;
    L9:
        return;
    }

    private final void xO(String r4) {
        com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(this), "requestAnchorLevelUpgrade channelId=" + r4, new Object[0]);
        com.yy.hiyo.channel.module.anchorlevel.a.a.b(r4, new C1395b(this));
    }

    @Override // com.yy.hiyo.channel.module.anchorlevel.h
    public void close() {
        AnchorLevelUpgradeWindow r0 = this.a;
        if (r0 == null) goto L5;
        this.mWindowMgr.p(false, r0);
        this.a = null;
    L5:
        com.yy.hiyo.channel.module.anchorlevel.hiido.a.a.c();
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.what != com.yy.hiyo.channel.cbase.d.q) goto L10;
        Object r4 = r3.obj;
        if ((r4 instanceof String) == false) goto L11;
        Intrinsics.f(r4, "null cannot be cast to non-null type kotlin.String");
        xO((String) r4);
        return;
    L11:
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (Intrinsics.c(this.a, r2) == false) goto L6;
        this.a = null;
        return;
    }
}
