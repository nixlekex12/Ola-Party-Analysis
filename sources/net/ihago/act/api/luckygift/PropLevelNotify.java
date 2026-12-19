package net.ihago.act.api.luckygift;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class PropLevelNotify extends AndroidMessage<PropLevelNotify, Builder> {
    public static final ProtoAdapter<PropLevelNotify> ADAPTER = null;
    public static final Parcelable.Creator<PropLevelNotify> CREATOR = null;
    public static final Integer DEFAULT_PROP_ID = null;
    public static final Integer DEFAULT_PROP_LEVEL = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer prop_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer prop_level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<PropLevelNotify, Builder> {
        public int prop_id;
        public int prop_level;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PropLevelNotify build() {
            return new PropLevelNotify(Long.valueOf(this.uid), Integer.valueOf(this.prop_id), Integer.valueOf(this.prop_level), super.buildUnknownFields());
        }

        public Builder prop_id(Integer r1) {
            this.prop_id = r1.intValue();
            return this;
        }

        public Builder prop_level(Integer r1) {
            this.prop_level = r1.intValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PropLevelNotify> r0 = ProtoAdapter.newMessageAdapter(PropLevelNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_PROP_ID = 0;
        DEFAULT_PROP_LEVEL = 0;
    }

    public PropLevelNotify(Long r2, Integer r3, Integer r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public PropLevelNotify(Long r2, Integer r3, Integer r4, ByteString r5) {
        super(ADAPTER, r5);
        this.uid = r2;
        this.prop_id = r3;
        this.prop_level = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PropLevelNotify) == true) goto L8;
        return false;
    L8:
        PropLevelNotify r6 = (PropLevelNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L17;
        if (Internal.equals(this.prop_id, r6.prop_id) == false) goto L17;
        if (Internal.equals(this.prop_level, r6.prop_level) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.prop_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.prop_level;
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
        r0.uid = this.uid.longValue();
        r0.prop_id = this.prop_id.intValue();
        r0.prop_level = this.prop_level.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
