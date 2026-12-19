package com.heytap.mcssdk.mode;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes3.dex */
public class AppMessage extends Message {
    private int mBalanceTime;
    private String mContent;
    private int mDistinctBycontent;
    private long mEndDate;
    private int mForcedDelivery;
    private String mRule;
    private long mStartDate;
    private String mTimeRanges;
    private String mTitle;

    public AppMessage() {
        this.mTimeRanges = "08:00-22:00";
    }

    public int getBalanceTime() {
        return this.mBalanceTime;
    }

    public String getContent() {
        return this.mContent;
    }

    public int getDistinctBycontent() {
        return this.mDistinctBycontent;
    }

    public long getEndDate() {
        return this.mEndDate;
    }

    public int getForcedDelivery() {
        return this.mForcedDelivery;
    }

    public String getRule() {
        return this.mRule;
    }

    public long getStartDate() {
        return this.mStartDate;
    }

    public String getTimeRanges() {
        return this.mTimeRanges;
    }

    public String getTitle() {
        return this.mTitle;
    }

    @Override // com.heytap.mcssdk.mode.Message
    public int getType() {
        return 4098;
    }

    public void setBalanceTime(int r1) {
        this.mBalanceTime = r1;
    }

    public void setContent(String r1) {
        this.mContent = r1;
    }

    public void setDistinctBycontent(int r1) {
        this.mDistinctBycontent = r1;
    }

    public void setEndDate(long r1) {
        this.mEndDate = r1;
    }

    public void setForcedDelivery(int r1) {
        this.mForcedDelivery = r1;
    }

    public void setRule(String r1) {
        this.mRule = r1;
    }

    public void setStartDate(long r1) {
        this.mStartDate = r1;
    }

    public void setTimeRanges(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return;
    L5:
        this.mTimeRanges = r2;
    }

    public void setTitle(String r1) {
        this.mTitle = r1;
    }

    public String toString() {
        return "AppMessage{mTitle='" + this.mTitle + "', mContent='" + this.mContent + "', mStartDate=" + this.mStartDate + ", mEndDate=" + this.mEndDate + ", mBalanceTime=" + this.mBalanceTime + ", mTimeRanges='" + this.mTimeRanges + "', mRule='" + this.mRule + "', mForcedDelivery=" + this.mForcedDelivery + ", mDistinctBycontent=" + this.mDistinctBycontent + '}';
    }
}
