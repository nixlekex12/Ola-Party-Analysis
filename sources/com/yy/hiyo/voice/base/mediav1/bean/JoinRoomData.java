package com.yy.hiyo.voice.base.mediav1.bean;

import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public final class JoinRoomData {

    @NotNull
    private String cid;

    @NotNull
    private String token;

    /* JADX WARN: Multi-variable type inference failed */
    public JoinRoomData() {
        Object[] r0 = 0 == true ? 1 : 0;
        this(null, r0, 3, 0 == true ? 1 : 0);
    }

    public JoinRoomData(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        Intrinsics.checkNotNullParameter(r3, "token");
        this.cid = r2;
        this.token = r3;
    }

    public /* synthetic */ JoinRoomData(String r2, String r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 1) == 0) goto L6;
        r2 = "";
    L6:
        if ((r4 & 2) == 0) goto L8;
        r3 = "";
    L8:
        this(r2, r3);
    }

    public static /* synthetic */ JoinRoomData copy$default(JoinRoomData r0, String r1, String r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = r0.cid;
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = r0.token;
    L9:
        return r0.copy(r1, r2);
    }

    @NotNull
    public final String component1() {
        return this.cid;
    }

    @NotNull
    public final String component2() {
        return this.token;
    }

    @NotNull
    public final JoinRoomData copy(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        Intrinsics.checkNotNullParameter(r3, "token");
        return new JoinRoomData(r2, r3);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof JoinRoomData) == true) goto L8;
        return false;
    L8:
        JoinRoomData r6 = (JoinRoomData) r5;
        if (Intrinsics.c(this.cid, r6.cid) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.token, r6.token) == true) goto L14;
        return false;
    L14:
        return true;
    }

    @NotNull
    public final String getCid() {
        return this.cid;
    }

    @NotNull
    public final String getToken() {
        return this.token;
    }

    public int hashCode() {
        return (this.cid.hashCode() * 31) + this.token.hashCode();
    }

    public final void setCid(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.cid = r2;
    }

    public final void setToken(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.token = r2;
    }

    @NotNull
    public String toString() {
        return "JoinRoomData(cid=" + this.cid + ", token=" + this.token + ')';
    }
}
