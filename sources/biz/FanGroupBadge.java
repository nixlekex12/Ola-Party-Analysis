package biz;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
public final class FanGroupBadge extends AndroidMessage<FanGroupBadge, Builder> {
    public static final ProtoAdapter<FanGroupBadge> ADAPTER = null;
    public static final Parcelable.Creator<FanGroupBadge> CREATOR = null;
    public static final Long DEFAULT_ANCHOR_UID = null;
    public static final Integer DEFAULT_LV = null;
    public static final String DEFAULT_NAME = "";
    public static final Long DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long anchor_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", tag = 3)
    public final Integer lv;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long type;

    public static final class Builder extends Message.Builder<FanGroupBadge, Builder> {
        public long anchor_uid;
        public int lv;
        public String name;
        public long type;

        public Builder() {
        }

        public Builder anchor_uid(Long r3) {
            this.anchor_uid = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public FanGroupBadge build() {
            return new FanGroupBadge(Long.valueOf(this.anchor_uid), this.name, Integer.valueOf(this.lv), Long.valueOf(this.type), super.buildUnknownFields());
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        public Builder lv(Integer r1) {
            this.lv = r1.intValue();
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder type(Long r3) {
            this.type = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<FanGroupBadge> r0 = ProtoAdapter.newMessageAdapter(FanGroupBadge.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ANCHOR_UID = 0L;
        DEFAULT_LV = 0;
        DEFAULT_TYPE = 0L;
    }

    public FanGroupBadge(Long r7, String r8, Integer r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public FanGroupBadge(Long r2, String r3, Integer r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.anchor_uid = r2;
        this.name = r3;
        this.lv = r4;
        this.type = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FanGroupBadge) == true) goto L8;
        return false;
    L8:
        FanGroupBadge r6 = (FanGroupBadge) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.anchor_uid, r6.anchor_uid) == false) goto L19;
        if (Internal.equals(this.name, r6.name) == false) goto L19;
        if (Internal.equals(this.lv, r6.lv) == false) goto L19;
        if (Internal.equals(this.type, r6.type) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.anchor_uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.name;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.lv;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.type;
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
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.anchor_uid = this.anchor_uid.longValue();
        r0.name = this.name;
        r0.lv = this.lv.intValue();
        r0.type = this.type.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }
}
