package com.tp.adx.sdk.bean;

import com.tp.adx.open.TPInnerAdListener;
import com.tp.adx.sdk.event.InnerSendEventMessage;
import com.tp.vast.VastVideoConfig;

/* JADX INFO: loaded from: classes4.dex */
public class TPFullScreenInfo {
    private String adUnitId;
    private TPPayloadInfo.SeatBid.Bid bidInfo;
    private boolean canFullClick;
    private String countdown_color;
    private int countdown_style;
    private int endcard2_close_time;
    private String endcard2_icon;
    private String endcard2_title;
    private int endcard_close_time;
    private InnerSendEventMessage innerSendEventMessage;
    private int interstitial_video_skip_time;
    private boolean isHtml;
    private boolean isMute;
    private int isRewared;
    private boolean needSecondEndCard;
    private int skipTime;
    private int skip_btn_ratio;
    private TPInnerAdListener tpInnerAdListener;
    private TPPayloadInfo tpPayloadInfo;
    private VastVideoConfig vastVideoConfig;

    public TPFullScreenInfo() {
    }

    public String getAdUnitId() {
        return this.adUnitId;
    }

    public TPPayloadInfo.SeatBid.Bid getBidInfo() {
        return this.bidInfo;
    }

    public String getCountdown_color() {
        return this.countdown_color;
    }

    public int getCountdown_style() {
        return this.countdown_style;
    }

    public int getEndcard2_close_time() {
        return this.endcard2_close_time;
    }

    public String getEndcard2_icon() {
        return this.endcard2_icon;
    }

    public String getEndcard2_title() {
        return this.endcard2_title;
    }

    public int getEndcard_close_time() {
        return this.endcard_close_time;
    }

    public InnerSendEventMessage getInnerSendEventMessage() {
        return this.innerSendEventMessage;
    }

    public int getInterstitial_video_skip_time() {
        return this.interstitial_video_skip_time;
    }

    public int getIsRewared() {
        return this.isRewared;
    }

    public int getSkipTime() {
        return this.skipTime;
    }

    public int getSkip_btn_ratio() {
        return this.skip_btn_ratio;
    }

    public TPInnerAdListener getTpInnerAdListener() {
        return this.tpInnerAdListener;
    }

    public TPPayloadInfo getTpPayloadInfo() {
        return this.tpPayloadInfo;
    }

    public VastVideoConfig getVastVideoConfig() {
        return this.vastVideoConfig;
    }

    public boolean isCanFullClick() {
        return this.canFullClick;
    }

    public boolean isHtml() {
        return this.isHtml;
    }

    public boolean isMute() {
        return this.isMute;
    }

    public boolean isNeedSecondEndCard() {
        return this.needSecondEndCard;
    }

    public void setAdUnitId(String r1) {
        this.adUnitId = r1;
    }

    public void setBidInfo(TPPayloadInfo.SeatBid.Bid r1) {
        this.bidInfo = r1;
    }

    public void setCanFullClick(boolean r1) {
        this.canFullClick = r1;
    }

    public void setCountdown_color(String r1) {
        this.countdown_color = r1;
    }

    public void setCountdown_style(int r1) {
        this.countdown_style = r1;
    }

    public void setEndcard2_close_time(int r1) {
        this.endcard2_close_time = r1;
    }

    public void setEndcard2_icon(String r1) {
        this.endcard2_icon = r1;
    }

    public void setEndcard2_title(String r1) {
        this.endcard2_title = r1;
    }

    public void setEndcard_close_time(int r1) {
        this.endcard_close_time = r1;
    }

    public void setHtml(boolean r1) {
        this.isHtml = r1;
    }

    public void setInnerSendEventMessage(InnerSendEventMessage r1) {
        this.innerSendEventMessage = r1;
    }

    public void setInterstitial_video_skip_time(int r1) {
        this.interstitial_video_skip_time = r1;
    }

    public void setIsRewared(int r1) {
        this.isRewared = r1;
    }

    public void setMute(boolean r1) {
        this.isMute = r1;
    }

    public void setNeedSecondEndCard(boolean r1) {
        this.needSecondEndCard = r1;
    }

    public void setSkipTime(int r1) {
        this.skipTime = r1;
    }

    public void setSkip_btn_ratio(int r1) {
        this.skip_btn_ratio = r1;
    }

    public void setTpInnerAdListener(TPInnerAdListener r1) {
        this.tpInnerAdListener = r1;
    }

    public void setTpPayloadInfo(TPPayloadInfo r1) {
        this.tpPayloadInfo = r1;
    }

    public void setVastVideoConfig(VastVideoConfig r1) {
        this.vastVideoConfig = r1;
    }
}
