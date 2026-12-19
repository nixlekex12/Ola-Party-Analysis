package com.yy.hiyo.channel.plugins.party3d.upgrade;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.Group;
import com.duowan.hiyo.dress.base.bean.FLevelInfo;
import com.duowan.hiyo.dress.base.bean.FurnitureInfo;
import com.duowan.hiyo.furniture.base.model.FurnitureModuleData;
import com.live.party.R;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.taskexecutor.i;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.s1;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.plugins.party3d.databinding.k;
import java.util.Iterator;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.theme3d.FurnitureStatus;
import net.ihago.money.api.theme3d.Uri;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class Party3dFurnitureBannerView extends YYConstraintLayout {

    @NotNull
    public static final a l = null;

    @NotNull
    private final k d;

    @NotNull
    private final com.yy.base.event.kvo.helper.a f;

    @Nullable
    private com.duowan.hiyo.furniture.base.model.bean.a g;

    @NotNull
    private final j h;
    private long i;

    @Nullable
    private Party3dSceneUpgradePresenter j;

    @NotNull
    private final j k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        l = new a(null);
    }

    public Party3dFurnitureBannerView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        k r7 = k.b(r6, this);     // Catch: Exception -> L5
    L7:
        this.d = r7;
        com.yy.base.event.kvo.helper.a r8 = new com.yy.base.event.kvo.helper.a(this);
        this.f = r8;
        this.h = kotlin.k.b(Party3dFurnitureBannerView$service$2.INSTANCE);
        this.k = kotlin.k.b(new Party3dFurnitureBannerView$countDownTask$2(this));
        setBackgroundResource(R.drawable.bg_furniture_banner);
        r8.d(getService().M());
        YYTextView r9 = r7.d;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.tvCountdown");
        com.yy.weight.extensions.k.H(r9);
        setOnClickListener(new b(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r10 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r7 = k.b(r10, this);
        goto L7
    }

    private final void B3() {
        Iterator<T> r0 = getService().M().getFurnitureList().iterator();
        boolean r2 = false;
    L4:
        if (r0.hasNext() == false) goto L18;
        FurnitureInfo r3 = (FurnitureInfo) r0.next();
        if (r3.getStatus() != FurnitureStatus.FURNITURE_STATUS_DOING.getValue()) goto L4;
        if (r2 == true) goto L9;
        r2 = true;
    L9:
        com.duowan.hiyo.furniture.base.common.a r4 = com.duowan.hiyo.furniture.base.common.a.a;
        String r5 = getService().b3();
        long r6 = r3.getId();
        FLevelInfo r8 = r3.getCur();
        if (r8 == null) goto L12;
        int r9 = r8.getLevel();
    L13:
        FLevelInfo r7 = r3.getNext();
        if (r7 == null) goto L16;
        int r10 = r7.getLevel();
    L17:
        r4.r(r5, r6, r9, r10);
        goto L4
    L16:
        r10 = 0;
        goto L17
    L12:
        r9 = 0;
        goto L13
    L18:
        if (r2 == false) goto L31;
        com.duowan.hiyo.furniture.base.c r1 = getService();
        Context r11 = getContext();
        Intrinsics.checkNotNullExpressionValue(r11, "context");
        com.duowan.hiyo.furniture.base.model.bean.a r12 = this.g;
        if (r12 == null) goto L23;
        String r13 = r12.b();
        if (r13 == null) goto L23;
    L24:
        r1.bJ(r11, r13);
        return;
    L23:
        r13 = "";
        goto L24
    }

    private final void C3() {
        getCountDownTask().stop();
    }

    private final i getCountDownTask() {
        return (i) this.k.getValue();
    }

    private final long getLeftTime() {
        Iterator<T> r0 = getService().M().getFurnitureList().iterator();
        long r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L10;
        FurnitureInfo r3 = (FurnitureInfo) r0.next();
        long r4 = r3.getEndTime() - (s1.l() / ((long) 1000));
        if (r3.getStatus() != FurnitureStatus.FURNITURE_STATUS_DOING.getValue()) goto L4;
        if (r4 <= r1) goto L4;
        r1 = r4;
        goto L4
    L10:
        this.i = r1;
        return r1;
    }

    private final com.duowan.hiyo.furniture.base.c getService() {
        return (com.duowan.hiyo.furniture.base.c) this.h.getValue();
    }

    public static /* synthetic */ void r3(Party3dFurnitureBannerView r0, View r1) {
        t3(r0, r1);
    }

    public static /* synthetic */ void s3(Party3dFurnitureBannerView r0) {
        z3(r0);
    }

    private static final void t3(Party3dFurnitureBannerView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.B3();
    }

    public static final /* synthetic */ k u3(Party3dFurnitureBannerView r0) {
        return r0.d;
    }

    public static final /* synthetic */ long v3(Party3dFurnitureBannerView r2) {
        return r2.i;
    }

    public static final /* synthetic */ void w3(Party3dFurnitureBannerView r0, long r1) {
        r0.i = r1;
    }

    public static final /* synthetic */ void y3(Party3dFurnitureBannerView r0) {
        r0.C3();
    }

    private static final void z3(Party3dFurnitureBannerView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.weight.extensions.k.E(r1);
    }

    @Nullable
    public final Party3dSceneUpgradePresenter getPresenter() {
        return this.j;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @KvoMethodAnnotation(name = "kvo_furniture_notify", sourceClass = FurnitureModuleData.class, thread = 1)
    public final void onFurnitureNotify(@NotNull com.yy.base.event.kvo.b r8) {
        Intrinsics.checkNotNullParameter(r8, "event");
        Party3dSceneUpgradePresenter r9 = this.j;
        boolean r0 = false;
        if (r9 == null) goto L11;
        com.yy.hiyo.channel.cbase.context.c r10 = (com.yy.hiyo.channel.cbase.context.c) r9.getMvpContext();
        if (r10 == null) goto L11;
        e0 r11 = r10.getChannel();
        if (r11 == null) goto L11;
        if (r11.getOwnerUid() != com.yy.appbase.account.b.n()) goto L11;
        r0 = true;
    L11:
        if (r0 == true) goto L13;
        return;
    L13:
        com.duowan.hiyo.furniture.base.model.bean.a r12 = getService().M().getFurnitureNotify();
        this.g = r12;
        if (r12 == null) goto L24;
        Intrinsics.e(r12);
        int r13 = r12.c();
        if (r13 != Uri.URI_UPGRADE_START.getValue()) goto L19;
        C3();
        com.yy.weight.extensions.k.Y(this);
        Group r14 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.groupUpgrading");
        com.yy.weight.extensions.k.Y(r14);
        YYTextView r15 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.tvUpgraded");
        com.yy.weight.extensions.k.E(r15);
        this.d.c.setImageResource(R.drawable.icon_furniture_banner_upgrading);
        YYTextView r16 = this.d.d;
        StringBuilder r1 = new StringBuilder();
        r1.append(getLeftTime());
        r1.append('s');
        r16.setText(r1.toString());
        getCountDownTask().start();
    L23:
        com.duowan.hiyo.furniture.base.common.a.a.e();
        return;
    L19:
        if (r13 != Uri.URI_UPGRADE_END.getValue()) goto L23;
        if (getLeftTime() > 0) goto L23;
        C3();
        com.yy.weight.extensions.k.Y(this);
        Group r17 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r17, "binding.groupUpgrading");
        com.yy.weight.extensions.k.E(r17);
        this.d.c.setImageResource(R.drawable.icon_furniture_banner_upgraded);
        YYTextView r18 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r18, "binding.tvUpgraded");
        com.yy.weight.extensions.k.Y(r18);
        u.X(new com.yy.hiyo.channel.plugins.party3d.upgrade.a(this), 2000);
        goto L23
    L24:
        getCountDownTask().stop();
        com.yy.weight.extensions.k.E(this);
    }

    public final void setPresenter(@Nullable Party3dSceneUpgradePresenter r1) {
        this.j = r1;
        if (r1 == null) goto L7;
        r1.qf(this);
        return;
    }
}
