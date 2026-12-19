package com.yy.hiyo.tools.revenue.roomnotify;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.roomfloat.JumpType;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.roomnotify.Button;
import net.ihago.money.api.roomnotify.FloatingMsTypeNormal;
import net.ihago.money.api.roomnotify.FloatingMsg;
import net.ihago.money.api.roomnotify.FloatingMsgType;
import net.ihago.money.api.roomnotify.RichTxt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a extends com.yy.appbase.roomfloat.a {

    @NotNull
    public static final C2378a y = null;
    private int x;

    /* JADX INFO: renamed from: com.yy.hiyo.tools.revenue.roomnotify.a$a, reason: collision with other inner class name */
    public static final class C2378a {
        private C2378a() {
        }

        public /* synthetic */ C2378a(DefaultConstructorMarker r1) {
            this();
        }

        @Nullable
        public final a a(@NotNull FloatingMsg r10) {
            Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.DATA);
            Integer r0 = r10.type;
            int r1 = FloatingMsgType.kFloatingMsgRank.getValue();
            if (r0 != null) goto L6;
        L8:
            int r2 = FloatingMsgType.kFloatingMsgNormal.getValue();
            if (r0 != null) goto L12;
            return null;
        L12:
            if (r0.intValue() != r2) goto L16;
            FloatingMsTypeNormal r3 = r10.normal;
        L14:
            String r4 = r3.title;
            String r5 = r3.body;
            String r6 = r3.left_res.res_value;
            Button r7 = r3.button;
            a r8 = new a(r4, r5, r6, r7.jump_url, r7.btn_txt, r10.source);
            UiType.a r9 = UiType.Companion;
            Integer r11 = r10.type;
            Intrinsics.checkNotNullExpressionValue(r11, "data.type");
            r8.a0(r9.a(r11.intValue()));
            JumpType.a r12 = JumpType.Companion;
            Integer r13 = r10.jump_type;
            Intrinsics.checkNotNullExpressionValue(r13, "data.jump_type");
            r8.Y(r12.a(r13.intValue()));
            r8.G(String.valueOf(r10.expand));
            List<RichTxt> r14 = r3.rich_txts;
            Intrinsics.checkNotNullExpressionValue(r14, "item.rich_txts");
            r8.Z(b.b(r14));
            r8.E(10000);
            return r8;
        L16:
            return null;
        L6:
            if (r0.intValue() != r1) goto L8;
            r3 = r10.rank;
            goto L14
        }
    }

    static {
        y = new C2378a(null);
    }

    public a(@Nullable String r21, @Nullable String r22, @Nullable String r23, @Nullable String r24, @Nullable String r25, @Nullable String r26) {
        super(0, r21, null, r22, r23, r24, r26, JumpType.JUMP_URL, r25, null, null, 0, 0, 0, 15872, null);
        this.x = -1;
    }

    public final int c0() {
        return this.x;
    }

    public final void d0(int r1) {
        this.x = r1;
    }
}
