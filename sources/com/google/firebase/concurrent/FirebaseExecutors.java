package com.google.firebase.concurrent;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public class FirebaseExecutors {

    private static final enum DirectExecutor extends Enum<DirectExecutor> implements Executor {
        private static final /* synthetic */ DirectExecutor[] $VALUES = null;
        public static final DirectExecutor INSTANCE = null;

        static {
            DirectExecutor r0 = new DirectExecutor("INSTANCE", 0);
            INSTANCE = r0;
            $VALUES = new DirectExecutor[]{r0};
        }

        private DirectExecutor(String r1, int r2) {
            super(r1, r2);
        }

        public static DirectExecutor valueOf(String r1) {
            return (DirectExecutor) Enum.valueOf(DirectExecutor.class, r1);
        }

        public static DirectExecutor[] values() {
            return (DirectExecutor[]) $VALUES.clone();
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable r1) {
            r1.run();
        }
    }

    private FirebaseExecutors() {
    }

    public static Executor directExecutor() {
        return DirectExecutor.INSTANCE;
    }

    public static Executor newSequentialExecutor(Executor r1) {
        return new SequentialExecutor(r1);
    }
}
