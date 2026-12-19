package net.ihago.money.api.giftwish;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GiftAmountConfig extends AndroidMessage<GiftAmountConfig, Builder> {
    public static final ProtoAdapter<GiftAmountConfig> ADAPTER = null;
    public static final Parcelable.Creator<GiftAmountConfig> CREATOR = null;
    public static final Long DEFAULT_END = null;
    public static final Long DEFAULT_START = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 3)
    public final List<Long> amount_list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long end;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long start;

    public static final class Builder extends Message.Builder<GiftAmountConfig, Builder> {
        public List<Long> amount_list;
        public long end;
        public long start;

        public Builder() {
            this.amount_list = Internal.newMutableList();
        }

        public Builder amount_list(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.amount_list = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GiftAmountConfig build() {
            return new GiftAmountConfig(Long.valueOf(this.start), Long.valueOf(this.end), this.amount_list, super.buildUnknownFields());
        }

        public Builder end(Long r3) {
            this.end = r3.longValue();
            return this;
        }

        public Builder start(Long r3) {
            this.start = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GiftAmountConfig> r0 = ProtoAdapter.newMessageAdapter(GiftAmountConfig.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_START = 0L;
        DEFAULT_END = 0L;
    }

    public GiftAmountConfig(Long r2, Long r3, List<Long> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GiftAmountConfig(Long r2, Long r3, List<Long> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.start = r2;
        this.end = r3;
        this.amount_list = Internal.immutableCopyOf("amount_list", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GiftAmountConfig) == true) goto L8;
        return false;
    L8:
        GiftAmountConfig r6 = (GiftAmountConfig) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.start, r6.start) == false) goto L17;
        if (Internal.equals(this.end, r6.end) == false) goto L17;
        if (this.amount_list.equals(r6.amount_list) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.start;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.end;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.amount_list.hashCode();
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
        r0.start = this.start.longValue();
        r0.end = this.end.longValue();
        r0.amount_list = Internal.copyOf(this.amount_list);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
