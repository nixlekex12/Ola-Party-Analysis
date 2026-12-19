package net.ihago.money.api.family;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RecInfo extends AndroidMessage<RecInfo, Builder> {
    public static final ProtoAdapter<RecInfo> ADAPTER = null;
    public static final Parcelable.Creator<RecInfo> CREATOR = null;
    public static final String DEFAULT_AVATAR = "";
    public static final String DEFAULT_FID = "";
    public static final String DEFAULT_NAME = "";
    public static final RecType DEFAULT_REC_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _rec_type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String fid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String name;

    @WireField(adapter = "net.ihago.money.api.family.RecType#ADAPTER", tag = 1)
    public final RecType rec_type;

    public static final class Builder extends Message.Builder<RecInfo, Builder> {
        private int _rec_type_value;
        public String avatar;
        public String fid;
        public String name;
        public RecType rec_type;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._rec_type_value = r1;
            return r1;
        }

        public Builder avatar(String r1) {
            this.avatar = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RecInfo build() {
            return new RecInfo(this.rec_type, this._rec_type_value, this.fid, this.name, this.avatar, super.buildUnknownFields());
        }

        public Builder fid(String r1) {
            this.fid = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder rec_type(RecType r2) {
            this.rec_type = r2;
            if (r2 == RecType.UNRECOGNIZED) goto L5;
            this._rec_type_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<RecInfo> r0 = ProtoAdapter.newMessageAdapter(RecInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_REC_TYPE = RecType.REC_TYPE_NONE;
    }

    public RecInfo(RecType r8, int r9, String r10, String r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public RecInfo(RecType r2, int r3, String r4, String r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        DEFAULT_REC_TYPE.getValue();
        this.rec_type = r2;
        this._rec_type_value = r3;
        this.fid = r4;
        this.name = r5;
        this.avatar = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RecInfo) == true) goto L8;
        return false;
    L8:
        RecInfo r6 = (RecInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.rec_type, r6.rec_type) == false) goto L21;
        if (Internal.equals(Integer.valueOf(this._rec_type_value), Integer.valueOf(r6._rec_type_value)) == false) goto L21;
        if (Internal.equals(this.fid, r6.fid) == false) goto L21;
        if (Internal.equals(this.name, r6.name) == false) goto L21;
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L21;
        return true;
    }

    public final int getRec_typeValue() {
        return this._rec_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        RecType r2 = this.rec_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this._rec_type_value) * 37;
        String r6 = this.fid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.name;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.avatar;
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
        r0.rec_type = this.rec_type;
        Builder.access$002(r0, this._rec_type_value);
        r0.fid = this.fid;
        r0.name = this.name;
        r0.avatar = this.avatar;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
