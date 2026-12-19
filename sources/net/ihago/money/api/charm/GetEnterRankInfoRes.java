package net.ihago.money.api.charm;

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
public final class GetEnterRankInfoRes extends AndroidMessage<GetEnterRankInfoRes, Builder> {
    public static final ProtoAdapter<GetEnterRankInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<GetEnterRankInfoRes> CREATOR = null;
    public static final Boolean DEFAULT_SEND_REVICE_GIFT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.charm.RankItem#ADAPTER", label = WireField.Label.REPEATED, tag = 12)
    public final List<RankItem> charm_ranks;

    @WireField(adapter = "net.ihago.money.api.charm.RankItem#ADAPTER", label = WireField.Label.REPEATED, tag = 13)
    public final List<RankItem> contribution_ranks;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean send_revice_gift;

    public static final class Builder extends Message.Builder<GetEnterRankInfoRes, Builder> {
        public List<RankItem> charm_ranks;
        public List<RankItem> contribution_ranks;
        public Result result;
        public boolean send_revice_gift;

        public Builder() {
            this.charm_ranks = Internal.newMutableList();
            this.contribution_ranks = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetEnterRankInfoRes build() {
            return new GetEnterRankInfoRes(this.result, Boolean.valueOf(this.send_revice_gift), this.charm_ranks, this.contribution_ranks, super.buildUnknownFields());
        }

        public Builder charm_ranks(List<RankItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.charm_ranks = r1;
            return this;
        }

        public Builder contribution_ranks(List<RankItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.contribution_ranks = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder send_revice_gift(Boolean r1) {
            this.send_revice_gift = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetEnterRankInfoRes> r0 = ProtoAdapter.newMessageAdapter(GetEnterRankInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEND_REVICE_GIFT = Boolean.FALSE;
    }

    public GetEnterRankInfoRes(Result r7, Boolean r8, List<RankItem> r9, List<RankItem> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetEnterRankInfoRes(Result r2, Boolean r3, List<RankItem> r4, List<RankItem> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.send_revice_gift = r3;
        this.charm_ranks = Internal.immutableCopyOf("charm_ranks", r4);
        this.contribution_ranks = Internal.immutableCopyOf("contribution_ranks", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetEnterRankInfoRes) == true) goto L8;
        return false;
    L8:
        GetEnterRankInfoRes r6 = (GetEnterRankInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.send_revice_gift, r6.send_revice_gift) == false) goto L19;
        if (this.charm_ranks.equals(r6.charm_ranks) == false) goto L19;
        if (this.contribution_ranks.equals(r6.contribution_ranks) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.send_revice_gift;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((((r5 + r3) * 37) + this.charm_ranks.hashCode()) * 37) + this.contribution_ranks.hashCode();
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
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
        r0.send_revice_gift = this.send_revice_gift.booleanValue();
        r0.charm_ranks = Internal.copyOf(this.charm_ranks);
        r0.contribution_ranks = Internal.copyOf(this.contribution_ranks);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
