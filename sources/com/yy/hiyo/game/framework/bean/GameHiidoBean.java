package com.yy.hiyo.game.framework.bean;

import com.yy.base.utils.DontProguardClass;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public class GameHiidoBean {
    String eventId;
    Map<String, String> hiddoEventMap;

    public GameHiidoBean() {
    }

    public String getEventId() {
        return this.eventId;
    }

    public Map<String, String> getHiddoEventMap() {
        return this.hiddoEventMap;
    }
}
