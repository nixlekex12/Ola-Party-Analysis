package com.yy.hiyo.im.session.presenter;

import android.view.View;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvomodule.module.ImModule;
import com.yy.hiyo.im.session.model.ChatSession;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.act.api.lowactive.VoiceRoom;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class t0 extends f {

    @NotNull
    public static final a h = null;

    @NotNull
    private final com.yy.hiyo.im.session.bean.f d;

    @NotNull
    private final com.yy.hiyo.im.session.bean.e f;

    @Nullable
    private com.yy.hiyo.im.session.localpush.d g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        h = new a(null);
    }

    public t0() {
        this.d = new com.yy.hiyo.im.session.bean.f(0, 0);
        this.f = new com.yy.hiyo.im.session.bean.e(16, VoiceRoom.class, com.yy.hiyo.im.session.model.u.class);
    }

    private final void B(final ChatSession<?> r6) {
        ArrayList r0 = new ArrayList();
        Intrinsics.f(r6, "null cannot be cast to non-null type com.yy.hiyo.im.session.model.LikeMeSession");
        final com.yy.hiyo.im.session.model.u r1 = (com.yy.hiyo.im.session.model.u) r6;
        r0.add(new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.button_delete), 4, new s0(r1, r6)));
        A(r0);
    }

    public static /* synthetic */ void D(com.yy.hiyo.im.session.model.u r0, ChatSession r1) {
        F(r0, r1);
    }

    private final void E(Object r3) {
        com.yy.hiyo.im.session.h.a r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        if ((r3 instanceof VoiceRoom) == false) goto L12;
        ChatSession r1 = r0.b("-9");
        if (r1 == null) goto L9;
        r1.D0(r3);
        this.b.q(r1);
        return;
    L9:
        this.b.q(new com.yy.hiyo.im.session.model.u((VoiceRoom) r3));
        return;
    }

    private static final void F(com.yy.hiyo.im.session.model.u r1, ChatSession r2) {
        Intrinsics.checkNotNullParameter(r1, "$likeMeSession");
        Intrinsics.checkNotNullParameter(r2, "$session");
        ((ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class)).w(r1.getSessionId());
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.hiyo.im.session.constant.b.b));
        com.yy.hiyo.im.session.report.h.a.b((com.yy.hiyo.im.session.model.u) r2);
    }

    @Override // com.yy.hiyo.im.session.presenter.f
    public void C(@NotNull com.yy.framework.core.m r2, @NotNull com.yy.hiyo.im.session.h.a r3) {
        Intrinsics.checkNotNullParameter(r2, "environment");
        Intrinsics.checkNotNullParameter(r3, "callback");
        super.C(r2, r3);
        this.g = r3.d();
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.y0, this);
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.z0, this);
    }

    @Override // com.yy.hiyo.im.session.h
    @NotNull
    public com.yy.hiyo.im.session.bean.e c() {
        return this.f;
    }

    @Override // com.yy.hiyo.im.session.h
    public long f(@Nullable ChatSession<?> r3) {
        return 0;
    }

    @Override // com.yy.hiyo.im.session.h
    @NotNull
    public com.yy.hiyo.im.session.bean.f i() {
        return this.d;
    }

    @Override // com.yy.hiyo.im.session.presenter.f, com.yy.hiyo.im.session.h
    public void j(@NotNull ChatSession<?> r3, @NotNull View r4, int r5, int r6) {
        Intrinsics.checkNotNullParameter(r3, "chatSession");
        Intrinsics.checkNotNullParameter(r4, "v");
        super.j(r3, r4, r5, r6);
        r3.x0(0);
        r3.a0(r3.j() + System.currentTimeMillis());
        ((ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class)).m(r3);
        com.yy.hiyo.im.session.model.u r7 = (com.yy.hiyo.im.session.model.u) r3;
        VoiceRoom r8 = r7.q();
        com.yy.framework.core.v r9 = com.yy.framework.core.v.r();
        int r10 = com.yy.framework.core.d.OPEN_LIKE_ME_LIST;
        Integer r0 = r8.like_num;
        Intrinsics.checkNotNullExpressionValue(r0, "voiceRoom.like_num");
        r9.b(r10, r0.intValue());
        com.yy.hiyo.im.session.report.h r11 = com.yy.hiyo.im.session.report.h.a;
        Integer r12 = r8.like_num;
        Intrinsics.checkNotNullExpressionValue(r12, "voiceRoom.like_num");
        r11.a(r7, r12.intValue());
    }

    @Override // com.yy.hiyo.im.session.presenter.f, com.yy.hiyo.im.session.h
    public void m(@NotNull ChatSession<?> r1, @NotNull View r2, int r3, int r4) {
        Intrinsics.checkNotNullParameter(r1, "chatSession");
        Intrinsics.checkNotNullParameter(r2, "v");
        B(r1);
    }

    @Override // com.yy.hiyo.im.session.presenter.f, com.yy.framework.core.t
    public void notify(@NotNull com.yy.framework.core.y r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.NOTIFICATION);
        if (r3.a != com.yy.appbase.notify.a.y0) goto L6;
        Object r4 = r3.b;
        Intrinsics.checkNotNullExpressionValue(r4, CrashHianalyticsData.MESSAGE);
        E(r4);
        return;
    }
}
