package net.ihago.recommend.api.discovery;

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
public final class GetFirstPageRankListsRes extends AndroidMessage<GetFirstPageRankListsRes, Builder> {
    public static final ProtoAdapter<GetFirstPageRankListsRes> ADAPTER = null;
    public static final Parcelable.Creator<GetFirstPageRankListsRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.recommend.api.discovery.RankUser#ADAPTER", label = WireField.Label.REPEATED, tag = 14)
    public final List<RankUser> activity_ranks;

    @WireField(adapter = "net.ihago.recommend.api.discovery.RankUser#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<RankUser> game_ranks;

    @WireField(adapter = "net.ihago.recommend.api.discovery.RankUser#ADAPTER", label = WireField.Label.REPEATED, tag = 12)
    public final List<RankUser> ktv_ranks;

    @WireField(adapter = "net.ihago.recommend.api.discovery.RankUser#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<RankUser> party_ranks;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.recommend.api.discovery.RankUser#ADAPTER", label = WireField.Label.REPEATED, tag = 13)
    public final List<RankUser> x3d_ranks;

    public static final class Builder extends Message.Builder<GetFirstPageRankListsRes, Builder> {
        public List<RankUser> activity_ranks;
        public List<RankUser> game_ranks;
        public List<RankUser> ktv_ranks;
        public List<RankUser> party_ranks;
        public Result result;
        public List<RankUser> x3d_ranks;

        public Builder() {
            this.game_ranks = Internal.newMutableList();
            this.party_ranks = Internal.newMutableList();
            this.ktv_ranks = Internal.newMutableList();
            this.x3d_ranks = Internal.newMutableList();
            this.activity_ranks = Internal.newMutableList();
        }

        public Builder activity_ranks(List<RankUser> r1) {
            Internal.checkElementsNotNull(r1);
            this.activity_ranks = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetFirstPageRankListsRes build() {
            return new GetFirstPageRankListsRes(this.result, this.game_ranks, this.party_ranks, this.ktv_ranks, this.x3d_ranks, this.activity_ranks, super.buildUnknownFields());
        }

        public Builder game_ranks(List<RankUser> r1) {
            Internal.checkElementsNotNull(r1);
            this.game_ranks = r1;
            return this;
        }

        public Builder ktv_ranks(List<RankUser> r1) {
            Internal.checkElementsNotNull(r1);
            this.ktv_ranks = r1;
            return this;
        }

        public Builder party_ranks(List<RankUser> r1) {
            Internal.checkElementsNotNull(r1);
            this.party_ranks = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder x3d_ranks(List<RankUser> r1) {
            Internal.checkElementsNotNull(r1);
            this.x3d_ranks = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetFirstPageRankListsRes> r0 = ProtoAdapter.newMessageAdapter(GetFirstPageRankListsRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetFirstPageRankListsRes(Result r9, List<RankUser> r10, List<RankUser> r11, List<RankUser> r12, List<RankUser> r13, List<RankUser> r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetFirstPageRankListsRes(Result r2, List<RankUser> r3, List<RankUser> r4, List<RankUser> r5, List<RankUser> r6, List<RankUser> r7, ByteString r8) {
        super(ADAPTER, r8);
        this.result = r2;
        this.game_ranks = Internal.immutableCopyOf("game_ranks", r3);
        this.party_ranks = Internal.immutableCopyOf("party_ranks", r4);
        this.ktv_ranks = Internal.immutableCopyOf("ktv_ranks", r5);
        this.x3d_ranks = Internal.immutableCopyOf("x3d_ranks", r6);
        this.activity_ranks = Internal.immutableCopyOf("activity_ranks", r7);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetFirstPageRankListsRes) == true) goto L8;
        return false;
    L8:
        GetFirstPageRankListsRes r6 = (GetFirstPageRankListsRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (this.game_ranks.equals(r6.game_ranks) == false) goto L23;
        if (this.party_ranks.equals(r6.party_ranks) == false) goto L23;
        if (this.ktv_ranks.equals(r6.ktv_ranks) == false) goto L23;
        if (this.x3d_ranks.equals(r6.x3d_ranks) == false) goto L23;
        if (this.activity_ranks.equals(r6.activity_ranks) == false) goto L23;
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
        int r4 = ((((((((((r1 + r3) * 37) + this.game_ranks.hashCode()) * 37) + this.party_ranks.hashCode()) * 37) + this.ktv_ranks.hashCode()) * 37) + this.x3d_ranks.hashCode()) * 37) + this.activity_ranks.hashCode();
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
        r0.game_ranks = Internal.copyOf(this.game_ranks);
        r0.party_ranks = Internal.copyOf(this.party_ranks);
        r0.ktv_ranks = Internal.copyOf(this.ktv_ranks);
        r0.x3d_ranks = Internal.copyOf(this.x3d_ranks);
        r0.activity_ranks = Internal.copyOf(this.activity_ranks);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
