package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class SystemAwardInfo extends AndroidMessage<SystemAwardInfo, Builder> {
    public static final ProtoAdapter<SystemAwardInfo> ADAPTER = null;
    public static final Parcelable.Creator<SystemAwardInfo> CREATOR = null;
    public static final Integer DEFAULT_COINS = null;
    public static final Boolean DEFAULT_DONE = null;
    public static final Integer DEFAULT_TIMES = null;
    public static final Integer DEFAULT_TOTAL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer coins;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean done;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer times;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer total;

    public static final class Builder extends Message.Builder<SystemAwardInfo, Builder> {
        public int coins;
        public boolean done;
        public int times;
        public int total;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SystemAwardInfo build() {
            return new SystemAwardInfo(Boolean.valueOf(this.done), Integer.valueOf(this.times), Integer.valueOf(this.total), Integer.valueOf(this.coins), super.buildUnknownFields());
        }

        public Builder coins(Integer r1) {
            this.coins = r1.intValue();
            return this;
        }

        public Builder done(Boolean r1) {
            this.done = r1.booleanValue();
            return this;
        }

        public Builder times(Integer r1) {
            this.times = r1.intValue();
            return this;
        }

        public Builder total(Integer r1) {
            this.total = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<SystemAwardInfo> r0 = ProtoAdapter.newMessageAdapter(SystemAwardInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_DONE = Boolean.FALSE;
        DEFAULT_TIMES = 0;
        DEFAULT_TOTAL = 0;
        DEFAULT_COINS = 0;
    }

    public SystemAwardInfo(Boolean r7, Integer r8, Integer r9, Integer r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public SystemAwardInfo(Boolean r2, Integer r3, Integer r4, Integer r5, ByteString r6) {
        super(ADAPTER, r6);
        this.done = r2;
        this.times = r3;
        this.total = r4;
        this.coins = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SystemAwardInfo) == true) goto L8;
        return false;
    L8:
        SystemAwardInfo r6 = (SystemAwardInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.done, r6.done) == false) goto L19;
        if (Internal.equals(this.times, r6.times) == false) goto L19;
        if (Internal.equals(this.total, r6.total) == false) goto L19;
        if (Internal.equals(this.coins, r6.coins) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.done;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.times;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.total;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.coins;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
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
        r0.done = this.done.booleanValue();
        r0.times = this.times.intValue();
        r0.total = this.total.intValue();
        r0.coins = this.coins.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
