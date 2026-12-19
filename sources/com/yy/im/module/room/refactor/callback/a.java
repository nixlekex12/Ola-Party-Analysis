package com.yy.im.module.room.refactor.callback;

import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface a {

    /* JADX INFO: renamed from: com.yy.im.module.room.refactor.callback.a$a, reason: collision with other inner class name */
    public static final class C2620a {
        public static /* synthetic */ void a(a r0, String r1, GameInfo r2, String r3, int r4, int r5, Object r6) {
            if (r6 != null) goto L9;
            if ((r5 & 8) == 0) goto L6;
            r4 = 0;
        L6:
            r0.k6(r1, r2, r3, r4);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onReportGameEvent");
        }
    }

    void Aa();

    int Bd();

    int P4();

    void V3();

    void Vc(@NotNull GameInfo r1, @Nullable String r2, @Nullable String r3, int r4, @NotNull Map<String, ? extends Object> r5);

    void Za(@Nullable GameInfo r1, @Nullable String r2);

    void dd(@Nullable String r1, @Nullable String r2);

    void k6(@Nullable String r1, @Nullable GameInfo r2, @Nullable String r3, int r4);

    void rd(boolean r1);

    void y3();
}
