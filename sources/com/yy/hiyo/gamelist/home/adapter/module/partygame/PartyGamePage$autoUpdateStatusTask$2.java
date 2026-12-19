package com.yy.hiyo.gamelist.home.adapter.module.partygame;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.utils.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.api.rrec.RoomTabItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
final class PartyGamePage$autoUpdateStatusTask$2 extends Lambda implements Function0<Runnable> {
    final /* synthetic */ PartyGamePage this$0;

    @SourceDebugExtension
    public static final class a implements com.yy.appbase.common.f<com.yy.appbase.unifyconfig.config.data.f> {
        final /* synthetic */ PartyGamePage a;

        a(PartyGamePage r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.common.f
        public void a(long r1, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        }

        public void b(@Nullable com.yy.appbase.unifyconfig.config.data.f r11) {
            if (PartyGamePage.Ac(this.a).get() == false) goto L6;
            return;
        L6:
            if (r11 == null) goto L27;
            PartyGamePage r2 = this.a;
            List<RoomTabItem> r3 = PartyGamePage.wc(r2).getData();
            Intrinsics.checkNotNullExpressionValue(r3, "adapter.data");
            if (r.f(r3) == false) goto L11;
            com.yy.base.logger.m.l("PartyGamePage", "after fetchRealTimeStatus adapter data is empty", new Object[0]);
            return;
        L11:
            Iterator<T> r4 = r3.iterator();
            int r5 = 0;
        L13:
            if (r4.hasNext() == false) goto L27;
            Object r6 = r4.next();
            int r7 = r5 + 1;
            if (r5 >= 0) goto L17;
            kotlin.collections.r.v();
        L17:
            RoomTabItem r8 = (RoomTabItem) r6;
            if (r.g(r11.b()) == false) goto L20;
            com.yy.base.logger.m.d("PartyGamePage", "after fetchRealTimeStatus items map is empty", new Object[0]);
        L26:
            r5 = r7;
            goto L13
        L20:
            RoomTabItem r9 = r11.b().get(r8.id);
            if (r9 != null) goto L23;
        L25:
            com.yy.base.logger.m.l("PartyGamePage", "after fetchRealTimeStatus items is null", new Object[0]);
            goto L26
        L23:
            if (r.e(r9.id) == true) goto L25;
            PartyGamePage.wc(r2).w(false);
            PartyGamePage.wc(r2).getData().set(r5, r9);
            RoomItemAdapter r10 = PartyGamePage.wc(r2);
            Intrinsics.checkNotNullExpressionValue(r8, "roomTabItem");
            r10.notifyItemChanged(r5, Boolean.valueOf(PartyGamePage.uc(r2, r8, r9)));
        L27:
            PartyGamePage r12 = this.a;
            if (r11 == null) goto L30;
            Long r13 = Long.valueOf(r11.a());
        L31:
            Intrinsics.f(r13, "null cannot be cast to non-null type kotlin.Long");
            PartyGamePage.Nc(r12, r13.longValue());
            com.yy.base.logger.m.l("PartyGamePage", "fetchRealTimeStatus internal = " + PartyGamePage.Ec(this.a) + ' ', new Object[0]);
            PartyGamePage.Sc(this.a);
            return;
        L30:
            r13 = null;
            goto L31
        }

        @Override // com.yy.appbase.common.f
        public /* bridge */ /* synthetic */ void onSuccess(com.yy.appbase.unifyconfig.config.data.f r1) {
            b(r1);
        }
    }

    PartyGamePage$autoUpdateStatusTask$2(PartyGamePage r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(PartyGamePage r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(PartyGamePage r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        List<RoomTabItem> r0 = PartyGamePage.wc(r4).getData();
        Intrinsics.checkNotNullExpressionValue(r0, "adapter.data");
        if (r.f(r0) == false) goto L6;
        com.yy.base.logger.m.l("PartyGamePage", "autoUpdateStatusTask list data is empty", new Object[0]);
        return;
    L6:
        ArrayList r1 = new ArrayList();
        Iterator<RoomTabItem> r2 = r0.iterator();
    L8:
        if (r2.hasNext() == false) goto L10;
        String r3 = r2.next().id;
        Intrinsics.checkNotNullExpressionValue(r3, "room.id");
        r1.add(r3);
        goto L8
    L10:
        com.yy.hiyo.gamelist.home.adapter.module.partygame.data.b r5 = PartyGamePage.xc(r4);
        if (r5 == null) goto L18;
        String r6 = PartyGamePage.Cc(r4);
        if (r6 != null) goto L15;
        Intrinsics.x("gid");
        r6 = null;
    L15:
        r5.c(r6, r1, new a(r4));
        return;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Runnable invoke() {
        return invoke2();
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Runnable invoke2() {
        final PartyGamePage r0 = this.this$0;
        return new o(r0);
    }
}
