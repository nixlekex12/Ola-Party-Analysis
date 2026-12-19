package com.yy.hiyo.wallet.floatplay.handler;

import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.wallet.base.floatplay.FloatPlayType;
import com.yy.hiyo.wallet.floatplay.game.GamePlayHandler;
import com.yy.hiyo.wallet.floatplay.game_window.GameWindowPlayHandler;
import com.yy.hiyo.wallet.floatplay.web.WebPlayHandler;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class h {

    @NotNull
    public static final a a = null;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.wallet.floatplay.handler.h$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C2479a {
            public static final /* synthetic */ int[] a = null;

            static {
                int[] r0 = new int[FloatPlayType.values().length];
                r0[FloatPlayType.GAME.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
            L11:
                r0[FloatPlayType.GAME_WINDOW.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
            L15:
                r0[FloatPlayType.Web.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
            L6:
                a = r0;
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final f a(@NotNull ViewGroup r3, @NotNull com.yy.hiyo.wallet.base.floatplay.a r4, @NotNull g r5) {
            Intrinsics.checkNotNullParameter(r3, "container");
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.PARAM);
            Intrinsics.checkNotNullParameter(r5, "handlerCallback");
            int r0 = C2479a.a[r4.l().ordinal()];
            if (r0 == 1) goto L13;
            if (r0 == 2) goto L15;
            if (r0 != 3) goto L10;
            return new WebPlayHandler(r3, r4, r5);
        L10:
            throw new IllegalArgumentException("invalid playType " + r4.l() + ", " + r4.i());
        L15:
            return new GameWindowPlayHandler(r3, r4, r5);
        L13:
            return new GamePlayHandler(r3, r4, r5);
        }
    }

    static {
        a = new a(null);
    }
}
