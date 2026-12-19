package com.yy.base.download.pause;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.collections.r;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public final class DownloadPauseConfig {
    private final long afterJoinChannel;

    @NotNull
    private final List<String> blackCid;

    @NotNull
    private final List<String> blackGid;

    @NotNull
    private final List<Integer> blackPluginType;

    @NotNull
    private final String business;
    private final boolean onlyChannel;

    public DownloadPauseConfig() {
        this.business = "";
        this.afterJoinChannel = 5;
        this.blackCid = r.m();
        this.blackPluginType = r.m();
        this.blackGid = r.m();
    }

    public final long getAfterJoinChannel() {
        return this.afterJoinChannel;
    }

    @NotNull
    public final List<String> getBlackCid() {
        return this.blackCid;
    }

    @NotNull
    public final List<String> getBlackGid() {
        return this.blackGid;
    }

    @NotNull
    public final List<Integer> getBlackPluginType() {
        return this.blackPluginType;
    }

    @NotNull
    public final String getBusiness() {
        return this.business;
    }

    public final boolean getOnlyChannel() {
        return this.onlyChannel;
    }

    @NotNull
    public String toString() {
        return "(business='" + this.business + "', onlyChannel=" + this.onlyChannel + ", blackCid=" + this.blackCid + ", blackPluginType=" + this.blackPluginType + ", blackGid=" + this.blackGid + ')';
    }
}
