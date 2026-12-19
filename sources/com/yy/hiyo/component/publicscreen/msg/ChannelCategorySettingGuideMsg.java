package com.yy.hiyo.component.publicscreen.msg;

import com.yy.appbase.unifyconfig.config.GroupChatClassificationData;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.j;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class ChannelCategorySettingGuideMsg extends BaseImMsg implements com.yy.hiyo.channel.cbase.publicscreen.msg.d {

    @NotNull
    private List<GroupChatClassificationData> categoryList;

    @NotNull
    private String gid;

    public ChannelCategorySettingGuideMsg() {
        setTs(j.r0() / ((long) 1000));
        this.gid = "";
        this.categoryList = new ArrayList();
    }

    public ChannelCategorySettingGuideMsg(@Nullable BaseImMsg r5) {
        super(r5);
        setTs(j.r0() / ((long) 1000));
        this.gid = "";
        this.categoryList = new ArrayList();
    }

    @NotNull
    public final List<GroupChatClassificationData> getCategoryList() {
        return this.categoryList;
    }

    @NotNull
    public final String getGid() {
        return this.gid;
    }

    public /* bridge */ /* synthetic */ String getLocalType() {
        return com.yy.hiyo.channel.cbase.publicscreen.msg.c.a(this);
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    @Nullable
    public CharSequence getSessionTips() {
        return null;
    }

    public final void setCategoryList(@NotNull List<GroupChatClassificationData> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.categoryList = r2;
    }

    public final void setGid(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.gid = r2;
    }
}
