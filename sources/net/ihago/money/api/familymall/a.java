package net.ihago.money.api.familymall;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.hiyo.proto.RealRpcCall;
import com.yy.hiyo.proto.j0;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.q0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
@SourceDebugExtension
public final class a implements l {
    public a() {
    }

    @NotNull
    public final j0<GetEntryInfoReq, GetEntryInfoRes> a(@NotNull GetEntryInfoReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.familymall", "Familymall", "GetEntryInfo", r9, GetEntryInfoRes.class, 21000);
    }

    public final void b(@NotNull Function1<? super EmojiPush, Unit> r3) {
        Intrinsics.checkNotNullParameter(r3, "listener");
        q0.b(this, "net.ihago.money.api.familymall", EmojiPush.class, r3);
    }
}
