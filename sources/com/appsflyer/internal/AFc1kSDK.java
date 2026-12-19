package com.appsflyer.internal;

import androidx.annotation.VisibleForTesting;
import com.appsflyer.AppsFlyerLib;
import com.huawei.hms.android.HwBuildEx;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata
public final class AFc1kSDK extends AFb1zSDK {

    @NotNull
    public static final AFa1vSDK AFa1vSDK = null;

    @Metadata
    public static final class AFa1vSDK {
        private AFa1vSDK() {
        }

        public /* synthetic */ AFa1vSDK(DefaultConstructorMarker r1) {
            this();
        }

        static String AFInAppEventParameterName(String r5, String r6, String r7) {
            StringBuilder r0 = new StringBuilder();
            r0.append(String.format(AFc1nSDK.valueOf, new Object[]{AppsFlyerLib.getInstance().getHostPrefix(), AFa1dSDK.AFInAppEventType().getHostName()}));
            r0.append(r5);
            r0.append(r7);
            r0.append("?device_id=");
            r0.append(r6);
            return r0.toString();
        }

        @VisibleForTesting
        public static String AFInAppEventParameterName(@NotNull String r2, @NotNull String r3, @Nullable String r4, @NotNull String r5, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r2, "");
            Intrinsics.checkNotNullParameter(r3, "");
            Intrinsics.checkNotNullParameter(r5, "");
            Intrinsics.checkNotNullParameter(r6, "");
            StringBuilder r7 = new StringBuilder();
            r7.append(r2);
            r7.append(r3);
            return AFb1wSDK.AFInAppEventType(AFb1wSDK.values(new String[]{r6, r4, r7.toString()}), r5);
        }
    }

    static {
        AFa1vSDK = new AFa1vSDK(null);
    }

    private AFc1kSDK(String r7, Map<String, String> r8, byte[] r9, String r10, boolean r11) {
        super(r7, r9, r10, r8, r11);
    }

    /* synthetic */ AFc1kSDK(String r7, Map r8, byte[] r9, String r10, boolean r11, int r12, DefaultConstructorMarker r13) {
        if ((r12 & 4) == 0) goto L5;
        r9 = null;
    L5:
        byte[] r3 = r9;
        if ((r12 & 8) == 0) goto L8;
        r10 = "GET";
    L8:
        String r4 = r10;
        if ((r12 & 16) == 0) goto L11;
        boolean r5 = false;
    L12:
        this(r7, r8, r3, r4, r5);
        return;
    L11:
        r5 = r11;
        goto L12
    }

    @JvmStatic
    @NotNull
    public static final AFc1kSDK AFKeystoreWrapper(@NotNull String r9, @Nullable String r10, @NotNull String r11, @NotNull String r12) {
        Intrinsics.checkNotNullParameter(r9, "");
        Intrinsics.checkNotNullParameter(r11, "");
        Intrinsics.checkNotNullParameter(r12, "");
        String r2 = AFa1vSDK.AFInAppEventParameterName(r9, r10, r11);
        String r1 = String.valueOf(System.currentTimeMillis());
        AFc1kSDK r0 = new AFc1kSDK(r2, j0.k(new Pair[]{kotlin.o.a("Connection", "close"), kotlin.o.a("af_request_epoch_ms", r1), kotlin.o.a("af_sig", AFa1vSDK.AFInAppEventParameterName(r9, r11, r10, r12, r1))}), null, null, false, 28, null);
        r0.AFInAppEventType(HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
        return r0;
    }
}
