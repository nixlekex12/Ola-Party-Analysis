package com.duowan.sword.plugin.basicPerf;

import androidx.privacysandbox.ads.adservices.adselection.b;
import com.duowan.sword.plugin.KeepNotProguard;
import com.yy.appbase.kvo.UserInfoKS;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes2.dex */
@KeepNotProguard
@Metadata
public final class BasicPerfData {

    @JvmField
    public int fdCount;

    @JvmField
    @NotNull
    public String fdFileUrl;

    @JvmField
    public long javaPssInKb;

    @JvmField
    public long nativePssInKb;

    @JvmField
    @NotNull
    public String scene;

    @JvmField
    @NotNull
    public String threadFileUrl;

    @JvmField
    public long threadsCount;

    @JvmField
    public long totalPssInKb;

    public BasicPerfData() {
        this(null, 0, 0, 0, 0, 0, null, null, 255, null);
    }

    public BasicPerfData(@NotNull String r2, int r3, long r4, long r6, long r8, long r10, @NotNull String r12, @NotNull String r13) {
        Intrinsics.checkNotNullParameter(r2, UserInfoKS.kvo_scene);
        Intrinsics.checkNotNullParameter(r12, "fdFileUrl");
        Intrinsics.checkNotNullParameter(r13, "threadFileUrl");
        this.scene = r2;
        this.fdCount = r3;
        this.threadsCount = r4;
        this.totalPssInKb = r6;
        this.javaPssInKb = r8;
        this.nativePssInKb = r10;
        this.fdFileUrl = r12;
        this.threadFileUrl = r13;
    }

    public /* synthetic */ BasicPerfData(String r14, int r15, long r16, long r18, long r20, long r22, String r24, String r25, int r26, DefaultConstructorMarker r27) {
        if ((r26 & 1) == 0) goto L5;
        String r1 = "default";
    L7:
        if ((r26 & 2) == 0) goto L9;
        int r2 = 0;
    L10:
        long r4 = 0;
        if ((r26 & 4) == 0) goto L13;
        long r6 = 0;
    L15:
        if ((r26 & 8) == 0) goto L17;
        long r8 = 0;
    L19:
        if ((r26 & 16) == 0) goto L21;
        long r10 = 0;
    L23:
        if ((r26 & 32) != 0) goto L26;
        r4 = r22;
    L26:
        String r12 = "";
        if ((r26 & 64) == 0) goto L29;
        String r3 = "";
    L31:
        if ((r26 & TJ.FLAG_FORCESSE3) != 0) goto L34;
        r12 = r25;
    L34:
        this(r1, r2, r6, r8, r10, r4, r3, r12);
        return;
    L29:
        r3 = r24;
        goto L31
    L21:
        r10 = r20;
        goto L23
    L17:
        r8 = r18;
        goto L19
    L13:
        r6 = r16;
        goto L15
    L9:
        r2 = r15;
        goto L10
    L5:
        r1 = r14;
        goto L7
    }

