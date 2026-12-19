package com.yy.hiyo.wallet.gold.notify;

import com.yy.base.logger.m;
import com.yy.hiyo.mvp.base.j;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.gamecoin.ChangeCoinNotify;
import net.ihago.money.api.gamecoin.GameCoinNotify;
import net.ihago.money.api.gamecoin.GameCoinNotifyUri;
import net.ihago.money.api.gamecoin.GiveCoinNotify;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class c implements d {

    @NotNull
    public static final a d = null;

    @NotNull
    private final List<e> a;

    @NotNull
    private final com.yy.hiyo.wallet.gold.notify.a b;

    @NotNull
    private j.a<GameCoinNotify> c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new a(null);
    }

    public c() {
        this.a = new ArrayList();
        com.yy.hiyo.wallet.gold.notify.a r0 = new com.yy.hiyo.wallet.gold.notify.a();
        this.b = r0;
        j.a<GameCoinNotify> r1 = new b(this);
        this.c = r1;
        r0.a(r1);
        r.o().B(r0);
    }

    public static /* synthetic */ void c(c r0, GameCoinNotify r1) {
        d(r0, r1);
    }

    private static final void d(c r3, GameCoinNotify r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r4 != null) goto L7;
        m.d("GameGoldNotify", "onHandleNotify notify null", new Object[0]);
        return;
    L7:
        if (r4.header != null) goto L10;
        m.d("GameGoldNotify", "onHandleNotify header null", new Object[0]);
        return;
    L10:
        GameCoinNotifyUri r0 = r4.uri;
        if (r0 != GameCoinNotifyUri.kUriChangeCoin) goto L14;
        ChangeCoinNotify r5 = r4.change_coin;
        Intrinsics.checkNotNullExpressionValue(r5, "notify.change_coin");
        r3.e(r5);
        return;
    L14:
        if (r0 != GameCoinNotifyUri.kUriGiveCoin) goto L18;
        GiveCoinNotify r6 = r4.give_coin;
        Intrinsics.checkNotNullExpressionValue(r6, "notify.give_coin");
        r3.f(r6);
        return;
    }

    private final void e(ChangeCoinNotify r3) {
        Iterator<T> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((e) r0.next()).a(r3);
        goto L4
    }

    private final void f(GiveCoinNotify r3) {
        Iterator<T> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((e) r0.next()).b(r3);
        goto L4
    }

    @Override // com.yy.hiyo.wallet.gold.notify.d
    public void a(@NotNull e r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        if (this.a.contains(r2) == false) goto L6;
        this.a.remove(r2);
        return;
    }

    @Override // com.yy.hiyo.wallet.gold.notify.d
    public void b(@NotNull e r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        if (this.a.contains(r2) == true) goto L6;
        this.a.add(r2);
        return;
    }
}
