package biz;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
public final class SimpleCardInfo extends AndroidMessage<SimpleCardInfo, Builder> {
    public static final ProtoAdapter<SimpleCardInfo> ADAPTER = null;
    public static final Parcelable.Creator<SimpleCardInfo> CREATOR = null;
    public static final Integer DEFAULT_CARD_TYPE = null;
    public static final String DEFAULT_FID = "";
    public static final Integer DEFAULT_LEVEL = null;
    public static final String DEFAULT_NAME = "";
    public static final String DEFAULT_SUB_TYPE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer card_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 100)
    public final String fid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String sub_type;

    public static final class Builder extends Message.Builder<SimpleCardInfo, Builder> {
        public int card_type;
        public String fid;
        public int level;
        public String name;
        public String sub_type;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public SimpleCardInfo build() {
            return new SimpleCardInfo(Integer.valueOf(this.card_type), Integer.valueOf(this.level), this.sub_type, this.name, this.fid, super.buildUnknownFields());
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        public Builder card_type(Integer r1) {
            this.card_type = r1.intValue();
            return this;
        }

        public Builder fid(String r1) {
            this.fid = r1;
            return this;
        }

        public Builder level(Integer r1) {
            this.level = r1.intValue();
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder sub_type(String r1) {
            this.sub_type = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SimpleCardInfo> r0 = ProtoAdapter.newMessageAdapter(SimpleCardInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CARD_TYPE = 0;
        DEFAULT_LEVEL = 0;
    }

    public SimpleCardInfo(Integer r8, Integer r9, String r10, String r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public SimpleCardInfo(Integer r2, Integer r3, String r4, String r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.card_type = r2;
        this.level = r3;
        this.sub_type = r4;
        this.name = r5;
        this.fid = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SimpleCardInfo) == true) goto L8;
        return false;
    L8:
        SimpleCardInfo r6 = (SimpleCardInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.card_type, r6.card_type) == false) goto L21;
        if (Internal.equals(this.level, r6.level) == false) goto L21;
        if (Internal.equals(this.sub_type, r6.sub_type) == false) goto L21;
        if (Internal.equals(this.name, r6.name) == false) goto L21;
        if (Internal.equals(this.fid, r6.fid) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.card_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.level;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.sub_type;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.name;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.fid;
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
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.card_type = this.card_type.intValue();
        r0.level = this.level.intValue();
        r0.sub_type = this.sub_type;
        r0.name = this.name;
        r0.fid = this.fid;
        r0.addUnknownFields(unknownFields());
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }
}
