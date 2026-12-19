package net.ihago.channel.srv.themeroom;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class UpgradeSuccess extends AndroidMessage<UpgradeSuccess, Builder> {
    public static final ProtoAdapter<UpgradeSuccess> ADAPTER = null;
    public static final Parcelable.Creator<UpgradeSuccess> CREATOR = null;
    public static final Long DEFAULT_ADDER_TIME = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long adder_time;

    @WireField(adapter = "net.ihago.channel.srv.themeroom.UpgradeData#ADAPTER", tag = 1)
    public final UpgradeData upgrade_data;

    public static final class Builder extends Message.Builder<UpgradeSuccess, Builder> {
        public long adder_time;
        public UpgradeData upgrade_data;

        public Builder() {
        }

        public Builder adder_time(Long r3) {
            this.adder_time = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UpgradeSuccess build() {
            return new UpgradeSuccess(this.upgrade_data, Long.valueOf(this.adder_time), super.buildUnknownFields());
        }

        public Builder upgrade_data(UpgradeData r1) {
            this.upgrade_data = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<UpgradeSuccess> r0 = ProtoAdapter.newMessageAdapter(UpgradeSuccess.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ADDER_TIME = 0L;
    }

    public UpgradeSuccess(UpgradeData r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public UpgradeSuccess(UpgradeData r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.upgrade_data = r2;
        this.adder_time = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UpgradeSuccess) == true) goto L8;
        return false;
    L8:
        UpgradeSuccess r6 = (UpgradeSuccess) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.upgrade_data, r6.upgrade_data) == false) goto L15;
        if (Internal.equals(this.adder_time, r6.adder_time) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        UpgradeData r2 = this.upgrade_data;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.adder_time;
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
        r0.upgrade_data = this.upgrade_data;
        r0.adder_time = this.adder_time.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
