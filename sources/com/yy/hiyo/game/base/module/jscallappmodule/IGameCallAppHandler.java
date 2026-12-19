package com.yy.hiyo.game.base.module.jscallappmodule;

import com.yy.appbase.service.cocosproxy.CocosProxyType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface IGameCallAppHandler {

    public static final class DefaultImpls {
        public static int getPriority(@NotNull IGameCallAppHandler r0) {
            return -1;
        }

        public static boolean isBypass(@NotNull IGameCallAppHandler r0) {
            return false;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface HandlerPriority {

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

    <E> void callApp(E r1, @NotNull IComGameCallAppCallBack r2);

    @Nullable
    CocosProxyType getEvent();

    @Nullable
    CocosProxyType getEventCallback();

    int getPriority();

    @NotNull
    String getType();

    @Nullable
    String getTypeCallback();

    boolean isBypass();
}
