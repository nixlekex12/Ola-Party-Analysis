package com.yy.hiyo.gamelist.home.ui.widget.flipper;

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
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public class FixedViewFlipper extends ViewFlipper {

    @Keep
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

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public FixedViewFlipper(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        this(r3, null, 2, 0 == true ? 1 : 0);
    }

    @JvmOverloads
    public FixedViewFlipper(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(new FixBroadCastCrashContext(r2), r3);
    }

    public /* synthetic */ FixedViewFlipper(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }
}
