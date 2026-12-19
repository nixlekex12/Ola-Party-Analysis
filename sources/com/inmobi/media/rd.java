package com.inmobi.media;

import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class rd {

    @NotNull
    public final gd a;

    @NotNull
    public final oc b;

    @NotNull
    public final sd c;

    public rd(@NotNull gd r4, @NotNull List<String> r5) {
        Intrinsics.checkNotNullParameter(r4, "telemetryConfigMetaData");
        Intrinsics.checkNotNullParameter(r5, "samplingEvents");
        this.a = r4;
        double r0 = Math.random();
        this.b = new oc(r4, r0, r5);
        this.c = new sd(r4, r0);
    }

    public final int a(@NotNull id r8, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r8, "telemetryEventType");
        Intrinsics.checkNotNullParameter(r9, "eventType");
        int r10 = r8.ordinal();
        if (r10 == 0) goto L10;
        if (r10 != 1) goto L9;
        sd r11 = this.c;
        r11.getClass();
        Intrinsics.checkNotNullParameter(r9, "eventType");
        if (r11.b < r11.a.g) goto L14;
    L15:
        return 0;
    L14:
        fd r12 = fd.a;
        Intrinsics.o("Event is not sampled ", r9);
        return 2;
    L9:
        throw new NoWhenBranchMatchedException();
    L10:
        oc r13 = this.b;
        r13.getClass();
        Intrinsics.checkNotNullParameter(r9, "eventType");
        if (r13.c.contains(r9) == true) goto L13;
        return 1;
    L13:
        if (r13.b >= r13.a.g) goto L15;
        goto L14
    }

    public final boolean a(@NotNull id r6, @NotNull Map<String, ? extends Object> r7, @NotNull String r8) {
        Intrinsics.checkNotNullParameter(r6, "telemetryEventType");
        Intrinsics.checkNotNullParameter(r7, "keyValueMap");
        Intrinsics.checkNotNullParameter(r8, "eventType");
        if (this.a.a == true) goto L6;
        fd r9 = fd.a;
        return false;
    L6:
        int r10 = r6.ordinal();
        if (r10 == 0) goto L12;
        if (r10 != 1) goto L11;
    L39:
        return true;
    L11:
        throw new NoWhenBranchMatchedException();
    L12:
        oc r11 = this.b;
        r11.getClass();
        Intrinsics.checkNotNullParameter(r7, "keyValueMap");
        Intrinsics.checkNotNullParameter(r8, "eventType");
        gd r0 = r11.a;
        if (r0.e == false) goto L19;
        if (r0.f.contains(r8) == true) goto L19;
        String r12 = "Telemetry general events are disabled ";
    L17:
        Intrinsics.o(r12, r8);
        return false;
    L19:
        if ((!r7.isEmpty()) == false) goto L39;
        if (Intrinsics.c(r8, "AssetDownloaded") == false) goto L39;
        if (r7.containsKey("assetType") == false) goto L39;
        if (Intrinsics.c("image", r7.get("assetType")) == false) goto L30;
        if (r11.a.b == true) goto L30;
        fd r13 = fd.a;
        r12 = "Telemetry service is not enabled for assetType image for event";
    L30:
        if (Intrinsics.c("gif", r7.get("assetType")) == false) goto L35;
        if (r11.a.c == true) goto L35;
        fd r14 = fd.a;
        r12 = "Telemetry service is not enabled for assetType gif for event";
    L35:
        if (Intrinsics.c("video", r7.get("assetType")) == false) goto L39;
        if (r11.a.d == true) goto L39;
        fd r15 = fd.a;
        r12 = "Telemetry service is not enabled for assetType video for event";
        goto L17
    }
}
