package com.yy.hiyo.login.security.setting;

import androidx.annotation.WorkerThread;
import com.yy.hiyo.proto.j0;
import net.ihago.base.api.thirdpartyuserprofile.BatchGetTPInfoReq;
import net.ihago.base.api.thirdpartyuserprofile.BatchGetTPInfoResp;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface h extends com.hgrouter.service.b {
    void Y5(long r1, int r3, @NotNull String r4, @NotNull String r5, @NotNull String r6);

    @WorkerThread
    @NotNull
    j0<BatchGetTPInfoReq, BatchGetTPInfoResp> i5(@NotNull BatchGetTPInfoReq r1);
}
