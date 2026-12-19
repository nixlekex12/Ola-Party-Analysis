package com.yy.hiyo.channel.plugins.audiopk.pk.surrender;

import androidx.annotation.Keep;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Keep
abstract class SurrenderResult {

    @Keep
    public static final class NoSurrender extends SurrenderResult {

        @NotNull
        private final Set<Long> noSurrenderUid;

        public NoSurrender(@NotNull Set<Long> r2) {
            Intrinsics.checkNotNullParameter(r2, "noSurrenderUid");
            super(null);
            this.noSurrenderUid = r2;
        }

        @NotNull
        public final Set<Long> getNoSurrenderUid() {
            return this.noSurrenderUid;
        }
    }

    @Keep
    public static final class None extends SurrenderResult {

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
    public static final class Surrender extends SurrenderResult {

        @NotNull
        public static final Surrender INSTANCE = null;

        static {
            INSTANCE = new Surrender();
        }

        private Surrender() {
            super(null);
        }
    }

    @Keep
    public static final class Unknown extends SurrenderResult {

        @NotNull
        public static final Unknown INSTANCE = null;

        static {
            INSTANCE = new Unknown();
        }

        private Unknown() {
            super(null);
        }
    }

    @Keep
    public static final class Waiting extends SurrenderResult {

        @NotNull
        public static final Waiting INSTANCE = null;

        static {
            INSTANCE = new Waiting();
        }

        private Waiting() {
            super(null);
        }
    }

    private SurrenderResult() {
    }

    public /* synthetic */ SurrenderResult(DefaultConstructorMarker r1) {
        this();
    }
}
