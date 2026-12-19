package com.yy.appbase.unifyconfig.config.data;

import com.yy.base.utils.DontProguardClass;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class ChannelJumpBackData {

    @Nullable
    private final List<String> gids;

    /* JADX WARN: Multi-variable type inference failed */
    public ChannelJumpBackData() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public ChannelJumpBackData(@Nullable List<String> r1) {
        this.gids = r1;
    }

    public /* synthetic */ ChannelJumpBackData(List r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = null;
    L5:
        this(r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ChannelJumpBackData copy$default(ChannelJumpBackData r0, List r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = r0.gids;
    L6:
        return r0.copy(r1);
    }

    @Nullable
    public final List<String> component1() {
        return this.gids;
    }

    @NotNull
    public final ChannelJumpBackData copy(@Nullable List<String> r2) {
        return new ChannelJumpBackData(r2);
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof ChannelJumpBackData) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.gids, ((ChannelJumpBackData) r4).gids) == true) goto L11;
        return false;
    L11:
        return true;
    }

    @Nullable
    public final List<String> getGids() {
        return this.gids;
    }

    public int hashCode() {
        List<String> r0 = this.gids;
        if (r0 != null) goto L6;
        return 0;
    L6:
        return r0.hashCode();
    }

    @NotNull
    public String toString() {
        return "ChannelJumpBackData(gids=" + this.gids + ')';
    }
}
