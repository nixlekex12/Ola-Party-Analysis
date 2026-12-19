package com.yy.hiyo.component.publicscreen.msg;

import com.yy.hiyo.channel.base.bean.LackUserInfoBean;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class LackUserInfoMsg extends BaseImMsg {

    @Nullable
    private LackUserInfoBean lackUserInfoBean;

    public LackUserInfoMsg(@NotNull LackUserInfoBean r2) {
        Intrinsics.checkNotNullParameter(r2, "bean");
        this.lackUserInfoBean = r2;
    }

    public LackUserInfoMsg(@Nullable BaseImMsg r1) {
        super(r1);
    }

    @Nullable
    public final LackUserInfoBean getLackUserInfoBean() {
        return this.lackUserInfoBean;
    }

    public final void setLackUserInfoBean(@Nullable LackUserInfoBean r1) {
        this.lackUserInfoBean = r1;
    }
}
