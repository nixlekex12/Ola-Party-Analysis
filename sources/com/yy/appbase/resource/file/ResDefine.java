package com.yy.appbase.resource.file;

import com.yy.base.utils.d1;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class ResDefine {

    @NotNull
    public static final a a = null;

    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface SpeedModel {
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final long a(long r8) {
            int r0 = d1.l("key_download_limited_speed", -1);
            int r1 = d1.l("key_download_normal_speed", -1);
            if (r8 != 0) goto L8;
            if (r0 >= 0) goto L13;
            return -1;
        L13:
            return (r0 * Segment.SHARE_MINIMUM) / 1000;
        L8:
            if (r8 != 1) goto L14;
            if (r1 >= 0) goto L12;
            return -1;
        L12:
            return (r1 * Segment.SHARE_MINIMUM) / 1000;
        L14:
            return -1;
        }
    }

    static {
        a = new a(null);
    }
}
