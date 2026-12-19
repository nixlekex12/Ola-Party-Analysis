package net.ihago.money.api.family;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ContributeRecord extends AndroidMessage<ContributeRecord, Builder> {
    public static final ProtoAdapter<ContributeRecord> ADAPTER = null;
    public static final Parcelable.Creator<ContributeRecord> CREATOR = null;
    public static final Long DEFAULT_CONTRIBUTE = null;
    public static final Long DEFAULT_ID = null;
    public static final String DEFAULT_TITLE = "";
    public static final Long DEFAULT_UPDATE_TIME = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long contribute;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long update_time;

    public static final class Builder extends Message.Builder<ContributeRecord, Builder> {
        public long contribute;
        public long id;
        public String title;
        public long update_time;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ContributeRecord build() {
            return new ContributeRecord(Long.valueOf(this.id), this.title, Long.valueOf(this.contribute), Long.valueOf(this.update_time), super.buildUnknownFields());
        }

        public Builder contribute(Long r3) {
            this.contribute = r3.longValue();
            return this;
        }

        public Builder id(Long r3) {
            this.id = r3.longValue();
            return this;
        }

        public Builder title(String r1) {
            this.title = r1;
            return this;
        }

        public Builder update_time(Long r3) {
            this.update_time = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ContributeRecord> r0 = ProtoAdapter.newMessageAdapter(ContributeRecord.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0L;
        DEFAULT_CONTRIBUTE = 0L;
        DEFAULT_UPDATE_TIME = 0L;
    }

    public ContributeRecord(Long r7, String r8, Long r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public ContributeRecord(Long r2, String r3, Long r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.id = r2;
        this.title = r3;
        this.contribute = r4;
        this.update_time = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ContributeRecord) == true) goto L8;
        return false;
    L8:
        ContributeRecord r6 = (ContributeRecord) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L19;
        if (Internal.equals(this.title, r6.title) == false) goto L19;
        if (Internal.equals(this.contribute, r6.contribute) == false) goto L19;
        if (Internal.equals(this.update_time, r6.update_time) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.title;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.contribute;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.update_time;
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
        r0.id = this.id.longValue();
        r0.title = this.title;
        r0.contribute = this.contribute.longValue();
        r0.update_time = this.update_time.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
