package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class DeepLinkParam extends AndroidMessage<DeepLinkParam, Builder> {
    public static final ProtoAdapter<DeepLinkParam> ADAPTER = null;
    public static final Parcelable.Creator<DeepLinkParam> CREATOR = null;
    public static final Long DEFAULT_CONTENT_TAG_ID = null;
    public static final Integer DEFAULT_ROOM_TYPE = null;
    public static final Integer DEFAULT_SEX_TYPE = null;
    public static final Integer DEFAULT_TYPE = null;
    public static final Long DEFAULT_UID = null;
    public static final Boolean DEFAULT_USE_GOOD_ANCHOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long content_tag_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer room_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer sex_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean use_good_anchor;

    public static final class Builder extends Message.Builder<DeepLinkParam, Builder> {
        public long content_tag_id;
        public int room_type;
        public int sex_type;
        public int type;
        public long uid;
        public boolean use_good_anchor;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public DeepLinkParam build() {
            return new DeepLinkParam(Integer.valueOf(this.type), Long.valueOf(this.uid), Long.valueOf(this.content_tag_id), Boolean.valueOf(this.use_good_anchor), Integer.valueOf(this.room_type), Integer.valueOf(this.sex_type), super.buildUnknownFields());
        }

        public Builder content_tag_id(Long r3) {
            this.content_tag_id = r3.longValue();
            return this;
        }

        public Builder room_type(Integer r1) {
            this.room_type = r1.intValue();
            return this;
        }

        public Builder sex_type(Integer r1) {
            this.sex_type = r1.intValue();
            return this;
        }

        public Builder type(Integer r1) {
            this.type = r1.intValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }

        public Builder use_good_anchor(Boolean r1) {
            this.use_good_anchor = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<DeepLinkParam> r0 = ProtoAdapter.newMessageAdapter(DeepLinkParam.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = 0;
        DEFAULT_UID = 0L;
        DEFAULT_CONTENT_TAG_ID = 0L;
        DEFAULT_USE_GOOD_ANCHOR = Boolean.FALSE;
        DEFAULT_ROOM_TYPE = 0;
        DEFAULT_SEX_TYPE = 0;
    }

    public DeepLinkParam(Integer r9, Long r10, Long r11, Boolean r12, Integer r13, Integer r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public DeepLinkParam(Integer r2, Long r3, Long r4, Boolean r5, Integer r6, Integer r7, ByteString r8) {
        super(ADAPTER, r8);
        this.type = r2;
        this.uid = r3;
        this.content_tag_id = r4;
        this.use_good_anchor = r5;
        this.room_type = r6;
        this.sex_type = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof DeepLinkParam) == true) goto L8;
        return false;
    L8:
        DeepLinkParam r6 = (DeepLinkParam) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.type, r6.type) == false) goto L23;
        if (Internal.equals(this.uid, r6.uid) == false) goto L23;
        if (Internal.equals(this.content_tag_id, r6.content_tag_id) == false) goto L23;
        if (Internal.equals(this.use_good_anchor, r6.use_good_anchor) == false) goto L23;
        if (Internal.equals(this.room_type, r6.room_type) == false) goto L23;
        if (Internal.equals(this.sex_type, r6.sex_type) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.content_tag_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.use_good_anchor;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.room_type;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.sex_type;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
    L23:
        r16 = 0;
        goto L24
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
    L29:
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
        r0.uid = this.uid.longValue();
        r0.content_tag_id = this.content_tag_id.longValue();
        r0.use_good_anchor = this.use_good_anchor.booleanValue();
        r0.room_type = this.room_type.intValue();
        r0.sex_type = this.sex_type.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
