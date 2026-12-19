package com.yy.hiyo.wallet.prop.gift.effect;

import com.yy.base.utils.d1;
import com.yy.hiyo.wallet.base.revenue.gift.event.d;
import java.util.Queue;
import java.util.concurrent.PriorityBlockingQueue;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public abstract class a<T> {

    @Nullable
    private d a;

    @NotNull
    private final Queue<T> b;

    public a(@Nullable d r1) {
        this.a = r1;
        this.b = new PriorityBlockingQueue();
    }

    protected final void g(T r2) {
        this.b.add(r2);
    }

    public void h() {
        this.b.clear();
        this.a = null;
    }

    @NotNull
    protected final Queue<T> i() {
        return this.b;
    }

    protected final boolean j() {
        return this.b.isEmpty();
    }

    public boolean k() {
        d r0 = this.a;
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == false) goto L10;
        boolean r2 = d1.g("key_bocai_limit_gift_effect", false);
    L11:
        d r3 = this.a;
        if (r3 != null) goto L14;
    L16:
        boolean r4 = false;
    L17:
        if (r4 == false) goto L25;
        d r5 = this.a;
        if (r5 == null) goto L21;
        String r6 = r5.getGameId();
    L23:
        if (Intrinsics.c(r6, "wangguojizhan_yuyinfang") == false) goto L25;
        r2 = d1.g("key_wangguojizhan_limit_gift_effect", false);
        goto L25
    L21:
        r6 = null;
    L25:
        d r7 = this.a;
        if (r7 != null) goto L28;
    L30:
        boolean r8 = false;
    L31:
        if (r8 == false) goto L33;
        r2 = d1.g("key_cloud_game_limit_gift_effect", false);
    L33:
        d r9 = this.a;
        if (r9 != null) goto L36;
    L38:
        boolean r10 = false;
    L39:
        if (r10 == false) goto L41;
        r2 = d1.g("key_radio_cloud_game_limit_gift_effect", false);
    L41:
        if (r2 == true) goto L43;
    L45:
        return false;
    L43:
        if ((!this.b.isEmpty()) == false) goto L45;
        this.b.clear();
        goto L45
    L36:
        if (r9.B() != true) goto L38;
        r10 = true;
        goto L39
    L28:
        if (r7.l() != 104) goto L30;
        r8 = true;
        goto L31
    L14:
        if (r3.l() != 103) goto L16;
        r4 = true;
        goto L17
    L10:
        r2 = false;
        goto L11
    L5:
        if (r0.l() != 102) goto L7;
        r1 = true;
        goto L8
    }

    protected final void l(T r2) {
        this.b.offer(r2);
    }

    @Nullable
    protected final T m() {
        if (k() == false) goto L7;
        return null;
    L7:
        return this.b.peek();
    }

    @Nullable
    protected final T o() {
        if (k() == false) goto L7;
        return null;
    L7:
        return this.b.poll();
    }
}
