package com.yy.hiyo.channel.anchorfansclub.floatmsg;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.roomfloat.JumpType;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.floatingmsg.StyleType;
import net.ihago.money.api.giftguide.Button;
import net.ihago.money.api.giftguide.Resource;
import net.ihago.money.api.giftguide.RichTxt;
import net.ihago.money.api.giftguide.SendMsg;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends com.yy.appbase.roomfloat.a {

    @NotNull
    public static final a z = null;

    @Nullable
    private Resource x;
    private long y;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final com.yy.appbase.roomfloat.a a(@NotNull SendMsg r6, long r7) {
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
            f r0 = new f("SvgaBgFloatMsg", JumpType.GiftGuide);
            Long r1 = r6.expire_time;
            Intrinsics.checkNotNullExpressionValue(r1, "data.expire_time");
            r0.f0(r1.longValue());
            r0.a0(StyleType.StyleSendGift.getValue());
            List<RichTxt> r2 = r6.rich_txts;
            String r3 = null;
            if (r2 == null) goto L5;
            List<com.yy.appbase.roomfloat.a.c> r4 = g.b(r2);
        L6:
            r0.Z(r4);
            r0.B(r6.body);
            r0.e0(r6.bg_res);
            r0.E(10000);
            Button r5 = r6.button;
            if (r5 == null) goto L9;
            String r8 = r5.btn_color;
        L10:
            if (r8 != null) goto L12;
            r8 = "";
        L12:
            r0.A(r.e(r8));
            Button r9 = r6.button;
            if (r9 == null) goto L15;
            String r10 = r9.jump_url;
        L16:
            r0.C(r10);
            Button r11 = r6.button;
            if (r11 == null) goto L19;
            r3 = r11.btn_txt;
        L19:
            r0.D(r3);
            Long r12 = r6.props_id;
            Intrinsics.checkNotNullExpressionValue(r12, "data.props_id");
            r0.X(r12.longValue());
            r0.b0(r7);
            return r0;
        L15:
            r10 = null;
            goto L16
        L9:
            r8 = null;
            goto L10
        L5:
            r4 = null;
            goto L6
        }
    }

    static {
        z = new a(null);
    }

    public f(@Nullable String r2, @NotNull JumpType r3) {
        Intrinsics.checkNotNullParameter(r3, "jumpType");
        super(r2, r3);
    }

    @Nullable
    public final Resource c0() {
        return this.x;
    }

    public final long d0() {
        return this.y;
    }

    public final void e0(@Nullable Resource r1) {
        this.x = r1;
    }

    public final void f0(long r1) {
        this.y = r1;
    }
}
