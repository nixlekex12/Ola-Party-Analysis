package com.yy.hiyo.wallet.prop.gift.effect;

import com.yy.appbase.account.b;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.g;
import com.yy.hiyo.wallet.base.revenue.gift.bean.i;
import com.yy.hiyo.wallet.base.revenue.prop.bean.c;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.PriorityBlockingQueue;

/* JADX INFO: loaded from: classes9.dex */
public class GiftEffectInfo extends e {

    @KvoFieldAnnotation(name = "everyEffectFinish")
    private int everyEffectFinish;
    c expand;
    private g giftBroInfo;
    private i giftComboInfo;
    final Queue<i> giftComboInfoQueue;
    GiftItemInfo giftInfo;
    private boolean isStop;
    private long lastComboStamp;
    private int lastHit;
    private int lastState;
    int level;
    private Runnable mNextTask;

    @KvoFieldAnnotation(name = "state")
    private int state;

    class a implements Runnable {
        final /* synthetic */ GiftEffectInfo a;

        a(GiftEffectInfo r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            GiftEffectInfo.access$000(this.a);
        }
    }

    public GiftEffectInfo() {
        this.giftComboInfoQueue = new PriorityBlockingQueue();
        this.state = -1;
        this.lastState = -1;
        this.lastHit = 0;
        this.isStop = false;
        this.mNextTask = new a(this);
    }

    static /* synthetic */ void access$000(GiftEffectInfo r0) {
        r0.nextCombo();
    }

    private boolean isSameBro(g r2) {
        if (r2 == null) goto L9;
        g r0 = this.giftBroInfo;
        if (r0 != null) goto L6;
        return false;
    L6:
        if (r2.equals(r0) == false) goto L12;
        return true;
    L12:
        return false;
    L9:
        return false;
    }

    private void nextCombo() {
        if (this.giftComboInfoQueue.isEmpty() == false) goto L6;
        return;
    L6:
        if (this.state != (-1)) goto L9;
        m.d("FTGiftEffectInfo", "nextCombo queue is not empty, but state is not invalid", new Object[0]);
        this.giftComboInfoQueue.clear();
        return;
    L9:
        u.Z(this.mNextTask);
        long r0 = 500 - Math.abs(this.lastComboStamp - System.currentTimeMillis());
        if (r0 >= 0) goto L13;
        r0 = 0;
    L13:
        if (r0 <= 100) goto L16;
        u.X(this.mNextTask, r0);
        return;
    L16:
        i r1 = this.giftComboInfoQueue.poll();
        m.l("FTGiftEffectInfo", "nextCombo cur: %s, next: %s", new Object[]{this.giftComboInfo, r1});
        if (r1.b() == 1) goto L19;
        setGiftComboInfo(r1);
        u.X(this.mNextTask, 500);
        return;
    L19:
        nextCombo();
    }

    private void setEffectFinish(int r1) {
        notifyKvoEvent("everyEffectFinish");
    }

    void addCombo(i r5, boolean r6) {
        m.l("FTGiftEffectInfo", "addCombo giftComboInfoQueue.size: %d, comboInfo: %s, cur combo: %s", new Object[]{Integer.valueOf(this.giftComboInfoQueue.size()), r5, this.giftComboInfo});
        if (r5 != null) goto L5;
        return;
    L5:
        if (r5.b() == 1) goto L20;
        this.lastHit = r5.b();
        this.giftComboInfoQueue.offer(r5);
        if (r6 == false) goto L18;
        u.Z(this.mNextTask);
        long r0 = 500 - Math.abs(this.lastComboStamp - System.currentTimeMillis());
        if (r0 >= 0) goto L13;
        r0 = 0;
    L13:
        if (r0 > 0) goto L15;
        nextCombo();
        return;
    L15:
        u.X(this.mNextTask, r0);
        return;
    L18:
        return;
    }

    public void finish(g r1, int r2) {
        boolean r3 = isSameBro(r1);
        m.o();
        if (r3 == true) goto L5;
        return;
    L5:
        this.lastState = this.state | r2;
        if (this.giftComboInfoQueue.isEmpty() == true) goto L9;
        nextCombo();
        return;
    L9:
        setState(this.lastState);
    }

