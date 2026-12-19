package com.yy.hiyo.voice.base.roomvoice;

import com.yy.hiyo.voice.base.bean.UserSpeakStatus;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes9.dex */
public interface b extends com.hgrouter.service.b {
    e Ia(String r1, @RoomDef$RoomScene int r2, a r3);

    ConcurrentHashMap<Long, UserSpeakStatus> Mm();

    void m6(e r1, @RoomDef$RoomScene int r2);
}
