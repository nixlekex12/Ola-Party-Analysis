package com.duowan.sword.plugin.file.storage.monitor;

import com.duowan.sword.plugin.KeepNotProguard;
import com.duowan.sword.plugin.PluginConfig;
import com.huawei.hms.android.HwBuildEx;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes2.dex */
@KeepNotProguard
@Metadata
public final class MonitorConfig extends PluginConfig {

    @NotNull
    public static final a Companion = null;
    private boolean enableInLowPhone;

    @NotNull
    private FullReportConfig fullReportConfig;

    @NotNull
    private InspectConfig inspectConfig;

    @NotNull
    private Whitelist whitelist;

    @KeepNotProguard
    @Metadata
    public static final class FullReportConfig {
        private int depth;
        private boolean dirIgnoreMinSizeLimit;
        private boolean enable;
        private long fileMinSize;
        private boolean onlyReportDir;

        public FullReportConfig() {
            this(false, 0, false, false, 0, 31, null);
        }

        public FullReportConfig(boolean r1, long r2, boolean r4, boolean r5, int r6) {
            this.enable = r1;
            this.fileMinSize = r2;
            this.onlyReportDir = r4;
            this.dirIgnoreMinSizeLimit = r5;
            this.depth = r6;
        }

        public /* synthetic */ FullReportConfig(boolean r5, long r6, boolean r8, boolean r9, int r10, int r11, DefaultConstructorMarker r12) {
            boolean r0 = false;
            if ((r11 & 1) == 0) goto L5;
            boolean r13 = false;
        L7:
            if ((r11 & 2) == 0) goto L9;
            r6 = 512000;
        L9:
            long r1 = r6;
            if ((r11 & 4) != 0) goto L14;
            r0 = r8;
        L14:
            if ((r11 & 8) == 0) goto L16;
            boolean r3 = true;
        L18:
            if ((r11 & 16) == 0) goto L20;
            int r14 = 4;
        L21:
            this(r13, r1, r0, r3, r14);
            return;
        L20:
            r14 = r10;
            goto L21
        L16:
            r3 = r9;
            goto L18
        L5:
            r13 = r5;
            goto L7
        }

        public static /* synthetic */ FullReportConfig copy$default(FullReportConfig r4, boolean r5, long r6, boolean r8, boolean r9, int r10, int r11, Object r12) {
            if ((r11 & 1) == 0) goto L6;
            r5 = r4.enable;
        L6:
            if ((r11 & 2) == 0) goto L8;
            r6 = r4.fileMinSize;
        L8:
            long r0 = r6;
            if ((r11 & 4) == 0) goto L11;
            r8 = r4.onlyReportDir;
        L11:
            boolean r13 = r8;
            if ((r11 & 8) == 0) goto L14;
            r9 = r4.dirIgnoreMinSizeLimit;
        L14:
            boolean r2 = r9;
            if ((r11 & 16) == 0) goto L17;
            r10 = r4.depth;
        L17:
            boolean r7 = r5;
            return r4.copy(r7, r0, r13, r2, r10);
        }

        public final boolean component1() {
            return this.enable;
        }

        public final long component2() {
            return this.fileMinSize;
        }

        public final boolean component3() {
            return this.onlyReportDir;
        }

        public final boolean component4() {
            return this.dirIgnoreMinSizeLimit;
        }

        public final int component5() {
            return this.depth;
        }

        @NotNull
        public final FullReportConfig copy(boolean r9, long r10, boolean r12, boolean r13, int r14) {
            return new FullReportConfig(r9, r10, r12, r13, r14);
        }

        public boolean equals(@Nullable Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if ((r8 instanceof FullReportConfig) == true) goto L8;
            return false;
        L8:
            FullReportConfig r9 = (FullReportConfig) r8;
            if (this.enable == r9.enable) goto L12;
            return false;
        L12:
            if (this.fileMinSize == r9.fileMinSize) goto L15;
            return false;
        L15:
            if (this.onlyReportDir == r9.onlyReportDir) goto L18;
            return false;
        L18:
            if (this.dirIgnoreMinSizeLimit == r9.dirIgnoreMinSizeLimit) goto L21;
            return false;
        L21:
            if (this.depth == r9.depth) goto L23;
            return false;
        L23:
            return true;
        }

