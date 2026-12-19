package net.ihago.act.api.luckygift;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class WinToastNotify extends AndroidMessage<WinToastNotify, Builder> {
    public static final ProtoAdapter<WinToastNotify> ADAPTER = null;
    public static final Parcelable.Creator<WinToastNotify> CREATOR = null;
    public static final Long DEFAULT_DIAMONDS = null;
    public static final Integer DEFAULT_PROP_ID = null;
    public static final Integer DEFAULT_RATIO = null;
    public static final NotifyType DEFAULT_TYPE = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long diamonds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer prop_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer ratio;

    @WireField(adapter = "net.ihago.act.api.luckygift.NotifyType#ADAPTER", tag = 4)
    public final NotifyType type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<WinToastNotify, Builder> {
        private int _type_value;
        public long diamonds;
        public int prop_id;
        public int ratio;
        public NotifyType type;
        public long uid;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._type_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public WinToastNotify build() {
            return new WinToastNotify(Long.valueOf(this.uid), Long.valueOf(this.diamonds), Integer.valueOf(this.prop_id), this.type, this._type_value, Integer.valueOf(this.ratio), super.buildUnknownFields());
        }

        public Builder diamonds(Long r3) {
            this.diamonds = r3.longValue();
            return this;
        }

        public Builder prop_id(Integer r1) {
            this.prop_id = r1.intValue();
            return this;
        }

        public Builder ratio(Integer r1) {
            this.ratio = r1.intValue();
            return this;
        }

        public Builder type(NotifyType r2) {
            this.type = r2;
            if (r2 == NotifyType.UNRECOGNIZED) goto L5;
            this._type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<WinToastNotify> r0 = ProtoAdapter.newMessageAdapter(WinToastNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_DIAMONDS = 0L;
        DEFAULT_PROP_ID = 0;
        DEFAULT_TYPE = NotifyType.Instant;
        DEFAULT_RATIO = 0;
    }

    public WinToastNotify(Long r9, Long r10, Integer r11, NotifyType r12, int r13, Integer r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public WinToastNotify(Long r2, Long r3, Integer r4, NotifyType r5, int r6, Integer r7, ByteString r8) {
        super(ADAPTER, r8);
        DEFAULT_TYPE.getValue();
        this.uid = r2;
        this.diamonds = r3;
        this.prop_id = r4;
        this.type = r5;
        this._type_value = r6;
        this.ratio = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof WinToastNotify) == true) goto L8;
        return false;
    L8:
        WinToastNotify r6 = (WinToastNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L23;
        if (Internal.equals(this.diamonds, r6.diamonds) == false) goto L23;
        if (Internal.equals(this.prop_id, r6.prop_id) == false) goto L23;
        if (Internal.equals(this.type, r6.type) == false) goto L23;
        if (Internal.equals(Integer.valueOf(this._type_value), Integer.valueOf(r6._type_value)) == false) goto L23;
        if (Internal.equals(this.ratio, r6.ratio) == false) goto L23;
        return true;
    }

    public final int getTypeValue() {
        return this._type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.diamonds;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.prop_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        NotifyType r12 = this.type;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (((r11 + r13) * 37) + this._type_value) * 37;
        Integer r15 = this.ratio;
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
        r0.uid = this.uid.longValue();
        r0.diamonds = this.diamonds.longValue();
        r0.prop_id = this.prop_id.intValue();
        r0.type = this.type;
        Builder.access$002(r0, this._type_value);
        r0.ratio = this.ratio.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
