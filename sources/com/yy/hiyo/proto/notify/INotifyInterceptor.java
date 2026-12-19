package com.yy.hiyo.proto.notify;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.joyy.hagorpc.a0;
import com.squareup.wire.AndroidMessage;

/* JADX INFO: loaded from: classes9.dex */
public interface INotifyInterceptor {

    public static final enum Opt extends Enum<Opt> {
        private static final /* synthetic */ Opt[] $VALUES = null;
        public static final Opt INTERCEPT = null;
        public static final Opt NONE = null;
        public static final Opt NON_INTERCEPT = null;

        static {
            Opt r0 = new Opt("NONE", 0);
            NONE = r0;
            Opt r1 = new Opt("INTERCEPT", 1);
            INTERCEPT = r1;
            Opt r3 = new Opt("NON_INTERCEPT", 2);
            NON_INTERCEPT = r3;
            $VALUES = new Opt[]{r0, r1, r3};
        }

        private Opt(String r1, int r2) {
            super(r1, r2);
        }

        public static Opt valueOf(String r1) {
            return (Opt) Enum.valueOf(Opt.class, r1);
        }

        public static Opt[] values() {
            return (Opt[]) $VALUES.clone();
        }
    }

    public interface a {
        void a(@Nullable a0 r1, @NonNull AndroidMessage r2);
    }

    @WorkerThread
    Opt H7(@Nullable a0 r1, @NonNull AndroidMessage r2, @NonNull a r3);
}
