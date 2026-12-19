package com.yy.hiyo.component.publicscreen.msg;

import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class AvatarContentMsg extends BaseImMsg implements com.yy.hiyo.channel.cbase.publicscreen.msg.d {
    private int defaultBg;
    private int defaultIconRes;
    private int fromType;
    private String iconUrl;
    private CharSequence mCharSequence;
    private long uid;

    public AvatarContentMsg() {
    }

    public AvatarContentMsg(@Nullable BaseImMsg r1) {
        super(r1);
    }

    public CharSequence getCharSequence() {
        return this.mCharSequence;
    }

    public int getDefaultBg() {
        return this.defaultBg;
    }

    public int getDefaultIconRes() {
        return this.defaultIconRes;
    }

    public int getFromType() {
        return this.fromType;
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public /* bridge */ /* synthetic */ String getLocalType() {
        return com.yy.hiyo.channel.cbase.publicscreen.msg.c.a(this);
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    public CharSequence getSessionTips() {
        return null;
    }

    public long getUid() {
        return this.uid;
    }

    public void setCharSequence(CharSequence r1) {
        this.mCharSequence = r1;
    }

    public void setDefaultBg(int r1) {
        this.defaultBg = r1;
    }

    public void setDefaultIconRes(int r1) {
        this.defaultIconRes = r1;
    }

    public void setFromType(int r1) {
        this.fromType = r1;
    }

    public void setIconUrl(String r1) {
        this.iconUrl = r1;
    }

    public void setUid(long r1) {
        this.uid = r1;
    }
}
