package com.yy.hiyo.component.publicscreen.msg;

import com.yy.hiyo.channel.base.bean.ShareLinkBean;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class ShareLinkMsg extends BaseImMsg {

    @Nullable
    private ShareLinkBean shareLinkInfo;

    public ShareLinkMsg(@NotNull ShareLinkBean r2) {
        Intrinsics.checkNotNullParameter(r2, "bean");
        this.shareLinkInfo = r2;
    }

    public ShareLinkMsg(@Nullable BaseImMsg r1) {
        super(r1);
    }

    @Nullable
    public final ShareLinkBean getShareLinkInfo() {
        return this.shareLinkInfo;
    }

    public final void setShareLinkInfo(@Nullable ShareLinkBean r1) {
        this.shareLinkInfo = r1;
    }
}
