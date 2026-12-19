package com.yy.hiyo.channel.component.seat.bean;

import androidx.lifecycle.t;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.event.kvo.e;
import com.yy.base.logger.m;
import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.channel.base.bean.g;
import com.yy.hiyo.channel.base.bean.l0;
import com.yy.hiyo.channel.base.e0;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public class SeatItem extends e implements Cloneable, l0 {
    public int index;
    public boolean isEnemy;
    public t<Boolean> isNoble;
    public boolean isSpeaking;
    public int level;
    public boolean lost;
    public g mCalculatorData;
    public t<String> nickNameColor;
    public t<com.yy.hiyo.wallet.base.privilege.bean.b> nobleColor;
    public Object payLoad;
    public int roleType;
    public long statusFlag;
    public int surrenderState;
    public int theme;
    public long ts;
    public long uid;
    public UserInfoKS userInfo;
    public boolean warning;

    public SeatItem() {
        this.userInfo = ((g0) ServiceManagerProxy.getService(g0.class)).u3(0);
        this.nickNameColor = new t();
        this.isNoble = new t();
        this.nobleColor = new t();
        this.surrenderState = 0;
        this.mCalculatorData = new g();
    }

    public static boolean isContentSame(SeatItem r5, SeatItem r6) {
        if (r5.uid == r6.uid) goto L5;
    L27:
        return false;
    L5:
        if (r5.userInfo != r6.userInfo) goto L27;
        if (r5.index != r6.index) goto L27;
        if (r5.ts != r6.ts) goto L27;
        if (r5.statusFlag != r6.statusFlag) goto L27;
        if (r5.isSpeaking != r6.isSpeaking) goto L27;
        if (r5.mCalculatorData.b() != r6.mCalculatorData.b()) goto L27;
        if (r5.mCalculatorData.g() != r6.mCalculatorData.g()) goto L27;
        if (r5.mCalculatorData.a() != r6.mCalculatorData.a()) goto L27;
        if (r5.mCalculatorData.h() != r6.mCalculatorData.h()) goto L27;
        if (r5.payLoad != r6.payLoad) goto L27;
        if (r5.roleType != r6.roleType) goto L27;
        return true;
    }

    protected Object clone() throws CloneNotSupportedException {
        return (SeatItem) super.clone();
    }

    public SeatItem copy() {
        return (SeatItem) clone();
    L4:
        e = move-exception;
        m.e("SeatItem", e);
        return null;
    }

    public boolean hasUser() {
        if (this.uid <= 0) goto L9;
        UserInfoKS r0 = this.userInfo;
        if (r0 == null) goto L9;
        if (r0.uid <= 0) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // com.yy.hiyo.channel.base.bean.l0
    public int index() {
        return this.index;
    }

    public boolean isFreezed() {
        return e0.a(this.statusFlag);
    }

    public boolean isGameReady() {
        return e0.b(this.statusFlag);
    }

    public boolean isLocked() {
        return e0.c(this.statusFlag);
    }

    public boolean isMe() {
        if (this.uid != com.yy.appbase.account.b.n()) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isMicForbidden() {
        return e0.e(this.statusFlag);
    }

    public boolean isMicOpen() {
        return e0.f(this.statusFlag);
    }

    @Override // com.yy.hiyo.channel.base.bean.l0
    public long status() {
        return this.statusFlag;
    }

    public String toString() {
        return "SeatItem{statusFlag=" + this.statusFlag + ", index=" + this.index + ", ts=" + this.ts + ", uid=" + this.uid + ", userInfo=" + this.userInfo + ", isSpeaking=" + this.isSpeaking + ", mCalculatorType=" + this.mCalculatorData.b() + ", calculatorValue=" + this.mCalculatorData.a() + ", isNeedLarge=" + this.mCalculatorData.k() + ", isFirstCharmValue=" + this.mCalculatorData.h() + ", isCalculatorRaise=" + this.mCalculatorData.g() + ", roleType=" + this.roleType + ", payLoad=" + this.payLoad + ", isEnemy=" + this.isEnemy + '}';
    }

    @Override // com.yy.hiyo.channel.base.bean.l0
    public long ts() {
        return this.ts;
    }

    @Override // com.yy.hiyo.channel.base.bean.l0
    public long uid() {
        return this.uid;
    }
}
