package com.yy.hiyo.wallet.prop.gift.ui.newcomerguide;

import com.squareup.wire.AndroidMessage;
import com.yy.base.logger.m;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.newcomerguide.SendPropDoneReq;
import net.ihago.money.api.newcomerguide.SendPropDoneRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class e {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends k<SendPropDoneRes> {
        b() {
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((SendPropDoneRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            m.l("SendGiftGuideModel", "requestReportCompleteSendGiftGuide, onError: code=" + r4 + ",msg=" + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((SendPropDoneRes) r1, r2, r4);
        }

        public void x(@NotNull SendPropDoneRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            m.l("SendGiftGuideModel", "requestReportCompleteSendGiftGuide, onResponse: code=" + r3 + ",msg=" + r5, new Object[0]);
        }
    }

    static {
        a = new a(null);
    }

    public e() {
    }

    public final void a() {
        m.l("SendGiftGuideModel", "requestReportCompleteSendGiftGuide", new Object[0]);
        SendPropDoneReq r0 = new SendPropDoneReq.Builder().sequence(Long.valueOf(System.currentTimeMillis())).build();
        r.o().M(r0, new b());
    }
}
