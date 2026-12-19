package net.ihago.inform.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PunishItem extends AndroidMessage<PunishItem, Builder> {
    public static final ProtoAdapter<PunishItem> ADAPTER = null;
    public static final Parcelable.Creator<PunishItem> CREATOR = null;
    public static final Long DEFAULT_END_TIME = null;
    public static final Long DEFAULT_SECONDS = null;
    public static final Integer DEFAULT_TIME_TYPE = null;
    public static final Integer DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long end_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long seconds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer time_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer type;

    public static final class Builder extends Message.Builder<PunishItem, Builder> {
        public long end_time;
        public long seconds;
        public int time_type;
        public int type;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PunishItem build() {
            return new PunishItem(Integer.valueOf(this.type), Long.valueOf(this.end_time), Long.valueOf(this.seconds), Integer.valueOf(this.time_type), super.buildUnknownFields());
        }

        public Builder end_time(Long r3) {
            this.end_time = r3.longValue();
            return this;
        }

        public Builder seconds(Long r3) {
            this.seconds = r3.longValue();
            return this;
        }

        public Builder time_type(Integer r1) {
            this.time_type = r1.intValue();
            return this;
        }

        public Builder type(Integer r1) {
            this.type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PunishItem> r0 = ProtoAdapter.newMessageAdapter(PunishItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = 0;
        DEFAULT_END_TIME = 0L;
        DEFAULT_SECONDS = 0L;
        DEFAULT_TIME_TYPE = 0;
    }

    public PunishItem(Integer r7, Long r8, Long r9, Integer r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public PunishItem(Integer r2, Long r3, Long r4, Integer r5, ByteString r6) {
        super(ADAPTER, r6);
        this.type = r2;
        this.end_time = r3;
        this.seconds = r4;
        this.time_type = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PunishItem) == true) goto L8;
        return false;
    L8:
        PunishItem r6 = (PunishItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.type, r6.type) == false) goto L19;
        if (Internal.equals(this.end_time, r6.end_time) == false) goto L19;
        if (Internal.equals(this.seconds, r6.seconds) == false) goto L19;
        if (Internal.equals(this.time_type, r6.time_type) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.end_time;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.seconds;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.time_type;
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
        r0.type = this.type.intValue();
        r0.end_time = this.end_time.longValue();
        r0.seconds = this.seconds.longValue();
        r0.time_type = this.time_type.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
