package com.yy.im.chatim.interceptor;

import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.logger.m;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.i;
import com.yy.hiyo.im.base.data.c;
import com.yy.im.chatim.IMContext;
import com.yy.im.chatim.d;
import com.yy.im.module.room.f;
import com.yy.im.module.room.refactor.viewmodel.ImMsgVM;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class b implements d {

    @NotNull
    public static final a d = null;

    @NotNull
    private final IMContext a;
    private final long b;

    @NotNull
    private final com.yy.im.module.room.refactor.callback.a c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new a(null);
    }

    public b(@NotNull IMContext r2, long r3, @NotNull com.yy.im.module.room.refactor.callback.a r5) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        Intrinsics.checkNotNullParameter(r5, "callback");
        this.a = r2;
        this.b = r3;
        this.c = r5;
    }

    private final void d(int r15, List<c> r16, int r17, int r18, boolean r19) {
        if (r15 >= 0) goto L6;
        m.l("GameMsgInterceptor", "updateGameCardMsg gameSate: %s", new Object[]{Integer.valueOf(r15)});
        return;
    L6:
        c0 r4 = ServiceManagerProxy.d();
        String r5 = null;
        if (r4 == null) goto L9;
        i r6 = (i) r4.U(i.class);
    L10:
        if (r6 != null) goto L14;
        m.l("GameMsgInterceptor", "updateGameCardMsg service null", new Object[0]);
        return;
    L14:
        if (this.a.Q().d() == false) goto L17;
        m.l("GameMsgInterceptor", "updateGameCardMsg ignore, blockGameResult", new Object[0]);
        return;
    L17:
        f r2 = f.a;
        List<String> r3 = r2.b();
        ArrayList r7 = new ArrayList(2);
        StringBuilder r8 = new StringBuilder();
        String r9 = "";
        r8.append("");
        r8.append(this.b);
        if (r3.contains(r8.toString()) == false) goto L27;
        UserInfoKS r10 = this.a.I().pf();
        if (r10 == null) goto L22;
        String r11 = r10.avatar;
    L23:
        if (r11 != null) goto L25;
        r11 = "";
    L25:
        r7.add(r11);
        goto L27
    L22:
        r11 = null;
    L27:
        if (r3.contains("" + com.yy.appbase.account.b.n()) == false) goto L35;
        UserInfoKS r12 = this.a.I().nf();
        if (r12 == null) goto L31;
        r5 = r12.avatar;
    L31:
        if (r5 == null) goto L34;
        r9 = r5;
    L34:
        r7.add(r9);
    L35:
        c0 r13 = ServiceManagerProxy.d();
        if (r13 == null) goto L43;
        i r1 = (i) r13.U(i.class);
        if (r1 == null) goto L44;
        GameInfo r14 = r1.getGameInfoByGid(this.a.Q().g());
        if (r14 == null) goto L45;
        com.yy.im.model.a r20 = com.yy.im.module.room.utils.b.e(r14.gid, com.yy.appbase.account.b.n(), r17, this.b, r18, r15, r19, r2.c());
        Intrinsics.checkNotNullExpressionValue(r20, "chatMessageData");
        r16.add(r20);
        ImMsgVM r21 = this.a.A();
        ImMessageDBBean r22 = r20.a();
        Intrinsics.e(r22);
        r21.qf(r22);
        return;
    L45:
        return;
    L44:
        return;
    L43:
        return;
    L9:
        r6 = null;
        goto L10
    }

    @Override // com.yy.im.chatim.d
    public void a(@NotNull List<c> r1, @NotNull c r2) {
        d.a.a(this, r1, r2);
    }

    @Override // com.yy.im.chatim.d
    public void b(@NotNull List<c> r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "imList");
        d.a.b(this, r2, r3);
    }

    public final void c(@NotNull List<c> r9, boolean r10) {
        Intrinsics.checkNotNullParameter(r9, "imList");
        f r0 = f.a;
        int r4 = r0.g();
        int r5 = r0.f();
        int r2 = r0.d(com.yy.appbase.account.b.n(), this.b);
        m.l("GameMsgInterceptor", "showGameScoreCard state:%d myScore:%d, otherScore:%d exitFromGame:%s", new Object[]{Integer.valueOf(r2), Integer.valueOf(r4), Integer.valueOf(r5), Boolean.valueOf(r10)});
        d(r2, r9, r4, r5, r10);
        r0.l();
    }
}
