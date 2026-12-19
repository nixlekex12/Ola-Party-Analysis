package com.vungle.ads.internal.task;

import android.os.Bundle;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public interface Job {

    @Metadata
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface Result {

        @NotNull
        public static final a Companion = null;

        @Metadata
        public static final class a {
            static final /* synthetic */ a $$INSTANCE = null;

            static {
                $$INSTANCE = new a();
            }

            private a() {
            }
        }

        static {
            Companion = a.$$INSTANCE;
        }
    }

    int onRunJob(@NotNull Bundle r1, @NotNull c r2);
}
