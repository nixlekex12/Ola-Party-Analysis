package com.yy.im.module.room.holder;

import androidx.annotation.Keep;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Keep
public final class ListGameInfo {

    @NotNull
    private final String icon;

    @NotNull
    private final String id;

    @NotNull
    private final String mode;

    @NotNull
    private final String name;

    public ListGameInfo(@NotNull String r2, @NotNull String r3, @NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r2, "id");
        Intrinsics.checkNotNullParameter(r3, "name");
        Intrinsics.checkNotNullParameter(r4, "mode");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.ICON);
        this.id = r2;
        this.name = r3;
        this.mode = r4;
        this.icon = r5;
    }

    public static /* synthetic */ ListGameInfo copy$default(ListGameInfo r0, String r1, String r2, String r3, String r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r1 = r0.id;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r2 = r0.name;
    L9:
        if ((r5 & 4) == 0) goto L12;
        r3 = r0.mode;
    L12:
        if ((r5 & 8) == 0) goto L15;
        r4 = r0.icon;
    L15:
        return r0.copy(r1, r2, r3, r4);
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    @NotNull
    public final String component3() {
        return this.mode;
    }

    @NotNull
    public final String component4() {
        return this.icon;
    }

    @NotNull
    public final ListGameInfo copy(@NotNull String r2, @NotNull String r3, @NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r2, "id");
        Intrinsics.checkNotNullParameter(r3, "name");
        Intrinsics.checkNotNullParameter(r4, "mode");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.ICON);
        return new ListGameInfo(r2, r3, r4, r5);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ListGameInfo) == true) goto L8;
        return false;
    L8:
        ListGameInfo r6 = (ListGameInfo) r5;
        if (Intrinsics.c(this.id, r6.id) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.name, r6.name) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.mode, r6.mode) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.icon, r6.icon) == true) goto L20;
        return false;
    L20:
        return true;
    }

    @NotNull
    public final String getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getMode() {
        return this.mode;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return (((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.mode.hashCode()) * 31) + this.icon.hashCode();
    }

    @NotNull
    public String toString() {
        return "ListGameInfo(id=" + this.id + ", name=" + this.name + ", mode=" + this.mode + ", icon=" + this.icon + ')';
    }
}
