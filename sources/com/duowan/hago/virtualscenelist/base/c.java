package com.duowan.hago.virtualscenelist.base;

import com.duowan.hago.virtualscenelist.base.data.VirtualSceneListData;
import com.yy.hiyo.game.base.bean.GameInfo;
import net.ihago.money.api.theme3d.GetThemesRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public interface c extends com.hgrouter.service.b {

    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(c r0, com.yy.appbase.callback.b r1, String r2, boolean r3, int r4, Object r5) {
            if (r5 != null) goto L12;
            if ((r4 & 1) == 0) goto L7;
            r1 = null;
        L7:
            if ((r4 & 4) == 0) goto L9;
            r3 = true;
        L9:
            r0.GI(r1, r2, r3);
            return;
        L12:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchVirtualSceneList");
        }
    }

    void GI(@Nullable com.yy.appbase.callback.b<GetThemesRes> r1, @Nullable String r2, boolean r3);

    @NotNull
    VirtualSceneListData a();

    void bG();

    @NotNull
    String dq(@NotNull String r1);

    @Nullable
    GameInfo em(@NotNull String r1);

    void ie(@NotNull String r1, @Nullable com.yy.appbase.callback.b<String> r2);

    @NotNull
    String rF(@NotNull String r1);
}
