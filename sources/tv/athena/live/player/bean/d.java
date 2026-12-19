package tv.athena.live.player.bean;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class d {
    private int a;

    @NotNull
    private String b;
    private boolean c;

    @NotNull
    private String d;

    @NotNull
    private final List<Long> e;
    private final int f;
    private final int g;
    private final int h;

    public d(int r2, @NotNull String r3, boolean r4, @NotNull String r5, @NotNull List<Long> r6, int r7, int r8, int r9) {
        Intrinsics.g(r3, RemoteMessageConst.Notification.URL);
        Intrinsics.g(r5, "configResolution");
        Intrinsics.g(r6, "joinUids");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r7;
        this.g = r8;
        this.h = r9;
    }

    public final int a() {
        return this.h;
    }

    @NotNull
    public final List<Long> b() {
        return this.e;
    }

    public final int c() {
        return this.g;
    }

    public final int d() {
        return this.a;
    }

    public final int e() {
        return this.f;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L5;
    L39:
        return true;
    L5:
        if ((r5 instanceof d) == false) goto L38;
        d r6 = (d) r5;
        if (this.a != r6.a) goto L9;
        boolean r1 = true;
    L10:
        if (r1 == false) goto L38;
        if (Intrinsics.c(this.b, r6.b) == false) goto L38;
        if (this.c != r6.c) goto L16;
        boolean r2 = true;
    L17:
        if (r2 == false) goto L38;
        if (Intrinsics.c(this.d, r6.d) == false) goto L38;
        if (Intrinsics.c(this.e, r6.e) == false) goto L38;
        if (this.f != r6.f) goto L25;
        boolean r3 = true;
    L26:
        if (r3 == false) goto L38;
        if (this.g != r6.g) goto L30;
        boolean r4 = true;
    L31:
        if (r4 == false) goto L38;
        if (this.h != r6.h) goto L35;
        boolean r7 = true;
    L36:
        if (r7 == false) goto L38;
    L35:
        r7 = false;
        goto L36
    L30:
        r4 = false;
        goto L31
    L25:
        r3 = false;
        goto L26
    L16:
        r2 = false;
        goto L17
    L9:
        r1 = false;
    L38:
        return false;
    }

    public final boolean f() {
        return this.c;
    }

    @NotNull
    public final String g() {
        return this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    public int hashCode() {
        int r0 = this.a * 31;
        String r1 = this.b;
        int r2 = 0;
        if (r1 == null) goto L5;
        int r3 = r1.hashCode();
    L6:
        int r4 = (r0 + r3) * 31;
        boolean r5 = this.c;
        ?? r6 = r5;
        if (r5 == false) goto L9;
        r6 = 1;
    L9:
        int r7 = (r4 + r6) * 31;
        String r8 = this.d;
        if (r8 == null) goto L12;
        int r9 = r8.hashCode();
    L13:
        int r10 = (r7 + r9) * 31;
        List<Long> r11 = this.e;
        if (r11 == null) goto L17;
        r2 = r11.hashCode();
    L17:
        return ((((((r10 + r2) * 31) + this.f) * 31) + this.g) * 31) + this.h;
    L12:
        r9 = 0;
        goto L13
    L5:
        r3 = 0;
        goto L6
    }

    @NotNull
    public String toString() {
        return "PlayerStatisticsExtraInfo(playerUUid=" + this.a + ", url=" + this.b + ", supportQuic=" + this.c + ", configResolution=" + this.d + ", joinUids=" + this.e + ", servicePmrovider=" + this.f + ", mediaProtocol=" + this.g + ", codecType=" + this.h + ")";
    }
}
