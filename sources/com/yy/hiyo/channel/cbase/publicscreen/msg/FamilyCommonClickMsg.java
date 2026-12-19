package com.yy.hiyo.channel.cbase.publicscreen.msg;

import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class FamilyCommonClickMsg extends BaseImMsg {

    @Nullable
    private String desc;

    @Nullable
    private String icon;
    private boolean isImportant;

    @Nullable
    private String jumpText;

    @Nullable
    private String jumpUri;

    @Nullable
    private String jumpUrl;

    @NotNull
    private List<Integer> roleType;

    @Nullable
    private String title;

    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface ACTION {
    }

    public FamilyCommonClickMsg(@NotNull BaseImMsg r2) {
        Intrinsics.checkNotNullParameter(r2, "imMsg");
        super(r2);
        this.roleType = new ArrayList();
    }

    @Nullable
    public final String getDesc() {
        return this.desc;
    }

    @Nullable
    public final String getIcon() {
        return this.icon;
    }

    @Nullable
    public final String getJumpText() {
        return this.jumpText;
    }

    @Nullable
    public final String getJumpUri() {
        return this.jumpUri;
    }

    @Nullable
    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    @NotNull
    public final List<Integer> getRoleType() {
        return this.roleType;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public final boolean isImportant() {
        return this.isImportant;
    }

    public final void setDesc(@Nullable String r1) {
        this.desc = r1;
    }

    public final void setIcon(@Nullable String r1) {
        this.icon = r1;
    }

    public final void setImportant(boolean r1) {
        this.isImportant = r1;
    }

    public final void setJumpText(@Nullable String r1) {
        this.jumpText = r1;
    }

    public final void setJumpUri(@Nullable String r1) {
        this.jumpUri = r1;
    }

    public final void setJumpUrl(@Nullable String r1) {
        this.jumpUrl = r1;
    }

    public final void setRoleType(@NotNull List<Integer> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.roleType = r2;
    }

    public final void setTitle(@Nullable String r1) {
        this.title = r1;
    }
}
