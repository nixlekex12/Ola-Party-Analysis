package com.vungle.ads.internal.downloader;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.vungle.ads.AnalyticsClient;
import com.vungle.ads.a1;
import com.vungle.ads.internal.model.AdAsset;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class DownloadRequest {

    @NotNull
    private final AdAsset asset;

    @NotNull
    private final AtomicBoolean cancelled;

    @Nullable
    private final String creativeId;

    @Nullable
    private a1 downloadDuration;

    @Nullable
    private final String eventId;

    @Nullable
    private final String placementId;

    @NotNull
    private final Priority priority;

    @Metadata
    public static final enum Priority extends Enum<Priority> {
        private static final /* synthetic */ Priority[] $VALUES = null;
        public static final Priority CRITICAL = null;
        public static final Priority HIGH = null;
        public static final Priority HIGHEST = null;
        public static final Priority LOWEST = null;
        private final int priority;

        private static final /* synthetic */ Priority[] $values() {
            return new Priority[]{CRITICAL, HIGHEST, HIGH, LOWEST};
        }

        static {
            CRITICAL = new Priority("CRITICAL", 0, -2147483647);
            HIGHEST = new Priority("HIGHEST", 1, 0);
            HIGH = new Priority("HIGH", 2, 1);
            LOWEST = new Priority("LOWEST", 3, Integer.MAX_VALUE);
            $VALUES = $values();
        }

        private Priority(String r1, int r2, int r3) {
            super(r1, r2);
            this.priority = r3;
        }

        public static Priority valueOf(String r1) {
            return (Priority) Enum.valueOf(Priority.class, r1);
        }

        public static Priority[] values() {
            return (Priority[]) $VALUES.clone();
        }

        public final int getPriority() {
            return this.priority;
        }
    }

    public DownloadRequest(@NotNull Priority r2, @NotNull AdAsset r3, @Nullable String r4, @Nullable String r5, @Nullable String r6) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.PRIORITY);
        Intrinsics.checkNotNullParameter(r3, "asset");
        this.priority = r2;
        this.asset = r3;
        this.placementId = r4;
        this.creativeId = r5;
        this.eventId = r6;
        this.cancelled = new AtomicBoolean(false);
    }

    public /* synthetic */ DownloadRequest(Priority r8, AdAsset r9, String r10, String r11, String r12, int r13, DefaultConstructorMarker r14) {
        if ((r13 & 4) == 0) goto L5;
        String r4 = null;
    L7:
        if ((r13 & 8) == 0) goto L9;
        String r5 = null;
    L11:
        if ((r13 & 16) == 0) goto L13;
        String r6 = null;
    L14:
        this(r8, r9, r4, r5, r6);
        return;
    L13:
        r6 = r12;
        goto L14
    L9:
        r5 = r11;
        goto L11
    L5:
        r4 = r10;
        goto L7
    }

    public final void cancel() {
        this.cancelled.set(true);
    }

    @NotNull
    public final AdAsset getAsset() {
        return this.asset;
    }

    @Nullable
    public final String getCreativeId() {
        return this.creativeId;
    }

    @Nullable
    public final String getEventId() {
        return this.eventId;
    }

    @Nullable
    public final String getPlacementId() {
        return this.placementId;
    }

    public final int getPriority() {
        return this.priority.getPriority();
    }

    @NotNull
    /* JADX INFO: renamed from: getPriority, reason: collision with other method in class */
    public final Priority m102getPriority() {
        return this.priority;
    }

    public final boolean isCancelled() {
        return this.cancelled.get();
    }

    public final boolean isHtmlTemplate() {
        return Intrinsics.c(this.asset.getAdIdentifier(), "vmURL");
    }

    public final boolean isMainVideo() {
        return Intrinsics.c(this.asset.getAdIdentifier(), "MAIN_VIDEO");
    }

    public final boolean isTemplate() {
        if (this.asset.getFileType() != AdAsset.FileType.ZIP) goto L5;
    L8:
        return true;
    L5:
        if (isHtmlTemplate() == true) goto L8;
        return false;
    }

    public final void startRecord() {
        a1 r0 = new a1(Sdk$SDKMetric.SDKMetricType.TEMPLATE_DOWNLOAD_DURATION_MS);
        this.downloadDuration = r0;
        r0.markStart();
    }

    public final void stopRecord() {
        a1 r1 = this.downloadDuration;
        if (r1 == null) goto L6;
        r1.markEnd();
        AnalyticsClient.INSTANCE.logMetric$vungle_ads_release(r1, this.placementId, this.creativeId, this.eventId, this.asset.getServerPath());
        return;
    }

    @NotNull
    public String toString() {
        return "DownloadRequest{, priority=" + this.priority + ", url='" + this.asset.getServerPath() + "', path='" + this.asset.getLocalPath() + "', cancelled=" + this.cancelled + ", placementId=" + this.placementId + ", creativeId=" + this.creativeId + ", eventId=" + this.eventId + '}';
    }
}
