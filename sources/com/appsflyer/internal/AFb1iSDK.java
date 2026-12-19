package com.appsflyer.internal;

import android.app.Activity;
import android.content.Context;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata
public interface AFb1iSDK {

    @NotNull
    public static final AFa1vSDK AFa1vSDK = null;

    public static final class AFa1vSDK {
        private static long AFInAppEventParameterName;
        static final /* synthetic */ AFa1vSDK values = null;

        static {
            values = new AFa1vSDK();
            AFInAppEventParameterName = 500;
        }

        private AFa1vSDK() {
        }

        public static long valueOf() {
            return AFInAppEventParameterName;
        }
    }

    public interface AFa1xSDK {
        void AFInAppEventParameterName(@Nullable Activity r1);

        void AFInAppEventType(@Nullable Context r1);
    }

    static {
        AFa1vSDK = AFa1vSDK.values;
    }

    boolean AFInAppEventParameterName();

    void AFInAppEventType(@NotNull Context r1);

    void valueOf(@NotNull Context r1, @NotNull AFa1xSDK r2);
}
