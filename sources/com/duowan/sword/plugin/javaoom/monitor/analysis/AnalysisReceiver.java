package com.duowan.sword.plugin.javaoom.monitor.analysis;

import android.os.Bundle;
import android.os.ResultReceiver;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class AnalysisReceiver extends ResultReceiver {

    @NotNull
    public static final a Companion = null;

    @Nullable
    private b mResultCallBack;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public interface b {
        void onError();

        void onSuccess();
    }

    static {
        Companion = new a(null);
    }

    public AnalysisReceiver() {
        super(null);
    }

    @Override // android.os.ResultReceiver
    protected void onReceiveResult(int r2, @Nullable Bundle r3) {
        super.onReceiveResult(r2, r3);
        b r4 = this.mResultCallBack;
        if (r4 == null) goto L9;
        Intrinsics.e(r4);
        if (r2 != 1001) goto L7;
        r4.onSuccess();
        return;
    L7:
        r4.onError();
        return;
    }

    public final void setResultCallBack(@Nullable b r1) {
        this.mResultCallBack = r1;
    }
}
