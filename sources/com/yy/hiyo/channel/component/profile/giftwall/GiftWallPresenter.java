package com.yy.hiyo.channel.component.profile.giftwall;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.proto.callback.d;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.giftwall.GetGiftwallEntranceReq;
import net.ihago.money.api.giftwall.GetGiftwallEntranceRes;
import net.ihago.money.api.giftwall.Gift;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class GiftWallPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @SourceDebugExtension
    public static final class a extends d<GetGiftwallEntranceRes> {
        final /* synthetic */ c d;

        a(c r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, @Nullable String r2, int r3) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetGiftwallEntranceRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetGiftwallEntranceRes r26, long r27, @Nullable String r29) {
            Intrinsics.checkNotNullParameter(r26, CrashHianalyticsData.MESSAGE);
            super.l(r26, r27, r29);
            ArrayList r8 = new ArrayList();
            List<Gift> r1 = r26.gifts;
            if (r1 == null) goto L8;
            Iterator<T> r2 = r1.iterator();
        L6:
            if (r2.hasNext() == false) goto L8;
            Gift r3 = (Gift) r2.next();
            Long r4 = r3.type;
            Intrinsics.checkNotNullExpressionValue(r4, "it.type");
            long r10 = r4.longValue();
            Long r5 = r3.props_id;
            Intrinsics.checkNotNullExpressionValue(r5, "it.props_id");
            long r12 = r5.longValue();
            String r14 = r3.name;
            Intrinsics.checkNotNullExpressionValue(r14, "it.name");
            String r15 = r3.static_icon;
            Intrinsics.checkNotNullExpressionValue(r15, "it.static_icon");
            Boolean r6 = r3.is_litup;
            Intrinsics.checkNotNullExpressionValue(r6, "it.is_litup");
            boolean r16 = r6.booleanValue();
            Long r7 = r3.uid;
            Intrinsics.checkNotNullExpressionValue(r7, "it.uid");
            long r17 = r7.longValue();
            String r9 = r3.nick;
            Intrinsics.checkNotNullExpressionValue(r9, "it.nick");
            String r11 = r3.avatar;
            Intrinsics.checkNotNullExpressionValue(r11, "it.avatar");
            Long r13 = r3.send;
            Intrinsics.checkNotNullExpressionValue(r13, "it.send");
            long r21 = r13.longValue();
            Long r18 = r3.timestamp;
            Intrinsics.checkNotNullExpressionValue(r18, "it.timestamp");
            r8.add(new b(r10, r12, r14, r15, r16, r17, r9, r11, r21, r18.longValue()));
        L8:
            c r19 = this.d;
            Long r20 = r26.litup_num;
            if (r20 != null) goto L11;
            long r22 = 0;
        L12:
            Long r23 = r26.gift_num;
            if (r23 != null) goto L15;
            long r110 = 0;
        L16:
            String r0 = r26.jump_url;
            if (r0 != null) goto L19;
            r0 = "";
        L19:
            r19.a(new com.yy.hiyo.channel.component.profile.giftwall.a(r22, r110, r0, r8));
            return;
        L15:
            r110 = r23.longValue();
            goto L16
        L11:
            r22 = r20.longValue();
            goto L12
        }
    }

    public GiftWallPresenter() {
    }

    public final void fa(long r2, @NotNull c r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        GetGiftwallEntranceReq r3 = new GetGiftwallEntranceReq.Builder().uid(Long.valueOf(r2)).build();
        r.o().M(r3, new a(r4));
    }
}
