package net.ihago.game.api.recommend;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetRecommendGamesReq extends AndroidMessage<GetRecommendGamesReq, Builder> {
    public static final ProtoAdapter<GetRecommendGamesReq> ADAPTER = null;
    public static final Parcelable.Creator<GetRecommendGamesReq> CREATOR = null;
    public static final String DEFAULT_GAME_ID = "";
    public static final Long DEFAULT_LIMIT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 2)
    public final List<String> filter_cids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 3)
    public final List<String> history_cids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long limit;

    public static final class Builder extends Message.Builder<GetRecommendGamesReq, Builder> {
        public List<String> filter_cids;
        public String game_id;
        public List<String> history_cids;
        public long limit;

        public Builder() {
            this.filter_cids = Internal.newMutableList();
            this.history_cids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetRecommendGamesReq build() {
            return new GetRecommendGamesReq(this.game_id, this.filter_cids, this.history_cids, Long.valueOf(this.limit), super.buildUnknownFields());
        }

        public Builder filter_cids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.filter_cids = r1;
            return this;
        }

        public Builder game_id(String r1) {
            this.game_id = r1;
            return this;
        }

        public Builder history_cids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.history_cids = r1;
            return this;
        }

        public Builder limit(Long r3) {
            this.limit = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetRecommendGamesReq> r0 = ProtoAdapter.newMessageAdapter(GetRecommendGamesReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LIMIT = 0L;
    }

    public GetRecommendGamesReq(String r7, List<String> r8, List<String> r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetRecommendGamesReq(String r2, List<String> r3, List<String> r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.game_id = r2;
        this.filter_cids = Internal.immutableCopyOf("filter_cids", r3);
        this.history_cids = Internal.immutableCopyOf("history_cids", r4);
        this.limit = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetRecommendGamesReq) == true) goto L8;
        return false;
    L8:
        GetRecommendGamesReq r6 = (GetRecommendGamesReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L19;
        if (this.filter_cids.equals(r6.filter_cids) == false) goto L19;
        if (this.history_cids.equals(r6.history_cids) == false) goto L19;
        if (Internal.equals(this.limit, r6.limit) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.game_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((((r1 + r4) * 37) + this.filter_cids.hashCode()) * 37) + this.history_cids.hashCode()) * 37;
        Long r6 = this.limit;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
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
        r0.game_id = this.game_id;
        r0.filter_cids = Internal.copyOf(this.filter_cids);
        r0.history_cids = Internal.copyOf(this.history_cids);
        r0.limit = this.limit.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
