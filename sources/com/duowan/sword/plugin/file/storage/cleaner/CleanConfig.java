package com.duowan.sword.plugin.file.storage.cleaner;

import com.duowan.sword.plugin.KeepNotProguard;
import com.duowan.sword.plugin.PluginConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@KeepNotProguard
@Metadata
public final class CleanConfig extends PluginConfig {
    private boolean foreground;

    @NotNull
    private List<FileStorageConfig> storageItems;

    @KeepNotProguard
    @Metadata
    public static final class FileStorageConfig {

        @NotNull
        private String dirName;
        private int expiredDays;
        private long maxSize;
        private int maxSubFile;
        private int rootDir;
        private boolean skipSubDir;

        public FileStorageConfig() {
            this(0, null, 0, 0, 0, false, 63, null);
        }

        public FileStorageConfig(int r2, @NotNull String r3, int r4, long r5, int r7, boolean r8) {
            Intrinsics.checkNotNullParameter(r3, "dirName");
            this.rootDir = r2;
            this.dirName = r3;
            this.expiredDays = r4;
            this.maxSize = r5;
            this.maxSubFile = r7;
            this.skipSubDir = r8;
        }

        public /* synthetic */ FileStorageConfig(int r6, String r7, int r8, long r9, int r11, boolean r12, int r13, DefaultConstructorMarker r14) {
            int r0 = 0;
            if ((r13 & 1) == 0) goto L5;
            int r15 = 0;
        L7:
            if ((r13 & 2) == 0) goto L9;
            r7 = "";
        L9:
            String r1 = r7;
            if ((r13 & 4) == 0) goto L12;
            int r2 = 1;
        L14:
            if ((r13 & 8) == 0) goto L16;
            r9 = 0;
        L16:
            long r3 = r9;
            if ((r13 & 16) != 0) goto L21;
            r0 = r11;
        L21:
            if ((r13 & 32) == 0) goto L23;
            boolean r16 = true;
        L24:
            this(r15, r1, r2, r3, r0, r16);
            return;
        L23:
            r16 = r12;
            goto L24
        L12:
            r2 = r8;
            goto L14
        L5:
            r15 = r6;
            goto L7
        }

        public static /* synthetic */ FileStorageConfig copy$default(FileStorageConfig r5, int r6, String r7, int r8, long r9, int r11, boolean r12, int r13, Object r14) {
            if ((r13 & 1) == 0) goto L6;
            r6 = r5.rootDir;
        L6:
            if ((r13 & 2) == 0) goto L8;
            r7 = r5.dirName;
        L8:
            String r15 = r7;
            if ((r13 & 4) == 0) goto L11;
            r8 = r5.expiredDays;
        L11:
            int r0 = r8;
            if ((r13 & 8) == 0) goto L14;
            r9 = r5.maxSize;
        L14:
            long r1 = r9;
            if ((r13 & 16) == 0) goto L17;
            r11 = r5.maxSubFile;
        L17:
            int r3 = r11;
            if ((r13 & 32) == 0) goto L20;
            r12 = r5.skipSubDir;
        L20:
            int r10 = r6;
            return r5.copy(r10, r15, r0, r1, r3, r12);
        }

        public final int component1() {
            return this.rootDir;
        }

        @NotNull
        public final String component2() {
            return this.dirName;
        }

        public final int component3() {
            return this.expiredDays;
        }

        public final long component4() {
            return this.maxSize;
        }

        public final int component5() {
            return this.maxSubFile;
        }

        public final boolean component6() {
            return this.skipSubDir;
        }

        @NotNull
        public final FileStorageConfig copy(int r10, @NotNull String r11, int r12, long r13, int r15, boolean r16) {
            Intrinsics.checkNotNullParameter(r11, "dirName");
            return new FileStorageConfig(r10, r11, r12, r13, r15, r16);
        }

        public boolean equals(@Nullable Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if ((r8 instanceof FileStorageConfig) == true) goto L8;
            return false;
        L8:
            FileStorageConfig r9 = (FileStorageConfig) r8;
            if (this.rootDir == r9.rootDir) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.dirName, r9.dirName) == true) goto L15;
            return false;
        L15:
            if (this.expiredDays == r9.expiredDays) goto L18;
            return false;
        L18:
            if (this.maxSize == r9.maxSize) goto L21;
            return false;
        L21:
            if (this.maxSubFile == r9.maxSubFile) goto L24;
            return false;
        L24:
            if (this.skipSubDir == r9.skipSubDir) goto L26;
            return false;
        L26:
            return true;
        }

        @NotNull
        public final String getDirName() {
            return this.dirName;
        }

        public final int getExpiredDays() {
            return this.expiredDays;
        }

        public final long getMaxSize() {
            return this.maxSize;
        }

        public final int getMaxSubFile() {
            return this.maxSubFile;
        }

        public final int getRootDir() {
            return this.rootDir;
        }

        public final boolean getSkipSubDir() {
            return this.skipSubDir;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [int] */
        /* JADX WARN: Type inference failed for: r1v7, types: [int] */
        /* JADX WARN: Type inference failed for: r1v8 */
        /* JADX WARN: Type inference failed for: r1v9 */
        public int hashCode() {
            int r0 = ((((((((this.rootDir * 31) + this.dirName.hashCode()) * 31) + this.expiredDays) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.maxSize)) * 31) + this.maxSubFile) * 31;
            boolean r1 = this.skipSubDir;
            ?? r2 = r1;
            if (r1 == false) goto L6;
            r2 = 1;
        L6:
            return r0 + r2;
        }

        public final void setDirName(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.dirName = r2;
        }

        public final void setExpiredDays(int r1) {
            this.expiredDays = r1;
        }

        public final void setMaxSize(long r1) {
            this.maxSize = r1;
        }

        public final void setMaxSubFile(int r1) {
            this.maxSubFile = r1;
        }

        public final void setRootDir(int r1) {
            this.rootDir = r1;
        }

        public final void setSkipSubDir(boolean r1) {
            this.skipSubDir = r1;
        }

        @NotNull
        public String toString() {
            return "FileStorageConfig(rootDir=" + this.rootDir + ", dirName=" + this.dirName + ", expiredDays=" + this.expiredDays + ", maxSize=" + this.maxSize + ", maxSubFile=" + this.maxSubFile + ", skipSubDir=" + this.skipSubDir + ")";
        }
    }

    public CleanConfig() {
        this.storageItems = r.m();
    }

    public final boolean getForeground() {
        return this.foreground;
    }

    @NotNull
    public final List<FileStorageConfig> getStorageItems() {
        return this.storageItems;
    }

    public final void setForeground(boolean r1) {
        this.foreground = r1;
    }

    public final void setStorageItems(@NotNull List<FileStorageConfig> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.storageItems = r2;
    }
}
