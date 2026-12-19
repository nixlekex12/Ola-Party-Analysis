package net.ihago.money.api.diyshirt;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetBuyRecordsRes extends AndroidMessage<GetBuyRecordsRes, Builder> {
    public static final ProtoAdapter<GetBuyRecordsRes> ADAPTER = null;
    public static final Parcelable.Creator<GetBuyRecordsRes> CREATOR = null;
    public static final Boolean DEFAULT_HAS_MORE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean has_more;

    @WireField(adapter = "common.Page#ADAPTER", tag = 2)
    public final Page page;

    @WireField(adapter = "net.ihago.money.api.diyshirt.BuyRecord#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<BuyRecord> records;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetBuyRecordsRes, Builder> {
        public boolean has_more;
        public Page page;
        public List<BuyRecord> records;
        public Result result;

        public Builder() {
            this.records = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetBuyRecordsRes build() {
            return new GetBuyRecordsRes(this.result, this.page, Boolean.valueOf(this.has_more), this.records, super.buildUnknownFields());
        }

        public Builder has_more(Boolean r1) {
            this.has_more = r1.booleanValue();
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder records(List<BuyRecord> r1) {
            Internal.checkElementsNotNull(r1);
            this.records = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetBuyRecordsRes> r0 = ProtoAdapter.newMessageAdapter(GetBuyRecordsRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_HAS_MORE = Boolean.FALSE;
    }

    public GetBuyRecordsRes(Result r7, Page r8, Boolean r9, List<BuyRecord> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetBuyRecordsRes(Result r2, Page r3, Boolean r4, List<BuyRecord> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.page = r3;
        this.has_more = r4;
        this.records = Internal.immutableCopyOf("records", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetBuyRecordsRes) == true) goto L8;
        return false;
    L8:
        GetBuyRecordsRes r6 = (GetBuyRecordsRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.page, r6.page) == false) goto L19;
        if (Internal.equals(this.has_more, r6.has_more) == false) goto L19;
        if (this.records.equals(r6.records) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Page r6 = this.page;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.has_more;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((r8 + r3) * 37) + this.records.hashCode();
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
        r0.result = this.result;
        r0.page = this.page;
        r0.has_more = this.has_more.booleanValue();
        r0.records = Internal.copyOf(this.records);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
