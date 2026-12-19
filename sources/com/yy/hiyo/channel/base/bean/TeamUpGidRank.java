package com.yy.hiyo.channel.base.bean;

import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class TeamUpGidRank extends com.yy.base.event.kvo.e {

    @NotNull
    private final Map<String, TeamUpRank> gidRankMap;
    private final long uid;

    public TeamUpGidRank(long r1) {
        this.uid = r1;
        this.gidRankMap = new LinkedHashMap();
    }

    @NotNull
    public final Map<String, TeamUpRank> getGidRankMap() {
        return this.gidRankMap;
    }

    public final long getUid() {
        return this.uid;
    }
}
