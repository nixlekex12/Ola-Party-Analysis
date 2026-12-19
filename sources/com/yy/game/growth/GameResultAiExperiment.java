package com.yy.game.growth;

import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.growth.AbsExperiment;
import com.yy.appbase.unifyconfig.config.h5;
import com.yy.base.utils.SystemUtils;
import com.yy.hiyo.annotations.GrowthExperimentCreator;
import com.yy.hiyo.game.base.bean.GameDef;
import com.yy.hiyo.game.framework.bean.EmojiBean;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class GameResultAiExperiment extends AbsExperiment {
    private boolean l;

    @Nullable
    private WeakReference<com.yy.appbase.growth.m> m;

    @GrowthExperimentCreator
    public static final class GameResultAiExperimentCreator extends com.yy.appbase.growth.d {
        public GameResultAiExperimentCreator() {
        }

        @Override // com.yy.appbase.growth.d
        @NotNull
        protected AbsExperiment p() {
            return new GameResultAiExperiment();
        }

        @Override // com.yy.appbase.growth.d
        @Nullable
        protected com.yy.appbase.growth.d.a q() {
            return null;
        }

        @Override // com.yy.appbase.growth.d
        protected boolean s() {
            return true;
        }

        @Override // com.yy.appbase.growth.d
        public boolean t() {
            return true;
        }

        @Override // com.yy.appbase.growth.d
        protected boolean y() {
            return true;
        }
    }

    public GameResultAiExperiment() {
    }

    public static /* synthetic */ void S(GameResultAiExperiment r0, EmojiBean r1, int r2, int r3) {
        Z(r0, r1, r2, r3);
    }

    public static /* synthetic */ void T(GameResultAiExperiment r0) {
        X(r0);
    }

    public static /* synthetic */ void U(GameResultAiExperiment r0, h5 r1, k r2) {
        a0(r0, r1, r2);
    }

    private final void V(h5 r7, GameDef.GameResult r8, int r9, int r10) {
        GameDef.GameResult r0 = GameDef.GameResult.GAME_WIN;
        int r1 = 0;
        if (r8 != r0) goto L7;
        if (r9 == r10) goto L9;
        r1 = 2 + com.yy.appbase.abtest.localab.g.i(2);
    L9:
        boolean r3 = true;
    L10:
        boolean r11 = W(r7, r1, r3);
        com.yy.yylite.commonbase.hiido.a r2 = com.yy.yylite.commonbase.hiido.a.o().d("20023779").p("function_id", "ai_show").p("receive_emoji", String.valueOf(r1 + 1));
        StringBuilder r4 = new StringBuilder();
        r4.append(r9);
        r4.append('-');
        r4.append(r10);
        com.yy.yylite.commonbase.hiido.a r12 = r2.p("current_score", r4.toString());
        String r13 = "1";
        if (r8 != r0) goto L13;
        String r14 = "1";
    L14:
        com.yy.yylite.commonbase.hiido.a r15 = r12.p("is_ai_lose", r14);
        if (r11 == true) goto L18;
        r13 = "0";
    L18:
        com.yy.yylite.commonbase.hiido.i.O(r15.p("is_receive_like", r13));
        return;
    L13:
        r14 = "0";
        goto L14
    L7:
        if (r8 != GameDef.GameResult.GAME_LOSE) goto L9;
        r1 = 1;
        r3 = false;
        goto L10
    }

    private final boolean W(h5 r10, int r11, boolean r12) {
        List r2 = kotlin.text.h.J0(r10.a().a().a(), new String[]{"-"}, false, 0, 6, null);     // Catch: Exception -> L15
        if (r2.size() != 2) goto L13;
        int r3 = Integer.parseInt((String) r2.get(0));     // Catch: Exception -> L15
        int r4 = Integer.parseInt((String) r2.get(1));     // Catch: Exception -> L15
        if (1 > r3) goto L10;
        if (r3 >= r4) goto L10;
        boolean r5 = true;
    L11:
        if (r5 == false) goto L23;
        int r6 = com.yy.appbase.abtest.localab.g.i((r4 - r3) + 1) + r3;     // Catch: Exception -> L15
        EmojiBean r13 = EmojiBean.newBuilder().i(r11).h();     // Catch: Exception -> L15
        Intrinsics.checkNotNullExpressionValue(r13, "newBuilder().id(emojiId).build()");     // Catch: Exception -> L15
        Y(this, 0, r6, r13);     // Catch: Exception -> L15
    L23:
    L17:
        if (r12 == true) goto L19;
    L21:
        return false;
    L19:
        if (com.yy.appbase.abtest.localab.g.i(100) >= r10.a().a().c()) goto L21;
        com.yy.base.taskexecutor.u.X(new m(this), r10.a().a().b());
        return true;
    L10:
        r5 = false;
        goto L11
    L13:
        EmojiBean r14 = EmojiBean.newBuilder().i(r11).h();     // Catch: Exception -> L15
        Intrinsics.checkNotNullExpressionValue(r14, "newBuilder().id(emojiId).build()");     // Catch: Exception -> L15
        Y(this, 0, 1, r14);     // Catch: Exception -> L15
    L15:
        e = move-exception;
        com.yy.base.logger.m.c("GameResultAiPresenter", "sendEmoji error", e, new Object[0]);
        goto L17
    }

    private static final void X(GameResultAiExperiment r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        WeakReference<com.yy.appbase.growth.m> r5 = r4.m;
        if (r5 == null) goto L8;
        com.yy.appbase.growth.m r6 = r5.get();
        if (r6 == null) goto L9;
        r6.u(new o(true, null, 0));
        return;
    L9:
        return;
    }

    private static final void Y(final GameResultAiExperiment r1, final int r2, final int r3, final EmojiBean r4) {
        if (r2 < r3) goto L4;
        return;
    L4:
        com.yy.base.taskexecutor.u.X(new n(r1, r4, r2, r3), 200);
    }

    private static final void Z(GameResultAiExperiment r4, EmojiBean r5, int r6, int r7) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r5, "$emojiBean");
        WeakReference<com.yy.appbase.growth.m> r0 = r4.m;
        if (r0 == null) goto L7;
        com.yy.appbase.growth.m r1 = r0.get();
        if (r1 == null) goto L7;
        r1.u(new o(false, r5, 1));
    L7:
        Y(r4, r6 + 1, r7, r5);
    }

    private static final void a0(GameResultAiExperiment r2, h5 r3, k r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$config");
        Intrinsics.checkNotNullParameter(r4, "$data");
        r2.V(r3, r4.a(), r4.b(), r4.c());
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    public void E(@NotNull Message r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
        int r0 = r5.what;
        if (r0 != com.yy.appbase.growth.l.j) goto L26;
        Object r6 = r5.obj;
        final k r1 = null;
        if ((r6 instanceof com.yy.appbase.growth.f) == false) goto L7;
        com.yy.appbase.growth.f r7 = (com.yy.appbase.growth.f) r6;
    L8:
        if (r7 == null) goto L10;
        Object r2 = r7.b();
    L12:
        if ((r2 instanceof k) == false) goto L14;
        r1 = (k) r2;
    L14:
        if (r1 != null) goto L17;
        return;
    L17:
        if (SystemUtils.r(r1.d()) == true) goto L19;
        return;
    L19:
        if (this.l == false) goto L21;
        return;
    L21:
        this.l = true;
        com.yy.appbase.growth.m r8 = r7.a();
        if (r8 == null) goto L24;
        this.m = new WeakReference(r8);
    L24:
        final h5 r9 = e();
        com.yy.base.taskexecutor.u.X(new l(this, r9, r1), r9.a().a().d());
        return;
    L10:
        r2 = null;
        goto L12
    L7:
        r7 = null;
        goto L8
    L26:
        if (r0 != com.yy.hiyo.game.a.g) goto L31;
        this.l = false;
        return;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    @Nullable
    public Object F(@NotNull Message r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        return null;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    public void G(@NotNull com.yy.framework.core.y r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.NOTIFICATION);
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    protected void I() {
    }
}
