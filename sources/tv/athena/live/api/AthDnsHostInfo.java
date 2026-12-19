package tv.athena.live.api;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class AthDnsHostInfo {
    private int dnsResolveType;

    @NotNull
    private String errMsg;

    @NotNull
    private String[] ipsV4;

    @NotNull
    private String[] ipsV6;
    private boolean success;

    public AthDnsHostInfo() {
        this.ipsV4 = new String[0];
        this.ipsV6 = new String[0];
        this.errMsg = "";
        this.success = true;
    }

    public final int getDnsResolveType() {
        return this.dnsResolveType;
    }

    @NotNull
    public final String getErrMsg() {
        return this.errMsg;
    }

    @NotNull
    public final String[] getIpsV4() {
        return this.ipsV4;
    }

    @NotNull
    public final String[] getIpsV6() {
        return this.ipsV6;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final void setDnsResolveType(int r1) {
        this.dnsResolveType = r1;
    }

    public final void setErrMsg(@NotNull String r2) {
        Intrinsics.g(r2, "<set-?>");
        this.errMsg = r2;
    }

    public final void setIpsV4(@NotNull String[] r2) {
        Intrinsics.g(r2, "<set-?>");
        this.ipsV4 = r2;
    }

    public final void setIpsV6(@NotNull String[] r2) {
        Intrinsics.g(r2, "<set-?>");
        this.ipsV6 = r2;
    }

    public final void setSuccess(boolean r1) {
        this.success = r1;
    }
}
