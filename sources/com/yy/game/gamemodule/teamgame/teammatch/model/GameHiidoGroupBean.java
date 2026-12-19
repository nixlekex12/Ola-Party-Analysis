package com.yy.game.gamemodule.teamgame.teammatch.model;

import com.yy.base.utils.DontProguardClass;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class GameHiidoGroupBean {
    Map<String, String> dimens;
    String eventId;
    String eventName;
    String eventSubName;
    Map<String, String> extras;
    Map<String, String> hiddoEventMap;
    String sessionId;
    List<Object> values;

    public GameHiidoGroupBean() {
        this.values = new ArrayList();
        this.dimens = new HashMap();
        this.extras = new HashMap();
    }

    public String getEventId() {
        return this.eventId;
    }

    public Map<String, String> getHiddoEventMap() {
        return this.hiddoEventMap;
    }
}
