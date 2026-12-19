package com.duowan.hiyo.virtualscene;

import com.duowan.hiyo.virtualscene.gamevirtual.GameVirtualScene;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final com.duowan.hiyo.virtualscene.base.b a(@NotNull String r2, @NotNull String r3, @NotNull com.duowan.hiyo.virtualscene.a.b r4) {
            Intrinsics.checkNotNullParameter(r2, "sceneId");
            Intrinsics.checkNotNullParameter(r3, "gameId");
            Intrinsics.checkNotNullParameter(r4, "callback");
            return new GameVirtualScene(r2, r3, r4);
        }
    }

    static {
        a = new a(null);
    }
}
