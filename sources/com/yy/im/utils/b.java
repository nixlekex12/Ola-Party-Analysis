package com.yy.im.utils;

import com.live.party.R;
import com.yy.base.utils.x0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class b {

    @NotNull
    public static final b a = null;

    static {
        a = new b();
    }

    private b() {
    }

    private final String a(boolean r3, String r4) {
        if (r3 == false) goto L5;
        String r5 = x0.l(R.string.tips_game_invite_cancel_self, new Object[]{r4});
        String r6 = "{\n            ResourceUt…el_self, gname)\n        }";
    L6:
        Intrinsics.checkNotNullExpressionValue(r5, r6);
        return r5;
    L5:
        r5 = x0.l(R.string.tips_game_invite_cancel_other, new Object[]{r4});
        r6 = "{\n            ResourceUt…l_other, gname)\n        }";
        goto L6
    }

    private final String b(boolean r3, String r4) {
        if (r3 == false) goto L5;
        String r5 = x0.l(R.string.tips_game_invite_expired_self, new Object[]{r4});
        String r6 = "{\n            ResourceUt…ed_self, gname)\n        }";
    L6:
        Intrinsics.checkNotNullExpressionValue(r5, r6);
        return r5;
    L5:
        r5 = x0.l(R.string.tips_game_invite_expired_other, new Object[]{r4});
        r6 = "{\n            ResourceUt…d_other, gname)\n        }";
        goto L6
    }

    private final String c(boolean r3, String r4) {
        if (r3 == false) goto L5;
        String r5 = x0.l(R.string.tips_game_invite_refuse_self, new Object[]{r4});
        String r6 = "{\n            ResourceUt…se_self, gname)\n        }";
    L6:
        Intrinsics.checkNotNullExpressionValue(r5, r6);
        return r5;
    L5:
        r5 = x0.l(R.string.tips_game_invite_refuse_other, new Object[]{r4});
        r6 = "{\n            ResourceUt…e_other, gname)\n        }";
        goto L6
    }

    @Nullable
    public final String d(int r2, boolean r3, boolean r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "gname");
        if (r2 != 0) goto L5;
        if (r4 == false) goto L16;
    L18:
        return b(r3, r5);
    L16:
        return a(r3, r5);
    L5:
        if (r2 != 1) goto L7;
        if (r4 == true) goto L18;
        return c(r3, r5);
    L7:
        if (r2 == 3) goto L18;
        return "";
    }
}
