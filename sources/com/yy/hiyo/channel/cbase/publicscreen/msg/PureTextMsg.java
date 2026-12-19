package com.yy.hiyo.channel.cbase.publicscreen.msg;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import biz.IMSecType;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class PureTextMsg extends BaseImMsg {
    private boolean canBeReported;
    private String extend;
    private boolean isNotSupportMsg;

    @Nullable
    private Map<String, Integer> linkMap;

    @KvoFieldAnnotation(name = "msgText")
    private CharSequence msgText;

    @KvoFieldAnnotation(name = "refreshForce")
    private boolean refreshForce;
    private CharSequence sessionTips;

    public PureTextMsg() {
        this.canBeReported = true;
    }

    public PureTextMsg(BaseImMsg r1) {
        super(r1);
        this.canBeReported = true;
    }

    private void setRefreshForce(boolean r2) {
        setValue("refreshForce", Boolean.valueOf(r2));
    }

    public void forceFreshHolder() {
        setRefreshForce(!this.refreshForce);
    }

    public String getExtend() {
        return this.extend;
    }

    @Nullable
    public Map<String, Integer> getLinkMap() {
        return this.linkMap;
    }

    public CharSequence getMsgText() {
        return this.msgText;
    }

    public String getNoAtContent() {
        CharSequence r0 = this.msgText;
        if (r0 != null) goto L5;
        String r1 = "";
    L6:
        List<MsgSection> r2 = getSections();
        if (r2 == null) goto L22;
        int r3 = 0;
    L10:
        if (r3 >= r2.size()) goto L22;
        MsgSection r4 = r2.get(r3);
        if (r4 == null) goto L21;
        if (r4.getType() != IMSecType.IST_TAT.getValue()) goto L21;
        String r5 = com.yy.base.utils.json.a.f(r4.getContent()).optString("nick");     // Catch: Exception -> L18
    L20:
        r1 = r1.replace("@" + r5, "");
    L18:
        e = move-exception;
        m.e("PureTextMsg", e);
        r5 = "";
    L21:
        r3 = r3 + 1;
    L22:
        return r1;
    L5:
        r1 = r0.toString();
        goto L6
    }

    public String getOriginalContent() {
        List<MsgSection> r0 = getSections();
        if (r.f(r0) == true) goto L13;
        Iterator<MsgSection> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L21;
        MsgSection r2 = r1.next();
        if (r2 == null) goto L6;
        if (r2.getType() != IMSecType.IST_TEXT.getValue()) goto L6;
        return r2.getContent();
    L21:
        return "";
    L13:
        return "";
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    public CharSequence getSessionTips() {
        if (TextUtils.isEmpty(this.sessionTips) == true) goto L7;
        return this.sessionTips;
    L7:
        if (isRevokeMsg() == true) goto L9;
        Object[] r0 = new Object[2];
        r0[0] = getNick();
        CharSequence r2 = this.msgText;
        if (r2 != null) goto L13;
        String r3 = "";
    L14:
        r0[1] = r3;
        return p1.o("%s: %s", r0);
    L13:
        r3 = r2.toString();
        goto L14
    L9:
        return super.getSessionTips();
    }

    public boolean isCanBeReported() {
        return this.canBeReported;
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    public boolean isDisposable(boolean r5) {
        if (r5 == true) goto L4;
    L6:
        return false;
    L4:
        if (super.getFrom() == com.yy.appbase.account.b.n()) goto L6;
        return true;
    }

    public boolean isNotSupportMsg() {
        return this.isNotSupportMsg;
    }

    public void setCanBeReported(boolean r1) {
        this.canBeReported = r1;
    }

    public void setExtend(String r1) {
        this.extend = r1;
    }

    public void setLinkMap(@Nullable Map<String, Integer> r1) {
        this.linkMap = r1;
    }

    public void setMsgText(CharSequence r2) {
        setValue("msgText", r2);
    }

    public void setMsgTextUnbind(CharSequence r1) {
        this.msgText = r1;
    }

    public void setSessionTips(CharSequence r1) {
        this.sessionTips = r1;
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    public String toString() {
        if (ChannelDefine.a == false) goto L7;
        return super.toString();
    L7:
        return "PureTextMsg{msgText='" + this.msgText + "'isNotSupportMsg='" + this.isNotSupportMsg + "'super='" + super.toString() + "'}";
    }
}