    public static /* synthetic */ BasicPerfData copy$default(BasicPerfData r13, String r14, int r15, long r16, long r18, long r20, long r22, String r24, String r25, int r26, Object r27) {
        if ((r26 & 1) == 0) goto L5;
        String r2 = r13.scene;
    L7:
        if ((r26 & 2) == 0) goto L9;
        int r3 = r13.fdCount;
    L11:
        if ((r26 & 4) == 0) goto L13;
        long r4 = r13.threadsCount;
    L15:
        if ((r26 & 8) == 0) goto L17;
        long r6 = r13.totalPssInKb;
    L19:
        if ((r26 & 16) == 0) goto L21;
        long r8 = r13.javaPssInKb;
    L23:
        if ((r26 & 32) == 0) goto L25;
        long r10 = r13.nativePssInKb;
    L27:
        if ((r26 & 64) == 0) goto L29;
        String r12 = r13.fdFileUrl;
    L31:
        if ((r26 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        String r1 = r13.threadFileUrl;
    L35:
        return r13.copy(r2, r3, r4, r6, r8, r10, r12, r1);
    L33:
        r1 = r25;
        goto L35
    L29:
        r12 = r24;
        goto L31
    L25:
        r10 = r22;
        goto L27
    L21:
        r8 = r20;
        goto L23
    L17:
        r6 = r18;
        goto L19
    L13:
        r4 = r16;
        goto L15
    L9:
        r3 = r15;
        goto L11
    L5:
        r2 = r14;
        goto L7
    }

    @NotNull
    public final String component1() {
        return this.scene;
    }

    public final int component2() {
        return this.fdCount;
    }

    public final long component3() {
        return this.threadsCount;
    }

    public final long component4() {
        return this.totalPssInKb;
    }

    public final long component5() {
        return this.javaPssInKb;
    }

    public final long component6() {
        return this.nativePssInKb;
    }

    @NotNull
    public final String component7() {
        return this.fdFileUrl;
    }

    @NotNull
    public final String component8() {
        return this.threadFileUrl;
    }

    @NotNull
    public final BasicPerfData copy(@NotNull String r15, int r16, long r17, long r19, long r21, long r23, @NotNull String r25, @NotNull String r26) {
        Intrinsics.checkNotNullParameter(r15, UserInfoKS.kvo_scene);
        Intrinsics.checkNotNullParameter(r25, "fdFileUrl");
        Intrinsics.checkNotNullParameter(r26, "threadFileUrl");
        return new BasicPerfData(r15, r16, r17, r19, r21, r23, r25, r26);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof BasicPerfData) == true) goto L8;
        return false;
    L8:
        BasicPerfData r9 = (BasicPerfData) r8;
        if (Intrinsics.c(this.scene, r9.scene) == true) goto L12;
        return false;
    L12:
        if (this.fdCount == r9.fdCount) goto L15;
        return false;
    L15:
        if (this.threadsCount == r9.threadsCount) goto L18;
        return false;
    L18:
        if (this.totalPssInKb == r9.totalPssInKb) goto L21;
        return false;
    L21:
        if (this.javaPssInKb == r9.javaPssInKb) goto L24;
        return false;
    L24:
        if (this.nativePssInKb == r9.nativePssInKb) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.fdFileUrl, r9.fdFileUrl) == true) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.threadFileUrl, r9.threadFileUrl) == true) goto L32;
        return false;
    L32:
        return true;
    }

    public int hashCode() {
        return (((((((((((((this.scene.hashCode() * 31) + this.fdCount) * 31) + b.a(this.threadsCount)) * 31) + b.a(this.totalPssInKb)) * 31) + b.a(this.javaPssInKb)) * 31) + b.a(this.nativePssInKb)) * 31) + this.fdFileUrl.hashCode()) * 31) + this.threadFileUrl.hashCode();
    }

    @NotNull
    public final JSONObject toJson() {
        JSONObject r0 = new JSONObject();
        r0.put(UserInfoKS.kvo_scene, this.scene);
        r0.put("fdCount", this.fdCount);
        r0.put("threadsCount", this.threadsCount);
        r0.put("totalPssInKb", this.totalPssInKb);
        r0.put("javaPssInKb", this.javaPssInKb);
        r0.put("nativePssInKb", this.nativePssInKb);
        r0.put("fdFileUrl", this.fdFileUrl);
        r0.put("threadFileUrl", this.threadFileUrl);
        return r0;
    }

    @NotNull
    public String toString() {
        return "BasicPerfData(scene='" + this.scene + "', fdCount=" + this.fdCount + ", threadsCount=" + this.threadsCount + ", totalPssInKb=" + this.totalPssInKb + ", javaPssInKb=" + this.javaPssInKb + ", nativePssInKb=" + this.nativePssInKb + ", fdFileUrl='" + this.fdFileUrl + "', threadFileUrl='" + this.threadFileUrl + "')";
    }
}
