package com.yy.hiyo.channel.module.mycreated.ui;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.extensions.ViewExtensionsKt;
import com.yy.architecture.LifecycleWindow2;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.bean.ChannelPermissionData;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.bean.create.CreatedChannelModuleData;
import com.yy.hiyo.channel.base.service.x;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.module.mycreated.d;
import com.yy.hiyo.channel.module.mycreated.ui.tab.b;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class CreatedChannelWindow extends LifecycleWindow2 implements b {

    @NotNull
    private final d f;

    @NotNull
    private final com.yy.base.event.kvo.helper.a g;

    @NotNull
    private final x h;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.module.mycreated.ui.CreatedChannelWindow$1, reason: invalid class name */
    final class AnonymousClass1 extends Lambda implements Function1<YYConstraintLayout, Unit> {
        final /* synthetic */ CreatedChannelWindow this$0;

        AnonymousClass1(CreatedChannelWindow r1) {
            this.this$0 = r1;
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(YYConstraintLayout r1) {
            invoke2(r1);
            return Unit.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull YYConstraintLayout r2) {
            Intrinsics.checkNotNullParameter(r2, "it");
            this.this$0.getUiCallBack().K1(null);
        }
    }

    private final void Ac() {
        if (ViewExtensionsKt.g(this) == false) goto L6;
        return;
    L6:
        throw null;
    }

    private final void Bc(com.yy.base.event.kvo.list.a<MyJoinChannelItem> r17) {
        ArrayList r0 = new ArrayList();
        r0.addAll(r17);
        r.z(r0, new a());
        ArrayList r1 = new ArrayList();
        r1.add(new com.yy.hiyo.channel.module.mycreated.data.b());
        String r2 = d1.o("key_last_enter_self_channel_id");
        ArrayList r3 = new ArrayList(r.w(r0, 10));
        Iterator r4 = r0.iterator();
        boolean r5 = false;
        int r6 = 0;
    L4:
        if (r4.hasNext() == false) goto L15;
        Object r7 = r4.next();
        int r9 = r6 + 1;
        if (r6 >= 0) goto L8;
        r.v();
    L8:
        MyJoinChannelItem r8 = (MyJoinChannelItem) r7;
        r8.isFamily();
        p1.m(r8.cid, r2);
        if (r8.hide == false) goto L11;
        r5 = true;
    L11:
        String r11 = r8.cid;
        Intrinsics.checkNotNullExpressionValue(r11, "channelItem.cid");
        String r12 = r8.name;
        Intrinsics.checkNotNullExpressionValue(r12, "channelItem.name");
        int r13 = (int) r8.roleCount;
        String r14 = r8.channelAvatar;
        Intrinsics.checkNotNullExpressionValue(r14, "channelItem.channelAvatar");
        com.yy.hiyo.channel.module.mycreated.data.a r10 = new com.yy.hiyo.channel.module.mycreated.data.a(r11, r12, r13, r14, r8.isFamily());
        if (r8.hide == false) goto L14;
        r10.c(true);
        m.l("CreatedChannelWindow", "hide cid:" + r8.cid, new Object[0]);
    L14:
        r3.add(r10);
        r6 = r9;
        goto L4
    L15:
        r1.addAll(r3);
        if (r5 == false) goto L21;
        if ((r1.get(0) instanceof com.yy.hiyo.channel.module.mycreated.data.b) == false) goto L21;
        Object r15 = r1.get(0);
        Intrinsics.f(r15, "null cannot be cast to non-null type com.yy.hiyo.channel.module.mycreated.data.ToCreateChannel");
        ((com.yy.hiyo.channel.module.mycreated.data.b) r15).a(true);
    L21:
        throw null;
    }

    private static final int Cc(MyJoinChannelItem r5, MyJoinChannelItem r6) {
        if (r6.hide == false) goto L6;
        return 1;
    L6:
        if (r5.hide == false) goto L9;
        return -1;
    L9:
        if (r5.time > r6.time) goto L11;
        return -1;
    L11:
        return 1;
    }

    public static /* synthetic */ int xc(MyJoinChannelItem r0, MyJoinChannelItem r1) {
        return Cc(r0, r1);
    }

    @Override // com.yy.hiyo.channel.module.mycreated.ui.tab.b
    public void J1(@NotNull com.yy.hiyo.channel.module.mycreated.data.a r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.f.J1(r2);
    }

    @Override // com.yy.hiyo.channel.module.mycreated.ui.tab.b
    public void K1(@Nullable com.yy.hiyo.channel.module.mycreated.data.a r2) {
        this.f.K1(r2);
    }

    @Override // com.yy.hiyo.channel.module.mycreated.ui.tab.b
    public void V8(@Nullable com.yy.hiyo.channel.module.mycreated.data.a r5) {
        this.f.z5(r5, 28, com.yy.hiyo.channel.base.bean.create.a.b.y, 1);
    }

    @Override // com.yy.hiyo.channel.module.mycreated.ui.tab.b
    public void X2(int r2) {
        this.f.X2(r2);
    }

    @NotNull
    public final com.yy.hiyo.channel.module.mycreated.ui.adapter.a getAdapter() {
        return null;
    }

    @NotNull
    public final com.yy.base.event.kvo.helper.a getKvoBinder() {
        return this.g;
    }

    @NotNull
    public final x getService() {
        return this.h;
    }

    @NotNull
    public final com.yy.hiyo.channel.module.mycreated.ui.tab.a getSlidingAdapter() {
        return null;
    }

    @NotNull
    public final d getUiCallBack() {
        return this.f;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return false;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.architecture.LifecycleWindow2
    protected void onCreate() {
        super.onCreate();
        this.h.Xe(true);
    }

    @Override // com.yy.architecture.LifecycleWindow2
    protected void onDestroy() {
        super.onDestroy();
        this.g.a();
    }

    @Override // com.yy.architecture.LifecycleWindow2
    protected void onResume() {
        super.onResume();
        Ac();
        RoomTrack.INSTANCE.createdPageShow();
    }

    @Override // com.yy.architecture.LifecycleWindow2
    protected void onStop() {
        super.onStop();
        this.f.B2(false);
    }

    @KvoMethodAnnotation(name = "kvo_created_channels", sourceClass = CreatedChannelModuleData.class)
    public final void updateChannels(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        com.yy.base.event.kvo.list.a<MyJoinChannelItem> r3 = (com.yy.base.event.kvo.list.a) r2.o();
        if (r3 != null) goto L5;
        return;
    L5:
        Bc(r3);
    }

    @KvoMethodAnnotation(name = "kvo_channel_permission", sourceClass = CreatedChannelModuleData.class)
    public final void updateLiveTab(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if (((ChannelPermissionData) r2.o()) != null) goto L6;
        return;
    L6:
        throw null;
    }
}
