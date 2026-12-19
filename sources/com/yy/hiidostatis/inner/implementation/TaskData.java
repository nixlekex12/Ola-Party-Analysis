package com.yy.hiidostatis.inner.implementation;

import com.yy.hiidostatis.inner.util.n;
import java.io.Serializable;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public class TaskData implements Serializable {
    private static final long serialVersionUID = -3875880932357283826L;
    private String act;
    private long aid;
    private String appkey;
    private String content;
    private int crepid;
    private String dataId;
    private long order;
    private int packId;
    private int remain;
    private long time;
    private int tryTimes;
    private String verifyMd5;

    public TaskData(String r3) {
        long r0 = System.currentTimeMillis();
        this.time = r0;
        this.order = r0;
        this.act = r3;
    }

    public String createDataId() {
        return UUID.randomUUID().toString().replaceAll("-", "");
    L5:
        return String.valueOf((long) (Math.random() * 1.0E9d));
    }

    public String createVerifyMd5() {
        return com.yy.hiidostatis.inner.util.cipher.c.h(String.format("%s%s", new Object[]{this.content, "hd!@#$%"}));
    L4:
        return null;
    }

    public boolean equals(Object r2) {
        if (hashCode() != r2.hashCode()) goto L5;
        return true;
    L5:
        return false;
    }

    public String getAct() {
        return this.act;
    }

    public long getAid() {
        return this.aid;
    }

    public String getAppkey() {
        if (com.yy.hiidostatis.message.utils.b.a(this.appkey) == true) goto L7;
        return this.appkey;
    L7:
        return n.l(this.content, "appkey");
    }

    public String getContent() {
        return this.content;
    }

    public int getCrepid() {
        return this.crepid;
    }

    public String getDataId() {
        return this.dataId;
    }

    public long getOrder() {
        return this.order;
    }

    public int getPackId() {
        return this.packId;
    }

    public int getRemain() {
        return this.remain;
    }

    public long getTime() {
        return this.time;
    }

    public int getTryTimes() {
        return this.tryTimes;
    }

    public String getVerifyMd5() {
        return this.verifyMd5;
    }

    public int hashCode() {
        return getDataId().hashCode();
    }

    public void setAid(long r1) {
        this.aid = r1;
    }

    public void setAppkey(String r1) {
        this.appkey = r1;
    }

    public void setContent(String r1) {
        this.content = r1;
    }

    public void setCrepid(int r1) {
        this.crepid = r1;
    }

    public void setDataId(String r1) {
        this.dataId = r1;
    }

    public void setOrder(long r1) {
        this.order = r1;
    }

    public void setPackId(int r1) {
        this.packId = r1;
    }

    public void setRemain(int r1) {
        this.remain = r1;
    }

    public void setTime(long r1) {
        this.time = r1;
    }

    public void setTryTimes(int r1) {
        this.tryTimes = r1;
    }

    public void setVerifyMd5(String r1) {
        this.verifyMd5 = r1;
    }

    public boolean verifyMd5() {
        if (getVerifyMd5() != null) goto L5;
    L10:
        return true;
    L5:
        if (getVerifyMd5().trim().length() == 0) goto L10;
        if (getVerifyMd5().equals(createVerifyMd5()) == true) goto L10;
        return false;
    }
}
