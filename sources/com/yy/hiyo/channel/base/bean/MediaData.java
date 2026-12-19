package com.yy.hiyo.channel.base.bean;

import androidx.annotation.Keep;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class MediaData extends com.yy.base.event.kvo.e {
    public static final String kvo_listUpdated = "listUpdated";

    @KvoFieldAnnotation(name = kvo_listUpdated)
    private Object listUpdated;
    private HashMap<Long, Boolean> speakList;
    private v0 tokenInfo;

    public MediaData() {
        this.tokenInfo = new v0();
        this.speakList = new HashMap(8);
    }

    private void setListUpdated(Object r2) {
        setValue(kvo_listUpdated, r2);
    }

    public HashMap<Long, Boolean> getSpeakList() {
        return this.speakList;
    }

    public v0 getTokenInfo() {
        return this.tokenInfo;
    }

    public void setSpeakList(HashMap<Long, Boolean> r1) {
        this.speakList = r1;
        setListUpdated(new Object());
    }

    public void setTokenInfo(v0 r1) {
        this.tokenInfo = r1;
    }
}
