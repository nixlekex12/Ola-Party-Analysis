package net.ihago.channel.srv.callact;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class InteractiveInfo extends AndroidMessage<InteractiveInfo, Builder> {
    public static final ProtoAdapter<InteractiveInfo> ADAPTER = null;
    public static final Parcelable.Creator<InteractiveInfo> CREATOR = null;
    public static final Long DEFAULT_COUNT = null;
    public static final Long DEFAULT_GIFTS = null;
    public static final Long DEFAULT_JOINS = null;
    public static final Long DEFAULT_MICS = null;
    public static final Long DEFAULT_MSGS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long gifts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long joins;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long mics;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long msgs;

    public static final class Builder extends Message.Builder<InteractiveInfo, Builder> {
        public long count;
        public long gifts;
        public long joins;
        public long mics;
        public long msgs;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public InteractiveInfo build() {
            return new InteractiveInfo(Long.valueOf(this.count), Long.valueOf(this.mics), Long.valueOf(this.msgs), Long.valueOf(this.gifts), Long.valueOf(this.joins), super.buildUnknownFields());
        }

        public Builder count(Long r3) {
            this.count = r3.longValue();
            return this;
        }

        public Builder gifts(Long r3) {
            this.gifts = r3.longValue();
            return this;
        }

        public Builder joins(Long r3) {
            this.joins = r3.longValue();
            return this;
        }

        public Builder mics(Long r3) {
            this.mics = r3.longValue();
            return this;
        }

        public Builder msgs(Long r3) {
            this.msgs = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<InteractiveInfo> r0 = ProtoAdapter.newMessageAdapter(InteractiveInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_COUNT = 0L;
        DEFAULT_MICS = 0L;
        DEFAULT_MSGS = 0L;
        DEFAULT_GIFTS = 0L;
        DEFAULT_JOINS = 0L;
    }

    public InteractiveInfo(Long r8, Long r9, Long r10, Long r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public InteractiveInfo(Long r2, Long r3, Long r4, Long r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.count = r2;
        this.mics = r3;
        this.msgs = r4;
        this.gifts = r5;
        this.joins = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof InteractiveInfo) == true) goto L8;
        return false;
    L8:
        InteractiveInfo r6 = (InteractiveInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.count, r6.count) == false) goto L21;
        if (Internal.equals(this.mics, r6.mics) == false) goto L21;
        if (Internal.equals(this.msgs, r6.msgs) == false) goto L21;
        if (Internal.equals(this.gifts, r6.gifts) == false) goto L21;
        if (Internal.equals(this.joins, r6.joins) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.count;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.mics;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.msgs;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.gifts;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.joins;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.count = this.count.longValue();
        r0.mics = this.mics.longValue();
        r0.msgs = this.msgs.longValue();
        r0.gifts = this.gifts.longValue();
        r0.joins = this.joins.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
