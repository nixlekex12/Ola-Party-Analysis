package com.yy.hiyo.channel.publicscreen;

import kotlin.Deprecated;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class BaseImMsgWrap extends BaseImMsg {
    public BaseImMsgWrap() {
    }

    public BaseImMsgWrap(@Nullable BaseImMsg r1) {
        super(r1);
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    @NotNull
    public CharSequence getSessionTips() {
        return "";
    }
}
