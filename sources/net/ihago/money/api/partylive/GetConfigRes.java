package net.ihago.money.api.partylive;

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
public final class GetConfigRes extends AndroidMessage<GetConfigRes, Builder> {
    public static final ProtoAdapter<GetConfigRes> ADAPTER = null;
    public static final Parcelable.Creator<GetConfigRes> CREATOR = null;
    public static final Long DEFAULT_NOW = null;
    public static final String DEFAULT_RANK_ID = "";
    public static final Long DEFAULT_SETTLEMENT_TIME = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.partylive.RankAwardItem#ADAPTER", label = WireField.Label.REPEATED, tag = 16)
    public final List<RankAwardItem> items;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long now;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String rank_id;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long settlement_time;

    public static final class Builder extends Message.Builder<GetConfigRes, Builder> {
        public List<RankAwardItem> items;
        public long now;
        public String rank_id;
        public Result result;
        public long settlement_time;

        public Builder() {
            this.items = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetConfigRes build() {
            return new GetConfigRes(this.result, Long.valueOf(this.now), Long.valueOf(this.settlement_time), this.rank_id, this.items, super.buildUnknownFields());
        }

        public Builder items(List<RankAwardItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.items = r1;
            return this;
        }

        public Builder now(Long r3) {
            this.now = r3.longValue();
            return this;
        }

        public Builder rank_id(String r1) {
            this.rank_id = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder settlement_time(Long r3) {
            this.settlement_time = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetConfigRes> r0 = ProtoAdapter.newMessageAdapter(GetConfigRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_NOW = 0L;
        DEFAULT_SETTLEMENT_TIME = 0L;
    }

    public GetConfigRes(Result r8, Long r9, Long r10, String r11, List<RankAwardItem> r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetConfigRes(Result r2, Long r3, Long r4, String r5, List<RankAwardItem> r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.now = r3;
        this.settlement_time = r4;
        this.rank_id = r5;
        this.items = Internal.immutableCopyOf("items", r6);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetConfigRes) == true) goto L8;
        return false;
    L8:
        GetConfigRes r6 = (GetConfigRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.now, r6.now) == false) goto L21;
        if (Internal.equals(this.settlement_time, r6.settlement_time) == false) goto L21;
        if (Internal.equals(this.rank_id, r6.rank_id) == false) goto L21;
        if (this.items.equals(r6.items) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.now;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.settlement_time;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.rank_id;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = ((r11 + r3) * 37) + this.items.hashCode();
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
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
        r0.now = this.now.longValue();
        r0.settlement_time = this.settlement_time.longValue();
        r0.rank_id = this.rank_id;
        r0.items = Internal.copyOf(this.items);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
