package com.yy.hiyo.wallet.ad;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.n0;
import com.yy.hiyo.proto.o;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public final class AdCustomerData {

    @SerializedName("act_id")
    private int act_id;

    @SerializedName("ad_id")
    @NotNull
    private String ad_id;

    @SerializedName("ad_loc_id")
    private int ad_loc_id;

    @SerializedName("conf_id")
    private int conf_id;

    @SerializedName("cus_param")
    @NotNull
    private String cus_param;

    @SerializedName("group_id")
    private long group_id;

    @SerializedName("pc_id")
    private String pcid;

    @SerializedName("seq_id")
    @NotNull
    private String seq_id;

    @SerializedName("show_type")
    private int show_type;

    @SerializedName("strategy_id")
    private long strategy_id;

    @SerializedName("uid")
    private long uid;

    public AdCustomerData() {
        this.ad_id = "";
        this.uid = com.yy.appbase.account.b.n();
        this.pcid = o.a();
        this.seq_id = generateSeqId();
        this.cus_param = "";
    }

    private final String generateSeqId() {
        String r0 = n0.g(UUID.randomUUID().toString() + System.currentTimeMillis());
        Intrinsics.checkNotNullExpressionValue(r0, "getMD5String(uuid)");
        return r0;
    }

    public final int getAct_id() {
        return this.act_id;
    }

    @NotNull
    public final String getAd_id() {
        return this.ad_id;
    }

    public final int getAd_loc_id() {
        return this.ad_loc_id;
    }

    public final int getConf_id() {
        return this.conf_id;
    }

    @NotNull
    public final String getCus_param() {
        return this.cus_param;
    }

    public final long getGroup_id() {
        return this.group_id;
    }

    public final String getPcid() {
        return this.pcid;
    }

    @NotNull
    public final String getSeq_id() {
        return this.seq_id;
    }

    public final int getShow_type() {
        return this.show_type;
    }

    public final long getStrategy_id() {
        return this.strategy_id;
    }

    public final long getUid() {
        return this.uid;
    }

    public final void setAct_id(int r1) {
        this.act_id = r1;
    }

    public final void setAd_id(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.ad_id = r2;
    }

    public final void setAd_loc_id(int r1) {
        this.ad_loc_id = r1;
    }

    public final void setConf_id(int r1) {
        this.conf_id = r1;
    }

    public final void setCus_param(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.cus_param = r2;
    }

    public final void setGroup_id(long r1) {
        this.group_id = r1;
    }

    public final void setPcid(String r1) {
        this.pcid = r1;
    }

    public final void setSeq_id(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.seq_id = r2;
    }

    public final void setShow_type(int r1) {
        this.show_type = r1;
    }

    public final void setStrategy_id(long r1) {
        this.strategy_id = r1;
    }

    public final void setUid(long r1) {
        this.uid = r1;
    }
}
