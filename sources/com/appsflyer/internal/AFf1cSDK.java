package com.appsflyer.internal;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata
public final class AFf1cSDK {

    @JvmField
    @NotNull
    public static final String AFKeystoreWrapper = null;

    @JvmField
    @NotNull
    public static final String AFLogger = null;

    @NotNull
    private static final String AFVersionDeclaration = null;

    @NotNull
    public static final AFa1xSDK AFa1xSDK = null;

    @JvmField
    @NotNull
    public static final String afDebugLog = null;

    @JvmField
    @Nullable
    public static String afErrorLog;

    @JvmField
    @Nullable
    public static String afErrorLogForExcManagerOnly;

    @JvmField
    @Nullable
    public static String afInfoLog;

    @JvmField
    @Nullable
    public static String afRDLog;

    @JvmField
    @Nullable
    public static String afWarnLog;

    @JvmField
    @NotNull
    public static final String valueOf = null;

    @JvmField
    @NotNull
    public static final String values = null;

    @NotNull
    public final AFb1bSDK AFInAppEventParameterName;

    @NotNull
    public final AFf1bSDK AFInAppEventType;

    @Metadata
    public static final class AFa1xSDK {
        private AFa1xSDK() {
        }

        public /* synthetic */ AFa1xSDK(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        AFa1xSDK = new AFa1xSDK(null);
        StringBuilder r0 = new StringBuilder();
        r0.append(AFa1dSDK.AFKeystoreWrapper);
        r0.append("/androidevent?app_id=");
        String r1 = r0.toString();
        AFVersionDeclaration = r1;
        StringBuilder r2 = new StringBuilder("https://%sattr.%s/api/v");
        r2.append(r1);
        valueOf = r2.toString();
        AFKeystoreWrapper = "https://%sadrevenue.%s/api/v2/generic/v6.11.2/android?app_id=";
        StringBuilder r3 = new StringBuilder("https://%sconversions.%s/api/v");
        r3.append(r1);
        values = r3.toString();
        StringBuilder r4 = new StringBuilder("https://%slaunches.%s/api/v");
        r4.append(r1);
        AFLogger = r4.toString();
        StringBuilder r5 = new StringBuilder("https://%sinapps.%s/api/v");
        r5.append(r1);
        afDebugLog = r5.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public AFf1cSDK(@NotNull AFb1bSDK r3) {
        Intrinsics.checkNotNullParameter(r3, "");
        this(r3, null, 2, 0 == true ? 1 : 0);
    }

    @JvmOverloads
    private AFf1cSDK(@NotNull AFb1bSDK r2, @NotNull AFf1bSDK r3) {
        Intrinsics.checkNotNullParameter(r2, "");
        Intrinsics.checkNotNullParameter(r3, "");
        this.AFInAppEventParameterName = r2;
        this.AFInAppEventType = r3;
    }

    public /* synthetic */ AFf1cSDK(AFb1bSDK r1, AFf1bSDK r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = new AFf1dSDK();
    L5:
        this(r1, r2);
    }

    public static String AFInAppEventParameterName(String r1, boolean r2) {
        StringBuilder r0 = new StringBuilder();
        r0.append(r1);
        if (r2 == true) goto L5;
        String r3 = "&buildnumber=6.11.2";
    L6:
        r0.append(r3);
        return r0.toString();
    L5:
        r3 = "";
        goto L6
    }
}
