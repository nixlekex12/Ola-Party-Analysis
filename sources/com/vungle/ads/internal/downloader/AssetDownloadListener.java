package com.vungle.ads.internal.downloader;

import java.io.File;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public interface AssetDownloadListener {

    @Metadata
    public static final class DownloadError {

        @NotNull
        public static final a Companion = null;

        @NotNull
        private final Throwable cause;

        @ErrorReason
        private final int reason;
        private final int serverCode;

        @Metadata
        @Retention(RetentionPolicy.RUNTIME)
        public @interface ErrorReason {

            @NotNull
            public static final a Companion = null;

            @Metadata
            public static final class a {
                static final /* synthetic */ a $$INSTANCE = null;
                private static int CONNECTION_ERROR;
                private static int DISK_ERROR;
                private static int FILE_NOT_FOUND_ERROR;
                private static int INTERNAL_ERROR;
                private static int REQUEST_ERROR;

                static {
                    $$INSTANCE = new a();
                    REQUEST_ERROR = 1;
                    DISK_ERROR = 2;
                    FILE_NOT_FOUND_ERROR = 3;
                    INTERNAL_ERROR = 4;
                }

                private a() {
                }

                public final int getCONNECTION_ERROR() {
                    return CONNECTION_ERROR;
                }

                public final int getDISK_ERROR() {
                    return DISK_ERROR;
                }

                public final int getFILE_NOT_FOUND_ERROR() {
                    return FILE_NOT_FOUND_ERROR;
                }

                public final int getINTERNAL_ERROR() {
                    return INTERNAL_ERROR;
                }

                public final int getREQUEST_ERROR() {
                    return REQUEST_ERROR;
                }

                public final void setCONNECTION_ERROR(int r1) {
                    CONNECTION_ERROR = r1;
                }

                public final void setDISK_ERROR(int r1) {
                    DISK_ERROR = r1;
                }

                public final void setFILE_NOT_FOUND_ERROR(int r1) {
                    FILE_NOT_FOUND_ERROR = r1;
                }

                public final void setINTERNAL_ERROR(int r1) {
                    INTERNAL_ERROR = r1;
                }

                public final void setREQUEST_ERROR(int r1) {
                    REQUEST_ERROR = r1;
                }
            }

            static {
                Companion = a.$$INSTANCE;
            }
        }

        @Metadata
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker r1) {
                this();
            }
        }

        static {
            Companion = new a(null);
        }

        public DownloadError(int r2, @NotNull Throwable r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "cause");
            this.serverCode = r2;
            this.cause = r3;
            this.reason = r4;
        }

        @NotNull
        public final Throwable getCause() {
            return this.cause;
        }

        public final int getReason() {
            return this.reason;
        }

        public final int getServerCode() {
            return this.serverCode;
        }
    }

    @Metadata
    public static final class Progress {

        @NotNull
        public static final a Companion = null;
        private int progressPercent;
        private long sizeBytes;
        private long startBytes;
        private int status;
        private long timestampDownloadStart;

        @Metadata
        @Retention(RetentionPolicy.RUNTIME)
        public @interface ProgressStatus {

            @NotNull
            public static final a Companion = null;

            @Metadata
            public static final class a {
                static final /* synthetic */ a $$INSTANCE = null;
                private static int CANCELLED;
                private static int DONE;
                private static int ERROR;
                private static int IN_PROGRESS;
                private static int LOST_CONNECTION;
                private static int PAUSED;
                private static int STARTED;
                private static int STATE_CHANGED;

                static {
                    $$INSTANCE = new a();
                    IN_PROGRESS = 1;
                    PAUSED = 2;
                    CANCELLED = 3;
                    DONE = 4;
                    LOST_CONNECTION = 5;
                    STATE_CHANGED = 6;
                    ERROR = 7;
                }

                private a() {
                }

                public final int getCANCELLED() {
                    return CANCELLED;
                }

                public final int getDONE() {
                    return DONE;
                }

                public final int getERROR() {
                    return ERROR;
                }

                public final int getIN_PROGRESS() {
                    return IN_PROGRESS;
                }

                public final int getLOST_CONNECTION() {
                    return LOST_CONNECTION;
                }

                public final int getPAUSED() {
                    return PAUSED;
                }

                public final int getSTARTED() {
                    return STARTED;
                }

                public final int getSTATE_CHANGED() {
                    return STATE_CHANGED;
                }

                public final void setCANCELLED(int r1) {
                    CANCELLED = r1;
                }

                public final void setDONE(int r1) {
                    DONE = r1;
                }

                public final void setERROR(int r1) {
                    ERROR = r1;
                }

                public final void setIN_PROGRESS(int r1) {
                    IN_PROGRESS = r1;
                }

                public final void setLOST_CONNECTION(int r1) {
                    LOST_CONNECTION = r1;
                }

                public final void setPAUSED(int r1) {
                    PAUSED = r1;
                }

                public final void setSTARTED(int r1) {
                    STARTED = r1;
                }

                public final void setSTATE_CHANGED(int r1) {
                    STATE_CHANGED = r1;
                }
            }

            static {
                Companion = a.$$INSTANCE;
            }
        }

        @Metadata
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker r1) {
                this();
            }

            @NotNull
            public final Progress copy(@NotNull Progress r4) {
                Intrinsics.checkNotNullParameter(r4, "progress");
                Progress r0 = new Progress();
                r0.setStatus(r4.getStatus());
                r0.setProgressPercent(r4.getProgressPercent());
                r0.setTimestampDownloadStart(r4.getTimestampDownloadStart());
                r0.setSizeBytes(r4.getSizeBytes());
                r0.setStartBytes(r4.getStartBytes());
                return r0;
            }
        }

        static {
            Companion = new a(null);
        }

        public Progress() {
        }

        @ProgressStatus
        public static /* synthetic */ void getStatus$annotations() {
        }

        public final int getProgressPercent() {
            return this.progressPercent;
        }

        public final long getSizeBytes() {
            return this.sizeBytes;
        }

        public final long getStartBytes() {
            return this.startBytes;
        }

        public final int getStatus() {
            return this.status;
        }

        public final long getTimestampDownloadStart() {
            return this.timestampDownloadStart;
        }

        public final void setProgressPercent(int r1) {
            this.progressPercent = r1;
        }

        public final void setSizeBytes(long r1) {
            this.sizeBytes = r1;
        }

        public final void setStartBytes(long r1) {
            this.startBytes = r1;
        }

        public final void setStatus(int r1) {
            this.status = r1;
        }

        public final void setTimestampDownloadStart(long r1) {
            this.timestampDownloadStart = r1;
        }
    }

    void onError(@Nullable DownloadError r1, @NotNull DownloadRequest r2);

    void onSuccess(@NotNull File r1, @NotNull DownloadRequest r2);
}
