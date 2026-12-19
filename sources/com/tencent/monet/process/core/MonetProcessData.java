package com.tencent.monet.process.core;

import androidx.annotation.Keep;
import com.tencent.monet.api.data.MonetPacket;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public class MonetProcessData {
    private String mName;
    private MonetPacket mPacketData;
    private ArrayList<MonetProcessParams> mParams;

    private MonetProcessData() {
        this.mParams = new ArrayList();
    }

    @Keep
    public MonetProcessData(MonetPacket r2, List<MonetProcessParams> r3, String r4) {
        ArrayList<MonetProcessParams> r0 = new ArrayList();
        this.mParams = r0;
        this.mPacketData = r2;
        if (r3 == null) goto L5;
        r0.addAll(r3);
    L5:
        this.mName = r4;
    }

    @Keep
    public String getName() {
        return this.mName;
    }

    @Keep
    public MonetPacket getPacketData() {
        return this.mPacketData;
    }

    @Keep
    public ArrayList<MonetProcessParams> getParams() {
        return this.mParams;
    }
}