        public final int getDepth() {
            return this.depth;
        }

        public final boolean getDirIgnoreMinSizeLimit() {
            return this.dirIgnoreMinSizeLimit;
        }

        public final boolean getEnable() {
            return this.enable;
        }

        public final long getFileMinSize() {
            return this.fileMinSize;
        }

        public final boolean getOnlyReportDir() {
            return this.onlyReportDir;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v10 */
        /* JADX WARN: Type inference failed for: r0v11 */
        /* JADX WARN: Type inference failed for: r0v5, types: [int] */
        /* JADX WARN: Type inference failed for: r0v7, types: [int] */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v3 */
        /* JADX WARN: Type inference failed for: r2v3, types: [int] */
        /* JADX WARN: Type inference failed for: r2v5 */
        /* JADX WARN: Type inference failed for: r2v6 */
        public int hashCode() {
            boolean r0 = this.enable;
            ?? r1 = 1;
            ?? r2 = r0;
            if (r0 == false) goto L5;
            r2 = 1;
        L5:
            int r3 = ((r2 * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.fileMinSize)) * 31;
            boolean r4 = this.onlyReportDir;
            ?? r5 = r4;
            if (r4 == false) goto L8;
            r5 = 1;
        L8:
            int r6 = (r3 + r5) * 31;
            boolean r7 = this.dirIgnoreMinSizeLimit;
            if (r7 == true) goto L13;
            r1 = r7;
        L13:
            return ((r6 + r1) * 31) + this.depth;
        }

        public final void setDepth(int r1) {
            this.depth = r1;
        }

        public final void setDirIgnoreMinSizeLimit(boolean r1) {
            this.dirIgnoreMinSizeLimit = r1;
        }

        public final void setEnable(boolean r1) {
            this.enable = r1;
        }

        public final void setFileMinSize(long r1) {
            this.fileMinSize = r1;
        }

        public final void setOnlyReportDir(boolean r1) {
            this.onlyReportDir = r1;
        }

        @NotNull
        public String toString() {
            return "FullReportConfig(enable=" + this.enable + ", fileMinSize=" + this.fileMinSize + ", onlyReportDir=" + this.onlyReportDir + ", dirIgnoreMinSizeLimit=" + this.dirIgnoreMinSizeLimit + ", depth=" + this.depth + ")";
        }
    }

    @KeepNotProguard
    @Metadata
    public static final class InspectConfig {
        private boolean checkEmptyFile;
        private int depth;
        private boolean dirIgnoreMinSizeLimit;
        private boolean enable;
        private long endLevelFileMaxSize;
        private int endLevelSubFileMaxNum;
        private long fileMaxSize;
        private long fileMinSize;
        private boolean onlyReportDir;
        private long singleFileMaxSize;

        @NotNull
        private List<String> skipBigFileSuffix;

        @NotNull
        private List<String> skipEmptyFileSuffix;
        private int subFileMaxNum;

        public InspectConfig() {
            this(false, 0, 0, 0, 0, 0, false, null, null, 0, false, false, 0, 8191, null);
        }

        public InspectConfig(boolean r6, int r7, long r8, int r10, long r11, long r13, boolean r15, @NotNull List<String> r16, @NotNull List<String> r17, long r18, boolean r20, boolean r21, int r22) {
            Intrinsics.checkNotNullParameter(r16, "skipEmptyFileSuffix");
            Intrinsics.checkNotNullParameter(r17, "skipBigFileSuffix");
            this.enable = r6;
            this.subFileMaxNum = r7;
            this.fileMaxSize = r8;
            this.endLevelSubFileMaxNum = r10;
            this.endLevelFileMaxSize = r11;
            this.singleFileMaxSize = r13;
            this.checkEmptyFile = r15;
            this.skipEmptyFileSuffix = r16;
            this.skipBigFileSuffix = r17;
            this.fileMinSize = r18;
            this.onlyReportDir = r20;
            this.dirIgnoreMinSizeLimit = r21;
            this.depth = r22;
        }

