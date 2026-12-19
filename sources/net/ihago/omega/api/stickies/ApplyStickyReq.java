package net.ihago.omega.api.stickies;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ApplyStickyReq extends AndroidMessage<ApplyStickyReq, Builder> {
    public static final ProtoAdapter<ApplyStickyReq> ADAPTER = null;
    public static final Parcelable.Creator<ApplyStickyReq> CREATOR = null;
    public static final Long DEFAULT_SEQ_ID = null;
    public static final Integer DEFAULT_STICKY_ID = null;
    public static final String DEFAULT_STICKY_POSITION = "";
    public static final String DEFAULT_STICKY_TEXT = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long seq_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer sticky_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String sticky_position;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String sticky_text;

    public static final class Builder extends Message.Builder<ApplyStickyReq, Builder> {
        public long seq_id;
        public int sticky_id;
        public String sticky_position;
        public String sticky_text;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ApplyStickyReq build() {
            return new ApplyStickyReq(Integer.valueOf(this.sticky_id), this.sticky_position, this.sticky_text, Long.valueOf(this.seq_id), super.buildUnknownFields());
        }

        public Builder seq_id(Long r3) {
            this.seq_id = r3.longValue();
            return this;
        }

        public Builder sticky_id(Integer r1) {
            this.sticky_id = r1.intValue();
            return this;
        }

        public Builder sticky_position(String r1) {
            this.sticky_position = r1;
            return this;
        }

        public Builder sticky_text(String r1) {
            this.sticky_text = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ApplyStickyReq> r0 = ProtoAdapter.newMessageAdapter(ApplyStickyReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_STICKY_ID = 0;
        DEFAULT_SEQ_ID = 0L;
    }

    public ApplyStickyReq(Integer r7, String r8, String r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public ApplyStickyReq(Integer r2, String r3, String r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.sticky_id = r2;
        this.sticky_position = r3;
        this.sticky_text = r4;
        this.seq_id = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ApplyStickyReq) == true) goto L8;
        return false;
    L8:
        ApplyStickyReq r6 = (ApplyStickyReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.sticky_id, r6.sticky_id) == false) goto L19;
        if (Internal.equals(this.sticky_position, r6.sticky_position) == false) goto L19;
        if (Internal.equals(this.sticky_text, r6.sticky_text) == false) goto L19;
        if (Internal.equals(this.seq_id, r6.seq_id) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.sticky_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.sticky_position;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.sticky_text;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.seq_id;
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
        r0.sticky_id = this.sticky_id.intValue();
        r0.sticky_position = this.sticky_position;
        r0.sticky_text = this.sticky_text;
        r0.seq_id = this.seq_id.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
