package com.yy.hiyo.channel.anchorfansclub.floatmsg;

import com.yy.appbase.roomfloat.JumpType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends com.yy.appbase.roomfloat.a {
    private final boolean A;
    private final long B;

    @NotNull
    private String x;
    private final int y;
    private final boolean z;

    public b(@Nullable String r21, @Nullable String r22, @Nullable String r23, @Nullable String r24, @Nullable String r25, @NotNull String r26, int r27, boolean r28, boolean r29, long r30) {
        Intrinsics.checkNotNullParameter(r26, "avator");
        super(0, r21, null, r22, r23, r24, null, JumpType.NewWinH5, r25, null, null, 0, 0, 0, 15872, null);
        this.x = r26;
        this.y = r27;
        this.z = r28;
        this.A = r29;
        this.B = r30;
    }

    @NotNull
    public final String c0() {
        return this.x;
    }

    public final int d0() {
        return this.y;
    }

    public final boolean e0() {
        return this.z;
    }

    public final boolean f0() {
        return this.A;
    }
}
