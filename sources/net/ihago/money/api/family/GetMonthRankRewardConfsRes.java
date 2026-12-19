package net.ihago.money.api.family;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetMonthRankRewardConfsRes extends AndroidMessage<GetMonthRankRewardConfsRes, Builder> {
    public static final ProtoAdapter<GetMonthRankRewardConfsRes> ADAPTER = null;
    public static final Parcelable.Creator<GetMonthRankRewardConfsRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.family.RankRewardConf#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<RankRewardConf> confs;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetMonthRankRewardConfsRes, Builder> {
        public List<RankRewardConf> confs;
        public Result result;

        public Builder() {
            this.confs = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetMonthRankRewardConfsRes build() {
            return new GetMonthRankRewardConfsRes(this.result, this.confs, super.buildUnknownFields());
        }

        public Builder confs(List<RankRewardConf> r1) {
            Internal.checkElementsNotNull(r1);
            this.confs = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetMonthRankRewardConfsRes> r0 = ProtoAdapter.newMessageAdapter(GetMonthRankRewardConfsRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetMonthRankRewardConfsRes(Result r2, List<RankRewardConf> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetMonthRankRewardConfsRes(Result r2, List<RankRewardConf> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.result = r2;
        this.confs = Internal.immutableCopyOf("confs", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetMonthRankRewardConfsRes) == true) goto L8;
        return false;
    L8:
        GetMonthRankRewardConfsRes r6 = (GetMonthRankRewardConfsRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L15;
        if (this.confs.equals(r6.confs) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.confs.hashCode();
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.result = this.result;
        r0.confs = Internal.copyOf(this.confs);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
