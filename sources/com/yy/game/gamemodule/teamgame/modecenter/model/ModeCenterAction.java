package com.yy.game.gamemodule.teamgame.modecenter.model;

import com.yy.hiyo.channel.base.bean.o0;
import com.yy.hiyo.game.base.teamgame.InviteFriendData;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes5.dex */
public class ModeCenterAction {
    private int a;
    private int b;
    private InviteFriendData c;
    private o0 d;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ActionType {
    }

    public ModeCenterAction(int r1) {
        this.a = r1;
    }

    public int a() {
        return this.a;
    }

    public o0 b() {
        return this.d;
    }

    public InviteFriendData c() {
        return this.c;
    }

    public int d() {
        return this.b;
    }

    public void e(o0 r1) {
        this.d = r1;
    }

    public void f(InviteFriendData r1) {
        this.c = r1;
    }

    public void g(int r1) {
        this.b = r1;
    }
}
