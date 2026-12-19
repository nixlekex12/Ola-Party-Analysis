package net.ihago.money.api.cevent;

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
public final class BatchPublishRes extends AndroidMessage<BatchPublishRes, Builder> {
    public static final ProtoAdapter<BatchPublishRes> ADAPTER = null;
    public static final Parcelable.Creator<BatchPublishRes> CREATOR = null;
    public static final Integer DEFAULT_BATCH_SIZE = null;
    public static final Integer DEFAULT_INTERVAL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer batch_size;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer interval;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.money.api.cevent.PublishRes#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<PublishRes> rsps;

    public static final class Builder extends Message.Builder<BatchPublishRes, Builder> {
        public int batch_size;
        public int interval;
        public Result result;
        public List<PublishRes> rsps;

        public Builder() {
            this.rsps = Internal.newMutableList();
        }

        public Builder batch_size(Integer r1) {
            this.batch_size = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BatchPublishRes build() {
            return new BatchPublishRes(this.result, this.rsps, Integer.valueOf(this.interval), Integer.valueOf(this.batch_size), super.buildUnknownFields());
        }

        public Builder interval(Integer r1) {
            this.interval = r1.intValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder rsps(List<PublishRes> r1) {
            Internal.checkElementsNotNull(r1);
            this.rsps = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<BatchPublishRes> r0 = ProtoAdapter.newMessageAdapter(BatchPublishRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_INTERVAL = 0;
        DEFAULT_BATCH_SIZE = 0;
    }

    public BatchPublishRes(Result r7, List<PublishRes> r8, Integer r9, Integer r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public BatchPublishRes(Result r2, List<PublishRes> r3, Integer r4, Integer r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.rsps = Internal.immutableCopyOf("rsps", r3);
        this.interval = r4;
        this.batch_size = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BatchPublishRes) == true) goto L8;
        return false;
    L8:
        BatchPublishRes r6 = (BatchPublishRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (this.rsps.equals(r6.rsps) == false) goto L19;
        if (Internal.equals(this.interval, r6.interval) == false) goto L19;
        if (Internal.equals(this.batch_size, r6.batch_size) == false) goto L19;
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
        int r5 = (((r1 + r4) * 37) + this.rsps.hashCode()) * 37;
        Integer r6 = this.interval;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.batch_size;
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
        r0.result = this.result;
        r0.rsps = Internal.copyOf(this.rsps);
        r0.interval = this.interval.intValue();
        r0.batch_size = this.batch_size.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
