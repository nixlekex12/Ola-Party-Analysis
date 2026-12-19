package com.yy.hiyo.channel.plugins.bocai.seat.bean;

import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.plugins.bocai.data.bean.a;

/* JADX INFO: loaded from: classes7.dex */
public class WealthSeatItem extends SeatItem {
    private int diamond;
    private boolean isReady;
    private a mGameResultInfo;
    private boolean mHasShowResult;
    private boolean mIsFirstNmber;
    private boolean mIsShowPrepare;
    private int mNextIndex;

    public WealthSeatItem() {
    }

    public int getDiamond() {
        return this.diamond;
    }

    public a getGameResultInfo() {
        return this.mGameResultInfo;
    }

    public int getNextIndex() {
        return this.mNextIndex;
    }

    public boolean hasShowResult() {
        return this.mHasShowResult;
    }

    public boolean isFirstNumber() {
        return this.mIsFirstNmber;
    }

    public boolean isReady() {
        return this.isReady;
    }

    public boolean isShowPrepare() {
        return this.mIsShowPrepare;
    }

    public void setDiamond(int r1) {
        this.diamond = r1;
    }

    public void setFirstNumber(boolean r1) {
        this.mIsFirstNmber = r1;
    }

    public void setGameResultInfo(a r1) {
        this.mGameResultInfo = r1;
    }

    public void setHasShowResult(boolean r1) {
        this.mHasShowResult = r1;
    }

    public void setIsShowPrepare(boolean r1) {
        this.mIsShowPrepare = r1;
    }

    public void setNextIndex(int r1) {
        this.mNextIndex = r1;
    }

    public void setReady(boolean r1) {
        this.isReady = r1;
    }

    @Override // com.yy.hiyo.channel.component.seat.bean.SeatItem
    public String toString() {
        return "WealthSeatItem{diamond=" + this.diamond + ", isReady=" + this.isReady + ", mGameResultInfo=" + this.mGameResultInfo + ", mHasShowResult=" + this.mHasShowResult + ", mIsShowPrepare=" + this.mIsShowPrepare + ", mNextIndex=" + this.mNextIndex + ", mIsFirstNmber=" + this.mIsFirstNmber + ", statusFlag=" + this.statusFlag + ", index=" + this.index + ", uid=" + this.uid + ", userInfo=" + this.userInfo + ", isSpeaking=" + this.isSpeaking + ", mCalculatorType=" + this.mCalculatorData.b() + ", calculatorValue=" + this.mCalculatorData.a() + ", isNeedLarge=" + this.mCalculatorData.k() + ", isFirstCharmValue=" + this.mCalculatorData.h() + ", isCalculatorRaise=" + this.mCalculatorData.g() + ", payLoad=" + this.payLoad + '}';
    }
}
