package com.yy.weight;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.UserHandle;
import android.util.AttributeSet;
import android.widget.ViewFlipper;
import androidx.annotation.Keep;
import com.yy.base.annotation.KeepSerialize;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class FixCrashViewFlipper extends ViewFlipper {

    @KeepSerialize
    private static final class FixBroadCastCrashContext extends ContextWrapper {
        public FixBroadCastCrashContext(@NotNull Context r2) {
            Intrinsics.checkNotNullParameter(r2, "base");
            super(r2);
        }

        @Keep
        @Nullable
        public final Intent registerReceiverAsUser(@Nullable BroadcastReceiver r1, @Nullable UserHandle r2, @Nullable IntentFilter r3, @Nullable String r4, @Nullable Handler r5) {
            return null;
        }

        @Override // android.content.ContextWrapper, android.content.Context
        public void unregisterReceiver(@NotNull BroadcastReceiver r2) {
            Intrinsics.checkNotNullParameter(r2, "receiver");
        }
    }

    @JvmOverloads
    public FixCrashViewFlipper(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(new FixBroadCastCrashContext(r2), r3);
    }

    @Override // android.widget.ViewFlipper, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();     // Catch: IllegalArgumentException -> L4
        return;
    L4:
        stopFlipping();
    }
}
