package net.ihago.room.api.calculator;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NotifyExtend extends AndroidMessage<NotifyExtend, Builder> {
    public static final ProtoAdapter<NotifyExtend> ADAPTER = null;
    public static final Parcelable.Creator<NotifyExtend> CREATOR = null;
    public static final Boolean DEFAULT_FORCE_FROM_SVR = null;
    public static final Integer DEFAULT_PLAY_TYPE = null;
    public static final String DEFAULT_SVR_NAME = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean force_from_svr;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer play_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String svr_name;

    public static final class Builder extends Message.Builder<NotifyExtend, Builder> {
        public boolean force_from_svr;
        public int play_type;
        public String svr_name;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NotifyExtend build() {
            return new NotifyExtend(Boolean.valueOf(this.force_from_svr), Integer.valueOf(this.play_type), this.svr_name, super.buildUnknownFields());
        }

        public Builder force_from_svr(Boolean r1) {
            this.force_from_svr = r1.booleanValue();
            return this;
        }

        public Builder play_type(Integer r1) {
            this.play_type = r1.intValue();
            return this;
        }

        public Builder svr_name(String r1) {
            this.svr_name = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<NotifyExtend> r0 = ProtoAdapter.newMessageAdapter(NotifyExtend.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_FORCE_FROM_SVR = Boolean.FALSE;
        DEFAULT_PLAY_TYPE = 0;
    }

    public NotifyExtend(Boolean r2, Integer r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public NotifyExtend(Boolean r2, Integer r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.force_from_svr = r2;
        this.play_type = r3;
        this.svr_name = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NotifyExtend) == true) goto L8;
        return false;
    L8:
        NotifyExtend r6 = (NotifyExtend) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.force_from_svr, r6.force_from_svr) == false) goto L17;
        if (Internal.equals(this.play_type, r6.play_type) == false) goto L17;
        if (Internal.equals(this.svr_name, r6.svr_name) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.force_from_svr;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.play_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.svr_name;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.force_from_svr = this.force_from_svr.booleanValue();
        r0.play_type = this.play_type.intValue();
        r0.svr_name = this.svr_name;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
