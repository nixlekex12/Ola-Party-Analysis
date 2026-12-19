package com.duowan.hiyo.furniture.view;

import android.content.Context;
import com.duowan.hiyo.furniture.base.c;
import com.duowan.hiyo.furniture.base.model.FurnitureModuleData;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.b;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.base.EnterParam;
import java.util.HashMap;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class SceneUpgradeHandler extends k {

    @Nullable
    private SceneUpgradePage a;

    @Nullable
    private e0 b;

    @Nullable
    private l c;

    @NotNull
    private final com.yy.base.event.kvo.helper.a d;

    @NotNull
    private final j f;

    public SceneUpgradeHandler(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "environment");
        super(r2);
        this.d = new com.yy.base.event.kvo.helper.a(this);
        this.f = kotlin.k.b(SceneUpgradeHandler$service$2.INSTANCE);
    }

    public static /* synthetic */ boolean tO(SceneUpgradeHandler r0, String r1) {
        return wO(r0, r1);
    }

    private final c uO() {
        return (c) this.f.getValue();
    }

    private static final boolean wO(SceneUpgradeHandler r2, String r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$themeId");
        r2.sendMessage(com.duowan.hiyo.furniture.base.a.a.a(), 0, 0, r3);
        r2.d.a();
        r2.b = null;
        return true;
    }

    @Override // com.yy.framework.core.b
    public void destroy() {
        super.destroy();
        this.d.a();
        e0 r0 = this.b;
        if (r0 == null) goto L5;
        r0.jc(this.c, false);
    L5:
        this.b = null;
        this.a = null;
    }

    @KvoMethodAnnotation(name = "kvo_cur_score", sourceClass = FurnitureModuleData.class, thread = 1)
    public final void onCurScoreChanged(@NotNull b r6) {
        Intrinsics.checkNotNullParameter(r6, "event");
        Long r7 = (Long) r6.o();
        SceneUpgradePage r0 = this.a;
        if (r0 == null) goto L6;
        Intrinsics.e(r7);
        r0.t3(r7.longValue(), uO().M().getTargetScore());
        return;
    }

    @KvoMethodAnnotation(name = "kvo_upgraded_level", sourceClass = FurnitureModuleData.class, thread = 1)
    public final void onDecorateCurLevelChanged(@NotNull b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        Integer r4 = (Integer) r3.o();
        SceneUpgradePage r0 = this.a;
        if (r0 == null) goto L6;
        Intrinsics.e(r4);
        r0.r3(r4.intValue(), uO().M().getTotalLevel());
        return;
    }

    @KvoMethodAnnotation(name = "kvo_total_level", sourceClass = FurnitureModuleData.class, thread = 1)
    public final void onDecorateTotalLevelChanged(@NotNull b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        Integer r4 = (Integer) r3.o();
        SceneUpgradePage r0 = this.a;
        if (r0 == null) goto L6;
        int r1 = uO().M().getUpgradedLevel();
        Intrinsics.e(r4);
        r0.r3(r1, r4.intValue());
        return;
    }

    @KvoMethodAnnotation(name = "kvo_furniture_ticket_num", sourceClass = FurnitureModuleData.class, thread = 1)
    public final void onFurnitureTicketChanged(@NotNull b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        Long r5 = (Long) r4.o();
        SceneUpgradePage r0 = this.a;
        if (r0 == null) goto L6;
        Intrinsics.e(r5);
        r0.s3(r5.longValue());
        return;
    }

    @KvoMethodAnnotation(name = "kvo_target_score", sourceClass = FurnitureModuleData.class, thread = 1)
    public final void onTargetScoreChanged(@NotNull b r6) {
        Intrinsics.checkNotNullParameter(r6, "event");
        Long r7 = (Long) r6.o();
        SceneUpgradePage r0 = this.a;
        if (r0 == null) goto L6;
        long r1 = uO().M().getCurScore();
        Intrinsics.e(r7);
        r0.t3(r1, r7.longValue());
        return;
    }

    public final void vO(@NotNull e0 r5, @NotNull final String r6) {
        Intrinsics.checkNotNullParameter(r5, "container");
        Intrinsics.checkNotNullParameter(r6, "themeId");
        this.b = r5;
        Context r1 = r5.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "container.context");
        SceneUpgradePage r0 = new SceneUpgradePage(r1);
        r0.setOnBackClick(new SceneUpgradeHandler$showPage$1$1(this, r6));
        this.a = r0;
        this.d.d(uO().M());
        l r2 = new l(r5.getContext());
        r2.setContent(this.a);
        r2.setCanKeyback(true);
        r2.setKeyBackAnimateEnable(false);
        r2.setCanHideOutside(false);
        r2.setEnableTouchThrough(true);
        r2.setInterceptorBackKeyEventCallback(new a(this, r6));
        this.c = r2;
        r5.xc(r2, false);
        c r7 = uO();
        Context r8 = r5.getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "container.context");
        r7.Ku(r8, 0);
        com.yy.hiyo.channel.base.service.j r9 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).T0();
        if (r9 == null) goto L10;
        EnterParam r10 = r9.v();
        if (r10 == null) goto L11;
        HashMap<String, Object> r11 = r10.extra;
        if (r11 == null) goto L12;
        r11.put("sceneUpgrade", Boolean.FALSE);
        return;
    L12:
        return;
    L11:
        return;
    }
}
