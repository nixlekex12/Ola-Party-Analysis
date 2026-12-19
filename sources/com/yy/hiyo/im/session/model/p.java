package com.yy.hiyo.im.session.model;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.live.party.R;
import com.yy.appbase.im.SessionUnread;
import com.yy.appbase.kvomodule.module.ImModule;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.x0;
import com.yy.hiyo.im.session.ImModuleData;
import com.yy.hiyo.im.session.base.data.GameHistoryData;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class p extends ChatSession<o> {

    @NotNull
    public static final a X = null;

    @NotNull
    private final o V;

    @Nullable
    private com.yy.base.event.kvo.helper.a W;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        X = new a(null);
    }

    public p(@NotNull o r2) {
        Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
        super(20, r2);
        this.V = r2;
        com.yy.base.event.kvo.helper.a r3 = this.W;
        if (r3 == null) goto L6;
        r3.d(((com.yy.hiyo.im.session.base.service.c) ServiceManagerProxy.getService(com.yy.hiyo.im.session.base.service.c.class)).Zi());
        return;
    }

    @Override // com.yy.hiyo.im.session.model.ChatSession
    public void I() {
        if (this.W != null) goto L5;
        this.W = new com.yy.base.event.kvo.helper.a(this);
    L5:
        List<String> r0 = q().a();
        w0(true);
        int r2 = 2;
        T(2);
        v0(x0.k(R.string.tip_im_session_game_play_together));
        o0("-13");
        u0(System.currentTimeMillis());
        l0(System.currentTimeMillis());
        y0(0);
        if (r0 != null) goto L8;
    L11:
        boolean r4 = true;
    L13:
        if (r4 == true) goto L19;
        ArrayList r5 = new ArrayList();
        r5.addAll(r0);
        r5.add("https://o-static.ihago.net/hgx/f13716fe5d74141acb6df5ae077a945a/20230830113303.png");
        if (r5.size() > 1) goto L18;
        r2 = 0;
    L18:
        T(r2);
        U(r5);
    L20:
        com.yy.base.event.kvo.e r1 = com.yy.appbase.kvomodule.e.k(ImModule.class);
        if ((r1 instanceof ImModuleData) == false) goto L23;
        ImModuleData r3 = (ImModuleData) r1;
    L24:
        if (r3 == null) goto L29;
        com.yy.base.event.kvo.helper.a r6 = this.W;
        if (r6 == null) goto L30;
        r6.d(r3.mGameHistorySessionUnread);
        return;
    L30:
        return;
    L29:
        return;
    L23:
        r3 = null;
        goto L24
    L19:
        T(0);
        U(kotlin.collections.r.g(new String[]{"https://o-static.ihago.net/hgx/f13716fe5d74141acb6df5ae077a945a/20230830113303.png"}));
        goto L20
    L8:
        if (r0.isEmpty() == true) goto L11;
        r4 = false;
        goto L13
    }

    @KvoMethodAnnotation(name = "count", sourceClass = SessionUnread.class)
    public final void onUnReadChange(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        Object r5 = r4.n(0);
        Intrinsics.checkNotNullExpressionValue(r5, "event.caseNewValue(0)");
        int r6 = ((Number) r5).intValue();
        com.yy.base.logger.m.l("GameHistoryEntranceSession", "sender:%s", new Object[]{Integer.valueOf(r6)});
        x0(r6);
    }

    @KvoMethodAnnotation(name = "kvo_play_online", sourceClass = GameHistoryData.class)
    public final void updateGamePlayTogetherOnlineNum(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "kvoEventIntent");
        t0(x0.l(R.string.tip_im_session_game_play_together_online_num, new Object[]{(Integer) r3.o()}));
    }
}
