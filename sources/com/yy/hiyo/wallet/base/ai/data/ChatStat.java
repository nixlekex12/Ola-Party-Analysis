package com.yy.hiyo.wallet.base.ai.data;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class ChatStat extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_ai_cim_remain")
    private long remain;

    @KvoFieldAnnotation(name = "kvo_ai_cim_total")
    private long total;

    @KvoFieldAnnotation(name = "kvo_ai_cim_used")
    private long used;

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

    public ChatStat() {
    }

    public final void clear() {
        setTotal(0);
        setRemain(0);
        setUsed(0);
    }

    public final long getRemain() {
        return this.remain;
    }

    public final long getTotal() {
        return this.total;
    }

    public final long getUsed() {
        return this.used;
    }

    public final void setRemain(long r1) {
        setValue("kvo_ai_cim_remain", Long.valueOf(r1));
    }

    public final void setTotal(long r1) {
        setValue("kvo_ai_cim_total", Long.valueOf(r1));
    }

    public final void setUsed(long r1) {
        setValue("kvo_ai_cim_used", Long.valueOf(r1));
    }

    @NotNull
    public String toString() {
        return "{total:" + this.total + ", used:" + this.used + "}, remain:" + this.remain;
    }
}
