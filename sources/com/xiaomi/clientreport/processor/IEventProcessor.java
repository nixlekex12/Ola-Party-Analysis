package com.xiaomi.clientreport.processor;

import com.xiaomi.clientreport.data.a;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public interface IEventProcessor {
    String bytesToString(byte[] r1);

    void setEventMap(HashMap<String, ArrayList<a>> r1);

    byte[] stringToBytes(String r1);
}
