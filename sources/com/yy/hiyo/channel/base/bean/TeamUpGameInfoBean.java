package com.yy.hiyo.channel.base.bean;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
@SourceDebugExtension
public final class TeamUpGameInfoBean {

    @SerializedName("from_uid")
    private long fromUid;

    @SerializedName("gid")
    @NotNull
    private String gid;

    @SerializedName("id")
    @NotNull
    private String id;

    @SerializedName("list")
    @NotNull
    private List<GameFiledBean> list;

    @SerializedName("nick")
    @NotNull
    private String nick;

    public TeamUpGameInfoBean() {
        this.id = "";
        this.nick = "";
        this.gid = "";
        this.fromUid = -1;
        this.list = new ArrayList();
    }

    public boolean equals(@Nullable Object r8) {
        if ((r8 instanceof TeamUpGameInfoBean) == false) goto L34;
        TeamUpGameInfoBean r9 = (TeamUpGameInfoBean) r8;
        if (Intrinsics.c(r9.id, this.id) == true) goto L7;
    L13:
        boolean r0 = false;
    L15:
        if (r9.list.size() != this.list.size()) goto L27;
        Iterator<T> r10 = r9.list.iterator();
        int r3 = 0;
    L18:
        if (r10.hasNext() == false) goto L26;
        Object r4 = r10.next();
        int r5 = r3 + 1;
        if (r3 >= 0) goto L23;
        kotlin.collections.r.v();
    L23:
        if (Intrinsics.c((GameFiledBean) r4, this.list.get(r3)) == false) goto L27;
        r3 = r5;
        goto L18
    L26:
        boolean r11 = true;
    L28:
        if (r11 == false) goto L31;
        if (r0 == false) goto L31;
        return true;
    L31:
        return false;
    L27:
        r11 = false;
        goto L28
    L7:
        if (Intrinsics.c(r9.nick, this.nick) == false) goto L13;
        if (Intrinsics.c(r9.gid, this.gid) == false) goto L13;
        if (r9.fromUid != this.fromUid) goto L13;
        r0 = true;
        goto L15
    L34:
        return super.equals(r8);
    }

    public final long getFromUid() {
        return this.fromUid;
    }

    @NotNull
    public final String getGid() {
        return this.gid;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<GameFiledBean> getList() {
        return this.list;
    }

    @NotNull
    public final String getNick() {
        return this.nick;
    }

    public final void setFromUid(long r1) {
        this.fromUid = r1;
    }

    public final void setGid(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.gid = r2;
    }

    public final void setId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.id = r2;
    }

    public final void setList(@NotNull List<GameFiledBean> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.list = r2;
    }

    public final void setNick(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.nick = r2;
    }
}
