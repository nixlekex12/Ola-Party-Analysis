package net.ihago.base.srv.strategy;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class ActInfo extends AndroidMessage<ActInfo, Builder> {
    public static final ProtoAdapter<ActInfo> ADAPTER = null;
    public static final Parcelable.Creator<ActInfo> CREATOR = null;
    public static final Long DEFAULT_END_AT = null;
    public static final String DEFAULT_JUMP = "";
    public static final String DEFAULT_NAME = "";
    public static final Long DEFAULT_START_AT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long end_at;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String jump;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long start_at;

    public static final class Builder extends Message.Builder<ActInfo, Builder> {
        public long end_at;
        public String jump;
        public String name;
        public long start_at;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ActInfo build() {
            return new ActInfo(this.name, Long.valueOf(this.start_at), Long.valueOf(this.end_at), this.jump, super.buildUnknownFields());
        }

        public Builder end_at(Long r3) {
            this.end_at = r3.longValue();
            return this;
        }

        public Builder jump(String r1) {
            this.jump = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder start_at(Long r3) {
            this.start_at = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ActInfo> r0 = ProtoAdapter.newMessageAdapter(ActInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_START_AT = 0L;
        DEFAULT_END_AT = 0L;
    }

    public ActInfo(String r7, Long r8, Long r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public ActInfo(String r2, Long r3, Long r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.name = r2;
        this.start_at = r3;
        this.end_at = r4;
        this.jump = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ActInfo) == true) goto L8;
        return false;
    L8:
        ActInfo r6 = (ActInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.name, r6.name) == false) goto L19;
        if (Internal.equals(this.start_at, r6.start_at) == false) goto L19;
        if (Internal.equals(this.end_at, r6.end_at) == false) goto L19;
        if (Internal.equals(this.jump, r6.jump) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.name;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.start_at;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.end_at;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.jump;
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
        r0.name = this.name;
        r0.start_at = this.start_at.longValue();
        r0.end_at = this.end_at.longValue();
        r0.jump = this.jump;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
