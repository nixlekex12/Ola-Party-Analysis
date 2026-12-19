package org.chromium.base;

import org.chromium.base.annotations.CalledByNative;

/* JADX INFO: loaded from: classes10.dex */
@FunctionalInterface
public interface Callback<T> {

    public static abstract class Helper {
        public Helper() {
        }

        @CalledByNative
        static void onBooleanResultFromNative(Callback r0, boolean r1) {
            r0.onResult(Boolean.valueOf(r1));
        }

        @CalledByNative
        static void onIntResultFromNative(Callback r0, int r1) {
            r0.onResult(Integer.valueOf(r1));
        }

        @CalledByNative
        static void onObjectResultFromNative(Callback r0, Object r1) {
            r0.onResult(r1);
        }

        @CalledByNative
        static void runRunnable(Runnable r0) {
            r0.run();
        }
    }

    void onResult(T r1);
}
