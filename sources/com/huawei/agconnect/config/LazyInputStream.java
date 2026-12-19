package com.huawei.agconnect.config;

import android.content.Context;
import com.huawei.agconnect.config.impl.Utils;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public abstract class LazyInputStream {
    private final Context mContext;
    private InputStream mInput;

    public LazyInputStream(Context r1) {
        this.mContext = r1;
    }

    public final void close() {
        Utils.closeQuietly(this.mInput);
    }

    public abstract InputStream get(Context r1);

    public InputStream loadInputStream() {
        if (this.mInput != null) goto L6;
        this.mInput = get(this.mContext);
    L6:
        return this.mInput;
    }
}
