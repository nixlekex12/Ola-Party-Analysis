package com.yy.hiyo.apm.basicPerf;

import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.s1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class PerfData {

    @NotNull
    private final ChannelData channel;

    @NotNull
    private final CpuData cpu;

    @NotNull
    private final String device;

    @NotNull
    private final DiskData disk;

    @NotNull
    private final MemoryData memory;

    @NotNull
    private final String model;

    @NotNull
    private final NetworkData network;
    private final long timestamp;

    public PerfData(@NotNull String r2, @NotNull String r3, @NotNull ChannelData r4, @NotNull CpuData r5, @NotNull MemoryData r6, @NotNull DiskData r7, @NotNull NetworkData r8, long r9) {
        Intrinsics.checkNotNullParameter(r2, "device");
        Intrinsics.checkNotNullParameter(r3, "model");
        Intrinsics.checkNotNullParameter(r4, "channel");
        Intrinsics.checkNotNullParameter(r5, "cpu");
        Intrinsics.checkNotNullParameter(r6, "memory");
        Intrinsics.checkNotNullParameter(r7, "disk");
        Intrinsics.checkNotNullParameter(r8, "network");
        this.device = r2;
        this.model = r3;
        this.channel = r4;
        this.cpu = r5;
        this.memory = r6;
        this.disk = r7;
        this.network = r8;
        this.timestamp = r9;
    }

    public /* synthetic */ PerfData(String r13, String r14, ChannelData r15, CpuData r16, MemoryData r17, DiskData r18, NetworkData r19, long r20, int r22, DefaultConstructorMarker r23) {
        if ((r22 & TJ.FLAG_FORCESSE3) == 0) goto L5;
        long r10 = s1.k();
    L6:
        this(r13, r14, r15, r16, r17, r18, r19, r10);
        return;
    L5:
        r10 = r20;
        goto L6
    }

    public static /* synthetic */ PerfData copy$default(PerfData r11, String r12, String r13, ChannelData r14, CpuData r15, MemoryData r16, DiskData r17, NetworkData r18, long r19, int r21, Object r22) {
        if ((r21 & 1) == 0) goto L5;
        String r2 = r11.device;
    L7:
        if ((r21 & 2) == 0) goto L9;
        String r3 = r11.model;
    L11:
        if ((r21 & 4) == 0) goto L13;
        ChannelData r4 = r11.channel;
    L15:
        if ((r21 & 8) == 0) goto L17;
        CpuData r5 = r11.cpu;
    L19:
        if ((r21 & 16) == 0) goto L21;
        MemoryData r6 = r11.memory;
    L23:
        if ((r21 & 32) == 0) goto L25;
        DiskData r7 = r11.disk;
    L27:
        if ((r21 & 64) == 0) goto L29;
        NetworkData r8 = r11.network;
    L31:
        if ((r21 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        long r9 = r11.timestamp;
    L35:
        return r11.copy(r2, r3, r4, r5, r6, r7, r8, r9);
    L33:
        r9 = r19;
        goto L35
    L29:
        r8 = r18;
        goto L31
    L25:
        r7 = r17;
        goto L27
    L21:
        r6 = r16;
        goto L23
    L17:
        r5 = r15;
        goto L19
    L13:
        r4 = r14;
        goto L15
    L9:
        r3 = r13;
        goto L11
    L5:
        r2 = r12;
        goto L7
    }

    @NotNull
    public final String component1() {
        return this.device;
    }

    @NotNull
    public final String component2() {
        return this.model;
    }

    @NotNull
    public final ChannelData component3() {
        return this.channel;
    }

    @NotNull
    public final CpuData component4() {
        return this.cpu;
    }

    @NotNull
    public final MemoryData component5() {
        return this.memory;
    }

    @NotNull
    public final DiskData component6() {
        return this.disk;
    }

    @NotNull
    public final NetworkData component7() {
        return this.network;
    }

    public final long component8() {
        return this.timestamp;
    }

    @NotNull
    public final PerfData copy(@NotNull String r12, @NotNull String r13, @NotNull ChannelData r14, @NotNull CpuData r15, @NotNull MemoryData r16, @NotNull DiskData r17, @NotNull NetworkData r18, long r19) {
        Intrinsics.checkNotNullParameter(r12, "device");
        Intrinsics.checkNotNullParameter(r13, "model");
        Intrinsics.checkNotNullParameter(r14, "channel");
        Intrinsics.checkNotNullParameter(r15, "cpu");
        Intrinsics.checkNotNullParameter(r16, "memory");
        Intrinsics.checkNotNullParameter(r17, "disk");
        Intrinsics.checkNotNullParameter(r18, "network");
        return new PerfData(r12, r13, r14, r15, r16, r17, r18, r19);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof PerfData) == true) goto L8;
        return false;
    L8:
        PerfData r9 = (PerfData) r8;
        if (Intrinsics.c(this.device, r9.device) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.model, r9.model) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.channel, r9.channel) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.cpu, r9.cpu) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.memory, r9.memory) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.disk, r9.disk) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.network, r9.network) == true) goto L30;
        return false;
    L30:
        if (this.timestamp == r9.timestamp) goto L32;
        return false;
    L32:
        return true;
    }

    @NotNull
    public final ChannelData getChannel() {
        return this.channel;
    }

    @NotNull
    public final CpuData getCpu() {
        return this.cpu;
    }

    @NotNull
    public final String getDevice() {
        return this.device;
    }

    @NotNull
    public final DiskData getDisk() {
        return this.disk;
    }

    @NotNull
    public final MemoryData getMemory() {
        return this.memory;
    }

    @NotNull
    public final String getModel() {
        return this.model;
    }

    @NotNull
    public final NetworkData getNetwork() {
        return this.network;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        return (((((((((((((this.device.hashCode() * 31) + this.model.hashCode()) * 31) + this.channel.hashCode()) * 31) + this.cpu.hashCode()) * 31) + this.memory.hashCode()) * 31) + this.disk.hashCode()) * 31) + this.network.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.timestamp);
    }

    @NotNull
    public String toString() {
        return "PerfData(device=" + this.device + ", model=" + this.model + ", channel=" + this.channel + ", cpu=" + this.cpu + ", memory=" + this.memory + ", disk=" + this.disk + ", network=" + this.network + ", timestamp=" + this.timestamp + ')';
    }
}
