package com.yy.hiyo.channel.plugins.voiceroom.plugin.game;

import com.yy.base.utils.DontProguardClass;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@DontProguardClass
public final class PublishVoice {

    @NotNull
    private String roomId;

    @NotNull
    private List<Long> uids;

    /* JADX WARN: Multi-variable type inference failed */
    public PublishVoice() {
        Object[] r0 = 0 == true ? 1 : 0;
        this(null, r0, 3, 0 == true ? 1 : 0);
    }

    public PublishVoice(@NotNull String r2, @NotNull List<Long> r3) {
        Intrinsics.checkNotNullParameter(r2, "roomId");
        Intrinsics.checkNotNullParameter(r3, "uids");
        this.roomId = r2;
        this.uids = r3;
    }

    public /* synthetic */ PublishVoice(String r1, List r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = "";
    L6:
        if ((r3 & 2) == 0) goto L8;
        r2 = new ArrayList();
    L8:
        this(r1, r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PublishVoice copy$default(PublishVoice r0, String r1, List r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = r0.roomId;
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = r0.uids;
    L9:
        return r0.copy(r1, r2);
    }

    @NotNull
    public final String component1() {
        return this.roomId;
    }

    @NotNull
    public final List<Long> component2() {
        return this.uids;
    }

    @NotNull
    public final PublishVoice copy(@NotNull String r2, @NotNull List<Long> r3) {
        Intrinsics.checkNotNullParameter(r2, "roomId");
        Intrinsics.checkNotNullParameter(r3, "uids");
        return new PublishVoice(r2, r3);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof PublishVoice) == true) goto L8;
        return false;
    L8:
        PublishVoice r6 = (PublishVoice) r5;
        if (Intrinsics.c(this.roomId, r6.roomId) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.uids, r6.uids) == true) goto L14;
        return false;
    L14:
        return true;
    }

    @NotNull
    public final String getRoomId() {
        return this.roomId;
    }

    @NotNull
    public final List<Long> getUids() {
        return this.uids;
    }

    public int hashCode() {
        return (this.roomId.hashCode() * 31) + this.uids.hashCode();
    }

    public final void setRoomId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.roomId = r2;
    }

    public final void setUids(@NotNull List<Long> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.uids = r2;
    }

    @NotNull
    public String toString() {
        return "PublishVoice(roomId=" + this.roomId + ", uids=" + this.uids + ')';
    }
}
