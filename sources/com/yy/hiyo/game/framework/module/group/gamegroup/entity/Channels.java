package com.yy.hiyo.game.framework.module.group.gamegroup.entity;

import com.yy.appbase.recommend.bean.d;
import com.yy.base.utils.DontProguardClass;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public final class Channels {

    @NotNull
    private final List<d> channels;

    /* JADX WARN: Multi-variable type inference failed */
    public Channels(@NotNull List<? extends d> r2) {
        Intrinsics.checkNotNullParameter(r2, "channels");
        this.channels = r2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Channels copy$default(Channels r0, List r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = r0.channels;
    L6:
        return r0.copy(r1);
    }

    @NotNull
    public final List<d> component1() {
        return this.channels;
    }

    @NotNull
    public final Channels copy(@NotNull List<? extends d> r2) {
        Intrinsics.checkNotNullParameter(r2, "channels");
        return new Channels(r2);
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof Channels) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.channels, ((Channels) r4).channels) == true) goto L11;
        return false;
    L11:
        return true;
    }

    @NotNull
    public final List<d> getChannels() {
        return this.channels;
    }

    public int hashCode() {
        return this.channels.hashCode();
    }

    @NotNull
    public String toString() {
        return "Channels(channels=" + this.channels + ')';
    }
}
