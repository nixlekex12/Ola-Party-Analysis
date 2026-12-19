package kshark.internal;

import com.inmobi.commons.core.configs.AdConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class c {
    public static final int a(@NotNull byte[] r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        int r0 = r3 + 1;
        int r1 = r0 + 1;
        int r4 = ((r2[r3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((r2[r0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
        int r5 = r1 + 1;
        int r6 = r4 | ((r2[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
        return (r2[r5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r6;
    }

    public static final long b(@NotNull byte[] r7, int r8) {
        Intrinsics.checkNotNullParameter(r7, "<this>");
        int r0 = r8 + 1;
        long r1 = (((long) r7[r8]) & 255) << 56;
        int r9 = r0 + 1;
        int r2 = r9 + 1;
        long r3 = (r1 | ((((long) r7[r0]) & 255) << 48)) | ((((long) r7[r9]) & 255) << 40);
        int r10 = r2 + 1;
        long r4 = r3 | ((((long) r7[r2]) & 255) << 32);
        int r5 = r10 + 1;
        long r6 = r4 | ((((long) r7[r10]) & 255) << 24);
        int r11 = r5 + 1;
        long r12 = r6 | ((((long) r7[r5]) & 255) << 16);
        int r13 = r11 + 1;
        long r14 = r12 | ((((long) r7[r11]) & 255) << 8);
        return (((long) r7[r13]) & 255) | r14;
    }

    public static final short c(@NotNull byte[] r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        int r0 = r2 + 1;
        int r3 = (r1[r2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8;
        return (short) ((r1[r0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r3);
    }
}
