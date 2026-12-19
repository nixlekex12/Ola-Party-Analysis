package com.yy.hiyo.im.session.bean;

import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public final class StartShowNoticeBean {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private String nick;
    private long ts;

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

    public StartShowNoticeBean() {
        this.nick = "";
    }

    @NotNull
    public final String getNick() {
        return this.nick;
    }

    public final long getTs() {
        return this.ts;
    }

    public final void setNick(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.nick = r2;
    }

    public final void setTs(long r1) {
        this.ts = r1;
    }
}
