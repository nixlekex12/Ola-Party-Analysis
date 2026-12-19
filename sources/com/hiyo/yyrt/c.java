package com.hiyo.yyrt;

import org.cocos2dx.lib.common.sep.service.YYRtGameService1;
import org.cocos2dx.lib.common.sep.service.YYRtGameService2;
import org.cocos2dx.lib.common.sep.service.YYRtGameService3;
import org.cocos2dx.lib.common.sep.service.YYRtGameService4;
import org.cocos2dx.lib.common.sep.service.YYRtGameService5;

/* JADX INFO: loaded from: classes4.dex */
public class c implements com.hiyo.sepservice.service.c {
    public c() {
    }

    @Override // com.hiyo.sepservice.service.c
    public String a() {
        return "yyrt";
    }

    @Override // com.hiyo.sepservice.service.c
    public Class<?> b(int r2) {
        if (r2 != 1) goto L5;
        return YYRtGameService1.class;
    L5:
        if (r2 != 2) goto L7;
        return YYRtGameService2.class;
    L7:
        if (r2 != 3) goto L9;
        return YYRtGameService3.class;
    L9:
        if (r2 == 4) goto L12;
        return YYRtGameService5.class;
    L12:
        return YYRtGameService4.class;
    }
}
