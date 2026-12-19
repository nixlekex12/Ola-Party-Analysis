package net.ihago.money.api.throwthunder;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ThunderMsg extends AndroidMessage<ThunderMsg, Builder> {
    public static final ProtoAdapter<ThunderMsg> ADAPTER = null;
    public static final Parcelable.Creator<ThunderMsg> CREATOR = null;
    public static final Long DEFAULT_DIFF = null;
    public static final Long DEFAULT_INTERVAL = null;
    public static final Boolean DEFAULT_IS_GUIDE = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long diff;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long interval;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean is_guide;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<ThunderMsg, Builder> {
        public long diff;
        public long interval;
        public boolean is_guide;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ThunderMsg build() {
            return new ThunderMsg(Long.valueOf(this.uid), Long.valueOf(this.interval), Boolean.valueOf(this.is_guide), Long.valueOf(this.diff), super.buildUnknownFields());
        }

        public Builder diff(Long r3) {
            this.diff = r3.longValue();
            return this;
        }

        public Builder interval(Long r3) {
            this.interval = r3.longValue();
            return this;
        }

        public Builder is_guide(Boolean r1) {
            this.is_guide = r1.booleanValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ThunderMsg> r0 = ProtoAdapter.newMessageAdapter(ThunderMsg.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_INTERVAL = 0L;
        DEFAULT_IS_GUIDE = Boolean.FALSE;
        DEFAULT_DIFF = 0L;
    }

    public ThunderMsg(Long r7, Long r8, Boolean r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public ThunderMsg(Long r2, Long r3, Boolean r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.uid = r2;
        this.interval = r3;
        this.is_guide = r4;
        this.diff = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ThunderMsg) == true) goto L8;
        return false;
    L8:
        ThunderMsg r6 = (ThunderMsg) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L19;
        if (Internal.equals(this.interval, r6.interval) == false) goto L19;
        if (Internal.equals(this.is_guide, r6.is_guide) == false) goto L19;
        if (Internal.equals(this.diff, r6.diff) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.interval;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.is_guide;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.diff;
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
        r0.uid = this.uid.longValue();
        r0.interval = this.interval.longValue();
        r0.is_guide = this.is_guide.booleanValue();
        r0.diff = this.diff.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
