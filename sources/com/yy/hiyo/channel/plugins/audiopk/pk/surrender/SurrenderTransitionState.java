package com.yy.hiyo.channel.plugins.audiopk.pk.surrender;

import androidx.annotation.Keep;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Keep
abstract class SurrenderTransitionState {

    @Keep
    public static final class None extends SurrenderTransitionState {

        @NotNull
        public static final None INSTANCE = null;

        static {
            INSTANCE = new None();
        }

        private None() {
            super(null);
        }
    }

    @Keep
    public static final class Started extends SurrenderTransitionState {

        @NotNull
        private final String surrenderCid;
        private final long surrenderUid;

        public Started(@NotNull String r2, long r3) {
            Intrinsics.checkNotNullParameter(r2, "surrenderCid");
            super(null);
            this.surrenderCid = r2;
            this.surrenderUid = r3;
        }

        @NotNull
        public final String getSurrenderCid() {
            return this.surrenderCid;
        }

        public final long getSurrenderUid() {
            return this.surrenderUid;
        }
    }

    private SurrenderTransitionState() {
    }

    public /* synthetic */ SurrenderTransitionState(DefaultConstructorMarker r1) {
        this();
    }
}
