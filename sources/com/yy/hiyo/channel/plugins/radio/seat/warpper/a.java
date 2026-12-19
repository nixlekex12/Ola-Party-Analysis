package com.yy.hiyo.channel.plugins.radio.seat.warpper;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.util.CollectionUtils;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.appbase.service.j0;
import com.yy.base.utils.r;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.component.seat.i;
import com.yy.hiyo.channel.plugins.radio.seat.RadioSeatPresenter;
import com.yy.weight.YYPlaceHolderView;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a implements com.yy.hiyo.channel.component.seat.b, com.yy.hiyo.channel.plugins.radio.seat.warpper.b {
    private RadioSeatPresenter.e a;
    protected e0 b;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.radio.seat.warpper.a$a, reason: collision with other inner class name */
    class C1641a implements t {
        final /* synthetic */ a a;

        C1641a(a r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(List<UserInfoKS> r3) {
            if (r3 != null) goto L4;
            return;
        L4:
            if (r3.isEmpty() == true) goto L9;
            a.h(this.a, r3.get(0));
            return;
        }
    }

    class b implements j0 {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.j0
        public void n(List<Integer> r5) {
            if (CollectionUtils.isEmpty(r5) == false) goto L6;
            return;
        L6:
            if (r5.get(0).intValue() != 0) goto L9;
            this.a.k(null);
            return;
        L9:
            String r6 = ((com.yy.appbase.service.t) ServiceManagerProxy.d().U(com.yy.appbase.service.t.class)).JD(r5.get(0).intValue());
            if (TextUtils.isEmpty(r6) == false) goto L13;
            this.a.k(null);
            return;
        L13:
            this.a.k(r6);
        }
    }

    a(RadioSeatPresenter.e r1, e0 r2) {
        this.a = r1;
        this.b = r2;
    }

    static /* synthetic */ void h(a r0, UserInfoKS r1) {
        r0.i(r1);
    }

    private void i(UserInfoKS r4) {
        if (ServiceManagerProxy.d() != null) goto L5;
        return;
    L5:
        j(r4);
        ((com.yy.appbase.service.t) ServiceManagerProxy.d().U(com.yy.appbase.service.t.class)).at(r4.uid, new b(this));
    }

    private void l() {
        if (ServiceManagerProxy.d() != null) goto L5;
        return;
    L5:
        UserInfoKS r1 = ((g0) ServiceManagerProxy.d().U(g0.class)).u3(c());
        if (r1.ver <= 0) goto L8;
        i(r1);
        return;
    L8:
        ((g0) ServiceManagerProxy.d().U(g0.class)).EB(c(), new C1641a(this));
    }

    private void n(SeatItem r6) {
        RadioSeatPresenter.e r0 = this.a;
        if (r0 != null) goto L6;
        return;
    L6:
        if (r6 == null) goto L11;
        long r3 = r6.uid;
        if (r3 == 0) goto L11;
        long r7 = Long.valueOf(r3);
    L12:
        r0.c(r7);
        return;
    L11:
        r7 = 0L;
        goto L12
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public /* synthetic */ void P5(int r1, int r2, String r3) {
        com.yy.hiyo.channel.component.seat.a.c(this, r1, r2, r3);
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void Q4(int r1) {
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    public void W7(int r1, SeatItem r2) {
        if (r1 != 0) goto L5;
        n(r2);
        l();
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.seat.warpper.b
    @NotNull
    public List<com.yy.hiyo.channel.plugins.radio.audioeffect.a> a() {
        return new ArrayList();
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void a1(int r1) {
    }

    @Override // com.yy.hiyo.channel.plugins.radio.seat.warpper.b
    public String b() {
        if (r.e(this.b.v().postPageSource) == false) goto L5;
        return "";
    L5:
        return this.b.v().postPageSource;
    }

    public long c() {
        ChannelDetailInfo r0 = this.b.x().U5(null);
        if (r0 != null) goto L6;
        return 0;
    L6:
        if (r0.baseInfo.isGroupParty() == false) goto L11;
        long r3 = r0.baseInfo.showUid;
        if (0 == r3) goto L11;
        return r3;
    L11:
        return r0.baseInfo.ownerUid;
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void createView(Context r1, ViewGroup r2) {
    }

    @Override // com.yy.hiyo.channel.plugins.radio.seat.warpper.b
    public void d() {
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void destroy() {
    }

    @Override // com.yy.hiyo.channel.plugins.radio.seat.warpper.b
    public void e() {
    }

    @Override // com.yy.hiyo.channel.plugins.radio.seat.warpper.b
    public String f() {
        if (r.e(this.b.v().postId) == false) goto L5;
        return "";
    L5:
        return this.b.v().postId;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.seat.warpper.b
    public String g() {
        if (r.e(this.b.v().postToken) == false) goto L5;
        return "";
    L5:
        return this.b.v().postToken;
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public /* synthetic */ j getChannel() {
        return com.yy.hiyo.channel.component.seat.a.a(this);
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public int getVisibility() {
        return 0;
    }

    protected void j(UserInfoKS r2) {
        if (r2 == null) goto L7;
        RadioSeatPresenter.e r0 = this.a;
        if (r0 == null) goto L8;
        r0.b(r2);
        return;
    L8:
        return;
    }

    protected void k(String r2) {
        RadioSeatPresenter.e r0 = this.a;
        if (r0 == null) goto L6;
        r0.a(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    public void la(List<SeatItem> r2) {
        if (CollectionUtils.isEmpty(r2) == true) goto L5;
        SeatItem r3 = r2.get(0);
    L6:
        n(r3);
        l();
        return;
    L5:
        r3 = null;
        goto L6
    }

    public void m(@NonNull i r1) {
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public /* synthetic */ com.yy.hiyo.channel.cbase.tools.c m3(YYPlaceHolderView r1) {
        return com.yy.hiyo.channel.component.seat.a.d(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public /* synthetic */ YYPlaceHolderView n2(int r1) {
        return com.yy.hiyo.channel.component.seat.a.b(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void setOnLayoutChangeListener(View.OnLayoutChangeListener r1) {
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(@NonNull com.yy.hiyo.mvp.base.e r1) {
        m((i) r1);
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* synthetic */ void setViewModel(com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    @Nullable
    public View y(int r1) {
        return null;
    }
}
