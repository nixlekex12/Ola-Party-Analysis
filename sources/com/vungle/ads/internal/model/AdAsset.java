package com.vungle.ads.internal.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class AdAsset {

    @NotNull
    private final String adIdentifier;
    private long fileSize;

    @NotNull
    private final FileType fileType;
    private final boolean isRequired;

    @NotNull
    private final String localPath;

    @NotNull
    private final String serverPath;

    @NotNull
    private Status status;

    @Metadata
    public static final enum FileType extends Enum<FileType> {
        private static final /* synthetic */ FileType[] $VALUES = null;
        public static final FileType ASSET = null;
        public static final FileType ZIP = null;

        private static final /* synthetic */ FileType[] $values() {
            return new FileType[]{ZIP, ASSET};
        }

        static {
            ZIP = new FileType("ZIP", 0);
            ASSET = new FileType("ASSET", 1);
            $VALUES = $values();
        }

        private FileType(String r1, int r2) {
            super(r1, r2);
        }

        public static FileType valueOf(String r1) {
            return (FileType) Enum.valueOf(FileType.class, r1);
        }

        public static FileType[] values() {
            return (FileType[]) $VALUES.clone();
        }
    }

    @Metadata
    public static final enum Status extends Enum<Status> {
        private static final /* synthetic */ Status[] $VALUES = null;
        public static final Status DOWNLOAD_FAILED = null;
        public static final Status DOWNLOAD_RUNNING = null;
        public static final Status DOWNLOAD_SUCCESS = null;
        public static final Status NEW = null;
        public static final Status PROCESSED = null;

        private static final /* synthetic */ Status[] $values() {
            return new Status[]{NEW, DOWNLOAD_RUNNING, DOWNLOAD_FAILED, DOWNLOAD_SUCCESS, PROCESSED};
        }

        static {
            NEW = new Status("NEW", 0);
            DOWNLOAD_RUNNING = new Status("DOWNLOAD_RUNNING", 1);
            DOWNLOAD_FAILED = new Status("DOWNLOAD_FAILED", 2);
            DOWNLOAD_SUCCESS = new Status("DOWNLOAD_SUCCESS", 3);
            PROCESSED = new Status("PROCESSED", 4);
            $VALUES = $values();
        }

        private Status(String r1, int r2) {
            super(r1, r2);
        }

        public static Status valueOf(String r1) {
            return (Status) Enum.valueOf(Status.class, r1);
        }

        public static Status[] values() {
            return (Status[]) $VALUES.clone();
        }
    }

    public AdAsset(@NotNull String r2, @NotNull String r3, @NotNull String r4, @NotNull FileType r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r2, "adIdentifier");
        Intrinsics.checkNotNullParameter(r3, "serverPath");
        Intrinsics.checkNotNullParameter(r4, "localPath");
        Intrinsics.checkNotNullParameter(r5, "fileType");
        this.adIdentifier = r2;
        this.serverPath = r3;
        this.localPath = r4;
        this.fileType = r5;
        this.isRequired = r6;
        this.status = Status.NEW;
    }

    public boolean equals(@Nullable Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L30:
        return false;
    L8:
        if (Intrinsics.c(AdAsset.class, r7.getClass()) == false) goto L30;
        AdAsset r8 = (AdAsset) r7;
        if (this.status == r8.status) goto L14;
        return false;
    L14:
        if (this.fileType == r8.fileType) goto L17;
        return false;
    L17:
        if (this.fileSize == r8.fileSize) goto L20;
        return false;
    L20:
        if (this.isRequired == r8.isRequired) goto L23;
        return false;
    L23:
        if (Intrinsics.c(this.adIdentifier, r8.adIdentifier) == true) goto L26;
        return false;
    L26:
        if (Intrinsics.c(this.serverPath, r8.serverPath) == true) goto L29;
        return false;
    L29:
        return Intrinsics.c(this.localPath, r8.localPath);
    }

    @NotNull
    public final String getAdIdentifier() {
        return this.adIdentifier;
    }

    public final long getFileSize() {
        return this.fileSize;
    }

    @NotNull
    public final FileType getFileType() {
        return this.fileType;
    }

    @NotNull
    public final String getLocalPath() {
        return this.localPath;
    }

    @NotNull
    public final String getServerPath() {
        return this.serverPath;
    }

    @NotNull
    public final Status getStatus() {
        return this.status;
    }

    public int hashCode() {
        int r0 = ((((((((this.adIdentifier.hashCode() * 31) + this.serverPath.hashCode()) * 31) + this.localPath.hashCode()) * 31) + this.status.hashCode()) * 31) + this.fileType.hashCode()) * 31;
        long r1 = this.fileSize;
        return ((r0 + ((int) (r1 ^ (r1 >>> 32)))) * 31) + androidx.privacysandbox.ads.adservices.adid.a.a(this.isRequired);
    }

    public final boolean isRequired() {
        return this.isRequired;
    }

    public final void setFileSize(long r1) {
        this.fileSize = r1;
    }

    public final void setStatus(@NotNull Status r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.status = r2;
    }

    @NotNull
    public String toString() {
        return "AdAsset{, adIdentifier='" + this.adIdentifier + "', serverPath='" + this.serverPath + "', localPath='" + this.localPath + "', status=" + this.status + ", fileType=" + this.fileType + ", fileSize=" + this.fileSize + ", isRequired=" + this.isRequired + '}';
    }
}
