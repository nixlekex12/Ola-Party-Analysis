package com.yy.hiyo.voice.base;

import com.yy.appbase.unifyconfig.config.MediaRoomConfig;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class b {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final int a() {
            if (MediaRoomConfig.b.e() == false) goto L5;
            return 8;
        L5:
            return 4;
        }

        public final int b() {
            if (MediaRoomConfig.b.e() == false) goto L5;
            return 9;
        L5:
            return 5;
        }

        public final int c() {
            if (MediaRoomConfig.b.e() == false) goto L5;
            return 7;
        L5:
            return 3;
        }
    }

    static {
        a = new a(null);
    }
}
