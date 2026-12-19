package com.yy.hiyo.channel.base.bean;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class FamilyGateInfo implements Serializable {

    @NotNull
    public static final a Companion = null;
    private long activeDay;
    private long activeMic;
    private long duration;

    @Nullable
    private Boolean isOpen;
    private long wealth;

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

    public FamilyGateInfo() {
        this(0, 0, 0, 0, null, 31, null);
    }

    public FamilyGateInfo(long r1, long r3, long r5, long r7, @Nullable Boolean r9) {
        this.wealth = r1;
        this.duration = r3;
        this.activeDay = r5;
        this.activeMic = r7;
        this.isOpen = r9;
    }

    public /* synthetic */ FamilyGateInfo(long r10, long r12, long r14, long r16, Boolean r18, int r19, DefaultConstructorMarker r20) {
        long r1 = -1;
        if ((r19 & 1) == 0) goto L5;
        long r3 = -1;
    L7:
        if ((r19 & 2) == 0) goto L9;
        long r5 = -1;
    L11:
        if ((r19 & 4) == 0) goto L13;
        long r7 = -1;
    L15:
        if ((r19 & 8) != 0) goto L19;
        r1 = r16;
    L19:
        if ((r19 & 16) == 0) goto L21;
        Boolean r0 = null;
    L22:
        this(r3, r5, r7, r1, r0);
        return;
    L21:
        r0 = r18;
        goto L22
    L13:
        r7 = r14;
        goto L15
    L9:
        r5 = r12;
        goto L11
    L5:
        r3 = r10;
        goto L7
    }

    public static /* synthetic */ FamilyGateInfo copy$default(FamilyGateInfo r10, long r11, long r13, long r15, long r17, Boolean r19, int r20, Object r21) {
        if ((r20 & 1) == 0) goto L5;
        long r1 = r10.wealth;
    L7:
        if ((r20 & 2) == 0) goto L9;
        long r3 = r10.duration;
    L11:
        if ((r20 & 4) == 0) goto L13;
        long r5 = r10.activeDay;
    L15:
        if ((r20 & 8) == 0) goto L17;
        long r7 = r10.activeMic;
    L19:
        if ((r20 & 16) == 0) goto L21;
        Boolean r9 = r10.isOpen;
    L23:
        return r10.copy(r1, r3, r5, r7, r9);
    L21:
        r9 = r19;
        goto L23
    L17:
        r7 = r17;
        goto L19
    L13:
        r5 = r15;
        goto L15
    L9:
        r3 = r13;
        goto L11
    L5:
        r1 = r11;
        goto L7
    }

    public final long component1() {
        return this.wealth;
    }

    public final long component2() {
        return this.duration;
    }

    public final long component3() {
        return this.activeDay;
    }

    public final long component4() {
        return this.activeMic;
    }

    @Nullable
    public final Boolean component5() {
        return this.isOpen;
    }

    @NotNull
    public final FamilyGateInfo copy(long r12, long r14, long r16, long r18, @Nullable Boolean r20) {
        return new FamilyGateInfo(r12, r14, r16, r18, r20);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof FamilyGateInfo) == true) goto L8;
        return false;
    L8:
        FamilyGateInfo r9 = (FamilyGateInfo) r8;
        if (this.wealth == r9.wealth) goto L12;
        return false;
    L12:
        if (this.duration == r9.duration) goto L15;
        return false;
    L15:
        if (this.activeDay == r9.activeDay) goto L18;
        return false;
    L18:
        if (this.activeMic == r9.activeMic) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.isOpen, r9.isOpen) == true) goto L23;
        return false;
    L23:
        return true;
    }

    public final long getActiveDay() {
        return this.activeDay;
    }

    public final long getActiveMic() {
        return this.activeMic;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final long getWealth() {
        return this.wealth;
    }

    public int hashCode() {
        int r0 = ((((((androidx.privacysandbox.ads.adservices.adselection.b.a(this.wealth) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.duration)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.activeDay)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.activeMic)) * 31;
        Boolean r1 = this.isOpen;
        if (r1 != null) goto L5;
        int r2 = 0;
    L7:
        return r0 + r2;
    L5:
        r2 = r1.hashCode();
        goto L7
    }

    @Nullable
    public final Boolean isOpen() {
        return this.isOpen;
    }

    public final void setActiveDay(long r1) {
        this.activeDay = r1;
    }

    public final void setActiveMic(long r1) {
        this.activeMic = r1;
    }

    public final void setDuration(long r1) {
        this.duration = r1;
    }

    public final void setOpen(@Nullable Boolean r1) {
        this.isOpen = r1;
    }

    public final void setWealth(long r1) {
        this.wealth = r1;
    }

    @NotNull
    public String toString() {
        return "FamilyGateInfo(wealth=" + this.wealth + ", duration=" + this.duration + ", activeDay=" + this.activeDay + ", activeMic=" + this.activeMic + ", isOpen=" + this.isOpen + ')';
    }
}
