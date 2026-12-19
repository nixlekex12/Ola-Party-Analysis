package com.yy.hiyo.wallet.base.floatplay;

import androidx.annotation.UiThread;
import com.yy.hiyo.game.service.callback.t;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import com.yy.webservice.WebEnvSettings;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface c extends com.hgrouter.service.b {

    public static final class a {
        public static /* synthetic */ void a(c r0, e r1, d r2, String r3, int r4, Object r5) {
            if (r5 != null) goto L12;
            if ((r4 & 2) == 0) goto L7;
            r2 = null;
        L7:
            if ((r4 & 4) == 0) goto L9;
            r3 = "";
        L9:
            r0.nC(r1, r2, r3);
            return;
        L12:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startPlay");
        }
    }

    void CN(@NotNull b r1);

    void Ch(@NotNull b r1);

    @UiThread
    void ID(@NotNull String r1);

    void P7(@Nullable t r1);

    boolean W0();

    @NotNull
    PlayState ev(@NotNull String r1);

    void hg(int r1, boolean r2, @Nullable com.yy.base.callback.a<List<ActivityAction>> r3);

    @UiThread
    void nC(@NotNull e r1, @Nullable d r2, @NotNull String r3);

    @UiThread
    void rc(@NotNull String r1);

    void vr(@NotNull WebEnvSettings r1);
}
