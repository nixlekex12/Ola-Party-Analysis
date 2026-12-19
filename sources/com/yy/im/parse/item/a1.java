package com.yy.im.parse.item;

import androidx.annotation.Nullable;
import com.yy.im.controller.ImOufOfLineManager;

/* JADX INFO: loaded from: classes9.dex */
public class a1 extends com.yy.im.parse.a {
    public a1() {
    }

    @Override // com.yy.im.parse.a
    @Nullable
    public com.yy.hiyo.im.base.data.f a(com.yy.hiyo.im.base.o r4) {
        com.yy.base.logger.m.l("IImMsgParse", "敏感词消息", new Object[0]);
        ImOufOfLineManager.INSTANCE.onReceiveOutOfLine(r4);
        return null;
    }
}
