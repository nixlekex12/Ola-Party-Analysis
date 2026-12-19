package com.yy.hiyo.channel.cbase.publicscreen.msg;

import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;

/* JADX INFO: loaded from: classes6.dex */
public class SysTextMsg extends BaseImMsg {
    private boolean isUnSupport;
    private String name;
    private CharSequence sessionTips;

    @KvoFieldAnnotation(name = "sysMsg")
    private transient Spannable sysMsg;
    private int type;

    public SysTextMsg() {
    }

    public SysTextMsg(BaseImMsg r1) {
        super(r1);
    }

    public String getName() {
        return this.name;
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    public CharSequence getSessionTips() {
        if (TextUtils.isEmpty(this.sessionTips) == false) goto L5;
        Spannable r0 = this.sysMsg;
        if (r0 != null) goto L10;
        return null;
    L10:
        return r0.toString();
    L5:
        return this.sessionTips;
    }

    public Spannable getSysMsg() {
        return this.sysMsg;
    }

    public int getType() {
        return this.type;
    }

    public boolean isUnSupport() {
        return this.isUnSupport;
    }

    public void setName(String r1) {
        this.name = r1;
    }

    public void setSessionTips(CharSequence r1) {
        this.sessionTips = r1;
    }

    public void setSysMsg(Spannable r2) {
        setValue("sysMsg", r2);
    }

    public void setSysMsg(CharSequence r2) {
        setValue("sysMsg", new SpannableStringBuilder(r2));
    }

    public void setSystemName(String r1) {
        this.name = r1;
    }

    public void setType(int r1) {
        this.type = r1;
    }

    public void setUnSupport(boolean r1) {
        this.isUnSupport = r1;
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    public String toString() {
        if (ChannelDefine.a == false) goto L7;
        return super.toString();
    L7:
        return "SysTextMsg{sysMsg='" + this.sysMsg + "'super='" + super.toString() + "'}";
    }
}
