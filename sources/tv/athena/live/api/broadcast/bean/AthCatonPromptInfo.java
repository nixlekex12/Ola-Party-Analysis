package tv.athena.live.api.broadcast.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class AthCatonPromptInfo {

    @NotNull
    private final String appinfo;

    @NotNull
    private final String cln;

    @NotNull
    private final String euid;

    @Nullable
    private final String fd1;

    @Nullable
    private final String fd2;

    @Nullable
    private final String hdid;
    private final boolean isOpen;

    @Nullable
    private final String ver;

    public AthCatonPromptInfo(@NotNull String r2, @NotNull String r3, @NotNull String r4, @Nullable String r5, boolean r6, @Nullable String r7, @Nullable String r8, @Nullable String r9) {
        Intrinsics.g(r2, "euid");
        Intrinsics.g(r3, "cln");
        Intrinsics.g(r4, "appinfo");
        this.euid = r2;
        this.cln = r3;
        this.appinfo = r4;
        this.hdid = r5;
        this.isOpen = r6;
        this.ver = r7;
        this.fd1 = r8;
        this.fd2 = r9;
    }

    public /* synthetic */ AthCatonPromptInfo(String r13, String r14, String r15, String r16, boolean r17, String r18, String r19, String r20, int r21, DefaultConstructorMarker r22) {
        if ((r21 & 64) == 0) goto L5;
        String r10 = "-1";
    L7:
        if ((r21 & TJ.FLAG_FORCESSE3) == 0) goto L9;
        String r11 = "-1";
    L10:
        this(r13, r14, r15, r16, r17, r18, r10, r11);
        return;
    L9:
        r11 = r20;
        goto L10
    L5:
        r10 = r19;
        goto L7
    }

    public static /* synthetic */ AthCatonPromptInfo copy$default(AthCatonPromptInfo r9, String r10, String r11, String r12, String r13, boolean r14, String r15, String r16, String r17, int r18, Object r19) {
        if ((r18 & 1) == 0) goto L5;
        String r2 = r9.euid;
    L7:
        if ((r18 & 2) == 0) goto L9;
        String r3 = r9.cln;
    L11:
        if ((r18 & 4) == 0) goto L13;
        String r4 = r9.appinfo;
    L15:
        if ((r18 & 8) == 0) goto L17;
        String r5 = r9.hdid;
    L19:
        if ((r18 & 16) == 0) goto L21;
        boolean r6 = r9.isOpen;
    L23:
        if ((r18 & 32) == 0) goto L25;
        String r7 = r9.ver;
    L27:
        if ((r18 & 64) == 0) goto L29;
        String r8 = r9.fd1;
    L31:
        if ((r18 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        String r1 = r9.fd2;
    L35:
        return r9.copy(r2, r3, r4, r5, r6, r7, r8, r1);
    L33:
        r1 = r17;
        goto L35
    L29:
        r8 = r16;
        goto L31
    L25:
        r7 = r15;
        goto L27
    L21:
        r6 = r14;
        goto L23
    L17:
        r5 = r13;
        goto L19
    L13:
        r4 = r12;
        goto L15
    L9:
        r3 = r11;
        goto L11
    L5:
        r2 = r10;
        goto L7
    }

    @NotNull
    public final String component1() {
        return this.euid;
    }

    @NotNull
    public final String component2() {
        return this.cln;
    }

    @NotNull
    public final String component3() {
        return this.appinfo;
    }

    @Nullable
    public final String component4() {
        return this.hdid;
    }

    public final boolean component5() {
        return this.isOpen;
    }

    @Nullable
    public final String component6() {
        return this.ver;
    }

    @Nullable
    public final String component7() {
        return this.fd1;
    }

    @Nullable
    public final String component8() {
        return this.fd2;
    }

    @NotNull
    public final AthCatonPromptInfo copy(@NotNull String r11, @NotNull String r12, @NotNull String r13, @Nullable String r14, boolean r15, @Nullable String r16, @Nullable String r17, @Nullable String r18) {
        Intrinsics.g(r11, "euid");
        Intrinsics.g(r12, "cln");
        Intrinsics.g(r13, "appinfo");
        return new AthCatonPromptInfo(r11, r12, r13, r14, r15, r16, r17, r18);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L5;
    L27:
        return true;
    L5:
        if ((r5 instanceof AthCatonPromptInfo) == false) goto L26;
        AthCatonPromptInfo r6 = (AthCatonPromptInfo) r5;
        if (Intrinsics.c(this.euid, r6.euid) == false) goto L26;
        if (Intrinsics.c(this.cln, r6.cln) == false) goto L26;
        if (Intrinsics.c(this.appinfo, r6.appinfo) == false) goto L26;
        if (Intrinsics.c(this.hdid, r6.hdid) == false) goto L26;
        if (this.isOpen != r6.isOpen) goto L17;
        boolean r1 = true;
    L18:
        if (r1 == false) goto L26;
        if (Intrinsics.c(this.ver, r6.ver) == false) goto L26;
        if (Intrinsics.c(this.fd1, r6.fd1) == false) goto L26;
        if (Intrinsics.c(this.fd2, r6.fd2) == false) goto L26;
    L17:
        r1 = false;
    L26:
        return false;
    }

    @NotNull
    public final String getAppinfo() {
        return this.appinfo;
    }

    @NotNull
    public final String getCln() {
        return this.cln;
    }

    @NotNull
    public final String getEuid() {
        return this.euid;
    }

    @Nullable
    public final String getFd1() {
        return this.fd1;
    }

    @Nullable
    public final String getFd2() {
        return this.fd2;
    }

    @Nullable
    public final String getHdid() {
        return this.hdid;
    }

    @Nullable
    public final String getVer() {
        return this.ver;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [int] */
    /* JADX WARN: Type inference failed for: r2v10, types: [int] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v24 */
    public int hashCode() {
        String r0 = this.euid;
        int r1 = 0;
        if (r0 == null) goto L5;
        int r2 = r0.hashCode();
    L6:
        int r3 = r2 * 31;
        String r4 = this.cln;
        if (r4 == null) goto L9;
        int r5 = r4.hashCode();
    L10:
        int r6 = (r3 + r5) * 31;
        String r7 = this.appinfo;
        if (r7 == null) goto L13;
        int r8 = r7.hashCode();
    L14:
        int r9 = (r6 + r8) * 31;
        String r10 = this.hdid;
        if (r10 == null) goto L17;
        int r11 = r10.hashCode();
    L18:
        int r12 = (r9 + r11) * 31;
        boolean r13 = this.isOpen;
        ?? r14 = r13;
        if (r13 == false) goto L21;
        r14 = 1;
    L21:
        int r15 = (r12 + r14) * 31;
        String r16 = this.ver;
        if (r16 == null) goto L24;
        int r17 = r16.hashCode();
    L25:
        int r18 = (r15 + r17) * 31;
        String r19 = this.fd1;
        if (r19 == null) goto L28;
        int r20 = r19.hashCode();
    L29:
        int r21 = (r18 + r20) * 31;
        String r22 = this.fd2;
        if (r22 == null) goto L33;
        r1 = r22.hashCode();
    L33:
        return r21 + r1;
    L28:
        r20 = 0;
        goto L29
    L24:
        r17 = 0;
        goto L25
    L17:
        r11 = 0;
        goto L18
    L13:
        r8 = 0;
        goto L14
    L9:
        r5 = 0;
        goto L10
    L5:
        r2 = 0;
        goto L6
    }

    public final boolean isOpen() {
        return this.isOpen;
    }

    @NotNull
    public String toString() {
        return "AthCatonPromptInfo(euid=" + this.euid + ", cln=" + this.cln + ", appinfo=" + this.appinfo + ", hdid=" + this.hdid + ", isOpen=" + this.isOpen + ", ver=" + this.ver + ", fd1=" + this.fd1 + ", fd2=" + this.fd2 + ")";
    }
}
