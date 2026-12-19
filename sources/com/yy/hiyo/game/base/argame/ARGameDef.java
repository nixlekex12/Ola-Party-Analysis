package com.yy.hiyo.game.base.argame;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class ARGameDef {

    @Retention(RetentionPolicy.RUNTIME)
    public @interface CenterCrop {

        @NotNull
        public static final Companion Companion = null;

        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = null;

            static {
                $$INSTANCE = new Companion();
            }

            private Companion() {
            }
        }

        static {
            Companion = Companion.$$INSTANCE;
        }
    }

    @Retention(RetentionPolicy.CLASS)
    @kotlin.annotation.Retention
    public @interface InnerMode {

        @NotNull
        public static final Companion Companion = null;

        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = null;

            static {
                $$INSTANCE = new Companion();
            }

            private Companion() {
            }
        }

        static {
            Companion = Companion.$$INSTANCE;
        }
    }

    @Retention(RetentionPolicy.RUNTIME)
    public @interface SingleCrop {

        @NotNull
        public static final Companion Companion = null;

        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = null;

            static {
                $$INSTANCE = new Companion();
            }

            private Companion() {
            }
        }

        static {
            Companion = Companion.$$INSTANCE;
        }
    }

    public ARGameDef() {
    }
}
