package com.duowan.hiyo.virtualscene.base;

import androidx.annotation.UiThread;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import com.yy.hiyo.game.service.callback.n;
import com.yy.hiyo.game.service.callback.p;
import com.yy.hiyo.game.service.callback.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public interface d extends com.hgrouter.service.b {

    public static final class a {
        public static /* synthetic */ void a(d r1, com.duowan.hiyo.virtualscene.base.bean.b r2, com.duowan.hiyo.virtualscene.base.a r3, t r4, int r5, Object r6) {
            if (r6 != null) goto L12;
            if ((r5 & 2) == 0) goto L7;
            r3 = null;
        L7:
            if ((r5 & 4) == 0) goto L9;
            r4 = null;
        L9:
            r1.wk(r2, r3, r4);
            return;
        L12:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: joinVirtualScene");
        }

        public static /* synthetic */ void b(d r0, String r1, int r2, n r3, int r4, Object r5) {
            if (r5 != null) goto L9;
            if ((r4 & 4) == 0) goto L6;
            r3 = null;
        L6:
            r0.In(r1, r2, r3);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: leaveScene");
        }
    }

    void Ds(@NotNull String r1, @NotNull String r2, @NotNull String r3);

    void Gd(@NotNull String r1, @NotNull com.duowan.hiyo.virtualscene.d r2);

    void In(@NotNull String r1, int r2, @Nullable n r3);

    boolean QG(@NotNull String r1);

    boolean SM();

    void U7(@NotNull String r1);

    void Zn(@NotNull String r1);

    @NotNull
    VirtualSceneModuleData a();

    boolean hm(@NotNull String r1);

    boolean iI(@NotNull String r1);

    boolean ot(@NotNull String r1);

    @Nullable
    p qc(@NotNull String r1);

    void uL(@NotNull String r1, @NotNull com.duowan.hiyo.virtualscene.d r2);

    @UiThread
    void wk(@NotNull com.duowan.hiyo.virtualscene.base.bean.b r1, @Nullable com.duowan.hiyo.virtualscene.base.a r2, @Nullable t r3);

    void yB(@NotNull String r1, @NotNull AppNotifyGameDefine r2);

    boolean zv(@NotNull String r1);
}
