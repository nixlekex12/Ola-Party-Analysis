package com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.seat;

import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.service.j1;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.c;
import com.yy.hiyo.channel.plugins.voiceroom.b;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.GamePlayPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.InteractiveGameContext;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.mvp.base.h;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class WorldFightingSeatPresenter extends BaseChannelPresenter<b, InteractiveGameContext> {
    private long h;

    @NotNull
    private final j1 i;

    public WorldFightingSeatPresenter() {
        this.i = new a(this);
    }

    public static /* synthetic */ void jf(WorldFightingSeatPresenter r0, List r1) {
        mf(r0, r1);
    }

    private final void lf(List<? extends m1> r10) {
        Iterator<T> r11 = r10.iterator();
    L3:
        long r1 = 0;
        boolean r3 = true;
        if (r11.hasNext() == false) goto L11;
        Object r0 = r11.next();
        if (((m1) r0).b <= 0) goto L8;
        boolean r5 = true;
    L9:
        if (r5 == false) goto L3;
    L12:
        m1 r2 = (m1) r0;
        if (r2 == null) goto L15;
        r1 = r2.b;
    L15:
        m.l("WorldFightingSeatPresenter", "before change first uid: " + this.h + " , after change first uid: " + r1, new Object[0]);
        long r6 = this.h;
        if (r1 != r6) goto L19;
        return;
    L19:
        if (r6 != com.yy.appbase.account.b.n()) goto L21;
        boolean r12 = true;
    L22:
        this.h = r1;
        if (r1 == com.yy.appbase.account.b.n()) goto L26;
        r3 = false;
    L26:
        if (r3 == true) goto L29;
        if (r12 == true) goto L29;
        return;
    L29:
        JSONObject r13 = com.yy.base.utils.json.a.e();
        r13.put("playController", this.h);
        ((GamePlayPresenter) getPresenter(GamePlayPresenter.class)).hd(AppNotifyGameDefine.WorldFightingPlayControllerChanged, r13.toString());
        return;
    L21:
        r12 = false;
        goto L22
    L8:
        r5 = false;
        goto L9
    L11:
        r0 = null;
        goto L12
    }

    private static final void mf(WorldFightingSeatPresenter r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r1.lf(r2);
    }

    public final void S7(@NotNull IComGameCallAppCallBack r11) {
        Intrinsics.checkNotNullParameter(r11, "callback");
        if (isDestroyed() == false) goto L6;
        m.d("WorldFightingSeatPresenter", "WorldFightingSeatPresenter is destroyed.", new Object[0]);
        return;
    L6:
        List<Long> r0 = getChannel().T2().g6().getSeatUidsList();
        if (r0 != null) goto L9;
        r0 = r.m();
    L9:
        Iterator<T> r1 = r0.iterator();
    L10:
        long r4 = 0;
        boolean r6 = true;
        if (r1.hasNext() == false) goto L18;
        Object r3 = r1.next();
        Long r7 = (Long) r3;
        Intrinsics.checkNotNullExpressionValue(r7, "it");
        if (r7.longValue() <= 0) goto L15;
        boolean r8 = true;
    L16:
        if (r8 == false) goto L10;
    L19:
        Long r5 = (Long) r3;
        if (r5 == null) goto L23;
        r4 = r5.longValue();
    L23:
        if (r4 != com.yy.appbase.account.b.n()) goto L25;
        boolean r2 = true;
    L26:
        JSONObject r9 = com.yy.base.utils.json.a.e();
        if (r4 == com.yy.appbase.account.b.n()) goto L30;
        r6 = false;
    L30:
        r9.put("isController", r6);
        m.l("WorldFightingSeatPresenter", "play controller is self: " + r2 + " , first uid: " + r4, new Object[0]);
        r11.callGame(r9.toString());
        return;
    L25:
        r2 = false;
        goto L26
    L15:
        r8 = false;
        goto L16
    L18:
        r3 = null;
        goto L19
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public /* bridge */ /* synthetic */ void mo751if(c r1) {
        kf((InteractiveGameContext) r1);
    }

    public void kf(@NotNull InteractiveGameContext r7) {
        Intrinsics.checkNotNullParameter(r7, "mvpContext");
        super.mo751if(r7);
        List<Long> r8 = getChannel().T2().g6().getSeatUidsList();
        if (r8 != null) goto L5;
        r8 = r.m();
    L5:
        Iterator<T> r9 = r8.iterator();
    L6:
        long r1 = 0;
        if (r9.hasNext() == false) goto L14;
        Object r0 = r9.next();
        Long r3 = (Long) r0;
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        if (r3.longValue() <= 0) goto L11;
        boolean r4 = true;
    L12:
        if (r4 == false) goto L6;
    L15:
        Long r2 = (Long) r0;
        if (r2 == null) goto L18;
        r1 = r2.longValue();
    L18:
        this.h = r1;
        getChannel().T2().o2(this.i);
        return;
    L11:
        r4 = false;
        goto L12
    L14:
        r0 = null;
        goto L15
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        getChannel().T2().Q6(this.i);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        kf((InteractiveGameContext) r1);
    }
}
