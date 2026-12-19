package com.yy.game.main.invite;

import com.live.party.R;
import com.yy.appbase.ui.toast.h;
import com.yy.base.utils.x0;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.game.base.GameNotificationDef;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class a extends k {

    @NotNull
    public static final C0968a a = null;

    /* JADX INFO: renamed from: com.yy.game.main.invite.a$a, reason: collision with other inner class name */
    public static final class C0968a {
        private C0968a() {
        }

        public /* synthetic */ C0968a(DefaultConstructorMarker r1) {
            this();
        }

        public final void a(@NotNull Object r4) {
            Intrinsics.checkNotNullParameter(r4, "code");
            if (Intrinsics.c(r4, 1011) == false) goto L7;
        L4:
            h.c(x0.k(R.string.game_maintening), 1);
            z r5 = z.i();
            int r0 = GameNotificationDef.GAME_MAINTAINING;
        L5:
            r5.l(y.a(r0));
            return;
        L7:
            if (Intrinsics.c(r4, 1010) == true) goto L4;
            if (Intrinsics.c(r4, 1001) == false) goto L13;
            h.c(x0.k(R.string.nogame_matchfail_tip), 1);
            r5 = z.i();
            r0 = GameNotificationDef.GAME_MATCH_NOT_HAVE;
            goto L5
        }
    }

    static {
        a = new C0968a(null);
    }

    public a(@Nullable m r1) {
        super(r1);
    }
}