        public /* synthetic */ InspectConfig(boolean r18, int r19, long r20, int r22, long r23, long r25, boolean r27, List r28, List r29, long r30, boolean r32, boolean r33, int r34, int r35, DefaultConstructorMarker r36) {
            boolean r2 = false;
            if ((r35 & 1) == 0) goto L5;
            boolean r1 = false;
        L7:
            if ((r35 & 2) == 0) goto L9;
            int r3 = HwBuildEx.VersionCodes.CUR_DEVELOPMENT;
        L11:
            if ((r35 & 4) == 0) goto L13;
            long r4 = 2147483648L;
        L15:
            if ((r35 & 8) == 0) goto L17;
            int r6 = 1000;
        L19:
            if ((r35 & 16) == 0) goto L21;
            long r7 = 209715200;
        L23:
            if ((r35 & 32) == 0) goto L25;
            long r9 = 104857600;
        L27:
            if ((r35 & 64) != 0) goto L31;
            r2 = r27;
        L31:
            if ((r35 & TJ.FLAG_FORCESSE3) == 0) goto L33;
            List r11 = r.m();
        L35:
            if ((r35 & 256) == 0) goto L37;
            List r12 = r.m();
        L39:
            if ((r35 & 512) == 0) goto L41;
            long r13 = 512000;
        L42:
            boolean r16 = true;
            if ((r35 & Segment.SHARE_MINIMUM) == 0) goto L45;
            boolean r15 = true;
        L46:
            boolean r37 = r15;
            if ((r35 & 2048) != 0) goto L51;
            r16 = r33;
        L51:
            if ((r35 & 4096) == 0) goto L53;
            int r0 = 2;
        L54:
            this(r1, r3, r4, r6, r7, r9, r2, r11, r12, r13, r37, r16, r0);
            return;
        L53:
            r0 = r34;
            goto L54
        L45:
            r15 = r32;
            goto L46
        L41:
            r13 = r30;
            goto L42
        L37:
            r12 = r29;
            goto L39
        L33:
            r11 = r28;
            goto L35
        L25:
            r9 = r25;
            goto L27
        L21:
            r7 = r23;
            goto L23
        L17:
            r6 = r22;
            goto L19
        L13:
            r4 = r20;
            goto L15
        L9:
            r3 = r19;
            goto L11
        L5:
            r1 = r18;
            goto L7
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ InspectConfig copy$default(InspectConfig r16, boolean r17, int r18, long r19, int r21, long r22, long r24, boolean r26, List r27, List r28, long r29, boolean r31, boolean r32, int r33, int r34, Object r35) {
            if ((r34 & 1) == 0) goto L5;
            boolean r2 = r16.enable;
        L7:
            if ((r34 & 2) == 0) goto L9;
            int r3 = r16.subFileMaxNum;
        L11:
            if ((r34 & 4) == 0) goto L13;
            long r4 = r16.fileMaxSize;
        L15:
            if ((r34 & 8) == 0) goto L17;
            int r6 = r16.endLevelSubFileMaxNum;
        L19:
            if ((r34 & 16) == 0) goto L21;
            long r7 = r16.endLevelFileMaxSize;
        L23:
            if ((r34 & 32) == 0) goto L25;
            long r9 = r16.singleFileMaxSize;
        L27:
            if ((r34 & 64) == 0) goto L29;
            boolean r11 = r16.checkEmptyFile;
        L31:
            if ((r34 & TJ.FLAG_FORCESSE3) == 0) goto L33;
            List r12 = r16.skipEmptyFileSuffix;
        L35:
            if ((r34 & 256) == 0) goto L37;
            List r13 = r16.skipBigFileSuffix;
        L39:
            if ((r34 & 512) == 0) goto L41;
            long r14 = r16.fileMinSize;
        L42:
            long r210 = r14;
            if ((r34 & Segment.SHARE_MINIMUM) == 0) goto L45;
            boolean r15 = r16.onlyReportDir;
        L47:
            if ((r34 & 2048) == 0) goto L49;
            boolean r110 = r16.dirIgnoreMinSizeLimit;
        L51:
            if ((r34 & 4096) == 0) goto L53;
            int r1 = r16.depth;
        L55:
            return r16.copy(r2, r3, r4, r6, r7, r9, r11, r12, r13, r210, r15, r110, r1);
        L53:
            r1 = r33;
            goto L55
        L49:
            r110 = r32;
            goto L51
        L45:
            r15 = r31;
            goto L47
        L41:
            r14 = r29;
            goto L42
        L37:
            r13 = r28;
            goto L39
        L33:
            r12 = r27;
            goto L35
        L29:
            r11 = r26;
            goto L31
        L25:
            r9 = r24;
            goto L27
        L21:
            r7 = r22;
            goto L23
        L17:
            r6 = r21;
            goto L19
        L13:
            r4 = r19;
            goto L15
        L9:
            r3 = r18;
            goto L11
        L5:
            r2 = r17;
            goto L7
        }

        public final boolean component1() {
            return this.enable;
        }

        public final long component10() {
            return this.fileMinSize;
        }

        public final boolean component11() {
            return this.onlyReportDir;
        }

        public final boolean component12() {
            return this.dirIgnoreMinSizeLimit;
        }

        public final int component13() {
            return this.depth;
        }

        public final int component2() {
            return this.subFileMaxNum;
        }

        public final long component3() {
            return this.fileMaxSize;
        }

        public final int component4() {
            return this.endLevelSubFileMaxNum;
        }

        public final long component5() {
            return this.endLevelFileMaxSize;
        }

        public final long component6() {
            return this.singleFileMaxSize;
        }

        public final boolean component7() {
            return this.checkEmptyFile;
        }

        @NotNull
        public final List<String> component8() {
            return this.skipEmptyFileSuffix;
        }

        @NotNull
        public final List<String> component9() {
            return this.skipBigFileSuffix;
        }

        @NotNull
        public final InspectConfig copy(boolean r20, int r21, long r22, int r24, long r25, long r27, boolean r29, @NotNull List<String> r30, @NotNull List<String> r31, long r32, boolean r34, boolean r35, int r36) {
            Intrinsics.checkNotNullParameter(r30, "skipEmptyFileSuffix");
            Intrinsics.checkNotNullParameter(r31, "skipBigFileSuffix");
            return new InspectConfig(r20, r21, r22, r24, r25, r27, r29, r30, r31, r32, r34, r35, r36);
        }

        public boolean equals(@Nullable Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if ((r8 instanceof InspectConfig) == true) goto L8;
            return false;
        L8:
            InspectConfig r9 = (InspectConfig) r8;
            if (this.enable == r9.enable) goto L12;
            return false;
        L12:
            if (this.subFileMaxNum == r9.subFileMaxNum) goto L15;
            return false;
        L15:
            if (this.fileMaxSize == r9.fileMaxSize) goto L18;
            return false;
        L18:
            if (this.endLevelSubFileMaxNum == r9.endLevelSubFileMaxNum) goto L21;
            return false;
        L21:
            if (this.endLevelFileMaxSize == r9.endLevelFileMaxSize) goto L24;
            return false;
        L24:
            if (this.singleFileMaxSize == r9.singleFileMaxSize) goto L27;
            return false;
        L27:
            if (this.checkEmptyFile == r9.checkEmptyFile) goto L30;
            return false;
        L30:
            if (Intrinsics.c(this.skipEmptyFileSuffix, r9.skipEmptyFileSuffix) == true) goto L33;
            return false;
        L33:
            if (Intrinsics.c(this.skipBigFileSuffix, r9.skipBigFileSuffix) == true) goto L36;
            return false;
        L36:
            if (this.fileMinSize == r9.fileMinSize) goto L39;
            return false;
        L39:
            if (this.onlyReportDir == r9.onlyReportDir) goto L42;
            return false;
        L42:
            if (this.dirIgnoreMinSizeLimit == r9.dirIgnoreMinSizeLimit) goto L45;
            return false;
        L45:
            if (this.depth == r9.depth) goto L47;
            return false;
        L47:
            return true;
        }

        public final boolean getCheckEmptyFile() {
            return this.checkEmptyFile;
        }

        public final int getDepth() {
            return this.depth;
        }

        public final boolean getDirIgnoreMinSizeLimit() {
            return this.dirIgnoreMinSizeLimit;
        }

        public final boolean getEnable() {
            return this.enable;
        }

        public final long getEndLevelFileMaxSize() {
            return this.endLevelFileMaxSize;
        }

        public final int getEndLevelSubFileMaxNum() {
            return this.endLevelSubFileMaxNum;
        }

        public final long getFileMaxSize() {
            return this.fileMaxSize;
        }

        public final long getFileMinSize() {
            return this.fileMinSize;
        }

        public final boolean getOnlyReportDir() {
            return this.onlyReportDir;
        }

        public final long getSingleFileMaxSize() {
            return this.singleFileMaxSize;
        }

        @NotNull
        public final List<String> getSkipBigFileSuffix() {
            return this.skipBigFileSuffix;
        }

        @NotNull
        public final List<String> getSkipEmptyFileSuffix() {
            return this.skipEmptyFileSuffix;
        }

        public final int getSubFileMaxNum() {
            return this.subFileMaxNum;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v13, types: [int] */
        /* JADX WARN: Type inference failed for: r0v21, types: [int] */
        /* JADX WARN: Type inference failed for: r0v23, types: [int] */
        /* JADX WARN: Type inference failed for: r0v26 */
        /* JADX WARN: Type inference failed for: r0v27 */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v3 */
        /* JADX WARN: Type inference failed for: r2v17, types: [int] */
        /* JADX WARN: Type inference failed for: r2v19 */
        /* JADX WARN: Type inference failed for: r2v20 */
        /* JADX WARN: Type inference failed for: r2v21 */
        /* JADX WARN: Type inference failed for: r2v22 */
        /* JADX WARN: Type inference failed for: r2v9, types: [int] */
        public int hashCode() {
            boolean r0 = this.enable;
            ?? r1 = 1;
            ?? r2 = r0;
            if (r0 == false) goto L5;
            r2 = 1;
        L5:
            int r3 = ((((((((((r2 * 31) + this.subFileMaxNum) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.fileMaxSize)) * 31) + this.endLevelSubFileMaxNum) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.endLevelFileMaxSize)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.singleFileMaxSize)) * 31;
            boolean r4 = this.checkEmptyFile;
            ?? r5 = r4;
            if (r4 == false) goto L8;
            r5 = 1;
        L8:
            int r6 = (((((((r3 + r5) * 31) + this.skipEmptyFileSuffix.hashCode()) * 31) + this.skipBigFileSuffix.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.fileMinSize)) * 31;
            boolean r7 = this.onlyReportDir;
            ?? r8 = r7;
            if (r7 == false) goto L11;
            r8 = 1;
        L11:
            int r9 = (r6 + r8) * 31;
            boolean r10 = this.dirIgnoreMinSizeLimit;
            if (r10 == true) goto L16;
            r1 = r10;
        L16:
            return ((r9 + r1) * 31) + this.depth;
        }

        public final void setCheckEmptyFile(boolean r1) {
            this.checkEmptyFile = r1;
        }

        public final void setDepth(int r1) {
            this.depth = r1;
        }

        public final void setDirIgnoreMinSizeLimit(boolean r1) {
            this.dirIgnoreMinSizeLimit = r1;
        }

        public final void setEnable(boolean r1) {
            this.enable = r1;
        }

        public final void setEndLevelFileMaxSize(long r1) {
            this.endLevelFileMaxSize = r1;
        }

        public final void setEndLevelSubFileMaxNum(int r1) {
            this.endLevelSubFileMaxNum = r1;
        }

        public final void setFileMaxSize(long r1) {
            this.fileMaxSize = r1;
        }

        public final void setFileMinSize(long r1) {
            this.fileMinSize = r1;
        }

        public final void setOnlyReportDir(boolean r1) {
            this.onlyReportDir = r1;
        }

        public final void setSingleFileMaxSize(long r1) {
            this.singleFileMaxSize = r1;
        }

        public final void setSkipBigFileSuffix(@NotNull List<String> r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.skipBigFileSuffix = r2;
        }

        public final void setSkipEmptyFileSuffix(@NotNull List<String> r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.skipEmptyFileSuffix = r2;
        }

        public final void setSubFileMaxNum(int r1) {
            this.subFileMaxNum = r1;
        }

        @NotNull
        public String toString() {
            return "InspectConfig(enable=" + this.enable + ", subFileMaxNum=" + this.subFileMaxNum + ", fileMaxSize=" + this.fileMaxSize + ", endLevelSubFileMaxNum=" + this.endLevelSubFileMaxNum + ", endLevelFileMaxSize=" + this.endLevelFileMaxSize + ", singleFileMaxSize=" + this.singleFileMaxSize + ", checkEmptyFile=" + this.checkEmptyFile + ", skipEmptyFileSuffix=" + this.skipEmptyFileSuffix + ", skipBigFileSuffix=" + this.skipBigFileSuffix + ", fileMinSize=" + this.fileMinSize + ", onlyReportDir=" + this.onlyReportDir + ", dirIgnoreMinSizeLimit=" + this.dirIgnoreMinSizeLimit + ", depth=" + this.depth + ")";
        }
    }

    @KeepNotProguard
    @Metadata
    public static final class Whitelist {
        private boolean enable;

        @NotNull
        private List<WhitelistItem> items;

        /* JADX WARN: Multi-variable type inference failed */
        public Whitelist() {
            this(false, null, 3, 0 == true ? 1 : 0);
        }

        public Whitelist(boolean r2, @NotNull List<WhitelistItem> r3) {
            Intrinsics.checkNotNullParameter(r3, "items");
            this.enable = r2;
            this.items = r3;
        }

        public /* synthetic */ Whitelist(boolean r1, List r2, int r3, DefaultConstructorMarker r4) {
            if ((r3 & 1) == 0) goto L6;
            r1 = false;
        L6:
            if ((r3 & 2) == 0) goto L8;
            r2 = r.m();
        L8:
            this(r1, r2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Whitelist copy$default(Whitelist r0, boolean r1, List r2, int r3, Object r4) {
            if ((r3 & 1) == 0) goto L6;
            r1 = r0.enable;
        L6:
            if ((r3 & 2) == 0) goto L9;
            r2 = r0.items;
        L9:
            return r0.copy(r1, r2);
        }

        public final boolean component1() {
            return this.enable;
        }

        @NotNull
        public final List<WhitelistItem> component2() {
            return this.items;
        }

        @NotNull
        public final Whitelist copy(boolean r2, @NotNull List<WhitelistItem> r3) {
            Intrinsics.checkNotNullParameter(r3, "items");
            return new Whitelist(r2, r3);
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof Whitelist) == true) goto L8;
            return false;
        L8:
            Whitelist r6 = (Whitelist) r5;
            if (this.enable == r6.enable) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.items, r6.items) == true) goto L14;
            return false;
        L14:
            return true;
        }

        public final boolean getEnable() {
            return this.enable;
        }

        @NotNull
        public final List<WhitelistItem> getItems() {
            return this.items;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v5 */
        public int hashCode() {
            boolean r0 = this.enable;
            ?? r1 = r0;
            if (r0 == false) goto L6;
            r1 = 1;
        L6:
            return (r1 * 31) + this.items.hashCode();
        }

        public final void setEnable(boolean r1) {
            this.enable = r1;
        }

        public final void setItems(@NotNull List<WhitelistItem> r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.items = r2;
        }

        @NotNull
        public String toString() {
            return "Whitelist(enable=" + this.enable + ", items=" + this.items + ")";
        }
    }

    @KeepNotProguard
    @Metadata
    public static final class WhitelistItem {

        @NotNull
        private String dirName;
        private int rootDir;

        /* JADX WARN: Multi-variable type inference failed */
        public WhitelistItem() {
            this(0, null, 3, 0 == true ? 1 : 0);
        }

        public WhitelistItem(int r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, "dirName");
            this.rootDir = r2;
            this.dirName = r3;
        }

        public /* synthetic */ WhitelistItem(int r1, String r2, int r3, DefaultConstructorMarker r4) {
            if ((r3 & 1) == 0) goto L6;
            r1 = 0;
        L6:
            if ((r3 & 2) == 0) goto L8;
            r2 = "";
        L8:
            this(r1, r2);
        }

        public static /* synthetic */ WhitelistItem copy$default(WhitelistItem r0, int r1, String r2, int r3, Object r4) {
            if ((r3 & 1) == 0) goto L6;
            r1 = r0.rootDir;
        L6:
            if ((r3 & 2) == 0) goto L9;
            r2 = r0.dirName;
        L9:
            return r0.copy(r1, r2);
        }

        public final int component1() {
            return this.rootDir;
        }

        @NotNull
        public final String component2() {
            return this.dirName;
        }

        @NotNull
        public final WhitelistItem copy(int r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, "dirName");
            return new WhitelistItem(r2, r3);
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof WhitelistItem) == true) goto L8;
            return false;
        L8:
            WhitelistItem r6 = (WhitelistItem) r5;
            if (this.rootDir == r6.rootDir) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.dirName, r6.dirName) == true) goto L14;
            return false;
        L14:
            return true;
        }

        @NotNull
        public final String getDirName() {
            return this.dirName;
        }

        public final int getRootDir() {
            return this.rootDir;
        }

        public int hashCode() {
            return (this.rootDir * 31) + this.dirName.hashCode();
        }

        public final void setDirName(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.dirName = r2;
        }

        public final void setRootDir(int r1) {
            this.rootDir = r1;
        }

        @NotNull
        public String toString() {
            return "WhitelistItem(rootDir=" + this.rootDir + ", dirName=" + this.dirName + ")";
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

    /* JADX WARN: Multi-variable type inference failed */
    public MonitorConfig() {
        boolean r2 = false;
        this.fullReportConfig = new FullReportConfig(r2, 0, false, false, 0, 31, null);
        this.inspectConfig = new InspectConfig(false, 0, 0, 0, 0, 0, false, null, null, 0, false, false, 0, 8191, null);
        this.whitelist = new Whitelist(r2, null, 3, 0 == true ? 1 : 0);
    }

    public final boolean getEnableInLowPhone() {
        return this.enableInLowPhone;
    }

    @NotNull
    public final FullReportConfig getFullReportConfig() {
        return this.fullReportConfig;
    }

    @NotNull
    public final InspectConfig getInspectConfig() {
        return this.inspectConfig;
    }

    @NotNull
    public final Whitelist getWhitelist() {
        return this.whitelist;
    }

    public final void setEnableInLowPhone(boolean r1) {
        this.enableInLowPhone = r1;
    }

    public final void setFullReportConfig(@NotNull FullReportConfig r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.fullReportConfig = r2;
    }

    public final void setInspectConfig(@NotNull InspectConfig r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.inspectConfig = r2;
    }

    public final void setWhitelist(@NotNull Whitelist r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.whitelist = r2;
    }
}
