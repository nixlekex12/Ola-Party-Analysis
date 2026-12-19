package com.yy.hiyo.channel.base.bean;

import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public final class ChannelLeaveResp {
    private final boolean isNetErrorLocalCloseData;
    private final boolean isSuccess;
    private final long joinCount;
    private final int showTime;

    public ChannelLeaveResp(boolean r1, long r2, int r4, boolean r5) {
        this.isSuccess = r1;
        this.joinCount = r2;
        this.showTime = r4;
        this.isNetErrorLocalCloseData = r5;
    }

    public /* synthetic */ ChannelLeaveResp(boolean r7, long r8, int r10, boolean r11, int r12, DefaultConstructorMarker r13) {
        if ((r12 & 8) == 0) goto L5;
        boolean r5 = false;
    L6:
        this(r7, r8, r10, r5);
        return;
    L5:
        r5 = r11;
        goto L6
    }

    public static /* synthetic */ ChannelLeaveResp copy$default(ChannelLeaveResp r3, boolean r4, long r5, int r7, boolean r8, int r9, Object r10) {
        if ((r9 & 1) == 0) goto L6;
        r4 = r3.isSuccess;
    L6:
        if ((r9 & 2) == 0) goto L8;
        r5 = r3.joinCount;
    L8:
        long r0 = r5;
        if ((r9 & 4) == 0) goto L11;
        r7 = r3.showTime;
    L11:
        int r11 = r7;
        if ((r9 & 8) == 0) goto L14;
        r8 = r3.isNetErrorLocalCloseData;
    L14:
        boolean r6 = r4;
        return r3.copy(r6, r0, r11, r8);
    }

    public final boolean component1() {
        return this.isSuccess;
    }

    public final long component2() {
        return this.joinCount;
    }

    public final int component3() {
        return this.showTime;
    }

    public final boolean component4() {
        return this.isNetErrorLocalCloseData;
    }

    @NotNull
    public final ChannelLeaveResp copy(boolean r8, long r9, int r11, boolean r12) {
        return new ChannelLeaveResp(r8, r9, r11, r12);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof ChannelLeaveResp) == true) goto L8;
        return false;
    L8:
        ChannelLeaveResp r9 = (ChannelLeaveResp) r8;
        if (this.isSuccess == r9.isSuccess) goto L12;
        return false;
    L12:
        if (this.joinCount == r9.joinCount) goto L15;
        return false;
    L15:
        if (this.showTime == r9.showTime) goto L18;
        return false;
    L18:
        if (this.isNetErrorLocalCloseData == r9.isNetErrorLocalCloseData) goto L20;
        return false;
    L20:
        return true;
    }

    public final long getJoinCount() {
        return this.joinCount;
    }

    public final int getShowTime() {
        return this.showTime;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    public int hashCode() {
        boolean r0 = this.isSuccess;
        ?? r1 = 1;
        ?? r2 = r0;
        if (r0 == false) goto L5;
        r2 = 1;
    L5:
        int r3 = ((((r2 * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.joinCount)) * 31) + this.showTime) * 31;
        boolean r4 = this.isNetErrorLocalCloseData;
        if (r4 == true) goto L10;
        r1 = r4;
    L10:
        return r3 + r1;
    }

    public final boolean isNetErrorLocalCloseData() {
        return this.isNetErrorLocalCloseData;
    }

    public final boolean isSuccess() {
        return this.isSuccess;
    }

    @NotNull
    public String toString() {
        return "ChannelLeaveResp(isSuccess=" + this.isSuccess + ", joinCount=" + this.joinCount + ", showTime=" + this.showTime + ", isNetErrorLocalCloseData=" + this.isNetErrorLocalCloseData + ')';
    }
}
