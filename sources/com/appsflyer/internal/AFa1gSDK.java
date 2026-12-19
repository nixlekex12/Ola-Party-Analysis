package com.appsflyer.internal;

import android.content.Context;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata
public interface AFa1gSDK {

    @NotNull
    public static final AFa1vSDK AFa1vSDK = null;

    public static final class AFa1vSDK {
        static final /* synthetic */ AFa1vSDK AFKeystoreWrapper = null;

        static {
            AFKeystoreWrapper = new AFa1vSDK();
        }

        private AFa1vSDK() {
        }
    }

    static {
        AFa1vSDK = AFa1vSDK.AFKeystoreWrapper;
    }

    @NotNull
    Map<String, String> AFInAppEventParameterName(@NotNull Context r1);
}
