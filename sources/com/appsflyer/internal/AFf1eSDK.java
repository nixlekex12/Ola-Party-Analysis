package com.appsflyer.internal;

import java.text.ParseException;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata
public interface AFf1eSDK {

    @NotNull
    public static final AFa1wSDK AFa1wSDK = null;

    public static final class AFa1wSDK {
        static final /* synthetic */ AFa1wSDK AFInAppEventType = null;

        static {
            AFInAppEventType = new AFa1wSDK();
        }

        private AFa1wSDK() {
        }
    }

    static {
        AFa1wSDK = AFa1wSDK.AFInAppEventType;
    }

    @NotNull
    Map<String, Object> AFInAppEventParameterName();

    void AFInAppEventType();

    void AFKeystoreWrapper();

    @NotNull
    Map<String, Object> valueOf() throws ParseException;
}
