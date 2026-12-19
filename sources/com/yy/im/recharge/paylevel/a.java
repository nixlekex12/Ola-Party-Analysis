package com.yy.im.recharge.paylevel;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.squareup.wire.AndroidMessage;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.paylevel.GetCommonDescForPayLevelReq;
import net.ihago.money.api.paylevel.GetCommonDescForPayLevelRes;
import net.ihago.money.api.paylevel.HighlightTxtInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    /* JADX INFO: renamed from: com.yy.im.recharge.paylevel.a$a, reason: collision with other inner class name */
    @SourceDebugExtension
    public static final class C2633a extends k<GetCommonDescForPayLevelRes> {
        final /* synthetic */ com.yy.appbase.callback.b<com.yy.im.recharge.bean.b> g;

        C2633a(com.yy.appbase.callback.b<com.yy.im.recharge.bean.b> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetCommonDescForPayLevelRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetCommonDescForPayLevelRes) r1, r2, r4);
        }

        public void x(@NotNull GetCommonDescForPayLevelRes r6, long r7, @Nullable String r9) {
            Intrinsics.checkNotNullParameter(r6, CrashHianalyticsData.MESSAGE);
            super.w(r6, r7, r9);
            if (r.u(r7) == false) goto L15;
            ArrayList r8 = new ArrayList();
            List<HighlightTxtInfo> r10 = r6.txt_info;
            if (r10 == null) goto L10;
            Iterator<T> r11 = r10.iterator();
        L8:
            if (r11.hasNext() == false) goto L10;
            HighlightTxtInfo r12 = (HighlightTxtInfo) r11.next();
            String r1 = r12.key;
            Intrinsics.checkNotNullExpressionValue(r1, "it.key");
            String r2 = r12.color;
            Intrinsics.checkNotNullExpressionValue(r2, "it.color");
            Integer r3 = r12.font_size;
            Intrinsics.checkNotNullExpressionValue(r3, "it.font_size");
            int r4 = r3.intValue();
            String r13 = r12.value;
            Intrinsics.checkNotNullExpressionValue(r13, "it.value");
            r8.add(new com.yy.im.recharge.bean.a(r1, r2, r4, r13));
        L10:
            com.yy.appbase.callback.b<com.yy.im.recharge.bean.b> r14 = this.g;
            if (r14 == null) goto L16;
            String r0 = r6.msg_content;
            Intrinsics.checkNotNullExpressionValue(r0, "message.msg_content");
            String r5 = r6.jump_url;
            Intrinsics.checkNotNullExpressionValue(r5, "message.jump_url");
            Map<String, String> r15 = r6.icon_info;
            Intrinsics.checkNotNullExpressionValue(r15, "message.icon_info");
            r14.O1(new com.yy.im.recharge.bean.b(r0, r5, r8, r15), new Object[0]);
            return;
        L16:
            return;
        }
    }

    public a() {
    }

    public final void a(@Nullable com.yy.appbase.callback.b<com.yy.im.recharge.bean.b> r4) {
        GetCommonDescForPayLevelReq r0 = new GetCommonDescForPayLevelReq.Builder().build();
        r.o().M(r0, new C2633a(r4));
    }
}
