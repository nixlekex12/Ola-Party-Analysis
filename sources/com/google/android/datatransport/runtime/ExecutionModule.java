package com.google.android.datatransport.runtime;

import com.google.android.datatransport.runtime.dagger.Module;
import com.google.android.datatransport.runtime.dagger.Provides;
import java.util.concurrent.Executor;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes2.dex */
@Module
abstract class ExecutionModule {
    ExecutionModule() {
    }

    @Provides
    @Singleton
    static Executor executor() {
        return new SafeLoggingExecutor(com.yy.base.taskexecutor.hook.a.h("\u200bcom.google.android.datatransport.runtime.ExecutionModule", "com.google.android.datatransport.runtime.ExecutionModule#executor"));
    }
}
