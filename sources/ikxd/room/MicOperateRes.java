package ikxd.room;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class MicOperateRes extends AndroidMessage<MicOperateRes, Builder> {
    public static final ProtoAdapter<MicOperateRes> ADAPTER = null;
    public static final Parcelable.Creator<MicOperateRes> CREATOR = null;
    public static final Boolean DEFAULT_MIC = null;
    public static final Long DEFAULT_VOICE_SDK = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean mic;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long voice_sdk;

    public static final class Builder extends Message.Builder<MicOperateRes, Builder> {
        public boolean mic;
        public long voice_sdk;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MicOperateRes build() {
            return new MicOperateRes(Boolean.valueOf(this.mic), Long.valueOf(this.voice_sdk), super.buildUnknownFields());
        }

        public Builder mic(Boolean r1) {
            this.mic = r1.booleanValue();
            return this;
        }

        public Builder voice_sdk(Long r3) {
            this.voice_sdk = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<MicOperateRes> r0 = ProtoAdapter.newMessageAdapter(MicOperateRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_MIC = Boolean.FALSE;
        DEFAULT_VOICE_SDK = 0L;
    }

    public MicOperateRes(Boolean r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public MicOperateRes(Boolean r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.mic = r2;
        this.voice_sdk = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MicOperateRes) == true) goto L8;
        return false;
    L8:
        MicOperateRes r6 = (MicOperateRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.mic, r6.mic) == false) goto L15;
        if (Internal.equals(this.voice_sdk, r6.voice_sdk) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.mic;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.voice_sdk;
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
        r0.mic = this.mic.booleanValue();
        r0.voice_sdk = this.voice_sdk.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
