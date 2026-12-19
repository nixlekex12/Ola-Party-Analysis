package com.yy.hiyo.wallet.base.ai.data;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class AiDetail extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_ai_cim_ai_status")
    private int aiStatus;

    @KvoFieldAnnotation(name = "kvo_ai_cim_begin_time")
    private long beginTime;

    @KvoFieldAnnotation(name = "kvo_ai_cim_end_time")
    private long endTime;

    @KvoFieldAnnotation(name = "kvo_ai_cim_pack_lv")
    private int packLv;

    @KvoFieldAnnotation(name = "kvo_ai_cim_remain_seconds")
    private long remainSeconds;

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

    public AiDetail() {
    }

    public final void clear() {
        setAiStatus(0);
        setPackLv(0);
        setRemainSeconds(0);
        setEndTime(0);
        setBeginTime(0);
    }

    public final int getAiStatus() {
        return this.aiStatus;
    }

    public final long getBeginTime() {
        return this.beginTime;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final int getPackLv() {
        return this.packLv;
    }

    public final long getRemainSeconds() {
        return this.remainSeconds;
    }

    public final void setAiStatus(int r2) {
        setValue("kvo_ai_cim_ai_status", Integer.valueOf(r2));
    }

    public final void setBeginTime(long r1) {
        setValue("kvo_ai_cim_begin_time", Long.valueOf(r1));
    }

    public final void setEndTime(long r1) {
        setValue("kvo_ai_cim_end_time", Long.valueOf(r1));
    }

    public final void setPackLv(int r2) {
        setValue("kvo_ai_cim_pack_lv", Integer.valueOf(r2));
    }

    public final void setRemainSeconds(long r1) {
        setValue("kvo_ai_cim_remain_seconds", Long.valueOf(r1));
    }

    @NotNull
    public String toString() {
        return "{beginTime:" + this.beginTime + ", endTime:" + this.endTime + ", remainSeconds:" + this.remainSeconds + ", packLv:" + this.packLv + ", aiStatus:" + this.aiStatus + '}';
    }
}
