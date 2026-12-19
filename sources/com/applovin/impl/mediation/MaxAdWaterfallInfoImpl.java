package com.applovin.impl.mediation;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.applovin.impl.be;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdWaterfallInfo;
import com.applovin.mediation.MaxNetworkResponseInfo;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class MaxAdWaterfallInfoImpl implements MaxAdWaterfallInfo {
    private final be a;
    private final String b;
    private final String c;
    private final List d;
    private final long e;
    private final List f;
    private final String g;

    public MaxAdWaterfallInfoImpl(be r10, long r11, List<MaxNetworkResponseInfo> r13, String r14) {
        this(r10, r10.U(), r10.V(), r11, r13, r10.T(), r14);
    }

    public MaxAdWaterfallInfoImpl(@Nullable be r1, String r2, String r3, long r4, List<MaxNetworkResponseInfo> r6, List<String> r7, String r8) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r6;
        this.e = r4;
        this.f = r7;
        this.g = r8;
    }

    @Override // com.applovin.mediation.MaxAdWaterfallInfo
    public long getLatencyMillis() {
        return this.e;
    }

    @Override // com.applovin.mediation.MaxAdWaterfallInfo
    public MaxAd getLoadedAd() {
        return this.a;
    }

    public String getMCode() {
        return this.g;
    }

    @Override // com.applovin.mediation.MaxAdWaterfallInfo
    public String getName() {
        return this.b;
    }

    @Override // com.applovin.mediation.MaxAdWaterfallInfo
    public List<MaxNetworkResponseInfo> getNetworkResponses() {
        return this.d;
    }

    public List<String> getPostbackUrls() {
        return this.f;
    }

    @Override // com.applovin.mediation.MaxAdWaterfallInfo
    public String getTestName() {
        return this.c;
    }

    @NonNull
    public String toString() {
        return "MaxAdWaterfallInfo{name=" + this.b + ", testName=" + this.c + ", networkResponses=" + this.d + ", latencyMillis=" + this.e + '}';
    }
}
