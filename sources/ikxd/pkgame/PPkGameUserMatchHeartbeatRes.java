package ikxd.pkgame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class PPkGameUserMatchHeartbeatRes extends AndroidMessage<PPkGameUserMatchHeartbeatRes, Builder> {
    public static final ProtoAdapter<PPkGameUserMatchHeartbeatRes> ADAPTER = null;
    public static final Parcelable.Creator<PPkGameUserMatchHeartbeatRes> CREATOR = null;
    public static final Long DEFAULT_EXIST_UID = null;
    public static final Long DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long exist_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long type;

    public static final class Builder extends Message.Builder<PPkGameUserMatchHeartbeatRes, Builder> {
        public long exist_uid;
        public long type;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PPkGameUserMatchHeartbeatRes build() {
            return new PPkGameUserMatchHeartbeatRes(Long.valueOf(this.exist_uid), Long.valueOf(this.type), super.buildUnknownFields());
        }

        public Builder exist_uid(Long r3) {
            this.exist_uid = r3.longValue();
            return this;
        }

        public Builder type(Long r3) {
            this.type = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PPkGameUserMatchHeartbeatRes> r0 = ProtoAdapter.newMessageAdapter(PPkGameUserMatchHeartbeatRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_EXIST_UID = 0L;
        DEFAULT_TYPE = 0L;
    }

    public PPkGameUserMatchHeartbeatRes(Long r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public PPkGameUserMatchHeartbeatRes(Long r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.exist_uid = r2;
        this.type = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PPkGameUserMatchHeartbeatRes) == true) goto L8;
        return false;
    L8:
        PPkGameUserMatchHeartbeatRes r6 = (PPkGameUserMatchHeartbeatRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.exist_uid, r6.exist_uid) == false) goto L15;
        if (Internal.equals(this.type, r6.type) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.exist_uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.type;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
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
        r0.exist_uid = this.exist_uid.longValue();
        r0.type = this.type.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
