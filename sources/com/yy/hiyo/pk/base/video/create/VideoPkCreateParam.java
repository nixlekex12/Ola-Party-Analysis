package com.yy.hiyo.pk.base.video.create;

import androidx.annotation.Keep;
import androidx.lifecycle.LiveData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@Keep
public final class VideoPkCreateParam {

    @NotNull
    private final b behavior;

    @Nullable
    private final d lifecycle;

    @NotNull
    private final a media;

    @NotNull
    private final String roomId;

    @NotNull
    private final LiveData<com.yy.hiyo.pk.base.video.create.bean.b> videoViewSize;

    public VideoPkCreateParam(@NotNull String r2, @NotNull LiveData<com.yy.hiyo.pk.base.video.create.bean.b> r3, @NotNull b r4, @NotNull a r5, @Nullable d r6) {
        Intrinsics.checkNotNullParameter(r2, "roomId");
        Intrinsics.checkNotNullParameter(r3, "videoViewSize");
        Intrinsics.checkNotNullParameter(r4, "behavior");
        Intrinsics.checkNotNullParameter(r5, "media");
        this.roomId = r2;
        this.videoViewSize = r3;
        this.behavior = r4;
        this.media = r5;
        this.lifecycle = r6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VideoPkCreateParam copy$default(VideoPkCreateParam r3, String r4, LiveData r5, b r6, a r7, d r8, int r9, Object r10) {
        if ((r9 & 1) == 0) goto L6;
        r4 = r3.roomId;
    L6:
        if ((r9 & 2) == 0) goto L8;
        r5 = r3.videoViewSize;
    L8:
        LiveData r11 = r5;
        if ((r9 & 4) == 0) goto L11;
        r6 = r3.behavior;
    L11:
        b r0 = r6;
        if ((r9 & 8) == 0) goto L14;
        r7 = r3.media;
    L14:
        a r1 = r7;
        if ((r9 & 16) == 0) goto L17;
        r8 = r3.lifecycle;
    L17:
        String r12 = r4;
        return r3.copy(r12, r11, r0, r1, r8);
    }

    @NotNull
    public final String component1() {
        return this.roomId;
    }

    @NotNull
    public final LiveData<com.yy.hiyo.pk.base.video.create.bean.b> component2() {
        return this.videoViewSize;
    }

    @NotNull
    public final b component3() {
        return this.behavior;
    }

    @NotNull
    public final a component4() {
        return this.media;
    }

    @Nullable
    public final d component5() {
        return this.lifecycle;
    }

    @NotNull
    public final VideoPkCreateParam copy(@NotNull String r8, @NotNull LiveData<com.yy.hiyo.pk.base.video.create.bean.b> r9, @NotNull b r10, @NotNull a r11, @Nullable d r12) {
        Intrinsics.checkNotNullParameter(r8, "roomId");
        Intrinsics.checkNotNullParameter(r9, "videoViewSize");
        Intrinsics.checkNotNullParameter(r10, "behavior");
        Intrinsics.checkNotNullParameter(r11, "media");
        return new VideoPkCreateParam(r8, r9, r10, r11, r12);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof VideoPkCreateParam) == true) goto L8;
        return false;
    L8:
        VideoPkCreateParam r6 = (VideoPkCreateParam) r5;
        if (Intrinsics.c(this.roomId, r6.roomId) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.videoViewSize, r6.videoViewSize) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.behavior, r6.behavior) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.media, r6.media) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.lifecycle, r6.lifecycle) == true) goto L23;
        return false;
    L23:
        return true;
    }

    @NotNull
    public final b getBehavior() {
        return this.behavior;
    }

    @Nullable
    public final d getLifecycle() {
        return this.lifecycle;
    }

    @NotNull
    public final a getMedia() {
        return this.media;
    }

    @NotNull
    public final String getRoomId() {
        return this.roomId;
    }

    @NotNull
    public final LiveData<com.yy.hiyo.pk.base.video.create.bean.b> getVideoViewSize() {
        return this.videoViewSize;
    }

    public int hashCode() {
        int r0 = ((((((this.roomId.hashCode() * 31) + this.videoViewSize.hashCode()) * 31) + this.behavior.hashCode()) * 31) + this.media.hashCode()) * 31;
        d r1 = this.lifecycle;
        if (r1 != null) goto L5;
        int r2 = 0;
    L7:
        return r0 + r2;
    L5:
        r2 = r1.hashCode();
        goto L7
    }

    @NotNull
    public String toString() {
        return "VideoPkCreateParam(roomId=" + this.roomId + ", videoViewSize=" + this.videoViewSize + ", behavior=" + this.behavior + ", media=" + this.media + ", lifecycle=" + this.lifecycle + ')';
    }
}
