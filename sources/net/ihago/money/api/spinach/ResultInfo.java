package net.ihago.money.api.spinach;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ResultInfo extends AndroidMessage<ResultInfo, Builder> {
    public static final ProtoAdapter<ResultInfo> ADAPTER = null;
    public static final Parcelable.Creator<ResultInfo> CREATOR = null;
    public static final Long DEFAULT_RECORD_ID = null;
    public static final String DEFAULT_RID = "";
    public static final Long DEFAULT_TIME = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long record_id;

    @WireField(adapter = "net.ihago.money.api.spinach.MemberResult#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<MemberResult> results;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String rid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long time;

    public static final class Builder extends Message.Builder<ResultInfo, Builder> {
        public long record_id;
        public List<MemberResult> results;
        public String rid;
        public long time;

        public Builder() {
            this.results = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ResultInfo build() {
            return new ResultInfo(this.rid, Long.valueOf(this.record_id), this.results, Long.valueOf(this.time), super.buildUnknownFields());
        }

        public Builder record_id(Long r3) {
            this.record_id = r3.longValue();
            return this;
        }

        public Builder results(List<MemberResult> r1) {
            Internal.checkElementsNotNull(r1);
            this.results = r1;
            return this;
        }

        public Builder rid(String r1) {
            this.rid = r1;
            return this;
        }

        public Builder time(Long r3) {
            this.time = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ResultInfo> r0 = ProtoAdapter.newMessageAdapter(ResultInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RECORD_ID = 0L;
        DEFAULT_TIME = 0L;
    }

    public ResultInfo(String r7, Long r8, List<MemberResult> r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public ResultInfo(String r2, Long r3, List<MemberResult> r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.rid = r2;
        this.record_id = r3;
        this.results = Internal.immutableCopyOf("results", r4);
        this.time = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ResultInfo) == true) goto L8;
        return false;
    L8:
        ResultInfo r6 = (ResultInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.rid, r6.rid) == false) goto L19;
        if (Internal.equals(this.record_id, r6.record_id) == false) goto L19;
        if (this.results.equals(r6.results) == false) goto L19;
        if (Internal.equals(this.time, r6.time) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.rid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.record_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.results.hashCode()) * 37;
        Long r9 = this.time;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.rid = this.rid;
        r0.record_id = this.record_id.longValue();
        r0.results = Internal.copyOf(this.results);
        r0.time = this.time.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
