package ikxd.pkgame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class PPkGameImPkNotify extends AndroidMessage<PPkGameImPkNotify, Builder> {
    public static final ProtoAdapter<PPkGameImPkNotify> ADAPTER = null;
    public static final Parcelable.Creator<PPkGameImPkNotify> CREATOR = null;
    public static final Long DEFAULT_FROM_TYPE = null;
    public static final String DEFAULT_GAME_ID = "";
    public static final String DEFAULT_PK_ID = "";
    public static final Long DEFAULT_SOURCE_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long from_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String pk_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long source_uid;

    public static final class Builder extends Message.Builder<PPkGameImPkNotify, Builder> {
        public long from_type;
        public String game_id;
        public String pk_id;
        public long source_uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PPkGameImPkNotify build() {
            return new PPkGameImPkNotify(Long.valueOf(this.source_uid), this.game_id, this.pk_id, Long.valueOf(this.from_type), super.buildUnknownFields());
        }

        public Builder from_type(Long r3) {
            this.from_type = r3.longValue();
            return this;
        }

        public Builder game_id(String r1) {
            this.game_id = r1;
            return this;
        }

        public Builder pk_id(String r1) {
            this.pk_id = r1;
            return this;
        }

        public Builder source_uid(Long r3) {
            this.source_uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PPkGameImPkNotify> r0 = ProtoAdapter.newMessageAdapter(PPkGameImPkNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SOURCE_UID = 0L;
        DEFAULT_FROM_TYPE = 0L;
    }

    public PPkGameImPkNotify(Long r7, String r8, String r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public PPkGameImPkNotify(Long r2, String r3, String r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.source_uid = r2;
        this.game_id = r3;
        this.pk_id = r4;
        this.from_type = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PPkGameImPkNotify) == true) goto L8;
        return false;
    L8:
        PPkGameImPkNotify r6 = (PPkGameImPkNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.source_uid, r6.source_uid) == false) goto L19;
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L19;
        if (Internal.equals(this.pk_id, r6.pk_id) == false) goto L19;
        if (Internal.equals(this.from_type, r6.from_type) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.source_uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.game_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.pk_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.from_type;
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
        r0.source_uid = this.source_uid.longValue();
        r0.game_id = this.game_id;
        r0.pk_id = this.pk_id;
        r0.from_type = this.from_type.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
