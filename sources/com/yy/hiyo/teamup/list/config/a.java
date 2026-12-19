package com.yy.hiyo.teamup.list.config;

import com.yy.hiyo.game.base.bean.GameInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public abstract class a {

    /* JADX INFO: renamed from: com.yy.hiyo.teamup.list.config.a$a, reason: collision with other inner class name */
    public static final class C2351a extends a {

        @NotNull
        private final String a;

        @NotNull
        private final GameInfo b;

        @NotNull
        private final Function0<Unit> c;

        public C2351a(@NotNull String r2, @NotNull GameInfo r3, @NotNull Function0<Unit> r4) {
            Intrinsics.checkNotNullParameter(r2, "roomId");
            Intrinsics.checkNotNullParameter(r3, "currentGameInfo");
            Intrinsics.checkNotNullParameter(r4, "onCreateRoomClicked");
            super(null);
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @NotNull
        public final GameInfo a() {
            return this.b;
        }

        @NotNull
        public final Function0<Unit> b() {
            return this.c;
        }

        @NotNull
        public final String c() {
            return this.a;
        }
    }

    public static final class b extends a {

        @NotNull
        private final String a;

        @NotNull
        private final GameInfo b;

        public b(@NotNull String r2, @NotNull GameInfo r3) {
            Intrinsics.checkNotNullParameter(r2, "roomId");
            Intrinsics.checkNotNullParameter(r3, "currentGameInfo");
            super(null);
            this.a = r2;
            this.b = r3;
        }

        @NotNull
        public final GameInfo a() {
            return this.b;
        }

        @NotNull
        public final String b() {
            return this.a;
        }
    }

    private a() {
    }

    public /* synthetic */ a(DefaultConstructorMarker r1) {
        this();
    }
}
