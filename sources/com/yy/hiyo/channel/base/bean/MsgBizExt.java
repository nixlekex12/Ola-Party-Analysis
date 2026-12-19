package com.yy.hiyo.channel.base.bean;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class MsgBizExt {

    @NotNull
    public static final a b = null;
    private int a;

    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface MsgSendInterface {
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
    }

    public MsgBizExt() {
    }

    public final int a() {
        return this.a;
    }

    public final void b(int r1) {
        this.a = r1;
    }
}