    public c getExpand() {
        return this.expand;
    }

    public g getGiftBroInfo() {
        return this.giftBroInfo;
    }

    public i getGiftComboInfo() {
        return this.giftComboInfo;
    }

    public GiftItemInfo getGiftInfo() {
        return this.giftInfo;
    }

    public boolean isFinish(int r2) {
        if ((this.state & r2) != r2) goto L5;
    L8:
        return true;
    L5:
        if (needShow(r2) == false) goto L8;
        return false;
    }

    public boolean isIdle() {
        int r0 = this.state;
        if (r0 != (-1)) goto L5;
    L8:
        return true;
    L5:
        if (r0 == this.level) goto L8;
        return false;
    }

    boolean isMyself() {
        g r0 = this.giftBroInfo;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.j() != b.n()) goto L9;
        return true;
    L9:
        return false;
    }

    public boolean isStop() {
        return this.isStop;
    }

    public boolean needShow(int r3) {
        if (this.state != (-1)) goto L5;
    L7:
        return false;
    L5:
        if ((this.level & r3) != r3) goto L7;
        return true;
    }

    public void playOnceEffectFinish(int r1) {
        setEffectFinish(this.everyEffectFinish + 1);
    }

    public void reset() {
        u.Z(this.mNextTask);
        this.state = -1;
        this.lastState = -1;
        this.everyEffectFinish = 0;
        this.lastHit = 0;
        this.lastComboStamp = 0;
        this.giftComboInfoQueue.clear();
        this.giftBroInfo = null;
        this.giftComboInfo = null;
        this.giftInfo = null;
        this.expand = null;
    }

    public void setGiftBroInfo(g r3) {
        this.giftBroInfo = r3;
        this.lastComboStamp = System.currentTimeMillis();
        u.Z(this.mNextTask);
        u.X(this.mNextTask, 500);
    }

    public void setGiftComboInfo(i r3) {
        this.giftComboInfo = r3;
        this.lastComboStamp = System.currentTimeMillis();
        if ((r3.b() % 7) != 0) goto L6;
        m.o();
        playOnceEffectFinish(this.level);
        return;
    }

    public void setGiftComboInfoQueue(Queue<i> r4, boolean r5) {
        m.l("FTGiftEffectInfo", "setGiftComboInfoQueue size: %d, cur size: %d", new Object[]{Integer.valueOf(r.t(r4)), Integer.valueOf(this.giftComboInfoQueue.size())});
        if (r.f(r4) == true) goto L8;
        Iterator<i> r6 = r4.iterator();
    L6:
        if (r6.hasNext() == false) goto L10;
        addCombo(r6.next(), r5);
        goto L6
    L10:
        return;
    }

    public void setState(int r1) {
        m.o();
        notifyKvoEvent("state");
    }

    void start() {
        this.isStop = false;
        this.state = 0;
        this.lastState = 0;
    }

    void stop() {
        this.isStop = true;
        this.giftComboInfoQueue.clear();
        this.state = this.lastState;
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("GiftEffectInfo{giftName=");
        GiftItemInfo r1 = this.giftInfo;
        Object r2 = "";
        if (r1 != null) goto L5;
        String r3 = "";
    L6:
        r0.append(r3);
        r0.append(", level=0b");
        r0.append(Integer.toBinaryString(this.level));
        r0.append(", state=0b");
        r0.append(Integer.toBinaryString(this.state));
        r0.append(", giftComboInfoQueue.size=");
        r0.append(this.giftComboInfoQueue.size());
        r0.append(", hit=");
        i r4 = this.giftComboInfo;
        if (r4 != null) goto L9;
        Object r5 = "";
    L10:
        r0.append(r5);
        r0.append(", isFinish=");
        i r6 = this.giftComboInfo;
        if (r6 == null) goto L14;
        r2 = Boolean.valueOf(r6.d());
    L14:
        r0.append(r2);
        r0.append(", giftBroInfo=");
        r0.append(this.giftBroInfo);
        r0.append('}');
        return r0.toString();
    L9:
        r5 = Integer.valueOf(r4.b());
        goto L10
    L5:
        r3 = r1.getName();
        goto L6
    }

    void updateGiftBroInfo(g r1) {
        this.giftBroInfo = r1;
    }
}
