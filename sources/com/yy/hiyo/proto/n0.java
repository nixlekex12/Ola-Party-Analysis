package com.yy.hiyo.proto;

import com.squareup.wire.AndroidMessage;
import com.squareup.wire.ProtoAdapter;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import common.Detail;
import common.DetailTypeURI;
import common.Result;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class n0<REQ extends AndroidMessage<REQ, ?>, RES extends AndroidMessage<RES, ?>> extends c<RES> {

    @NotNull
    public static final a g = null;

    @NotNull
    private final com.yy.hiyo.proto.rpc.a<REQ, RES> c;

    @NotNull
    private final REQ d;
    private final boolean e;

    @Nullable
    private final k f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        g = new a(null);
    }

    public n0(@NotNull com.yy.hiyo.proto.rpc.a<REQ, RES> r2, @NotNull REQ r3, @Nullable com.yy.hiyo.proto.callback.a<RES> r4, boolean r5, @Nullable k r6) {
        Intrinsics.checkNotNullParameter(r2, "mRpcMethod");
        Intrinsics.checkNotNullParameter(r3, "mActualReq");
        super(r4);
        this.c = r2;
        this.d = r3;
        this.e = r5;
        this.f = r6;
        StringBuilder r7 = new StringBuilder();
        r7.append("create response handler for: ");
        r7.append(r2.a);
        r7.append('-');
        r7.append(r2.b());
        r7.append(", timeout: ");
        if (r4 == null) goto L5;
        Long r8 = Long.valueOf(r4.b());
    L6:
        r7.append(r8);
        com.yy.base.logger.m.b("AbsRpcInnerCallback", r7.toString(), new Object[0]);
        return;
    L5:
        r8 = null;
        goto L6
    }

    private final String t(Result r9) {
        if (r9 != null) goto L6;
        return "";
    L6:
        if (p1.G(r9.errmsg) == true) goto L9;
        Long r0 = r9.errcode;
        Intrinsics.checkNotNullExpressionValue(r0, "result.errcode");
        if (r0.longValue() > 0) goto L9;
    L10:
        Iterator<Detail> r1 = r9.details.iterator();
    L12:
        if (r1.hasNext() == false) goto L21;
        Detail r4 = r1.next();
        int r5 = DetailTypeURI.DETAIL_TYPE_URI_LOCALIZE_MESSAGE.getValue();
        Integer r6 = r4.type_uri;
        if (r6 == null) goto L12;
        if (r5 != r6.intValue()) goto L12;
        com.yy.base.logger.m.l("AbsRpcInnerCallback", "parseResultMsgTip msgTip:%s", new Object[]{r4.localize_message.message});
        ToastUtils.q(com.yy.base.g.b, r4.localize_message.message, 0);
        return r4.localize_message.message;
    L21:
        return r9.errmsg;
    L9:
        com.yy.base.logger.m.l("AbsRpcInnerCallback", "parseResultMsgTip errmsg:%s,  ErrCode:%d", new Object[]{r9.errmsg, r9.errcode});
        goto L10
    }

    @Override // com.yy.hiyo.proto.c, com.joyy.hagorpc.q
    public boolean d() {
        return this.e;
    }

    @Override // com.yy.hiyo.proto.c
    public /* bridge */ /* synthetic */ Object h(com.joyy.hagorpc.s r1) {
        return s(r1);
    }

    @Override // com.yy.hiyo.proto.c
    public void i(@Nullable com.joyy.hagorpc.r r2, int r3, @Nullable String r4, @Nullable Map<String, ? extends List<String>> r5) {
        boolean r6 = true;
        if (r2 != null) goto L5;
    L7:
        boolean r7 = false;
    L8:
        if (r7 == true) goto L10;
        return;
    L10:
        if (r3 == 401) goto L13;
        r6 = false;
    L13:
        RPCManagerWrapper.u0(r6);
        k r8 = this.f;
        if (r8 == null) goto L18;
        r8.a(this.d, r5, null);
        return;
    L18:
        return;
    L5:
        if (r2.j() != true) goto L7;
        r7 = true;
        goto L8
    }

    @Override // com.yy.hiyo.proto.c
    public void j(@Nullable com.joyy.hagorpc.r r5, @Nullable Result r6, @Nullable Map<String, ? extends List<String>> r7) {
        boolean r0 = true;
        if (r5 != null) goto L5;
    L7:
        boolean r8 = false;
    L8:
        if (r8 == false) goto L19;
        if (r6 == null) goto L15;
        Long r9 = r6.errcode;
        if (r9 == null) goto L15;
        if (((int) r9.longValue()) != 401) goto L15;
    L16:
        RPCManagerWrapper.u0(r0);
        k r10 = this.f;
        if (r10 == null) goto L28;
        r10.a(this.d, r7, r6);
        return;
    L28:
        return;
    L15:
        r0 = false;
        goto L16
    L19:
        if (r6 == null) goto L30;
        k r11 = this.f;
        if (r11 == null) goto L23;
        REQ r12 = this.d;
        Long r1 = r6.errcode;
        Intrinsics.checkNotNullExpressionValue(r1, "result.errcode");
        Boolean r13 = Boolean.valueOf(r11.b(r12, r1.longValue(), r6));
    L25:
        if (Intrinsics.c(r13, Boolean.TRUE) == true) goto L31;
        t(r6);
        return;
    L31:
        return;
    L23:
        r13 = null;
        goto L25
    L30:
        return;
    L5:
        if (r5.j() != true) goto L7;
        r8 = true;
        goto L8
    }

    @Override // com.yy.hiyo.proto.c
    public boolean n() {
        return t.j(this.c);
    }

    @Nullable
    public RES s(@NotNull com.joyy.hagorpc.s r2) {
        Intrinsics.checkNotNullParameter(r2, "res");
        ProtoAdapter<RES> r0 = this.c.a();
        if (r0 != 0) goto L7;
        return null;
    L7:
        return (RES) r0.decode(r2.c());
    }
}
