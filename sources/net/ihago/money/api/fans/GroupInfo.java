package net.ihago.money.api.fans;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GroupInfo extends AndroidMessage<GroupInfo, Builder> {
    public static final ProtoAdapter<GroupInfo> ADAPTER = null;
    public static final Parcelable.Creator<GroupInfo> CREATOR = null;
    public static final Long DEFAULT_ANCHOR_ID = null;
    public static final Integer DEFAULT_LV = null;
    public static final String DEFAULT_NAME = "";
    public static final Integer DEFAULT_TYPE_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long anchor_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer lv;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer type_id;

    public static final class Builder extends Message.Builder<GroupInfo, Builder> {
        public long anchor_id;
        public int lv;
        public String name;
        public int type_id;

        public Builder() {
        }

        public Builder anchor_id(Long r3) {
            this.anchor_id = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GroupInfo build() {
            return new GroupInfo(Integer.valueOf(this.type_id), Long.valueOf(this.anchor_id), Integer.valueOf(this.lv), this.name, super.buildUnknownFields());
        }

        public Builder lv(Integer r1) {
            this.lv = r1.intValue();
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder type_id(Integer r1) {
            this.type_id = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GroupInfo> r0 = ProtoAdapter.newMessageAdapter(GroupInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE_ID = 0;
        DEFAULT_ANCHOR_ID = 0L;
        DEFAULT_LV = 0;
    }

    public GroupInfo(Integer r7, Long r8, Integer r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GroupInfo(Integer r2, Long r3, Integer r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.type_id = r2;
        this.anchor_id = r3;
        this.lv = r4;
        this.name = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GroupInfo) == true) goto L8;
        return false;
    L8:
        GroupInfo r6 = (GroupInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.type_id, r6.type_id) == false) goto L19;
        if (Internal.equals(this.anchor_id, r6.anchor_id) == false) goto L19;
        if (Internal.equals(this.lv, r6.lv) == false) goto L19;
        if (Internal.equals(this.name, r6.name) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.type_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.anchor_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.lv;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.name;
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
        r0.type_id = this.type_id.intValue();
        r0.anchor_id = this.anchor_id.longValue();
        r0.lv = this.lv.intValue();
        r0.name = this.name;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
