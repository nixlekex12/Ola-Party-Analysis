package net.ihago.money.api.contribrank;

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
public final class GetContribInfoRes extends AndroidMessage<GetContribInfoRes, Builder> {
    public static final ProtoAdapter<GetContribInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<GetContribInfoRes> CREATOR = null;
    public static final Long DEFAULT_DAY_CONTRIBUTIONS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long day_contributions;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 11)
    public final List<Long> top_day_uids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 12)
    public final List<Long> top_week_uids;

    public static final class Builder extends Message.Builder<GetContribInfoRes, Builder> {
        public long day_contributions;
        public Result result;
        public List<Long> top_day_uids;
        public List<Long> top_week_uids;

        public Builder() {
            this.top_day_uids = Internal.newMutableList();
            this.top_week_uids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetContribInfoRes build() {
            return new GetContribInfoRes(this.result, Long.valueOf(this.day_contributions), this.top_day_uids, this.top_week_uids, super.buildUnknownFields());
        }

        public Builder day_contributions(Long r3) {
            this.day_contributions = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder top_day_uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.top_day_uids = r1;
            return this;
        }

        public Builder top_week_uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.top_week_uids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetContribInfoRes> r0 = ProtoAdapter.newMessageAdapter(GetContribInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_DAY_CONTRIBUTIONS = 0L;
    }

    public GetContribInfoRes(Result r7, Long r8, List<Long> r9, List<Long> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetContribInfoRes(Result r2, Long r3, List<Long> r4, List<Long> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.day_contributions = r3;
        this.top_day_uids = Internal.immutableCopyOf("top_day_uids", r4);
        this.top_week_uids = Internal.immutableCopyOf("top_week_uids", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetContribInfoRes) == true) goto L8;
        return false;
    L8:
        GetContribInfoRes r6 = (GetContribInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.day_contributions, r6.day_contributions) == false) goto L19;
        if (this.top_day_uids.equals(r6.top_day_uids) == false) goto L19;
        if (this.top_week_uids.equals(r6.top_week_uids) == false) goto L19;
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
        Long r6 = this.day_contributions;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((((r5 + r3) * 37) + this.top_day_uids.hashCode()) * 37) + this.top_week_uids.hashCode();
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
        r0.day_contributions = this.day_contributions.longValue();
        r0.top_day_uids = Internal.copyOf(this.top_day_uids);
        r0.top_week_uids = Internal.copyOf(this.top_week_uids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
