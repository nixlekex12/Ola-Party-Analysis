package com.yy.im.chatpanel;

import android.content.Context;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h;
import com.yy.hiyo.im.d;
import com.yy.hiyo.im.s;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class b implements d {
    public b() {
    }

    @Override // com.yy.hiyo.im.d
    public void Tx(@NotNull s r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.PARAM);
        Context r0 = ((h) ServiceManagerProxy.getService(h.class)).mN().getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "context");
        new ChatPanel(r0).i0(r4);
    }
}
