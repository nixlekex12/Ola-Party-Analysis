package com.yy.hiyo.wallet.base.revenue.gift.param;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class ShowGiftPanelParam extends e {
    private int from;
    private boolean giftCarouselAnim;
    private String giftTab;

    @KvoFieldAnnotation(name = "propId")
    private int propId;
    private String roomId;

    @KvoFieldAnnotation(name = "seatUser")
    private List<b> seatUser;
    private boolean selectPropPacketTab;
    private List<Long> selectedUid;
    private int useChannel;

    public ShowGiftPanelParam(int r2) {
        this.selectedUid = new ArrayList();
        this.giftTab = "";
        this.selectPropPacketTab = false;
        this.giftCarouselAnim = false;
        this.from = r2;
    }

    public int getFrom() {
        return this.from;
    }

    public String getGiftTab() {
        return this.giftTab;
    }

    public int getPropId() {
        return this.propId;
    }

    public String getRoomId() {
        return this.roomId;
    }

    public List<b> getSeatUser() {
        return this.seatUser;
    }

    public List<Long> getSelectedUid() {
        return this.selectedUid;
    }

    public int getUseChannel() {
        return this.useChannel;
    }

    public boolean isGiftCarouselAnim() {
        return this.giftCarouselAnim;
    }

    public boolean isSelectPropPacketTab() {
        return this.selectPropPacketTab;
    }

    public void setFrom(int r1) {
        this.from = r1;
    }

    public void setGiftCarouselAnim(boolean r1) {
        this.giftCarouselAnim = r1;
    }

    public void setGiftTab(String r1) {
        this.giftTab = r1;
    }

    public void setPropId(int r2) {
        setValue("propId", Integer.valueOf(r2));
    }

    public void setRoomId(String r1) {
        this.roomId = r1;
    }

    public void setSeatUser(List<b> r2) {
        setValue("seatUser", r2);
    }

    public void setSelectPropPacketTab(boolean r1) {
        this.selectPropPacketTab = r1;
    }

    public void setSelectedUid(List<Long> r2) {
        this.selectedUid.clear();
        this.selectedUid.addAll(r2);
    }

    public void setUseChannel(int r1) {
        this.useChannel = r1;
    }
}
