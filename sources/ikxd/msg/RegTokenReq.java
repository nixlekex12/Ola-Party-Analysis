package ikxd.msg;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class RegTokenReq extends AndroidMessage<RegTokenReq, Builder> {
    public static final ProtoAdapter<RegTokenReq> ADAPTER = null;
    public static final Parcelable.Creator<RegTokenReq> CREATOR = null;
    public static final OsType DEFAULT_OSTYPE = null;
    public static final String DEFAULT_TOKEN = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _ostype_value;

    @WireField(adapter = "ikxd.msg.OsType#ADAPTER", tag = 2)
    public final OsType ostype;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String token;

    public static final class Builder extends Message.Builder<RegTokenReq, Builder> {
        private int _ostype_value;
        public OsType ostype;
        public String token;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._ostype_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RegTokenReq build() {
            return new RegTokenReq(this.token, this.ostype, this._ostype_value, super.buildUnknownFields());
        }

        public Builder ostype(OsType r2) {
            this.ostype = r2;
            if (r2 == OsType.UNRECOGNIZED) goto L5;
            this._ostype_value = r2.getValue();
        L5:
            return this;
        }

        public Builder token(String r1) {
            this.token = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<RegTokenReq> r0 = ProtoAdapter.newMessageAdapter(RegTokenReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_OSTYPE = OsType.UNKNOWN;
    }

    public RegTokenReq(String r2, OsType r3, int r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public RegTokenReq(String r2, OsType r3, int r4, ByteString r5) {
        super(ADAPTER, r5);
        DEFAULT_OSTYPE.getValue();
        this.token = r2;
        this.ostype = r3;
        this._ostype_value = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RegTokenReq) == true) goto L8;
        return false;
    L8:
        RegTokenReq r6 = (RegTokenReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.token, r6.token) == false) goto L17;
        if (Internal.equals(this.ostype, r6.ostype) == false) goto L17;
        if (Internal.equals(Integer.valueOf(this._ostype_value), Integer.valueOf(r6._ostype_value)) == false) goto L17;
        return true;
    }

    public final int getOstypeValue() {
        return this._ostype_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.token;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        OsType r6 = this.ostype;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this._ostype_value;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.token = this.token;
        r0.ostype = this.ostype;
        Builder.access$002(r0, this._ostype_value);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
