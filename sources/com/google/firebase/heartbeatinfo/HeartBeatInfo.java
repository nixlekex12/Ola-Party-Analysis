package com.google.firebase.heartbeatinfo;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public interface HeartBeatInfo {

    public static final enum HeartBeat extends Enum<HeartBeat> {
        private static final /* synthetic */ HeartBeat[] $VALUES = null;
        public static final HeartBeat COMBINED = null;
        public static final HeartBeat GLOBAL = null;
        public static final HeartBeat NONE = null;
        public static final HeartBeat SDK = null;
        private final int code;

        static {
            HeartBeat r0 = new HeartBeat("NONE", 0, 0);
            NONE = r0;
            HeartBeat r1 = new HeartBeat("SDK", 1, 1);
            SDK = r1;
            HeartBeat r3 = new HeartBeat("GLOBAL", 2, 2);
            GLOBAL = r3;
            HeartBeat r5 = new HeartBeat("COMBINED", 3, 3);
            COMBINED = r5;
            $VALUES = new HeartBeat[]{r0, r1, r3, r5};
        }

        private HeartBeat(String r1, int r2, int r3) {
            super(r1, r2);
            this.code = r3;
        }

        public static HeartBeat valueOf(String r1) {
            return (HeartBeat) Enum.valueOf(HeartBeat.class, r1);
        }

        public static HeartBeat[] values() {
            return (HeartBeat[]) $VALUES.clone();
        }

        public int getCode() {
            return this.code;
        }
    }

    @NonNull
    HeartBeat getHeartBeatCode(@NonNull String r1);
}
