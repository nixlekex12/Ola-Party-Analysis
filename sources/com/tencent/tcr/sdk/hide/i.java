package com.tencent.tcr.sdk.hide;

import androidx.annotation.Nullable;
import com.tencent.tcr.sdk.api.TcrSession;
import com.tencent.tcr.sdk.api.data.RemoteDesktopInfo;
import com.tencent.tcr.sdk.api.view.TcrRenderView;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public interface i extends TcrSession {
    @Nullable
    RemoteDesktopInfo a();

    void a(TcrSession.Observer r1);

    void a(ByteBuffer r1);

    void b(TcrSession.Observer r1);

    boolean b();

    @Nullable
    TcrRenderView c();
}
