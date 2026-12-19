package com.yy.hiyo.component.publicscreen.holder;

import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class UpdateProfileMsg extends BaseImMsg implements com.yy.hiyo.channel.cbase.publicscreen.msg.d {

    @NotNull
    private String btnText;

    @NotNull
    private String content;

    @NotNull
    private String title;

    public UpdateProfileMsg() {
        this.title = "";
        this.content = "";
        this.btnText = "";
    }

    @NotNull
    public final String getBtnText() {
        return this.btnText;
    }

    @NotNull
    public final String getContent() {
        return this.content;
    }

    public /* bridge */ /* synthetic */ String getLocalType() {
        return com.yy.hiyo.channel.cbase.publicscreen.msg.c.a(this);
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    public /* bridge */ /* synthetic */ CharSequence getSessionTips() {
        return (CharSequence) m773getSessionTips();
    }

    @Nullable
    /* JADX INFO: renamed from: getSessionTips, reason: collision with other method in class */
    public Void m773getSessionTips() {
        return null;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final void setBtnText(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.btnText = r2;
    }

    public final void setContent(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.content = r2;
    }

    public final void setTitle(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.title = r2;
    }
}
