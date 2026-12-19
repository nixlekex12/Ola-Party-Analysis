package com.appsflyer.internal;

import android.util.Base64;
import java.security.MessageDigest;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata
public class AFc1cSDK {

    @NotNull
    public static String AFInAppEventParameterName;

    @NotNull
    public static final AFa1xSDK AFa1xSDK = null;

    @NotNull
    private static final List<String> afErrorLog = null;

    @Nullable
    private static AFd1ySDK afInfoLog;

    @NotNull
    public static String valueOf;

    @NotNull
    public final kotlin.j AFInAppEventType;

    @NotNull
    private final AFb1dSDK AFKeystoreWrapper;

    @NotNull
    private final kotlin.j afDebugLog;

    @NotNull
    private final AFb1fSDK values;

    @Metadata
    public static final class AFa1xSDK {
        private AFa1xSDK() {
        }

        public /* synthetic */ AFa1xSDK(DefaultConstructorMarker r1) {
            this();
        }

        @JvmName
        @NotNull
        public static List<String> AFInAppEventType() {
            return AFc1cSDK.values();
        }

        @JvmName
        public static void values(@Nullable AFd1ySDK r0) {
            AFc1cSDK.AFInAppEventParameterName(r0);
        }
    }

    public /* synthetic */ class AFa1ySDK {
        public static final /* synthetic */ int[] values = null;

        static {
            int[] r0 = new int[AFd1zSDK.values().length];
            r0[AFd1zSDK.values.ordinal()] = 1;
            r0[AFd1zSDK.valueOf.ordinal()] = 2;
            r0[AFd1zSDK.AFInAppEventParameterName.ordinal()] = 3;
            values = r0;
        }
    }

    static {
        AFa1xSDK = new AFa1xSDK(null);
        valueOf = "https://%scdn-%ssettings.%s/android/v1/%s/settings";
        AFInAppEventParameterName = "https://%scdn-%stestsettings.%s/android/v1/%s/settings";
        afErrorLog = kotlin.collections.r.p(new String[]{"googleplay", "playstore", "googleplaystore"});
    }

    public AFc1cSDK(@NotNull AFb1dSDK r2, @NotNull AFb1fSDK r3) {
        Intrinsics.checkNotNullParameter(r2, "");
        Intrinsics.checkNotNullParameter(r3, "");
        this.AFKeystoreWrapper = r2;
        this.values = r3;
        this.afDebugLog = kotlin.k.b(new AnonymousClass4(this));
        this.AFInAppEventType = kotlin.k.b(new AnonymousClass1(this));
    }

    public static final /* synthetic */ void AFInAppEventParameterName(AFd1ySDK r0) {
        afInfoLog = r0;
    }

    public static final /* synthetic */ AFb1fSDK AFInAppEventType(AFc1cSDK r0) {
        return r0.values;
    }

    @JvmName
    public static boolean AFKeystoreWrapper() {
        if (afInfoLog != null) goto L6;
        return true;
    L6:
        return false;
    }

    public static final /* synthetic */ AFb1dSDK valueOf(AFc1cSDK r0) {
        return r0.AFKeystoreWrapper;
    }

    public static final /* synthetic */ String valueOf(String r3, String r4) {
        StringBuilder r0 = new StringBuilder();
        StringBuilder r1 = new StringBuilder();
        r1.append(r3);
        r1.append(r4);
        String r5 = r1.toString();
        Intrinsics.checkNotNullParameter(r5, "");
        MessageDigest r2 = MessageDigest.getInstance("SHA-256");
        byte[] r6 = r5.getBytes(kotlin.text.b.b);
        Intrinsics.checkNotNullExpressionValue(r6, "");
        byte[] r7 = r2.digest(r6);
        Intrinsics.checkNotNullExpressionValue(r7, "");
        String r8 = Base64.encodeToString(r7, 2);
        Intrinsics.checkNotNullExpressionValue(r8, "");
        String r9 = r8.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(r9, "");
        String r10 = new Regex("[^\\w]+").replace(r9, "").substring(0, 6);
        Intrinsics.checkNotNullExpressionValue(r10, "");
        r0.append(r10);
        r0.append('-');
        return r0.toString();
    }

    public static final void valueOf(@Nullable AFd1ySDK r0) {
        AFa1xSDK.values(r0);
    }

    public static final /* synthetic */ String values(AFc1cSDK r0) {
        return (String) r0.afDebugLog.getValue();
    }

    public static final /* synthetic */ List values() {
        return afErrorLog;
    }

    @JvmName
    @NotNull
    public final String AFInAppEventParameterName() {
        if (AFKeystoreWrapper() == false) goto L5;
        AFd1zSDK r0 = AFd1zSDK.values;
    L6:
        int r1 = AFa1ySDK.values[r0.ordinal()];
        if (r1 != 1) goto L9;
        return "appsflyersdk.com";
    L9:
        if (r1 != 2) goto L11;
        AFd1ySDK r2 = afInfoLog;
        if (r2 == null) goto L18;
        String r3 = r2.AFInAppEventType;
    L19:
        if (r3 != null) goto L21;
        return "";
    L21:
        return r3;
    L18:
        r3 = null;
        goto L19
    L11:
        if (r1 != 3) goto L14;
        return "";
    L14:
        throw new NoWhenBranchMatchedException();
    L5:
        r0 = AFd1zSDK.valueOf;
        goto L6
    }

    @JvmName
    @NotNull
    public final String valueOf() {
        if (AFKeystoreWrapper() == false) goto L5;
        AFd1zSDK r0 = AFd1zSDK.values;
    L6:
        int r1 = AFa1ySDK.values[r0.ordinal()];
        if (r1 == 1) goto L23;
        if (r1 != 2) goto L11;
        AFd1ySDK r2 = afInfoLog;
        if (r2 == null) goto L18;
        String r3 = r2.values;
    L19:
        if (r3 != null) goto L21;
        return "";
    L21:
        return r3;
    L18:
        r3 = null;
        goto L19
    L11:
        if (r1 != 3) goto L14;
        return "";
    L14:
        throw new NoWhenBranchMatchedException();
    L23:
        return (String) this.AFInAppEventType.getValue();
    L5:
        r0 = AFd1zSDK.valueOf;
        goto L6
    }
}
