package com.yy.hiyo.channel.anchorfansclub.floatmsg;

import com.yy.appbase.roomfloat.JumpType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends com.yy.appbase.roomfloat.a {

    @NotNull
    private final Object x;

    @Nullable
    private final String y;

    public a(@NotNull Object r3, @Nullable String r4) {
        Intrinsics.checkNotNullParameter(r3, "familyInfo");
        super("SoloShowSwitchGuideMsg", JumpType.JoinFamily);
        this.x = r3;
        this.y = r4;
    }

    @Nullable
    public final String c0() {
        return this.y;
    }

    @NotNull
    public final Object d0() {
        return this.x;
    }
}
