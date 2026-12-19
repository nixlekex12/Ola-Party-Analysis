package com.yy.hiyo.channel.component.hat.data;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class UserHatData extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_expired_time")
    private final long expiredTime;

    @KvoFieldAnnotation(name = "kvo_config")
    @Nullable
    private final com.yy.hiyo.channel.component.hat.data.a hatConfig;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public UserHatData(long r1, @Nullable com.yy.hiyo.channel.component.hat.data.a r3) {
        this.expiredTime = r1;
        this.hatConfig = r3;
    }

    public final long getExpiredTime() {
        return this.expiredTime;
    }

    @Nullable
    public final com.yy.hiyo.channel.component.hat.data.a getHatConfig() {
        return this.hatConfig;
    }
}
