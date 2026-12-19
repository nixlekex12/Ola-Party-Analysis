package com.yy.appbase.unifyconfig.config;

import androidx.annotation.WorkerThread;
import com.yy.appbase.unifyconfig.BssCode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class z5 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;
    private volatile int a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
    }

    public z5() {
        this.a = 3;
    }

    public final int a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.SHOW_IM_CHANNEL_DOUBLE_CLICK_GUIDE_AFTER_ENTER_TIMES;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @WorkerThread
    public void parseConfig(@Nullable String r3) {
        if (r3 != null) goto L4;
    L7:
        boolean r0 = true;
    L8:
        if (r0 == false) goto L10;
        return;
    L10:
        int r1 = 3;
        r1 = com.yy.base.utils.json.a.f(r3).optInt("after_times", 3);     // Catch: Exception -> L14
    L12:
        this.a = r1;
        return;
    L4:
        if (r3.length() == 0) goto L7;
        r0 = false;
        goto L8
    }
}
