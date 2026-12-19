package com.yy.hiyo.channel.module.recommend.partymaster;

import android.os.Message;
import androidx.fragment.app.FragmentActivity;
import com.yy.appbase.recommend.bean.p;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.channel.module.recommend.v4.ChannelMoreListBaseVM;
import com.yy.hiyo.channel.module.recommend.v4.ModuleChannelListVM;
import com.yy.hiyo.mvp.base.r;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class e extends r implements k {

    @Nullable
    private PartyMasterWindow b;

    @Nullable
    private ChannelMoreListBaseVM c;

    @Nullable
    private Long d;

    @Nullable
    private p f;

    public e(@NotNull m r3) {
        Intrinsics.checkNotNullParameter(r3, "env");
        super(r3);
        this.d = -1L;
    }

    public static /* synthetic */ void AO(e r0) {
        BO(r0);
    }

    private static final void BO(e r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        ChannelMoreListBaseVM r2 = r1.c;
        if (r2 == null) goto L6;
        r2.e();
        return;
    }

    private static final void CO(e r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        PartyMasterWindow r3 = r1.b;
        if (r3 == null) goto L8;
        PartyMasterListPage r4 = r3.getPage();
        if (r4 == null) goto L9;
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r4.setData(r2);
        return;
    L9:
        return;
    }

    private static final void DO(e r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        PartyMasterWindow r3 = r1.b;
        if (r3 == null) goto L8;
        PartyMasterListPage r4 = r3.getPage();
        if (r4 == null) goto L9;
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r4.Ac(r2);
        return;
    L9:
        return;
    }

    private static final void EO(e r0, Boolean r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        PartyMasterWindow r2 = r0.b;
        if (r2 == null) goto L8;
        PartyMasterListPage r3 = r2.getPage();
        if (r3 == null) goto L9;
        r3.showError();
        return;
    L9:
        return;
    }

    private final void FO(Message r3) {
        PartyMasterWindow r4 = this.b;
        if (r4 == null) goto L5;
        this.mWindowMgr.p(false, r4);
    L5:
        FragmentActivity r0 = getActivity();
        Intrinsics.checkNotNullExpressionValue(r0, "activity");
        PartyMasterWindow r5 = new PartyMasterWindow(r0, this);
        this.b = r5;
        this.mWindowMgr.r(r5, true);
    }

    public static /* synthetic */ void xO(e r0, List r1) {
        CO(r0, r1);
    }

    public static /* synthetic */ void yO(e r0, List r1) {
        DO(r0, r1);
    }

    public static /* synthetic */ void zO(e r0, Boolean r1) {
        EO(r0, r1);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r5) {
        super.handleMessage(r5);
        boolean r0 = false;
        if (r5 != null) goto L5;
    L7:
        if (r0 == false) goto L14;
        long r1 = r5.getData().getLong("module_id", -1);
        Object r2 = r5.obj;
        if ((r2 instanceof p) == false) goto L11;
        p r3 = (p) r2;
    L12:
        this.f = r3;
        this.d = Long.valueOf(r1);
        ModuleChannelListVM r4 = new ModuleChannelListVM(r1);
        r4.l().j(vO().G2(), new a(this));
        r4.k().j(vO().G2(), new b(this));
        r4.h().j(vO().G2(), new c(this));
        this.c = r4;
        FO(r5);
        return;
    L11:
        r3 = null;
        goto L12
    L14:
        return;
    L5:
        if (r5.what != com.yy.appbase.a.d.x0) goto L7;
        r0 = true;
        goto L7
    }

    @Override // com.yy.hiyo.channel.module.recommend.partymaster.k
    public void loadMore() {
        ChannelMoreListBaseVM r0 = this.c;
        if (r0 == null) goto L6;
        r0.n();
        return;
    }

    @Override // com.yy.hiyo.mvp.base.r, com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (Intrinsics.c(this.b, r2) == false) goto L6;
        this.b = null;
        return;
    }

    @Override // com.yy.hiyo.channel.module.recommend.partymaster.k
    public void vy() {
        u.r(new d(this), 300);
    }

    @Override // com.yy.hiyo.channel.module.recommend.partymaster.k
    public void xK() {
        PartyMasterWindow r0 = this.b;
        if (r0 == null) goto L6;
        r0.onBackPress();
        return;
    }
}
