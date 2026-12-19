package com.yy.hiyo.channel.cbase.publicscreen.msg;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes6.dex */
public class GameInviteState extends com.yy.base.event.kvo.e {
    private int cancelType;

    @KvoFieldAnnotation(name = "countDown")
    private int countDown;
    private String gameId;
    private GameInfo gameInfo;
    private int pendingState;

    @KvoFieldAnnotation(name = "state")
    private int state;
    private Runnable stateRunnable;

    @Retention(RetentionPolicy.SOURCE)
    public @interface State {
    }

    public GameInviteState() {
        this.countDown = 30;
        this.stateRunnable = new b(this);
    }

    public static /* synthetic */ void b(GameInviteState r0) {
        r0.run();
    }

    private void run() {
        int r0 = this.state;
        if (r0 == 2) goto L7;
        if (r0 == 1) goto L7;
        if (r0 == 3) goto L7;
        return;
    L7:
        int r1 = this.countDown - 1;
        setCountDown(r1);
        if (r1 > 0) goto L10;
        setState(4);
        return;
    L10:
        u.Z(this.stateRunnable);
        u.X(this.stateRunnable, 1000);
    }

    public int getCancelType() {
        return this.cancelType;
    }

    public int getCountDown() {
        return this.countDown;
    }

    public String getGameId() {
        return this.gameId;
    }

    public GameInfo getGameInfo() {
        return this.gameInfo;
    }

    public int getPendingState() {
        return this.pendingState;
    }

    public int getState() {
        return this.state;
    }

    public void setCancelType(int r1) {
        this.cancelType = r1;
    }

    public void setCountDown(int r2) {
        setValue("countDown", Integer.valueOf(r2));
    }

    public void setGameId(String r1) {
        this.gameId = r1;
    }

    public void setGameInfo(GameInfo r1) {
        this.gameInfo = r1;
    }

    public void setPendingState(int r1) {
        this.pendingState = r1;
    }

    public void setState(int r3) {
        this.state = r3;
        if (r3 != 4) goto L6;
        this.countDown = 0;
        u.Z(this.stateRunnable);
    L12:
        notifyKvoEvent("state");
        return;
    L6:
        if (r3 != 3) goto L8;
    L11:
        u.Z(this.stateRunnable);
        u.X(this.stateRunnable, 1000);
        goto L12
    L8:
        if (r3 == 1) goto L11;
        if (r3 != 2) goto L12;
        goto L11
    }
}
