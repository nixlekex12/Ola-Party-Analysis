package com.yy.hiyo.gamelist.home.adapter.item;

import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import com.yy.appbase.growth.l;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.framework.core.v;
import com.yy.hiyo.gamelist.home.HomeMainControllerNew;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.statistics.ForYouModuleDataStatistic;
import com.yy.yylite.commonbase.hiido.i;
import net.ihago.rec.srv.home.TabTypeEnum;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b<T extends AItemData> extends com.yy.hiyo.gamelist.home.adapter.c implements com.yy.hiyo.gamelist.home.adapter.d {
    private T b;
    private h c;
    private long d;

    class a implements h.a {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yy.hiyo.gamelist.home.adapter.item.h.a
        public void a() {
            if (b.s(this.a) == null) goto L5;
            b r0 = this.a;
            r0.D(b.s(r0));
            return;
        L5:
            m.d("AItemViewHolder", "mItemData is null", new Object[0]);
        }

        @Override // com.yy.hiyo.gamelist.home.adapter.item.h.a
        public void b(com.yy.appbase.common.event.a r2) {
            this.a.B(r2);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.adapter.item.b$b, reason: collision with other inner class name */
    class ViewOnClickListenerC1877b implements View.OnClickListener {
        final /* synthetic */ b a;

        ViewOnClickListenerC1877b(b r1) {
            this.a = r1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnClickListener
        public void onClick(View r5) {
            m.l("CoinGuidePresenter", "onClick class: " + this.a.getClass().getName() + ", " + this.a.getItemViewType(), new Object[0]);
            b r0 = this.a;
            r0.E(r5, b.s(r0));
            if (this.a.getClass().getName().contains("MyGameItemHolder") == true) goto L5;
        L11:
            v.r().e(l.Y, b.s(this.a));
            return;
        L5:
            if (b.s(this.a) == null) goto L11;
            if ((b.s(this.a) instanceof AGameItemData) == false) goto L11;
            if ("danzhu".equals(((AGameItemData) b.s(this.a)).getGid()) == false) goto L11;
            i.O(com.yy.yylite.commonbase.hiido.a.o().d("60133217").p("function_id", "game_icon_exposure").p("uid", com.yy.appbase.account.b.n() + "").p("game_id", "danzhu").p("exposure_position", "4").p("exposure_click", "1"));
            goto L11
        }
    }

    class c implements View.OnLongClickListener {
        final /* synthetic */ b a;

        c(b r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View r2) {
            b.t(this.a, r2);
            return this.a.z();
        }
    }

    public b(@NonNull View r3) {
        super(r3);
        this.c = new h(new a(this));
        r3.setOnClickListener(new ViewOnClickListenerC1877b(this));
        r3.setOnLongClickListener(new c(this));
    }

    static /* synthetic */ AItemData s(b r0) {
        return r0.b;
    }

    static /* synthetic */ void t(b r0, View r1) {
        r0.v(r1);
    }

    private void v(View r6) {
        T r0 = this.b;
        if ((r0 instanceof AGameItemData) == true) goto L5;
        return;
    L5:
        AGameItemData r1 = (AGameItemData) r0;
        AModuleData r2 = r0.moduleData;
        if (r2 != null) goto L8;
        return;
    L8:
        if (r2.typeEnum == null) goto L25;
        com.yy.hiyo.gamelist.base.service.a r3 = (com.yy.hiyo.gamelist.base.service.a) ServiceManagerProxy.getService(com.yy.hiyo.gamelist.base.service.a.class);
        if (r3 != null) goto L13;
        return;
    L13:
        if (this.b.moduleData.typeEnum.getValue() != TabTypeEnum.TabTypeMyGame.getValue()) goto L15;
        int r4 = 2;
    L17:
        if (TextUtils.isEmpty(r1.squareCover) == false) goto L19;
        String r5 = r1.rectangleCover;
    L20:
        if (r5 != null) goto L22;
        r5 = "";
    L22:
        r3.gb(new com.yy.hiyo.gamelist.base.bean.a(r4, r6, r5, r1.itemId));
        return;
    L19:
        r5 = r1.squareCover;
        goto L20
    L15:
        r4 = 1;
        goto L17
    }

    protected void A(@NonNull T r1) {
        this.b = r1;
    }

    protected void B(com.yy.appbase.common.event.a r1) {
    }

    protected void C(@NonNull T r1) {
        HomeMainControllerNew.a.c(r1);
    }

    protected void D(@NonNull T r1) {
    }

    protected void E(View r3, T r4) {
        if ((r4 instanceof AModuleData) == false) goto L5;
        com.yy.hiyo.gamelist.home.data.repository.c.a.k((AModuleData) r4);
    L9:
        if (x() == true) goto L12;
        if (r4 == null) goto L12;
        r4.setItemView(r3);
        C(r4);
    L12:
        H();
        return;
    L5:
        AModuleData r0 = r4.moduleData;
        if (r0 == null) goto L9;
        com.yy.hiyo.gamelist.home.data.repository.c.a.k(r0);
        ForYouModuleDataStatistic.a.j(r4);
        goto L9
    }

    public void F() {
    }

    public void G(int r1) {
    }

    public void H() {
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.d
    public void e() {
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.d
    public void h() {
        this.d = System.currentTimeMillis();
    }

    public void onViewAttach() {
    }

    public void onViewDetach() {
    }

    public void u(@NonNull T r3) {
        this.d = 0;
        this.c.a(r3);
        A(r3);
    }

    public T w() {
        return this.b;
    }

    protected boolean x() {
        return false;
    }

    public boolean y() {
        if (com.yy.hiyo.gamelist.home.statistics.h.f.k() == true) goto L5;
        return true;
    L5:
        if (this.d > 0) goto L7;
    L9:
        return false;
    L7:
        if ((System.currentTimeMillis() - this.d) <= 500) goto L9;
        return true;
    }

    protected boolean z() {
        return true;
    }
}
