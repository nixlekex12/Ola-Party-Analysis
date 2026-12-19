package com.yy.hiyo.game.framework.bean;

import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public final class CreateEditPlayParam {
    private final int height;

    @NotNull
    private final String path;
    private final int playerId;
    private final int startMargin;
    private final int topMargin;
    private final int width;

    public CreateEditPlayParam(int r2, int r3, int r4, int r5, int r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r7, "path");
        this.width = r2;
        this.height = r3;
        this.topMargin = r4;
        this.startMargin = r5;
        this.playerId = r6;
        this.path = r7;
    }

    public static /* synthetic */ CreateEditPlayParam copy$default(CreateEditPlayParam r4, int r5, int r6, int r7, int r8, int r9, String r10, int r11, Object r12) {
        if ((r11 & 1) == 0) goto L6;
        r5 = r4.width;
    L6:
        if ((r11 & 2) == 0) goto L8;
        r6 = r4.height;
    L8:
        int r13 = r6;
        if ((r11 & 4) == 0) goto L11;
        r7 = r4.topMargin;
    L11:
        int r0 = r7;
        if ((r11 & 8) == 0) goto L14;
        r8 = r4.startMargin;
    L14:
        int r1 = r8;
        if ((r11 & 16) == 0) goto L17;
        r9 = r4.playerId;
    L17:
        int r2 = r9;
        if ((r11 & 32) == 0) goto L20;
        r10 = r4.path;
    L20:
        int r14 = r5;
        return r4.copy(r14, r13, r0, r1, r2, r10);
    }

    public final int component1() {
        return this.width;
    }

    public final int component2() {
        return this.height;
    }

    public final int component3() {
        return this.topMargin;
    }

    public final int component4() {
        return this.startMargin;
    }

    public final int component5() {
        return this.playerId;
    }

    @NotNull
    public final String component6() {
        return this.path;
    }

    @NotNull
    public final CreateEditPlayParam copy(int r9, int r10, int r11, int r12, int r13, @NotNull String r14) {
        Intrinsics.checkNotNullParameter(r14, "path");
        return new CreateEditPlayParam(r9, r10, r11, r12, r13, r14);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof CreateEditPlayParam) == true) goto L8;
        return false;
    L8:
        CreateEditPlayParam r6 = (CreateEditPlayParam) r5;
        if (this.width == r6.width) goto L12;
        return false;
    L12:
        if (this.height == r6.height) goto L15;
        return false;
    L15:
        if (this.topMargin == r6.topMargin) goto L18;
        return false;
    L18:
        if (this.startMargin == r6.startMargin) goto L21;
        return false;
    L21:
        if (this.playerId == r6.playerId) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.path, r6.path) == true) goto L26;
        return false;
    L26:
        return true;
    }

    public final int getHeight() {
        return this.height;
    }

    @NotNull
    public final String getPath() {
        return this.path;
    }

    public final int getPlayerId() {
        return this.playerId;
    }

    public final int getStartMargin() {
        return this.startMargin;
    }

    public final int getTopMargin() {
        return this.topMargin;
    }

    public final int getWidth() {
        return this.width;
    }

    public int hashCode() {
        return (((((((((this.width * 31) + this.height) * 31) + this.topMargin) * 31) + this.startMargin) * 31) + this.playerId) * 31) + this.path.hashCode();
    }

    @NotNull
    public String toString() {
        return "CreateEditPlayParam(width=" + this.width + ", height=" + this.height + ", topMargin=" + this.topMargin + ", startMargin=" + this.startMargin + ", playerId=" + this.playerId + ", path=" + this.path + ')';
    }
}
