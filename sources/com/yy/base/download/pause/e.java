package com.yy.base.download.pause;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class e {

    @NotNull
    public static final a e = null;

    @Nullable
    private String a;

    @Nullable
    private Integer b;

    @Nullable
    private String c;

    @Nullable
    private Long d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        e = new a(null);
    }

    public e() {
    }

    @Nullable
    public final String a() {
        return this.a;
    }

    @Nullable
    public final Long b() {
        return this.d;
    }

    @Nullable
    public final String c() {
        return this.c;
    }

    @Nullable
    public final Integer d() {
        return this.b;
    }

    public final void e(@NotNull String r3, @Nullable Object r4) {
        Intrinsics.checkNotNullParameter(r3, "key");
        Long r1 = null;
        String r2 = null;
        Integer r5 = null;
        String r6 = null;
        switch(r3.hashCode()) {
            case -2044666921: goto L26;
            case -1253236563: goto L19;
            case -387014387: goto L12;
            case 1461735806: goto L6;
            default: goto L37;
        };
    L37:
        return;
    L6:
        if (r3.equals(RemoteMessageConst.Notification.CHANNEL_ID) == true) goto L8;
        return;
    L8:
        if ((r4 instanceof String) == false) goto L10;
        r2 = (String) r4;
    L10:
        this.a = r2;
        return;
    L12:
        if (r3.equals("pluginType") == true) goto L15;
        return;
    L15:
        if ((r4 instanceof Integer) == false) goto L17;
        r5 = (Integer) r4;
    L17:
        this.b = r5;
        return;
    L19:
        if (r3.equals("gameId") == true) goto L22;
        return;
    L22:
        if ((r4 instanceof String) == false) goto L24;
        r6 = (String) r4;
    L24:
        this.c = r6;
        return;
    L26:
        if (r3.equals("enter_channel_duration") == true) goto L29;
        return;
    L29:
        if ((r4 instanceof Long) == false) goto L31;
        r1 = (Long) r4;
    L31:
        this.d = r1;
    }

    @NotNull
    public String toString() {
        return "(channelId=" + this.a + ", pluginType=" + this.b + ", gameId=" + this.c + ", enterChannelDuration=" + this.d + ')';
    }
}
