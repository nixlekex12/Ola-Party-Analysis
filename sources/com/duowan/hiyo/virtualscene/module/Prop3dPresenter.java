package com.duowan.hiyo.virtualscene.module;

import android.text.TextUtils;
import com.duowan.hiyo.virtualscene.core.BaseVirtualScenePresent;
import com.duowan.hiyo.virtualscene.core.VirtualSceneMvpContext;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.game.utils.d;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.k;
import com.yy.hiyo.wallet.base.revenue.gift.event.e;
import com.yy.hiyo.wallet.base.revenue.prop.bean.b;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class Prop3dPresenter extends BaseVirtualScenePresent {

    @NotNull
    private final j c;

    public static final class a implements e<k> {
        final /* synthetic */ int a;
        final /* synthetic */ e<k> b;

        a(int r1, e<k> r2) {
            this.a = r1;
            this.b = r2;
        }

        public void a(@Nullable k r7) {
            if (r7 != null) goto L4;
        L18:
            this.b.b(r7);
            return;
        L4:
            if (this.a != 1) goto L18;
            if (r7.b().size() <= 2) goto L18;
            ArrayList r0 = new ArrayList();
            int r2 = 0;
            Iterator<GiftItemInfo> r3 = r7.b().iterator();
        L9:
            if (r3.hasNext() == false) goto L17;
            GiftItemInfo r4 = r3.next();
            if (r2 >= 2) goto L17;
            if (r4 == null) goto L9;
            if (com.yy.appbase.extension.a.a(Boolean.valueOf(r4.isVisible())) == false) goto L9;
            r0.add(r4);
            r2 = r2 + 1;
        L17:
            k r1 = new k(r0, r7.a(), r7.c());
            this.b.b(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(k r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r2, @Nullable String r3) {
            this.b.onFailed(r2, r3);
        }
    }

    public Prop3dPresenter() {
        this.c = kotlin.k.b(new Prop3dPresenter$mPropBroadcast$2(this));
    }

    private final Prop3dPresenter$mPropBroadcast$2.AnonymousClass1 af() {
        return (Prop3dPresenter$mPropBroadcast$2.AnonymousClass1) this.c.getValue();
    }

    private final b cf() {
        b r0 = new b();
        if (getMvpContext().isDestroy() == true) goto L7;
        String r1 = ((IGameService) ServiceManagerProxy.c().U(IGameService.class)).mq(Xe().b());
        if (TextUtils.isEmpty(r1) == true) goto L7;
        r0.c(d.a.a(r1));
    L7:
        return r0;
    }

    public final void bf(int r11, int r12, int r13, @NotNull e<k> r14) {
        Intrinsics.checkNotNullParameter(r14, "callback");
        com.yy.hiyo.wallet.base.k r1 = (com.yy.hiyo.wallet.base.k) ServiceManagerProxy.c().U(com.yy.hiyo.wallet.base.k.class);
        com.duowan.hiyo.virtualscene.base.bean.b r0 = Xe().e();
        if (r0 == null) goto L6;
        String r2 = r0.a();
        if (r2 == null) goto L6;
    L7:
        r1.aB(r2, com.yy.appbase.account.b.n(), r13, cf(), false, r12, new a(r11, r14));
        return;
    L6:
        r2 = "";
        goto L7
    }

    public void df(@NotNull VirtualSceneMvpContext r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.onInit(r2);
        ((com.yy.hiyo.wallet.base.k) ServiceManagerProxy.c().U(com.yy.hiyo.wallet.base.k.class)).Ug(af());
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        ((com.yy.hiyo.wallet.base.k) ServiceManagerProxy.c().U(com.yy.hiyo.wallet.base.k.class)).cA(af());
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        df((VirtualSceneMvpContext) r1);
    }
}
