package net.ihago.base.api.accessrecords;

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

/* JADX INFO: loaded from: classes10.dex */
public final class GetUserHomePageAccessRecordsRsp extends AndroidMessage<GetUserHomePageAccessRecordsRsp, Builder> {
    public static final ProtoAdapter<GetUserHomePageAccessRecordsRsp> ADAPTER = null;
    public static final Parcelable.Creator<GetUserHomePageAccessRecordsRsp> CREATOR = null;
    public static final Long DEFAULT_START_TIME = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.base.api.accessrecords.AccessInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<AccessInfo> items;

    @WireField(adapter = "common.Page#ADAPTER", tag = 2)
    public final Page page;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long start_time;

    public static final class Builder extends Message.Builder<GetUserHomePageAccessRecordsRsp, Builder> {
        public List<AccessInfo> items;
        public Page page;
        public Result result;
        public long start_time;

        public Builder() {
            this.items = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetUserHomePageAccessRecordsRsp build() {
            return new GetUserHomePageAccessRecordsRsp(this.result, this.page, Long.valueOf(this.start_time), this.items, super.buildUnknownFields());
        }

        public Builder items(List<AccessInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.items = r1;
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder start_time(Long r3) {
            this.start_time = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetUserHomePageAccessRecordsRsp> r0 = ProtoAdapter.newMessageAdapter(GetUserHomePageAccessRecordsRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_START_TIME = 0L;
    }

    public GetUserHomePageAccessRecordsRsp(Result r7, Page r8, Long r9, List<AccessInfo> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetUserHomePageAccessRecordsRsp(Result r2, Page r3, Long r4, List<AccessInfo> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.page = r3;
        this.start_time = r4;
        this.items = Internal.immutableCopyOf("items", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUserHomePageAccessRecordsRsp) == true) goto L8;
        return false;
    L8:
        GetUserHomePageAccessRecordsRsp r6 = (GetUserHomePageAccessRecordsRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.page, r6.page) == false) goto L19;
        if (Internal.equals(this.start_time, r6.start_time) == false) goto L19;
        if (this.items.equals(r6.items) == false) goto L19;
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
        Long r9 = this.start_time;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((r8 + r3) * 37) + this.items.hashCode();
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
        r0.start_time = this.start_time.longValue();
        r0.items = Internal.copyOf(this.items);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
