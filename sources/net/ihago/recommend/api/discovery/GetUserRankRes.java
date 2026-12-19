package net.ihago.recommend.api.discovery;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetUserRankRes extends AndroidMessage<GetUserRankRes, Builder> {
    public static final ProtoAdapter<GetUserRankRes> ADAPTER = null;
    public static final Parcelable.Creator<GetUserRankRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.recommend.api.discovery.RankUser#ADAPTER", keyAdapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Map<Integer, RankUser> ranks;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetUserRankRes, Builder> {
        public Map<Integer, RankUser> ranks;
        public Result result;

        public Builder() {
            this.ranks = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetUserRankRes build() {
            return new GetUserRankRes(this.result, this.ranks, super.buildUnknownFields());
        }

        public Builder ranks(Map<Integer, RankUser> r1) {
            Internal.checkElementsNotNull(r1);
            this.ranks = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetUserRankRes> r0 = ProtoAdapter.newMessageAdapter(GetUserRankRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetUserRankRes(Result r2, Map<Integer, RankUser> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetUserRankRes(Result r2, Map<Integer, RankUser> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.result = r2;
        this.ranks = Internal.immutableCopyOf("ranks", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUserRankRes) == true) goto L8;
        return false;
    L8:
        GetUserRankRes r6 = (GetUserRankRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L15;
        if (this.ranks.equals(r6.ranks) == false) goto L15;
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
        int r4 = ((r1 + r3) * 37) + this.ranks.hashCode();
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
        r0.ranks = Internal.copyOf(this.ranks);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
