package kmm.com.hummer.im.model.chat;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class a implements b {
    private final int b;

    @NotNull
    private final byte[] c;

    public a(int r2, @NotNull byte[] r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        this.b = r2;
        this.c = r3;
    }

    @Override // kmm.com.hummer.im.model.chat.b
    public int a() {
        return this.b;
    }

    @NotNull
    public final byte[] b() {
        return this.c;
    }

    public final int c() {
        return this.b;
    }

    @NotNull
    public String toString() {
        return "AppContent{type=" + this.b + '}';
    }
}
