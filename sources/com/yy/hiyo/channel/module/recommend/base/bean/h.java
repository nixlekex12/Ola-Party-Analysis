package com.yy.hiyo.channel.module.recommend.base.bean;

import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class h implements com.yy.appbase.recommend.bean.o {

    @NotNull
    private final List<i> a;
    private int b;

    public h() {
        this.a = new ArrayList();
    }

    @NotNull
    public final List<i> a() {
        return this.a;
    }

    public final void b(int r1) {
        this.b = r1;
    }

    @Override // com.yy.appbase.recommend.bean.o
    public int getPosition() {
        return this.b;
    }

    @NotNull
    public String toString() {
        return "FollowReminder(items=" + this.a + ", pos=" + this.b + ')';
    }
}
