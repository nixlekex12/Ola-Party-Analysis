package com.yy.hiyo.component.publicscreen.msg;

import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class LocalSystemActTipMsg extends BaseImMsg implements com.yy.hiyo.channel.cbase.publicscreen.msg.d {

    @NotNull
    private String actIcon;

    @Nullable
    private String jumpUrl;

    @NotNull
    private String text;

    public LocalSystemActTipMsg(@NotNull String r3, @NotNull String r4, @Nullable String r5) {
        Intrinsics.checkNotNullParameter(r3, "actIcon");
        Intrinsics.checkNotNullParameter(r4, "text");
        this.actIcon = r3;
        this.text = r4;
        this.jumpUrl = r5;
        setTs(j.r0() / ((long) 1000));
    }

    public /* synthetic */ LocalSystemActTipMsg(String r1, String r2, String r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = null;
    L5:
        this(r1, r2, r3);
    }

    @NotNull
    public final String getActIcon() {
        return this.actIcon;
    }

    @Nullable
    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public /* bridge */ /* synthetic */ String getLocalType() {
        return com.yy.hiyo.channel.cbase.publicscreen.msg.c.a(this);
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public final void setActIcon(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.actIcon = r2;
    }

    public final void setJumpUrl(@Nullable String r1) {
        this.jumpUrl = r1;
    }

    public final void setText(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.text = r2;
    }
}
