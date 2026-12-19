package com.yy.hiyo.channel.base.bean.plugins;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.hiyo.channel.base.bean.d1;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public class ChannelPluginData extends e {
    private boolean autoSwitch;
    private Map<String, Object> ext;

    @KvoFieldAnnotation(name = "id")
    private String id;

    @KvoFieldAnnotation(name = "isStarted")
    private boolean isStarted;
    private String joinCtx;
    private String joinUrl;
    public int mode;
    private d1 paidLiveStatus;
    private long template;
    private long version;

    private ChannelPluginData() {
        this.ext = new HashMap();
    }

    @SuppressLint({"SwitchIntDef"})
    public ChannelPluginData(int r3, String r4) {
        this.ext = new HashMap();
        this.mode = r3;
        setId(r4);
        if (r.e(r4) == true) goto L5;
        return;
    L5:
        if (r3 != 1) goto L7;
        String r5 = "base";
    L15:
        setId(r5);
        return;
    L7:
        if (r3 != 10) goto L9;
        r5 = "chat";
        goto L15
    L9:
        if (g.f == true) goto L12;
        return;
    L12:
        throw new IllegalStateException("ChannelPluginData, mode: " + r3 + ", plugin id is null");
    }

    private String getExtInfo() {
        return "ext=" + this.ext.get("extString") + ", ext2=" + this.ext.get("plugin_launcher");
    }

    private void setStarted(boolean r2) {
        setValue("isStarted", Boolean.valueOf(r2));
    }

    public <T> T getExt(String r2, T r3) {
        T r4 = (T) this.ext.get(r2);
        if (r4 == null) goto L5;
        return r4;
    L5:
        return r3;
    }

    public String getId() {
        return this.id;
    }

    public String getJoinCtx() {
        return this.joinCtx;
    }

    public String getJoinUrl() {
        return this.joinUrl;
    }

    public int getMode() {
        return this.mode;
    }

    @Nullable
    public d1 getPaidLiveStatus() {
        return this.paidLiveStatus;
    }

    public String getPluginId() {
        return this.id;
    }

    public String getRoomType() {
        int r0 = this.mode;
        if (r0 != 11) goto L5;
        return "3";
    L5:
        if (r0 != 200) goto L7;
    L14:
        return "2";
    L7:
        if (r0 == 300) goto L14;
        switch(r0) {
            case 13: goto L13;
            case 14: goto L12;
            case 15: goto L11;
            default: goto L9;
        };
    L9:
        switch(r0) {
            case 100: goto L14;
            case 101: goto L14;
            case 102: goto L14;
            case 103: goto L14;
            default: goto L10;
        };
    L10:
        return "1";
    L11:
        return "5";
    L12:
        return "6";
    L13:
        return "4";
    }

    public long getTemplate() {
        return this.template;
    }

    public long getVersion() {
        return this.version;
    }

    public String getVideoRoundId() {
        return (String) getExt("round_id", "");
    }

    public boolean isAutoSwitch() {
        return this.autoSwitch;
    }

    public boolean isCamp() {
        return "camp_unity_3d".equals(this.id);
    }

    public boolean isKtv3D() {
        String r0 = (String) getExt("extString", "");
        if (TextUtils.isEmpty(r0) == false) goto L5;
    L9:
        return false;
    L5:
        if (r0.contains("is_ktv_open") == false) goto L9;
        return com.yy.base.utils.json.a.f(r0).getBoolean("is_ktv_open");
    L8:
        m.d("ChannelPluginData", "parse ktv3d error", new Object[0]);
        goto L9
    }

    public boolean isPaidLive() {
        return ((Boolean) getExt("is_paid_show", Boolean.FALSE)).booleanValue();
    }

    public boolean isParty3D() {
        if (this.mode != 19) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isStarted() {
        return this.isStarted;
    }

    public boolean isVideoMode() {
        return ((Boolean) getExt("is_video_open", Boolean.FALSE)).booleanValue();
    }

    public void putExt(String r2, Object r3) {
        this.ext.put(r2, r3);
    }

    public void setAutoSwitch(boolean r1) {
        this.autoSwitch = r1;
    }

    public void setId(String r2) {
        setValue("id", r2);
    }

    public void setPaidLiveStatus(@Nullable d1 r1) {
        this.paidLiveStatus = r1;
    }

    public void setTemplate(long r1) {
        this.template = r1;
    }

    public void setVersion(long r1) {
        this.version = r1;
    }

    public String toString() {
        return "ChannelPluginData{id='" + this.id + "', template=" + this.template + ", version=" + this.version + ", mode=" + this.mode + ", isvideo=" + isVideoMode() + ", isStarted=" + this.isStarted + ", joinCtx='" + this.joinCtx + "', joinUrl='" + this.joinUrl + "', ext='" + getExtInfo() + "', autoSwitch='" + this.autoSwitch + "'}";
    }

    public void update(ChannelPluginData r4) {
        this.mode = r4.mode;
        setId(r4.id);
        this.version = r4.version;
        this.template = r4.template;
        this.ext = r4.ext;
        this.joinCtx = r4.joinCtx;
        this.joinUrl = r4.joinUrl;
        this.autoSwitch = r4.autoSwitch;
        this.paidLiveStatus = r4.paidLiveStatus;
        m.l("ChannelPluginData", "update ext:%s, hash:%s", new Object[]{getExtInfo(), Integer.valueOf(hashCode())});
        setStarted(r4.isStarted);
    }

    public void update(String r4, long r5, long r7) {
        if (r7 <= 0) goto L5;
        this.version = r7;
    L5:
        this.template = r5;
        if (p1.G(r4) == false) goto L9;
        setId(r4);
        return;
    }

    public void update(String r4, String r5) {
        m.l("ChannelPluginData", "update joinCtx %s, joinUrl %s", new Object[]{r4, r5});
        this.joinCtx = r4;
        this.joinUrl = r5;
    }

    public void update(boolean r4, String r5, String r6) {
        m.l("ChannelPluginData", "update isStarted %s, joinCtx %s, joinUrl %s", new Object[]{Boolean.valueOf(r4), r5, r6});
        this.joinCtx = r5;
        this.joinUrl = r6;
        setStarted(r4);
    }
}
