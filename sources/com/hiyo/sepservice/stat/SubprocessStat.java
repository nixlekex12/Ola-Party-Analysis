package com.hiyo.sepservice.stat;

import androidx.annotation.Keep;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Keep
@Metadata
public final class SubprocessStat {

    @Nullable
    private Long bindProcessTime;
    private long bindStartTime;
    private boolean findKillService;
    private int isReuse;
    private int launcherId;
    private int processUseTime;
    private int serviceId;

    public SubprocessStat(int r1) {
        this.launcherId = r1;
        this.serviceId = -1;
    }

    @Nullable
    public final Long getBindProcessTime() {
        return this.bindProcessTime;
    }

    public final boolean getFindKillService() {
        return this.findKillService;
    }

    public final int getLauncherId() {
        return this.launcherId;
    }

    public final int getProcessUseTime() {
        return this.processUseTime;
    }

    public final int getServiceId() {
        return this.serviceId;
    }

    public final int isReuse() {
        return this.isReuse;
    }

    public final void onBindStart() {
        this.bindStartTime = System.currentTimeMillis();
    }

    public final void onRecBindResult() {
        this.bindProcessTime = Long.valueOf(System.currentTimeMillis() - this.bindStartTime);
    }

    public final void setBindProcessTime(@Nullable Long r1) {
        this.bindProcessTime = r1;
    }

    public final void setFindKillService(boolean r1) {
        this.findKillService = r1;
    }

    public final void setLauncherId(int r1) {
        this.launcherId = r1;
    }

    public final void setProcessUseTime(int r1) {
        this.processUseTime = r1;
    }

    public final void setReuse(int r1) {
        this.isReuse = r1;
    }

    public final void setServiceId(int r1) {
        this.serviceId = r1;
    }

    @NotNull
    public final JSONObject toJsonObj() {
        JSONObject r0 = new JSONObject();
        r0.put("findKillService", getFindKillService());
        r0.put("processUseTime", getProcessUseTime());
        r0.put("isReuse", isReuse());
        r0.put("launcherId", getLauncherId());
        r0.put("sId", getServiceId());
        if (getBindProcessTime() == null) goto L5;
        r0.put("bindProcessTime", getBindProcessTime());
    L5:
        return r0;
    }
}
