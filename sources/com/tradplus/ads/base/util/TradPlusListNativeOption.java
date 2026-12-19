package com.tradplus.ads.base.util;

import com.inmobi.commons.core.configs.CrashConfig;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class TradPlusListNativeOption implements Serializable {
    private List<Integer> fixedList;
    private int interval;
    private int maxLength;

    public TradPlusListNativeOption() {
        this.interval = 5;
        this.maxLength = CrashConfig.DEFAULT_MAX_NO_OF_LINES;
        this.fixedList = new ArrayList();
    }

    public TradPlusListNativeOption(int r2, int r3) {
        this.interval = 5;
        this.maxLength = CrashConfig.DEFAULT_MAX_NO_OF_LINES;
        this.fixedList = new ArrayList();
        setInterval(r2);
        this.maxLength = r3;
    }

    public void addFixedPosition(int r2) {
        this.fixedList.add(Integer.valueOf(r2));
    }

    public void addFixedPositionByList(int r2) {
        this.fixedList.add(Integer.valueOf(r2));
    }

    public int getFixedItemLength() {
        int r0 = getFixedList().size();
        int r2 = 0;
        if (this.interval <= 0) goto L12;
        if (r0 <= 0) goto L6;
        r2 = getFixedList().get(r0 - 1).intValue();
    L6:
        int r1 = 0;
    L8:
        if (r2 >= this.maxLength) goto L10;
        r1 = r1 + 1;
        r2 = r2 + this.interval;
        goto L8
    L10:
        r2 = r1;
    L12:
        return r0 + r2;
    }

    public List<Integer> getFixedList() {
        return this.fixedList;
    }

    public int getInterval() {
        return this.interval;
    }

    public int getMaxLength() {
        return this.maxLength;
    }

    public void setInterval(int r2) {
        if (r2 >= 5) goto L6;
        if (r2 <= 0) goto L6;
        r2 = 5;
    L6:
        this.interval = r2;
    }

    public void setMaxLength(int r1) {
        this.maxLength = r1;
    }
}
