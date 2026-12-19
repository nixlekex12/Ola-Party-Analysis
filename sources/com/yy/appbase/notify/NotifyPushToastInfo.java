package com.yy.appbase.notify;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.appbase.service.home.PageType;
import com.yy.base.utils.r;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class NotifyPushToastInfo implements Serializable {
    private String buttonText;
    private int duration;
    private Map<String, Object> ext;
    private String extraString1;
    private String extraString2;
    private String extraString3;
    private int imgResId;
    private String imgUrl;
    private int jumpType;
    private String jumpUri;
    public long minShowTime;
    private c onPushLayoutListener;
    private int priority;
    private int propsCount;
    private CharSequence pushContent;
    private String pushTittle;
    private int pushType;
    private int sex;
    private List<PageType> shieldHomeTabList;
    private List<String> shieldNameWindow;
    private List<Integer> shieldWindow;
    private int source;
    private long targetUid;
    private int textShowType;
    private boolean whetherBlur;
    private boolean whetherCountdown;

    public NotifyPushToastInfo() {
        this.minShowTime = -1;
    }

    public void addShieldHomeTab(List<PageType> r2) {
        if (this.shieldHomeTabList != null) goto L5;
        this.shieldHomeTabList = new ArrayList();
    L5:
        this.shieldHomeTabList.addAll(r2);
    }

    @Deprecated
    public void addShieldWindow(List<Integer> r2) {
        if (this.shieldWindow != null) goto L5;
        this.shieldWindow = new ArrayList();
    L5:
        this.shieldWindow.addAll(r2);
    }

    @Deprecated
    public void addShieldWindow(int... r2) {
        if (this.shieldWindow != null) goto L5;
        this.shieldWindow = new ArrayList();
    L5:
        this.shieldWindow.addAll(r.x(r2));
    }

    public void addShieldWindow(String... r2) {
        if (this.shieldNameWindow != null) goto L5;
        this.shieldNameWindow = new ArrayList();
    L5:
        this.shieldNameWindow.addAll(r.y(r2));
    }

    public void addShieldWindowName(List<String> r2) {
        if (this.shieldNameWindow != null) goto L5;
        this.shieldNameWindow = new ArrayList();
    L5:
        this.shieldNameWindow.addAll(r2);
    }

    public String getButtonText() {
        return this.buttonText;
    }

    public int getDuration() {
        return this.duration;
    }

    @Nullable
    public <T> T getExt(@NonNull String r3, T r4) {
        if (this.ext != null) goto L5;
        this.ext = new HashMap(0);
    L5:
        T r5 = (T) this.ext.get(r3);
        if (r5 != null) goto L8;
    L11:
        return r4;
    L8:
        if (r5.getClass().isInstance(r4) == true) goto L10;
        if (r4 != null) goto L11;
    L10:
        return r5;
    }

    public String getExtraString1() {
        return this.extraString1;
    }

    public String getExtraString2() {
        return this.extraString2;
    }

    public String getExtraString3() {
        return this.extraString3;
    }

    public int getImgResId() {
        return this.imgResId;
    }

    public String getImgUrl() {
        return this.imgUrl;
    }

    public int getJumpType() {
        return this.jumpType;
    }

    public String getJumpUri() {
        return this.jumpUri;
    }

    public c getOnPushLayoutListener() {
        return this.onPushLayoutListener;
    }

    public int getPriority() {
        return this.priority;
    }

    public int getPropsCount() {
        return this.propsCount;
    }

    public CharSequence getPushContent() {
        return this.pushContent;
    }

    public String getPushTittle() {
        return this.pushTittle;
    }

    public int getPushType() {
        return this.pushType;
    }

    public int getSex() {
        return this.sex;
    }

    public int getSource() {
        return this.source;
    }

    public long getTargetUid() {
        return this.targetUid;
    }

    public int getTextShowType() {
        return this.textShowType;
    }

    public boolean getWhetherBlur() {
        return this.whetherBlur;
    }

    public boolean getWhetherCountdown() {
        return this.whetherCountdown;
    }

    public void setButtonText(String r1) {
        this.buttonText = r1;
    }

    public void setDuration(int r1) {
        this.duration = r1;
    }

    public void setExt(@NonNull String r3, Object r4) {
        if (this.ext != null) goto L5;
        this.ext = new HashMap(5);
    L5:
        this.ext.put(r3, r4);
    }

    public void setExtraString1(String r1) {
        this.extraString1 = r1;
    }

    public void setExtraString2(String r1) {
        this.extraString2 = r1;
    }

    public void setExtraString3(String r1) {
        this.extraString3 = r1;
    }

    public void setImgResId(int r1) {
        this.imgResId = r1;
    }

    public void setImgUrl(String r1) {
        this.imgUrl = r1;
    }

    public void setJumpType(int r1) {
        this.jumpType = r1;
    }

    public void setJumpUri(String r1) {
        this.jumpUri = r1;
    }

    public void setOnPushLayoutListener(c r1) {
        this.onPushLayoutListener = r1;
    }

    public void setPriority(int r1) {
        this.priority = r1;
    }

    public void setPropsCount(int r1) {
        this.propsCount = r1;
    }

    public void setPushContent(CharSequence r1) {
        this.pushContent = r1;
    }

    public void setPushTittle(String r1) {
        this.pushTittle = r1;
    }

    public void setPushType(int r1) {
        this.pushType = r1;
    }

    public void setSex(int r1) {
        this.sex = r1;
    }

    public void setSource(int r1) {
        this.source = r1;
    }

    public void setTargetUid(long r1) {
        this.targetUid = r1;
    }

    public void setTextShowType(int r1) {
        this.textShowType = r1;
    }

    public void setWhetherBlur(boolean r1) {
        this.whetherBlur = r1;
    }

    public void setWhetherCountdown(boolean r1) {
        this.whetherCountdown = r1;
    }

    @Deprecated
    public boolean shield(int r2) {
        List<Integer> r0 = this.shieldWindow;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.contains(Integer.valueOf(r2)) == false) goto L7;
        return true;
    }

    public boolean shield(String r2) {
        List<String> r0 = this.shieldNameWindow;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.contains(r2) == false) goto L7;
        return true;
    }

    public boolean shieldHomeTab(PageType r2) {
        List<PageType> r0 = this.shieldHomeTabList;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.contains(r2) == false) goto L7;
        return true;
    }
}
