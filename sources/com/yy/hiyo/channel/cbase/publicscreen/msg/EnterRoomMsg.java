package com.yy.hiyo.channel.cbase.publicscreen.msg;

import androidx.annotation.Nullable;
import com.yy.hiyo.channel.base.bean.u1;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.ihago.money.api.usercard.ECardType;

/* JADX INFO: loaded from: classes6.dex */
public class EnterRoomMsg extends BaseImMsg implements d {
    private String iconUrl;
    private boolean isBBSEntry;
    boolean isCanMerge;
    boolean isNobleEntry;
    private boolean isOwner;
    private String nick;
    String nobleIcon;
    private int source;
    private long uid;
    public List<u1> vipCard;

    public EnterRoomMsg() {
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public /* bridge */ /* synthetic */ String getLocalType() {
        return c.a(this);
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    public String getNick() {
        return this.nick;
    }

    public String getNobleIcon() {
        return this.nobleIcon;
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    public CharSequence getSessionTips() {
        return null;
    }

    public int getSource() {
        return this.source;
    }

    @Nullable
    public List<u1> getTitleCards() {
        if (this.vipCard == null) goto L11;
        ArrayList r0 = new ArrayList();
        Iterator<u1> r1 = this.vipCard.iterator();
    L6:
        if (r1.hasNext() == false) goto L10;
        u1 r2 = r1.next();
        if (r2.b() == ECardType.CARD_TYPE_VIP_SHADING.getValue()) goto L6;
        r0.add(r2);
        goto L6
    L10:
        return r0;
    L11:
        return null;
    }

    public long getUid() {
        return this.uid;
    }

    @Nullable
    public u1 getVipBackgroundCard() {
        List<u1> r0 = this.vipCard;
        if (r0 != null) goto L5;
        return null;
    L5:
        Iterator<u1> r1 = r0.iterator();
    L7:
        if (r1.hasNext() == false) goto L11;
        u1 r2 = r1.next();
        if (r2.b() != ECardType.CARD_TYPE_VIP_SHADING.getValue()) goto L7;
        return r2;
    L11:
        return null;
    }

    public boolean isBBSEntry() {
        return this.isBBSEntry;
    }

    public boolean isCanMerge() {
        return this.isCanMerge;
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    public boolean isDisposable(boolean r7) {
        long r2 = com.yy.appbase.account.b.n();
        long r4 = this.uid;
        if (r7 == false) goto L10;
        if (r2 != r4) goto L16;
        return false;
    L16:
        return true;
    L10:
        if (r2 != r4) goto L12;
    L14:
        return false;
    L12:
        if (this.isOwner == true) goto L14;
        return true;
    }

    public boolean isNobleEntry() {
        return this.isNobleEntry;
    }

    public boolean isOwner() {
        return this.isOwner;
    }

    public void setBBSEntry(boolean r1) {
        this.isBBSEntry = r1;
    }

    public void setCanMerge(boolean r1) {
        this.isCanMerge = r1;
    }

    public void setIconUrl(String r1) {
        this.iconUrl = r1;
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    public void setNick(String r1) {
        this.nick = r1;
    }

    public void setNobleEntry(boolean r1) {
        this.isNobleEntry = r1;
    }

    public void setNobleIcon(String r1) {
        this.nobleIcon = r1;
    }

    public void setOwner(boolean r1) {
        this.isOwner = r1;
    }

    public void setSource(int r1) {
        this.source = r1;
    }

    public void setUid(long r1) {
        this.uid = r1;
    }
}
