package com.huawei.hms.support.api.entity.push;

import com.huawei.hms.core.aidl.IMessageEntity;
import com.huawei.hms.core.aidl.annotation.Packed;

/* JADX INFO: loaded from: classes4.dex */
public class UpSendMsgReq implements IMessageEntity {

    @Packed
    public String collapseKey;

    @Packed
    public String data;

    @Packed
    public String msgId;

    @Packed
    public String msgType;

    @Packed
    public String packageName;

    @Packed
    public int receiptMode;

    @Packed
    public int sendMode;

    @Packed
    public String to;

    @Packed
    public String token;

    @Packed
    public int ttl;

    public UpSendMsgReq() {
    }

    public String getCollapseKey() {
        return this.collapseKey;
    }

    public String getData() {
        return this.data;
    }

    public String getMessageId() {
        return this.msgId;
    }

    public String getMessageType() {
        return this.msgType;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public int getReceiptMode() {
        return this.receiptMode;
    }

    public int getSendMode() {
        return this.sendMode;
    }

    public String getTo() {
        return this.to;
    }

    public String getToken() {
        return this.token;
    }

    public int getTtl() {
        return this.ttl;
    }

    public void setCollapseKey(String r1) {
        this.collapseKey = r1;
    }

    public void setData(String r1) {
        this.data = r1;
    }

    public void setMessageId(String r1) {
        this.msgId = r1;
    }

    public void setMessageType(String r1) {
        this.msgType = r1;
    }

    public void setPackageName(String r1) {
        this.packageName = r1;
    }

    public void setReceiptMode(int r1) {
        this.receiptMode = r1;
    }

    public void setSendMode(int r1) {
        this.sendMode = r1;
    }

    public void setTo(String r1) {
        this.to = r1;
    }

    public void setToken(String r1) {
        this.token = r1;
    }

    public void setTtl(int r1) {
        this.ttl = r1;
    }
}
